package com.lolaspeak.lolaspeak.modules.onboarding.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.Manifest
import android.animation.Animator
import android.content.pm.PackageManager
import android.graphics.Color
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updateLayoutParams
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.onboarding.OnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouterInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream

class OnboardingActivity :
    LocalizedActivity(),
    OnboardingActivityInput,
    MediaPlayer.OnPreparedListener,
    MediaPlayer.OnErrorListener,
    MediaPlayer.OnCompletionListener,
    MediaPlayer.OnInfoListener {

    private lateinit var interactor: OnboardingInteractorInput
    private lateinit var router: OnboardingRouterInput
    private lateinit var binding: ActivityOnboardingBinding

    private var congratulateSound: MediaPlayer? = null
    private var mediaPlayer: MediaPlayer? = null
    private var progressUpdateRunnable: Runnable? = null
    private var progressUpdateHandler = Handler(Looper.getMainLooper())
    private val progressUpdateInterval = 40
    private var lastText = ""
    private var speakAnimate = false
    private var alertDialog: AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        OnboardingConfigurator.configure(this)
        configureView()
        progressUpdateRunnable = Runnable {
            interactor.setVideoProgress(
                binding.videoView.currentPosition,
                binding.videoView.duration
            )
            progressUpdateHandler.postDelayed(
                progressUpdateRunnable!!,
                progressUpdateInterval.toLong()
            )
        }
        interactor.initialize()
    }

    fun configure(interactor: OnboardingInteractorInput, router: OnboardingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.closeButton.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                topMargin = systemBars.top + UIHelper.dip2px(this@OnboardingActivity, 24f)
            }
            binding.rewindForward.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                bottomMargin = systemBars.bottom + UIHelper.dip2px(this@OnboardingActivity, 8f)
            }
            binding.pressToSpeakWizardAnimation.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                bottomMargin = systemBars.bottom + UIHelper.dip2px(this@OnboardingActivity, 110f)
            }
            insets
        }
        progressUpdateHandler = Handler(Looper.getMainLooper())
        with(binding) {
            rewindForward.setOnClickListener {
                interactor.requestRewindForward()
            }
            pressToSpeakWizardText.text = resources.getString(
                R.string.wizard_practice_press_and_speak,
                "Let\u2019s go!"
            )
            videoView.setOnErrorListener(this@OnboardingActivity)
            videoView.setOnPreparedListener(this@OnboardingActivity)
            videoView.setOnCompletionListener(this@OnboardingActivity)
            videoView.setOnInfoListener(this@OnboardingActivity)
            mic.setOnClickListener { view ->
                view.performHapticFeedback()
                interactor.requestRecognition()
            }
            videoView.setOnClickListener {
                if (videoView.isPlaying) {
                    interactor.requestPause()
                } else {
                    interactor.requestPlay()
                }
            }
            closeButton.setOnClickListener {
                interactor.requestClose()
            }
            micAnimation.setDbAnimation("DancingDots.json")
            micAnimation.repeatMode = 1
            micAnimation.repeatCount = -1
            micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animator: Animator) {
                }

                override fun onAnimationEnd(animator: Animator) {
                }

                override fun onAnimationCancel(animator: Animator) {
                }

                override fun onAnimationRepeat(animator: Animator) {
                    if (speakAnimate) {
                        micAnimation.setDbAnimation("Amplitude.json")
                    } else {
                        micAnimation.setDbAnimation("DancingDots.json")
                    }
                    micAnimation.playAnimation()
                }
            })
            micAnimation.playAnimation()
            Glide.with(this@OnboardingActivity)
                .asGif()
                .load(R.drawable.fire_animation)
                .into(fire)
        }
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
            }
        })
    }

    private fun play() {
        if (binding.videoView.isPlaying) {
            return
        }
        binding.videoView.start()
        progressUpdateHandler.post(progressUpdateRunnable!!)
    }

    private fun pause() {
        if (!binding.videoView.isPlaying) {
            return
        }
        binding.videoView.pause()
        progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
    }

    override fun onCompletion(mediaPlayer: MediaPlayer?) {
        binding.videoView.pause()
        progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
        interactor.setVideoCompleted()
        binding.loader.visibility = View.VISIBLE
    }

    override fun onError(mediaPlayer: MediaPlayer, i: Int, i1: Int): Boolean {
        return false
    }

    override fun onInfo(mediaPlayer: MediaPlayer, i: Int, i1: Int): Boolean {
        return false
    }

    override fun onPrepared(mediaPlayer: MediaPlayer) {
        val videoAspect =
            mediaPlayer.videoWidth.toFloat() / mediaPlayer.videoHeight.toFloat()
        val viewAspect =
            binding.videoView.width.toFloat() / binding.videoView.height.toFloat()
        val scale = videoAspect / viewAspect
        if (scale >= 1f) {
            binding.videoView.scaleX = scale
        } else {
            binding.videoView.scaleY = 1f / scale
        }
        this.mediaPlayer = mediaPlayer
        interactor.requestPlay()
        binding.loader.visibility = View.GONE
        mediaPlayer.setOnSeekCompleteListener {
            interactor.notifySeekingCompleted()
        }
        binding.rewindForward.visibility = View.VISIBLE
    }

    override fun displayVideo(rawId: Int) {
        val uriString = "android.resource://$packageName/$rawId"
        binding.videoView.setVideoURI(Uri.parse(uriString))
    }

    override fun displayVideo(uri: Uri) {
        binding.videoView.setVideoURI(uri)
    }

    override fun displayCurrentProgress(percents: Int) {
        binding.progressHorizontal.progress = percents
    }

    override fun congratulate() {
        binding.fire.visibility = View.VISIBLE
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        congratulateSound?.start()
        congratulateSound?.setOnCompletionListener {
            binding.fire.visibility = View.GONE
        }
    }

    override fun hideRewindForwardButton() {
        binding.rewindForward.visibility = View.INVISIBLE
    }

    override fun displayFirstLaunchScreen() {
        router.openFirstLaunchScreen()
    }

    override fun displayPermissionsRequest() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            interactor.requestPlay()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                1
            )
        }
    }

    override fun displayPressToSpeakTooltip(visible: Boolean) {
        if (visible) {
            binding.pressToSpeakWizard.visible(animate = false)
            binding.pressToSpeakWizardAnimation.setDbAnimation("PressButtonArrow.json")
            binding.recognitionProgressContainer.elevation = 10f
            binding.subtitle.elevation = 10f
            binding.pressToSpeakWizard.postDelayed({
                binding.pressToSpeakWizardAnimation.playAnimation()
            }, 200L)
        } else {
            binding.pressToSpeakWizard.gone(animate = false)
            binding.pressToSpeakWizard.postDelayed({
                binding.recognitionProgressContainer.elevation = 0f
                binding.subtitle.elevation = 0f
            }, 200L)
        }
    }

    fun getVideoFilePath(name: Int): String {
        var inputStream: InputStream? = null
        var outputStream: FileOutputStream? = null
        try {
            val path = externalCacheDir!!.absolutePath + "/review-onboard.mp4"
            inputStream = resources.openRawResource(name)
            outputStream = FileOutputStream(path)
            val buffer = ByteArray(1024)
            var read: Int
            while (inputStream.read(buffer).also { read = it } > 0) {
                outputStream.write(buffer, 0, read)
            }
            return path
        } catch (_: Exception) {
            return ""
        } finally {
            try {
                inputStream?.close()
            } catch (_: IOException) {
            }
            try {
                outputStream?.close()
            } catch (_: IOException) {
            }
        }
    }

    override fun displaySubtitles(subtitles: SubtitlesService.Subtitles) {
        lastText = subtitles.original
        binding.subtitle.text = subtitles.original
        if (subtitles.original.isEmpty()) {
            binding.subtitle.visibility = View.GONE
            return
        }
        if (subtitles.isInteractive) {
            binding.subtitle.setBackgroundResource(R.drawable.subtitles_background_white)
            binding.subtitle.setTextColor(Color.parseColor("#121212"))
        } else {
            binding.subtitle.setBackgroundResource(R.drawable.subtitles_background_black)
            binding.subtitle.setTextColor(Color.WHITE)
        }
        binding.subtitle.visibility = View.VISIBLE
    }

    override fun displayCurrentState(state: PracticeState) {
        when (state) {
            PracticeState.PLAYING -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.GONE
                play()
            }
            PracticeState.WAITING_FOR_RECOGNITION -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.VISIBLE
                pause()
            }
            PracticeState.RECOGNITION -> {
                binding.arcProgress.visibility = View.VISIBLE
                binding.micAnimationContainer.visibility = View.VISIBLE
                binding.mic.visibility = View.GONE
                play()
            }
            PracticeState.PAUSED -> {
                binding.arcProgress.visibility = View.GONE
                binding.micAnimationContainer.visibility = View.GONE
                binding.mic.visibility = View.GONE
                pause()
            }
        }
    }

    override fun displaySegmentProgress(percent: Float) {
        binding.arcProgress.progress = percent
    }

    override fun seekVideoTo(milliseconds: Int) {
        try {
            val player = mediaPlayer
            if (player != null) {
                player.seekTo(milliseconds.toLong(), MediaPlayer.SEEK_CLOSEST)
            } else {
                binding.videoView.seekTo(milliseconds)
            }
        } catch (_: Exception) {
        }
    }

    override fun displayRecognitionPhrase(indices: List<WordIndex>) {
        val spannable: Spannable = SpannableString(lastText)
        for (index in indices) {
            if (index.end > lastText.length) {
                return
            }
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)),
                index.start,
                index.end,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        binding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displaySpeakAnimation(active: Boolean) {
        speakAnimate = active
    }

    override fun mute() {
        mediaPlayer!!.setVolume(0f, 0f)
    }

    override fun unMute() {
        mediaPlayer!!.setVolume(1f, 1f)
    }

    override fun stop() {
        binding.closeButton.isEnabled = false
        binding.videoView.pause()
        progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
    }

    override fun toggleWatchingReviewLabel(visible: Boolean) {
        binding.watchingReviewLabel.isVisible = visible
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1) {
            for (i in permissions.indices) {
                if (grantResults[i] == PackageManager.PERMISSION_GRANTED) {
                    continue
                }
                interactor.trackMicrophonePermissionsResult(PermissionsResult.DENIED)
                interactor.requestClose()
                return
            }
            interactor.trackMicrophonePermissionsResult(PermissionsResult.GRANTED)
            interactor.requestPlay()
        }
    }
}
