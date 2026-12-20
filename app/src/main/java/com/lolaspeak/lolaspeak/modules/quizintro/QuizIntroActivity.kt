package com.lolaspeak.lolaspeak.modules.quizintro

import android.content.Context
import android.content.Intent
import android.graphics.LinearGradient
import android.graphics.Shader
import android.net.Uri
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.doOnLayout
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityQuizIntroBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

/**
 * "Test Your English (Quiz)" - the native version of the lolaspeak.com landing section
 * ("Learn to speak English with confidence"), shown once the intro screens are done.
 *
 * The button opens the app's English test (vocabulary + grammar + lexical, LanguageTestActivity), offline too. When the test
 * ends, or with Skip / back, the first-launch flow continues where the intro screens would have gone:
 * the paywall or the language selection ([NEXT_EXTRA]).
 */
class QuizIntroActivity : LocalizedActivity() {

    private lateinit var binding: ActivityQuizIntroBinding
    private var player: ExoPlayer? = null

    private val quizLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        continueFlow()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        configureView()
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() = continueFlow()
        })
    }

    private fun configureView() {
        val insets = getSystemInsets()
        binding.quizIntroContent.setPadding(
            binding.quizIntroContent.paddingLeft,
            insets.top,
            binding.quizIntroContent.paddingRight,
            binding.quizIntroContent.paddingBottom + insets.bottom,
        )
        binding.quizIntroButton.background = BackgroundFactory.primaryButton(this, 28f, 1f)
        binding.quizIntroButton.setOnClickListener {
            it.performHapticFeedback()
            startQuiz()
        }
        binding.quizIntroSkip.setOnClickListener {
            it.performHapticFeedback()
            continueFlow()
        }
        // second line "with confidence": "confidence" in the website's green -> teal gradient
        val with = getString(R.string.quiz_intro_title_with) + " "
        val highlight = getString(R.string.quiz_intro_title_highlight)
        binding.quizIntroHighlight.text = with + highlight
        binding.quizIntroHighlight.doOnLayout { view ->
            val text = binding.quizIntroHighlight
            val paint = text.paint
            val lineStart = (view.width - paint.measureText(with + highlight)) / 2f
            val start = lineStart + paint.measureText(with)
            val end = start + paint.measureText(highlight)
            val spannable = android.text.SpannableString(with + highlight)
            spannable.setSpan(
                GradientSpan(LinearGradient(start, 0f, end, 0f,
                    intArrayOf(0xFFC8F400.toInt(), 0xFF8FE36E.toInt(), 0xFF5ED3C6.toInt()), null, Shader.TileMode.CLAMP)),
                with.length, with.length + highlight.length, android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE,
            )
            text.text = spannable
        }
        // the video draws its own glass card (like the website): no extra frame, just soft rounded edges
        binding.quizIntroCard.background = null
        binding.quizIntroCard.outlineProvider = object : android.view.ViewOutlineProvider() {
            override fun getOutline(view: android.view.View, outline: android.graphics.Outline) {
                outline.setRoundRect(0, 0, view.width, view.height, 28f * resources.displayMetrics.density)
            }
        }
        binding.quizIntroCard.clipToOutline = true
        // after the first layout pass: a size change made inside the pass itself is not applied
        binding.quizIntroCard.doOnLayout { it.post { cropTutorVideo() } }
        binding.quizIntroRings.postDelayed({ binding.quizIntroRings.animateIn() }, 300)
    }

    /**
     * The intro video is full screen (7:15); the tutor scene is the band at [BAND_TOP]..[BAND_BOTTOM] of its height.
     * The card shows only that band, at the card's full width.
     */
    private fun cropTutorVideo() {
        val card = binding.quizIntroCard
        val videoHeight = card.width / VIDEO_ASPECT
        val cardHeight = (videoHeight * (BAND_BOTTOM - BAND_TOP)).toInt()
        card.layoutParams = card.layoutParams.apply { height = cardHeight }
        card.requestLayout()
        val scale = 1f / (BAND_BOTTOM - BAND_TOP)
        binding.quizIntroVideo.apply {
            pivotX = 0f
            pivotY = BAND_TOP * scale / (scale - 1f) * cardHeight
            scaleY = scale
        }
    }

    private fun startPlayer() {
        if (player != null) return
        val uri = Uri.Builder().scheme("android.resource").path(R.raw.short_onboarding_ai_powered_loop.toString()).build()
        player = ExoPlayer.Builder(this).build().apply {
            volume = 0f
            repeatMode = Player.REPEAT_MODE_ONE
            setVideoTextureView(binding.quizIntroVideo)
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
            playWhenReady = true
        }
    }

    /** The test works without internet: its content comes from the local DB (see LanguageTestRepository). */
    private fun startQuiz() {
        val intent = Intent(this, LanguageTestActivity::class.java)
            .putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)
            .putExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, true)
        quizLauncher.launch(intent)
    }

    /** Where the intro screens would have gone: the paywall or the language selection. */
    private fun continueFlow() {
        // last intro screen passed: the intro no longer shows at launch
        LocalStorage.createInstance(this).introCompleted = true
        val intent = if (intent.getStringExtra(NEXT_EXTRA) == NEXT_PAYWALL) {
            Intent(this, PaywallActivity::class.java).putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.SHORT_ONBOARDING)
        } else {
            Intent(this, LanguagesActivity::class.java).putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        }
        startActivity(intent)
        finish()
    }

    override fun onStart() {
        super.onStart()
        startPlayer()
    }

    override fun onStop() {
        super.onStop()
        player?.release()
        player = null
    }

    companion object {
        const val NEXT_EXTRA = "QUIZ_INTRO_NEXT"
        const val NEXT_PAYWALL = "PAYWALL"
        const val NEXT_LANGUAGES = "LANGUAGES"
        private const val VIDEO_ASPECT = 0.46666667f
        private const val BAND_TOP = 0.36f
        private const val BAND_BOTTOM = 0.80f

        fun intent(context: Context, next: String): Intent =
            Intent(context, QuizIntroActivity::class.java).putExtra(NEXT_EXTRA, next)
    }
}

/** Paints a text span with a shader (gradient text). */
private class GradientSpan(private val shader: Shader) : android.text.style.CharacterStyle(), android.text.style.UpdateAppearance {
    override fun updateDrawState(paint: android.text.TextPaint) {
        paint.shader = shader
    }
}
