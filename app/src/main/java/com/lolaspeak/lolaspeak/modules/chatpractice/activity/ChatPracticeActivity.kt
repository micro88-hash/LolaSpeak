package com.lolaspeak.lolaspeak.modules.chatpractice.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.Manifest
import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.animation.DecelerateInterpolator
import android.view.animation.LinearInterpolator
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieAnimationView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityChatPracticeBinding
import com.lolaspeak.lolaspeak.databinding.ChatUserInputHintBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.layoutDirectionSign
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setLinkingResult
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.ChatPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ResultHintBalloon
import com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.skydoves.balloon.Balloon
import android.util.TypedValue
import com.airbnb.lottie.LottieDrawable
import com.skydoves.balloon.BalloonAlign
import java.io.File
import java.util.Locale
import java.util.UUID
import kotlin.math.max
import kotlinx.coroutines.launch

class ChatPracticeActivity : LocalizedActivity(), ChatPracticeActivityInput {

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode != RESULT_OK || result.data == null) return@registerForActivityResult
            val packId = result.data!!.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
            val kind = result.data!!.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA)
            val collectionKind = kind as? WordsCollectionKind ?: return@registerForActivityResult
            interactor.requestFavoritesAdd(collectionKind, packId)
        }

    private val readingChatRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            processRewardActivityResult(result, StudyBuddyRewardActivity.TRY_AGAIN_EXTRA, ReadingChatRewardActivity.TRY_GUIDED_EXTRA)
        }

    private val freeSpeakingRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            processRewardActivityResult(result, StudyBuddyRewardActivity.TRY_AGAIN_EXTRA)
        }

    private val guidedSpeakingRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            processRewardActivityResult(result, StudyBuddyRewardActivity.TRY_AGAIN_EXTRA)
        }

    private val languagesLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.initialize()
        }

    private val resultMeaningBalloon: Balloon by lazy {
        ResultHintBalloon.create(this, this)
    }

    private val resultGrammarBalloon: Balloon by lazy {
        ResultHintBalloon.create(this, this)
    }
    
    private lateinit var binding: ActivityChatPracticeBinding
    private lateinit var chatMessageAdapter: ChatMessageAdapter
    private var chatPartnerAudioPlayer: ExoPlayer? = null
    private var chatPartnerTextToSpeech: TextToSpeech? = null
    private var congratulateSound: MediaPlayer? = null
    private var freeSpeakingErrorAnswerBackground: Drawable? = null
    private var freeSpeakingTaskContainerNormal: Drawable? = null
    private var grammarResultNormalBackground: Drawable? = null
    private var grammarResultSelectedBackground: Drawable? = null
    private var hintExpandAnimator: Animator? = null
    private var hintsTextToSpeech: TextToSpeech? = null
    private lateinit var interactor: ChatPracticeInteractorInput
    private var meaningResultNormalBackground: Drawable? = null
    private var meaningResultSelectedBackground: Drawable? = null
    private var readingChatTaskContainerNormal: Drawable? = null
    private var recordingProgressAnimator: ValueAnimator? = null
    private lateinit var router: ChatPracticeRouterInput

    private fun processRewardActivityResult(
        result: ActivityResult,
        tryAgainExtra: String,
        tryGuidedExtra: String = ""
    ) {
        if (result.resultCode == RESULT_OK && result.data != null) {
            val data = result.data!!
            val tryAgain = data.getBooleanExtra(tryAgainExtra, false)
            val guided = if (tryGuidedExtra.isNotEmpty()) {
                data.getBooleanExtra(tryGuidedExtra, false)
            } else {
                false
            }
            when {
                tryAgain -> interactor.startOverFromReward()
                guided -> interactor.startGuidedSpeakingFromReward()
                else -> interactor.close()
            }
            return
        }
        interactor.close()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatPracticeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        ChatPracticeConfigurator.configure(this)
        configureView()
        interactor.checkSecondLanguage()
    }

    fun configure(interactor: ChatPracticeInteractorInput, router: ChatPracticeRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        freeSpeakingErrorAnswerBackground = BackgroundFactory.chatFreeSpeakingErrorAnswer(this)
        freeSpeakingTaskContainerNormal = BackgroundFactory.chatTaskContainerNormal(this)
        readingChatTaskContainerNormal = BackgroundFactory.chatTaskContainerNormal(this)
        meaningResultNormalBackground = BackgroundFactory.secondaryButton(this, 16f, 1f)
        meaningResultSelectedBackground = BackgroundFactory.greenButton(this, 16f, 1f)
        grammarResultNormalBackground = BackgroundFactory.secondaryButton(this, 16f, 1f)
        grammarResultSelectedBackground = BackgroundFactory.greenButton(this, 16f, 1f)

        hintsTextToSpeech = TextToSpeech(this, { status ->
            if (status != TextToSpeech.ERROR) {
                hintsTextToSpeech?.language = Locale.US
            }
        }, "com.google.android.tts")

        chatMessageAdapter = ChatMessageAdapter(
            this,
            { index ->
                setShowAudioOnlyButtonState(true)
                checkAndRestoreBottomPanel {
                    interactor.stopNativeAudio()
                    interactor.requestStopIntonationAudio()
                    interactor.requestStopPlayingAllRecordingsExcluding(index)
                }
            },
            { index ->
                interactor.requestStopPlayingAllRecordingsExcluding(index)
                onMessageVideoClicked(index)
                setShowAudioOnlyButtonState(false)
            },
            { index ->
                onVideoPause()
                interactor.notifyMessagePlaybackCompleted()
                setShowAudioOnlyButtonState(true)
            },
            ::onVideoPlay,
            ::onVideoPause,
            { index ->
                setShowAudioOnlyButtonState(true)
                checkAndRestoreBottomPanel { interactor.onChatMessageFavoritesClicked(index) }
            },
            { index ->
                setShowAudioOnlyButtonState(true)
                checkAndRestoreBottomPanel { interactor.onChatMessageGrammarClicked(index) }
            },
            { index -> interactor.onTranslationRequested(index) },
            {
                interactor.checkAutoplayItem()
                setShowAudioOnlyButtonState(false)
            },
            ::onAnimationCompleted,
            { index -> interactor.openWatchVideo(index) },
            { speed -> interactor.saveMessagePlaybackSpeed(speed) },
            { text -> interactor.requestTextToSpeechPlay(text) },
            { interactor.requestTextToSpeechStop() },
            { interactor.checkFreeSpeakingTooltips() },
        )

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout(),
            )
            binding.headerView.setPadding(
                binding.headerView.paddingLeft,
                systemInsets.top,
                binding.headerView.paddingRight,
                binding.headerView.paddingBottom,
            )
            binding.continueView.setPadding(
                binding.continueView.paddingLeft,
                binding.continueView.paddingTop,
                binding.continueView.paddingRight,
                systemInsets.bottom,
            )
            binding.userInputControlsView.userInputControlsContainer.setPadding(
                binding.userInputControlsView.userInputControlsContainer.paddingLeft,
                binding.userInputControlsView.userInputControlsContainer.paddingTop,
                binding.userInputControlsView.userInputControlsContainer.paddingRight,
                systemInsets.bottom,
            )
            (binding.partnerIsMessagingView.layoutParams as? ViewGroup.MarginLayoutParams)?.let { lp ->
                lp.bottomMargin = systemInsets.bottom + UIHelper.dip2px(this, 24f)
                binding.partnerIsMessagingView.layoutParams = lp
            }
            binding.bottomPanelViewSpacer.layoutParams =
                binding.bottomPanelViewSpacer.layoutParams.apply { height = systemInsets.bottom }
            insets
        }

        val segmentedProgressNormal = BackgroundFactory.segmentedProgressNormal(this)
        val segmentedProgressCurrent = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal)
        binding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent)
        binding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent)

        binding.closeButton.setOnClickListener { interactor.closeClicked() }
        binding.issueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.reportIssue()
        }

        binding.chatRecyclerView.adapter = chatMessageAdapter
        binding.chatRecyclerView.itemAnimator = DefaultItemAnimator().apply { addDuration = 300L }
        binding.chatRecyclerView.layoutManager = object : LinearLayoutManager(this, VERTICAL, true) {
            override fun calculateExtraLayoutSpace(state: RecyclerView.State, extraLayoutSpace: IntArray) {
                val height = getFullScreenSize().height / 2
                extraLayoutSpace[0] = height
                extraLayoutSpace[1] = height
            }
        }

        binding.partnerIsMessagingView.setBackground(BackgroundFactory.chatInfoItem(this))
        binding.partnerIsMessagingAnimation.setDbAnimation("Messaging.json")
        binding.partnerIsMessagingAnimation.repeatMode = LottieDrawable.RESTART
        binding.partnerIsMessagingAnimation.repeatCount = -1
        binding.partnerIsMessagingAnimation.playAnimation()

        binding.continueView.setBackground(BackgroundFactory.chatBottomPanel(this))
        binding.continueButton.setBackground(BackgroundFactory.primaryButton(this))
        binding.startOverButton.setBackground(BackgroundFactory.secondaryButton(this))
        binding.startOverButton.setOnClickListener { interactor.startOverClicked() }

        binding.userInputControlsView.apply {
            userInputControlsContainer.setBackground(BackgroundFactory.chatBottomPanel(this@ChatPracticeActivity))
            meaningResultButton.setBackground(meaningResultNormalBackground)
            grammarResultButton.setBackground(grammarResultNormalBackground)

            playAudioButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.toggleNativeAudio(false)
            }
            playSlowAudioButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.toggleNativeAudio(true)
            }
            translateButton.setOnTouchListener { view, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        view.performHapticFeedback()
                        userTextView.visibility = View.GONE
                        userTranslationView.visibility = View.VISIBLE
                        interactor.onNextPhraseTranslationClicked()
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        view.performHapticFeedback()
                        userTextView.visibility = View.VISIBLE
                        userTranslationView.visibility = View.GONE
                    }
                }
                view.onTouchEvent(event)
            }
            favoritesButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.onUserAnswerFavoritesClicked()
            }
            sampleIntonationPlayer.onAudioPlay {
                sampleIntonationPlayer.performHapticFeedback()
                interactor.requestStopIntonationAudio()
                interactor.requestStopPlayingAllRecordings()
            }
            userIntonationPlayer.onAudioPlay {
                userIntonationPlayer.performHapticFeedback()
                interactor.requestStopIntonationAudio()
                interactor.requestStopPlayingAllRecordings()
            }
            chatAnswerComponent.setAmplitudeVisualizerView(scalingAmplitudeCirclesView)
            chatAnswerComponent.onStart { interactor.startUserAnswer() }
            chatAnswerComponent.onEnd { interactor.finishUserAnswer() }
            chatAnswerComponent.onSend { interactor.sendUserAnswer() }
            chatAnswerComponent.onCancel { interactor.cancelUserAnswer() }
            replayUserAudioButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.toggleUserAudio()
            }
            guidedSpeakingHintButton.setOnTouchListener { view, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        view.performHapticFeedback()
                        guidedSpeakingTranslationView.visibility = View.GONE
                        guidedSpeakingTargetTextView.visibility = View.VISIBLE
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        view.performHapticFeedback()
                        guidedSpeakingTranslationView.visibility = View.VISIBLE
                        guidedSpeakingTargetTextView.visibility = View.GONE
                    }
                }
                view.onTouchEvent(event)
            }
            userInputHint.userInputHintButton.setBackground(
                BackgroundFactory.chatHintButton(this@ChatPracticeActivity),
            )
            userInputHint.userInputHintButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.onFreeSpeakingHintClicked()
            }
            tryAgainTooltip.root.translationX =
                (getFullScreenSize().width / 2f) * resources.layoutDirectionSign
            freeSpeakingGrammarButton.setBackground(
                BackgroundFactory.greenButton(this@ChatPracticeActivity),
            )
            freeSpeakingGrammarButton.setOnClickListener {
                it.performHapticFeedback()
                interactor.onUserAnswerGrammarClicked()
            }
        }

        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)
        binding.showAudioOnlyButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestShowAudioOnlyChange()
        }
    }

    private fun setShowAudioOnlyButtonState(enabled: Boolean) {
        binding.showAudioOnlyButton.alpha = if (enabled) 1f else 0.5f
        binding.showAudioOnlyButton.isEnabled = enabled
    }

    private fun checkAndRestoreBottomPanel(block: () -> Unit) {
        val hadMaximizedVideos = chatMessageAdapter.hasMaximizedVideos
        block()
        if (hadMaximizedVideos) {
            binding.chatRecyclerView.postDelayed({
                onVideoPause()
                interactor.requestBottomPanelsHidden(false)
                interactor.notifyMessagePlaybackCompleted()
            }, 300L)
        }
    }

    private fun onMessageVideoClicked(itemIndex: Int) {
        interactor.onMessageVideoPlay(itemIndex)
    }

    private fun onVideoPlay() {
        interactor.stopNativeAudio()
        interactor.requestStopIntonationAudio()
        interactor.requestPhraseButtonsState(false)
    }

    private fun onVideoPause() {
        interactor.requestPhraseButtonsState(true)
    }

    private fun onAnimationCompleted(itemIndex: Int, state: MessageViewState) {
        if (state == MessageViewState.LARGE_VIDEO_PLAYER) {
            binding.chatRecyclerView.smoothScrollToPosition(itemIndex)
        }
    }

    override fun displayTextToSpeechInitialization() {
        chatPartnerTextToSpeech = TextToSpeech(this, { status ->
            if (status != TextToSpeech.ERROR) {
                chatPartnerTextToSpeech?.language = Locale.US
            }
            val voices = chatPartnerTextToSpeech?.voices?.map { it.name } ?: emptyList()
            interactor.textToSpeechInitializationComplete(voices)
        }, "com.google.android.tts")
        chatPartnerTextToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) {
                interactor.requestTtsCompleted()
            }
            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                interactor.requestTtsCompleted()
            }
        })
        chatPartnerAudioPlayer = ExoPlayer.Builder(this).build().also { player ->
            player.addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED) {
                        interactor.requestTtsCompleted()
                    }
                }
            })
        }
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayFreeSpeakingHeader(totalTasks: Int, completedTasks: Int) {
        binding.titleLabel.visibility = View.GONE
        binding.segmentedProgressBar.visibility = View.GONE
        binding.tasksProgressComponent.visibility = View.VISIBLE
        binding.tasksProgressComponent.setData(totalTasks, completedTasks)
    }

    override fun displayFreeSpeakingVoice(voiceName: String) {
        val tts = chatPartnerTextToSpeech ?: return
        val voice = tts.voices?.firstOrNull { it.name == voiceName } ?: return
        tts.voice = voice
    }

    override fun displayTasksUpdate(
        totalTasks: Int,
        completedTasks: Int,
        newCompletedTasks: List<FreeSpeakingTask>
    ) {
        binding.tasksProgressComponent.setData(totalTasks, completedTasks)
        binding.taskCompletedNotificationView.addNotifications(newCompletedTasks, 0L)
    }

    override fun displayNormalHeader(partnerName: String, title: String, totalPhrasesCount: Int) {
        binding.tasksProgressComponent.visibility = View.GONE
        binding.segmentedProgressBar.visibility = View.VISIBLE
        binding.segmentedProgressBar.initialize(totalPhrasesCount, 0)
        binding.titleLabel.visibility = View.VISIBLE
        binding.titleLabel.text = title
        binding.partnerIsMessagingTextView.text =
            getString(R.string.screen_chats_topic_partner_messaging, partnerName)
    }

    override fun displayProgressUpdate(value: Int) {
        binding.segmentedProgressBar.setProgress(value)
    }

    override fun displayMessages(messages: List<ChatMessageItem>) {
        chatMessageAdapter.submitList(messages)
        binding.chatRecyclerView.postDelayed({ binding.chatRecyclerView.smoothScrollToPosition(0) }, 100L)
        binding.chatRecyclerView.postDelayed({ binding.chatRecyclerView.smoothScrollToPosition(0) }, 300L)
    }

    private fun showUserInputHint(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask?) {
        val hint = binding.userInputControlsView.userInputHint
        val hintText: String
        val rootVisibility: Int
        if (nextPhrase.isGuidedSpeaking()) {
            hintText = if (nextPhrase.translationsEnabled) {
                getString(R.string.chats_conversation_guided_speaking_hint)
            } else {
                getString(R.string.chats_conversation_hint_guided_speaking_remember)
            }
            rootVisibility = View.VISIBLE
        } else {
            when (nextPhrase.contentType) {
                ChatPhraseContentType.SPEECH_RECOGNITION -> {
                    hintText = getString(R.string.chats_conversation_hint_read_and_speak)
                    rootVisibility = View.VISIBLE
                }
                ChatPhraseContentType.PRONUNCIATION -> {
                    hintText = if (nextPhrase.targetSymbols.isEmpty()) {
                        getString(R.string.chats_conversation_hint_pronunciation)
                    } else {
                        val symbols = nextPhrase.targetSymbols.joinToString(", ") { "/$it/" }
                        getString(R.string.chats_conversation_hint_pronunciation_with_sounds, symbols)
                    }
                    rootVisibility = View.VISIBLE
                }
                ChatPhraseContentType.LINKING -> {
                    hintText = getString(R.string.chats_conversation_hint_linking)
                    rootVisibility = View.VISIBLE
                }
                ChatPhraseContentType.INTONATION -> {
                    hintText = getString(R.string.chats_conversation_hint_intonation)
                    rootVisibility = View.VISIBLE
                }
                ChatPhraseContentType.FREE_SPEAKING -> {
                    hintText = currentTask?.translation
                        ?: getString(R.string.screen_chat_user_input_hint_free_speaking)
                    rootVisibility = View.VISIBLE
                }
                else -> {
                    hintText = ""
                    rootVisibility = View.GONE
                }
            }
        }

        val hintTextView = hint.userInputHintTextView
        if (nextPhrase.contentType == ChatPhraseContentType.FREE_SPEAKING) {
            hint.userInputHintButton.visibility = View.VISIBLE
            hintTextView.layoutParams = hintTextView.layoutParams.apply {
                width = ViewGroup.LayoutParams.MATCH_PARENT
            }
            val topPadding = UIHelper.dip2px(this, 24f)
            val bottomPadding = UIHelper.dip2px(this, 36f)
            hintTextView.setPadding(
                hintTextView.paddingLeft,
                topPadding,
                hintTextView.paddingRight,
                bottomPadding,
            )
        } else {
            hint.userInputHintButton.visibility = View.GONE
            hintTextView.layoutParams = hintTextView.layoutParams.apply {
                width = ViewGroup.LayoutParams.WRAP_CONTENT
            }
            val verticalPadding = UIHelper.dip2px(this, 16f)
            hintTextView.setPadding(
                hintTextView.paddingLeft,
                verticalPadding,
                hintTextView.paddingRight,
                verticalPadding,
            )
        }

        hintExpandAnimator?.cancel()
        hintExpandAnimator = null

        hint.root.visibility = rootVisibility
        hint.userInputHintExpandedBackground.visibility = View.GONE
        hint.userInputHintExpandedBackground.alpha = 0f
        hint.userInputExtraHintTextView.visibility = View.GONE
        hint.userInputExtraHintTextView.alpha = 1f
        hint.userInputExtraHintTextView.layoutParams =
            hint.userInputExtraHintTextView.layoutParams.apply {
                height = ViewGroup.LayoutParams.WRAP_CONTENT
            }
        hint.userInputHintSkeleton.visibility = View.GONE
        hint.userInputHintButtonChevron.animate().cancel()
        hint.userInputHintButtonChevron.rotation = 0f

        hintTextView.text = hintText
        hint.userInputExtraHintTextView.text = ""
    }

    private fun bindUserInputTextView(textView: TextView, text: String) {
        textView.text = ""
        textView.setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_NONE)
        textView.setTextSize(UIHelper.dip2px(this, 24f).toFloat())
        textView.setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, TypedValue.COMPLEX_UNIT_DIP)
        textView.text = text
        textView.visibility = View.VISIBLE
        textView.post { textView.requestLayout() }
    }

    private fun bindUserPronunciationView(text: String, targetSymbols: List<String>) {
        val scriptView = binding.userInputControlsView.transcriptionView
        scriptView.text = ""
        (scriptView as TextView).setAutoSizeTextTypeWithDefaults(TextView.AUTO_SIZE_TEXT_TYPE_NONE)
        scriptView.setTextSize(UIHelper.dip2px(this, 24f).toFloat())
        (scriptView as TextView).setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, TypedValue.COMPLEX_UNIT_DIP)
        scriptView.text = text
        scriptView.visibility = View.VISIBLE
        scriptView.post {
            scriptView.addOnLayoutChangeListener(object : View.OnLayoutChangeListener {
                override fun onLayoutChange(
                    view: View,
                    left: Int,
                    top: Int,
                    right: Int,
                    bottom: Int,
                    oldLeft: Int,
                    oldTop: Int,
                    oldRight: Int,
                    oldBottom: Int
                ) {
                    view.removeOnLayoutChangeListener(this)
                    scriptView.setTargetSymbols(targetSymbols)
                }
            })
            scriptView.requestLayout()
        }
    }

    override fun bindUserInputControlsView(nextPhrase: NextPhraseItem, currentTask: FreeSpeakingTask?) {
        val controls = binding.userInputControlsView
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.GONE
        controls.freeSpeakingGrammarButton.visibility = View.GONE
        controls.meaningResultButton.visibility = View.GONE
        controls.grammarResultButton.visibility = View.GONE
        when {
            nextPhrase.isFreeSpeaking() -> {
                val padding = UIHelper.dip2px(this, 24f)
                controls.freeAndGuidedSpeakingTextContainer.setPadding(
                    controls.freeAndGuidedSpeakingTextContainer.paddingLeft,
                    padding,
                    controls.freeAndGuidedSpeakingTextContainer.paddingRight,
                    padding,
                )
                controls.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent)
                controls.chatAnswerComponent.showProgress = true
                controls.phraseUIContainer.visibility = View.GONE
                controls.freeAndGuidedSpeakingTextView.textAlignment = View.TEXT_ALIGNMENT_TEXT_START
                controls.freeAndGuidedSpeakingTextView.text = ""
                controls.guidedSpeakingTargetTextView.text = ""
                controls.guidedSpeakingTranslationView.text = ""
            }
            nextPhrase.isGuidedSpeaking() -> {
                val padding = UIHelper.dip2px(this, 8f)
                controls.freeAndGuidedSpeakingTextContainer.setPadding(
                    controls.freeAndGuidedSpeakingTextContainer.paddingLeft,
                    padding,
                    controls.freeAndGuidedSpeakingTextContainer.paddingRight,
                    padding,
                )
                controls.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent)
                controls.freeAndGuidedSpeakingUIContainer.visibility = View.VISIBLE
                controls.guidedSpeakingHintButton.visibility = View.VISIBLE
                controls.chatAnswerComponent.showProgress = false
                controls.phraseUIContainer.visibility = View.GONE
                bindUserInputTextView(controls.freeAndGuidedSpeakingTextView, "")
                if (nextPhrase.translationsEnabled) {
                    bindUserInputTextView(controls.guidedSpeakingTranslationView, nextPhrase.translation)
                    bindUserInputTextView(controls.guidedSpeakingTargetTextView, nextPhrase.text)
                    controls.guidedSpeakingHintButton.visibility = View.VISIBLE
                } else {
                    bindUserInputTextView(controls.guidedSpeakingTranslationView, nextPhrase.text)
                    bindUserInputTextView(controls.guidedSpeakingTargetTextView, "")
                    controls.guidedSpeakingHintButton.visibility = View.GONE
                }
            }
            else -> {
                controls.chatAnswerComponent.showProgress = false
                controls.phraseUIContainer.visibility = View.VISIBLE
                controls.userIntonationPlayer.visibility = View.GONE
                bindUserInputTextView(controls.userTextView, nextPhrase.text)
                bindUserInputTextView(controls.userTranslationView, nextPhrase.translation)
                if (nextPhrase.contentType == ChatPhraseContentType.PRONUNCIATION) {
                    bindUserPronunciationView(nextPhrase.transcription, nextPhrase.targetSymbols)
                } else {
                    controls.transcriptionView.visibility = View.GONE
                    controls.transcriptionView.text = ""
                }
                controls.translateButton.visibility =
                    if (nextPhrase.translation.isEmpty()) View.GONE else View.VISIBLE
                controls.favoritesButton.visibility =
                    if (nextPhrase.showFavorites) View.VISIBLE else View.GONE
                if (nextPhrase.contentType == ChatPhraseContentType.INTONATION) {
                    controls.phraseUIContainer.setBackgroundResource(R.drawable.bg_radius_12_gradient_top_square)
                    controls.playAudioButton.visibility = View.GONE
                    controls.playSlowAudioButton.visibility = View.GONE
                    controls.sampleIntonationPlayer.visibility = View.VISIBLE
                    controls.sampleIntonationPlayer.setData(nextPhrase.audioSource, nextPhrase.imageSource)
                } else {
                    controls.phraseUIContainer.background = readingChatTaskContainerNormal
                    controls.playAudioButton.visibility = View.VISIBLE
                    controls.playSlowAudioButton.visibility = View.VISIBLE
                    controls.sampleIntonationPlayer.visibility = View.GONE
                }
            }
        }
        showUserInputHint(nextPhrase, currentTask)
    }

    override fun displayUserInputControlsView() {
        binding.userInputControlsView.chatAnswerComponent.resetInitialState()
        binding.userInputControlsView.userTranslationView.visibility = View.GONE
        binding.userInputControlsView.guidedSpeakingTargetTextView.visibility = View.GONE
        updateBottomPanelViewVisibility(binding.partnerIsMessagingView, false, true)
        updateBottomPanelViewVisibility(binding.userInputControlsView.root, true, true)
        binding.bottomPanelView.postDelayed({
            checkPermission(Manifest.permission.RECORD_AUDIO) { granted ->
                if (!granted) {
                    interactor.close()
                }
            }
        }, 300L)
    }

    override fun displayBottomPanelsHidden(withAnimation: Boolean) {
        updateBottomPanelViewVisibility(binding.userInputControlsView.root, false, withAnimation)
        updateBottomPanelViewVisibility(binding.continueView, false, withAnimation)
        updateBottomPanelViewVisibility(binding.partnerIsMessagingView, false, withAnimation)
    }

    private fun checkPermission(permission: String, result: (Boolean) -> Unit) {
        val request = PermissionX.init(this)
            .permissions(permission)
            .onExplainRequestReason(ExplainReasonCallback { scope, deniedList ->
                scope.showRequestReasonDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions),
                    getString(R.string.common_ok),
                    getString(R.string.common_cancel),
                )
            })
            .onForwardToSettings(ForwardToSettingsCallback { scope, deniedList ->
                scope.showForwardToSettingsDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions_in_settings),
                    getString(R.string.common_settings),
                    getString(R.string.common_cancel),
                )
            })
        try {
            request.request(RequestCallback { allGranted, _, _ ->
                result(allGranted)
            })
        } catch (_: Exception) {
            result(false)
        }
    }

    override fun displayUserIsSpeaking(isSpeaking: Boolean) {
        binding.userInputControlsView.chatAnswerComponent.onUserIsSpeaking(isSpeaking)
    }

    override fun displayUserSpeechAmplitude(amplitude: Int) {
        binding.userInputControlsView.chatAnswerComponent.updateUserSpeechAmplitude(amplitude)
    }

    override fun displayRecordingFinished() {
        binding.userInputControlsView.chatAnswerComponent.setRecordingFinished()
    }

    override fun displayRecognitionError() {
        binding.userInputControlsView.chatAnswerComponent.resetInitialState()
        binding.userInputControlsView.replayUserAudioButton.visibility = View.GONE
    }

    override fun displayRecognitionPhrase(textSource: String, indices: List<WordIndex>) {
        binding.userInputControlsView.userTextView.setText(textSource, indices, R.color.warnings_green)
    }

    override fun showUserAnswerInProgressOverlay() {
        binding.userAnswerInProgressOverlay.visibility = View.VISIBLE
    }

    override fun hideUserAnswerInProgressOverlay() {
        binding.userAnswerInProgressOverlay.visibility = View.GONE
        binding.userInputControlsView.replayUserAudioButton.visibility = View.GONE
    }

    override fun displayPartnerIsTyping(withName: Boolean) {
        binding.partnerIsMessagingTextView.visibility = if (withName) View.VISIBLE else View.GONE
        updateBottomPanelViewVisibility(binding.partnerIsMessagingView, true, false)
    }

    override fun displayFinishView() {
        binding.startOverButton.visibility = View.GONE
        binding.continueButton.setText(R.string.screen_practice_modal_exit_button_close)
        binding.continueButton.setOnClickListener { interactor.requireRewardScreen() }
        updateBottomPanelViewVisibility(binding.partnerIsMessagingView, false, false)
        updateBottomPanelViewVisibility(binding.continueView, true, true)
    }

    override fun displayUserAudioPreview(filepath: String, showAudioButton: Boolean) {
        binding.userInputControlsView.chatAnswerComponent.recordingIsReadyToSend()
        binding.userInputControlsView.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_round_bg)
        binding.userInputControlsView.replayUserAudioButton.visibility =
            if (showAudioButton) View.VISIBLE else View.GONE
    }

    override fun displayReplayUserAudioButtonState(isPlaying: Boolean) {
        val icon = if (isPlaying) R.drawable.ic_stop_round_bg else R.drawable.ic_record_voice_over_round_bg
        binding.userInputControlsView.replayUserAudioButton.setImageResource(icon)
    }

    override fun displayStartOverView() {
        binding.startOverButton.visibility = View.VISIBLE
        binding.continueButton.setText(R.string.common_continue)
        binding.continueButton.setOnClickListener { interactor.requestContinueChat() }
        updateBottomPanelViewVisibility(binding.continueView, true, true)
    }

    override fun displayContinueChat() {
        updateBottomPanelViewVisibility(binding.continueView, false, true)
        displayUserInputControlsView()
    }

    override fun displayTryAgainView() {
        binding.startOverButton.visibility = View.GONE
        binding.continueButton.setText(R.string.common_try_again)
        binding.continueButton.setOnClickListener { interactor.startOverClicked() }
        updateBottomPanelViewVisibility(binding.continueView, true, true)
    }

    override fun displayReadingChatRewardScreen(
        quality: Int,
        chatId: Int,
        challengeId: Int?,
        showGuidedSpeakingButton: Boolean
    ) {
        router.openReadingChatRewardScreen(
            readingChatRewardResultLauncher,
            quality,
            chatId,
            challengeId,
            showGuidedSpeakingButton,
        )
    }

    override fun displayFreeSpeakingRewardScreen(
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    ) {
        router.openFreeSpeakingRewardScreen(
            freeSpeakingRewardResultLauncher,
            score,
            totalTasks,
            completedTasks,
            wordsSpoken,
            nativeness,
            level,
            available,
        )
    }

    override fun displayGuidedSpeakingRewardScreen(
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    ) {
        router.openGuidedSpeakingRewardScreen(
            guidedSpeakingRewardResultLauncher,
            score,
            phrasesCount,
            correctMeaning,
            correctGrammar,
        )
    }

    override fun displayCongratulation() {
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        val drawable = binding.fire.drawable
        if (drawable is GifDrawable) {
            drawable.stop()
            drawable.startFromFirstFrame()
        }
        congratulateSound!!.start()
        binding.fire.performHapticFeedback()
        binding.fire.post { binding.fire.visibility = View.VISIBLE }
        congratulateSound!!.setOnCompletionListener { binding.fire.visibility = View.GONE }
    }

    override fun displayNativeAudioAnimationPlay(slowMode: Boolean) {
        if (slowMode) {
            binding.userInputControlsView.playSlowAudioButton.setImageResource(R.drawable.ic_stop_glassy)
        } else {
            binding.userInputControlsView.playAudioButton.setImageResource(R.drawable.ic_stop_glassy)
        }
    }

    override fun displayNativeAudioAnimationStop() {
        binding.userInputControlsView.playAudioButton.setImageResource(R.drawable.ic_sound_glassy)
        binding.userInputControlsView.playSlowAudioButton.setImageResource(R.drawable.ic_snail_glassy)
    }

    override fun displayPhraseButtonsState(enabled: Boolean) {
        val controls = binding.userInputControlsView
        controls.playAudioButton.isEnabled = enabled
        controls.playAudioButton.alpha = if (enabled) 1f else 0.5f
        controls.playSlowAudioButton.isEnabled = enabled
        controls.playSlowAudioButton.alpha = if (enabled) 1f else 0.5f
        controls.favoritesButton.isEnabled = enabled
        controls.favoritesButton.alpha = if (enabled) 1f else 0.5f
        controls.translateButton.isEnabled = enabled
        controls.translateButton.alpha = if (enabled) 1f else 0.5f
    }

    override fun displayFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        router.openFavoritesScreen(
            phraseId,
            phraseText,
            translation,
            chatDifficulty,
            topicId,
            speakerName,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displayIntonationResult(audioSource: String, imageSource: String) {
        binding.userInputControlsView.userIntonationPlayer.setData(audioSource, imageSource)
    }

    override fun displayUserIntonationPlayer(visible: Boolean) {
        val controls = binding.userInputControlsView
        if (visible) {
            controls.userIntonationPlayer.visibility = View.VISIBLE
            controls.phraseUIContainer.visibility = View.GONE
        } else {
            controls.userIntonationPlayer.clear()
            controls.userIntonationPlayer.visibility = View.GONE
            controls.phraseUIContainer.visibility = View.VISIBLE
        }
    }

    override fun displayEmptyIntonationPlayers() {
        binding.userInputControlsView.userIntonationPlayer.clear()
        binding.userInputControlsView.sampleIntonationPlayer.clear()
    }

    override fun displayFreeSpeakingResult(
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>,
        nativeness: GrammarResult.Nativeness?,
        goalCompleted: Boolean
    ) {
        val controls = binding.userInputControlsView
        controls.freeAndGuidedSpeakingTextContainer.background = freeSpeakingErrorAnswerBackground
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.VISIBLE
        displayPhraseLevelResult(nativeness)
        controls.freeAndGuidedSpeakingTextView.setText(recognizedText, mistakeIndices, R.color.new_chats_error)
        controls.freeSpeakingGrammarButton.visibility = View.VISIBLE
    }

    private fun displayPhraseLevelResult(nativeness: GrammarResult.Nativeness?) {
        val level = nativeness?.level ?: return
        if (level.isEmpty()) return
        val string = getString(R.string.screen_chats_free_speaking_phrase_level, level)
        val spannableString = SpannableString(string)
        val startIndex = spannableString.indexOf(level)
        val endIndex = startIndex + level.length
        spannableString.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.interface_int01)),
            startIndex,
            endIndex,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
        spannableString.setSpan(StyleSpan(1), startIndex, endIndex, SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE)
        binding.userInputControlsView.phraseLevelTextView.setText(spannableString, TextView.BufferType.SPANNABLE)
        binding.userInputControlsView.phraseLevelTextView.visibility = View.VISIBLE
    }

    override fun displayGuidedSpeakingResult(
        targetText: String,
        correctMeaning: Boolean,
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>
    ) {
        val controls = binding.userInputControlsView
        val padding = UIHelper.dip2px(this, 24f)
        controls.freeAndGuidedSpeakingTextContainer.setPadding(
            controls.freeAndGuidedSpeakingTextContainer.paddingLeft,
            padding,
            controls.freeAndGuidedSpeakingTextContainer.paddingRight,
            padding,
        )
        controls.freeAndGuidedSpeakingTextContainer.background = freeSpeakingTaskContainerNormal
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.VISIBLE
        controls.guidedSpeakingHintButton.visibility = View.GONE
        controls.guidedSpeakingTranslationView.visibility = View.GONE
        val correctGrammar = improvedIndices.isEmpty() && mistakeIndices.isEmpty()
        displayMeaningResult(correctGrammar, correctMeaning, targetText)
        displayGrammarResult(recognizedText, correctedText, improvedIndices, mistakeIndices)
    }

    private fun displayGrammarResult(
        recognizedText: String,
        correctedText: String,
        improvedIndices: List<WordIndex>,
        mistakeIndices: List<WordIndex>
    ) {
        val controls = binding.userInputControlsView
        controls.grammarResultButton.visibility = View.VISIBLE
        if (improvedIndices.isEmpty() && mistakeIndices.isEmpty()) {
            controls.grammarResultButton.setBackgroundResource(R.color.transparent)
            controls.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                R.drawable.ic_green_tick_in_circle_24, 0, 0, 0,
            )
            controls.freeAndGuidedSpeakingTextView.text = recognizedText
            controls.grammarResultButton.setOnClickListener(null)
            return
        }
        controls.grammarResultButton.background = grammarResultNormalBackground
        controls.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
            R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0,
        )
        controls.freeAndGuidedSpeakingTextView.setText(recognizedText, mistakeIndices, R.color.new_chats_error)
        controls.grammarResultButton.setOnClickListener {
            controls.grammarResultButton.performHapticFeedback()
            showGrammarResultHint(correctedText, improvedIndices)
        }
        showGrammarResultHint(correctedText, improvedIndices)
    }

    private fun displayMeaningResult(correctGrammar: Boolean, correctMeaning: Boolean, targetText: String) {
        val controls = binding.userInputControlsView
        controls.meaningResultButton.visibility = View.VISIBLE
        if (correctMeaning) {
            controls.meaningResultButton.setBackgroundResource(R.color.transparent)
            controls.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                R.drawable.ic_green_tick_in_circle_24, 0, 0, 0,
            )
            controls.meaningResultButton.setOnClickListener(null)
        } else {
            controls.meaningResultButton.background = meaningResultNormalBackground
            controls.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(
                R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0,
            )
            controls.meaningResultButton.setOnClickListener {
                controls.meaningResultButton.performHapticFeedback()
                showMeaningResultHint(targetText)
            }
            if (correctGrammar) {
                showMeaningResultHint(targetText)
            }
        }
    }

    private fun showGrammarResultHint(correctedText: String, improvedIndices: List<WordIndex>) {
        showResultHint(
            resultGrammarBalloon,
            binding.userInputControlsView.grammarResultButton,
            R.string.chats_conversation_guided_speaking_corrected_version,
            correctedText,
            improvedIndices,
            playButtonVisible = false,
            grammarButtonVisible = true,
        )
    }

    private fun showMeaningResultHint(targetText: String) {
        showResultHint(
            resultMeaningBalloon,
            binding.userInputControlsView.meaningResultButton,
            R.string.chats_conversation_guided_speaking_meaning_hint,
            targetText,
            emptyList(),
            playButtonVisible = false,
            grammarButtonVisible = false,
        )
    }

    private fun showResultHint(
        resultBalloon: Balloon,
        anchor: View,
        titleRes: Int,
        text: String,
        improvedIndices: List<WordIndex>,
        playButtonVisible: Boolean,
        grammarButtonVisible: Boolean,
        onDismiss: () -> Unit = {}
    ) {
        for (balloon in listOf(resultGrammarBalloon, resultMeaningBalloon)) {
            if (balloon != resultBalloon && balloon.isShowing) {
                balloon.dismiss()
            }
        }
        val controls = binding.userInputControlsView
        if (anchor == controls.grammarResultButton) {
            controls.grammarResultButton.background = grammarResultSelectedBackground
        } else if (anchor == controls.meaningResultButton) {
            controls.meaningResultButton.background = meaningResultSelectedBackground
        }
        resultBalloon.showAlignTop(anchor)
        resultBalloon.setOnBalloonDismissListener {
            if (anchor == controls.grammarResultButton) {
                controls.grammarResultButton.background = grammarResultNormalBackground
            } else if (anchor == controls.meaningResultButton) {
                controls.meaningResultButton.background = meaningResultNormalBackground
            }
            onDismiss()
        }
        val contentView = resultBalloon.getContentView()
        val closeButton = contentView.findViewById<View>(R.id.closeButton)
        closeButton.setOnClickListener {
            closeButton.performHapticFeedback()
            resultBalloon.dismiss()
        }
        val hintTitleContainer = contentView.findViewById<View>(R.id.hintTitleContainer)
        contentView.findViewById<TextView>(R.id.hintTitle).setText(titleRes)
        val hintText = contentView.findViewById<TextView>(R.id.hintText)
        hintText.setText(text, improvedIndices, R.color.warnings_green)
        val playButton = contentView.findViewById<LottieAnimationView>(R.id.playButton)
        val grammarButton = contentView.findViewById<View>(R.id.grammarButton)
        if (grammarButtonVisible) {
            grammarButton.visibility = View.VISIBLE
            grammarButton.setOnClickListener {
                grammarButton.performHapticFeedback()
                interactor.onUserAnswerGrammarClicked()
            }
        } else {
            grammarButton.setOnClickListener(null)
            grammarButton.visibility = View.GONE
        }
        hintsTextToSpeech?.stop()
        playButton.cancelAnimation()
        if (playButtonVisible) {
            playButton.setDbAnimation("playback_static.json")
            playButton.repeatMode = LottieDrawable.RESTART
            playButton.repeatCount = -1
            playButton.visibility = View.VISIBLE
            val margin = UIHelper.dip2px(this, 40f)
            val titleLp = hintTitleContainer.layoutParams as ViewGroup.MarginLayoutParams
            titleLp.marginStart = margin
            titleLp.marginEnd = margin
            hintTitleContainer.layoutParams = titleLp
            val resetPlayAnimation = {
                playButton.post {
                    playButton.cancelAnimation()
                    playButton.setDbAnimation("playback_static.json")
                }
            }
            val startPlayAnimation = {
                playButton.post {
                    playButton.setDbAnimation("playback_dynamic.json")
                    playButton.playAnimation()
                }
            }
            playButton.setOnClickListener {
                val tts = hintsTextToSpeech
                if (tts?.isSpeaking == true) {
                    tts.stop()
                } else {
                    tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
                }
            }
            hintsTextToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    startPlayAnimation()
                }
                override fun onDone(utteranceId: String?) {
                    resetPlayAnimation()
                }
                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    resetPlayAnimation()
                }
                override fun onStop(utteranceId: String?, interrupted: Boolean) {
                    super.onStop(utteranceId, interrupted)
                    resetPlayAnimation()
                }
            })
            return
        }
        playButton.visibility = View.INVISIBLE
        val titleLp = hintTitleContainer.layoutParams as ViewGroup.MarginLayoutParams
        titleLp.marginStart = 0
        titleLp.marginEnd = 0
        hintTitleContainer.layoutParams = titleLp
    }

    override fun displayGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    ) {
        router.openGrammarSuggestions(recognizedText, correctedText, mistakeIndices, improvedIndices)
    }

    override fun displayEmptyFreeSpeakingResult() {
        if (resultGrammarBalloon.isShowing) {
            resultGrammarBalloon.dismiss()
        }
        hintsTextToSpeech?.stop()
        val controls = binding.userInputControlsView
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.GONE
        controls.grammarResultButton.visibility = View.GONE
        controls.phraseLevelTextView.visibility = View.GONE
        bindUserInputTextView(controls.freeAndGuidedSpeakingTextView, "")
    }

    override fun displayEmptyGuidedSpeakingResult(translationsEnabled: Boolean) {
        if (resultMeaningBalloon.isShowing) {
            resultMeaningBalloon.dismiss()
        }
        if (resultGrammarBalloon.isShowing) {
            resultGrammarBalloon.dismiss()
        }
        val controls = binding.userInputControlsView
        if (translationsEnabled) {
            controls.guidedSpeakingHintButton.visibility = View.VISIBLE
        } else {
            controls.guidedSpeakingHintButton.visibility = View.GONE
            controls.userInputHint.userInputHintTextView.setText(
                getString(R.string.chats_conversation_hint_guided_speaking_remember),
            )
        }
        controls.grammarResultButton.visibility = View.GONE
        controls.meaningResultButton.visibility = View.GONE
        controls.guidedSpeakingTranslationView.visibility = View.VISIBLE
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.VISIBLE
        bindUserInputTextView(controls.freeAndGuidedSpeakingTextView, "")
        val padding = UIHelper.dip2px(this, 8f)
        controls.freeAndGuidedSpeakingTextContainer.setPadding(
            controls.freeAndGuidedSpeakingTextContainer.paddingLeft,
            padding,
            controls.freeAndGuidedSpeakingTextContainer.paddingRight,
            padding,
        )
        controls.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent)
    }

    override fun updateGuidedSpeakingHintsAndButtons(translationsEnabled: Boolean) {
        val controls = binding.userInputControlsView
        controls.guidedSpeakingHintButton.visibility = View.GONE
        if (translationsEnabled) {
            return
        }
        controls.userInputHint.userInputHintTextView.setText(
            getString(R.string.chats_conversation_hint_guided_speaking_say),
        )
        controls.freeAndGuidedSpeakingUIContainer.visibility = View.GONE
    }

    override fun displayRecordingProgressStart(duration: Long) {
        recordingProgressAnimator = ValueAnimator.ofFloat(0f, 100f).apply {
            interpolator = LinearInterpolator()
            this.duration = duration
            addUpdateListener { animator ->
                val value = (animator.animatedValue as Float)
                binding.userInputControlsView.chatAnswerComponent.updateArcProgress(value)
            }
            start()
        }
    }

    override fun displayRecordingProgressStop() {
        recordingProgressAnimator?.cancel()
        recordingProgressAnimator = null
    }

    override fun displayTextLengthLimitWarning() {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.WARNING)
            .duration(5000L)
            .title(getString(R.string.screen_chats_free_speaking_text_length_limit_title))
            .message(getString(R.string.screen_chats_free_speaking_text_length_limit_message))
            .show()
    }

    override fun displayFreeSpeakingHint(visible: Boolean, hintText: String) {
        val hint = binding.userInputControlsView.userInputHint
        if (visible) {
            hint.userInputExtraHintTextView.text = hintText
        }
        hint.userInputHintButtonChevron.animate()
            .rotation(if (visible) 180f else 0f)
            .setDuration(300L)
            .setInterpolator(DecelerateInterpolator())
            .start()
        hintExpandAnimator?.cancel()
        val minHeight = (100 * resources.displayMetrics.density).toInt()
        if (visible) {
            val width = hint.root.width.takeIf { it > 0 } ?: resources.displayMetrics.widthPixels
            hint.userInputExtraHintTextView.measure(
                View.MeasureSpec.makeMeasureSpec(width, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED),
            )
            val targetHeight = max(hint.userInputExtraHintTextView.measuredHeight, minHeight)
            if (hint.userInputExtraHintTextView.isVisible) {
                val startHeight = max(hint.userInputExtraHintTextView.height, 1)
                val animatorSet = AnimatorSet().apply {
                    playTogether(
                        ValueAnimator.ofInt(startHeight, targetHeight).apply {
                            addUpdateListener { updateHintExpandHeight(hint, it.animatedValue as Int) }
                        },
                        ObjectAnimator.ofFloat(
                            hint.userInputExtraHintTextView,
                            View.ALPHA,
                            hint.userInputExtraHintTextView.alpha,
                            1f,
                        ),
                        ObjectAnimator.ofFloat(
                            hint.userInputHintExpandedBackground,
                            View.ALPHA,
                            hint.userInputHintExpandedBackground.alpha,
                            1f,
                        ),
                    )
                    duration = 300L
                    interpolator = DecelerateInterpolator()
                    addListener(object : AnimatorListenerAdapter() {
                        private var cancelled = false
                        override fun onAnimationCancel(animation: Animator) {
                            cancelled = true
                        }
                        override fun onAnimationEnd(animation: Animator) {
                            if (cancelled) return
                            hint.userInputExtraHintTextView.layoutParams =
                                hint.userInputExtraHintTextView.layoutParams.apply { height = ViewGroup.LayoutParams.WRAP_CONTENT }
                        }
                    })
                }
                animatorSet.start()
                hintExpandAnimator = animatorSet
                return
            }
            val startHeight = if (hint.userInputHintSkeleton.isVisible) {
                max(hint.userInputHintSkeleton.height, 1)
            } else {
                1
            }
            hint.userInputExtraHintTextView.layoutParams =
                hint.userInputExtraHintTextView.layoutParams.apply { height = startHeight }
            hint.userInputHintSkeleton.layoutParams =
                hint.userInputHintSkeleton.layoutParams.apply { height = startHeight }
            hint.userInputExtraHintTextView.alpha = 0f
            hint.userInputHintExpandedBackground.alpha = 0f
            hint.userInputHintExpandedBackground.visibility = View.VISIBLE
            hint.userInputExtraHintTextView.visibility = View.VISIBLE
            val animatorSet = AnimatorSet().apply {
                playTogether(
                    ValueAnimator.ofInt(startHeight, targetHeight).apply {
                        addUpdateListener { updateHintExpandHeight(hint, it.animatedValue as Int) }
                    },
                    ObjectAnimator.ofFloat(hint.userInputExtraHintTextView, View.ALPHA, 0f, 1f),
                    ObjectAnimator.ofFloat(hint.userInputHintExpandedBackground, View.ALPHA, 0f, 1f),
                )
                duration = 300L
                interpolator = DecelerateInterpolator()
                addListener(object : AnimatorListenerAdapter() {
                    private var cancelled = false
                    override fun onAnimationCancel(animation: Animator) {
                        cancelled = true
                    }
                    override fun onAnimationEnd(animation: Animator) {
                        if (cancelled) return
                        hint.userInputExtraHintTextView.layoutParams =
                            hint.userInputExtraHintTextView.layoutParams.apply { height = ViewGroup.LayoutParams.WRAP_CONTENT }
                    }
                })
            }
            animatorSet.start()
            hintExpandAnimator = animatorSet
            return
        }
        val startHeight = hint.userInputExtraHintTextView.height
        val animatorSet = AnimatorSet().apply {
            playTogether(
                ValueAnimator.ofInt(startHeight, 1).apply {
                    addUpdateListener { updateHintExpandHeight(hint, it.animatedValue as Int) }
                },
                ObjectAnimator.ofFloat(
                    hint.userInputExtraHintTextView,
                    View.ALPHA,
                    hint.userInputExtraHintTextView.alpha,
                    0f,
                ),
                ObjectAnimator.ofFloat(
                    hint.userInputHintExpandedBackground,
                    View.ALPHA,
                    hint.userInputHintExpandedBackground.alpha,
                    0f,
                ),
            )
            duration = 300L
            interpolator = DecelerateInterpolator()
            addListener(object : AnimatorListenerAdapter() {
                private var cancelled = false
                override fun onAnimationCancel(animation: Animator) {
                    cancelled = true
                }
                override fun onAnimationEnd(animation: Animator) {
                    if (cancelled) return
                    hint.userInputExtraHintTextView.text = hintText
                    hint.userInputHintExpandedBackground.visibility = View.GONE
                    hint.userInputExtraHintTextView.visibility = View.GONE
                    hint.userInputExtraHintTextView.alpha = 1f
                    hint.userInputExtraHintTextView.layoutParams =
                        hint.userInputExtraHintTextView.layoutParams.apply { height = ViewGroup.LayoutParams.WRAP_CONTENT }
                }
            })
        }
        animatorSet.start()
        hintExpandAnimator = animatorSet
    }

    private fun updateHintExpandHeight(hint: ChatUserInputHintBinding, height: Int) {
        hint.userInputExtraHintTextView.layoutParams =
            hint.userInputExtraHintTextView.layoutParams.apply { this.height = height }
        hint.userInputHintSkeleton.layoutParams =
            hint.userInputHintSkeleton.layoutParams.apply { this.height = height }
    }

    override fun displayFreeSpeakingHintSkeleton(visible: Boolean) {
        binding.userInputControlsView.userInputHint.userInputHintSkeleton.visibility =
            if (visible) View.VISIBLE else View.GONE
    }

    override fun displayFreeSpeakingTranslationReady(itemIndex: Int) {
        val holder = binding.chatRecyclerView.findViewHolderForAdapterPosition(itemIndex)
            as? ChatMessageAdapter.TranslatableChatItemViewHolder
        holder?.onTranslationReady()
    }

    override fun displayShowAudioOnlyButton(showAudioOnly: Boolean) {
        val icon = if (showAudioOnly) R.drawable.button_chat_show_text else R.drawable.button_chat_show_wave
        binding.showAudioOnlyButton.setImageResource(icon)
    }

    override fun displayItemsShowAudioOnlyState() {
        val itemCount = chatMessageAdapter.itemCount
        for (i in 0 until itemCount) {
            val holder = binding.chatRecyclerView.findViewHolderForAdapterPosition(i)
                as? ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder
            holder?.updateShowAudioOnlyState()
        }
    }

    override fun displayFreeSpeakingTooltips() {
        lifecycleScope.launch {
            ModalTextTooltip(
                this@ChatPracticeActivity, this@ChatPracticeActivity,
                binding.userInputControlsView.userInputHint.userInputHintButton,
                BalloonAlign.BOTTOM, -2,
                ModalTextTooltip.HighlightShape.ROUND_RECT,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.chats_conversation_free_speaking_hint_hint,
            ).await()
            ModalTextTooltip(
                this@ChatPracticeActivity, this@ChatPracticeActivity,
                binding.userInputControlsView.chatAnswerComponent.actionButton,
                BalloonAlign.TOP, -2,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.chats_conversation_free_speaking_hint_answer,
            ).await()
        }
    }

    override fun displayTryAgainTooltip(visible: Boolean) {
        val tooltip = binding.userInputControlsView.tryAgainTooltip
        val translation = (getFullScreenSize().width / 2f) * resources.layoutDirectionSign
        if (visible) {
            tooltip.root.translationX = translation
            tooltip.root.visibility = View.VISIBLE
            tooltip.root.animate().translationX(0f).setDuration(200L).withLayer().start()
            return
        }
        tooltip.root.animate()
            .translationX(translation)
            .setDuration(200L)
            .withLayer()
            .withEndAction { tooltip.root.visibility = View.INVISIBLE }
            .start()
    }

    override fun displayTtsCompleted() {
        val itemCount = chatMessageAdapter.itemCount
        for (i in 0 until itemCount) {
            val holder = binding.chatRecyclerView.findViewHolderForAdapterPosition(i)
                as? ChatMessageAdapter.TextToSpeechItemViewHolder
            holder?.onTtsCompleted()
        }
    }

    override fun displayRemoteTextToSpeech(ttsFile: File) {
        val mediaItem = MediaItem.fromUri(Uri.fromFile(ttsFile))
        chatPartnerAudioPlayer?.apply {
            setMediaItem(mediaItem)
            prepare()
            play()
        }
    }

    override fun displayLocalTextToSpeech(text: String) {
        chatPartnerTextToSpeech?.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun displayTextToSpeechStop() {
        if (chatPartnerAudioPlayer?.isPlaying == true) {
            chatPartnerAudioPlayer?.stop()
        }
        if (chatPartnerTextToSpeech?.isSpeaking == true) {
            chatPartnerTextToSpeech?.stop()
        }
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayLanguagesScreen() {
        router.openLanguagesScreen(languagesLauncher)
    }

    override fun displayRecognitionModel(visible: Boolean, type: String) {
        binding.userInputControlsView.recognitionModelText.visibility = if (visible) View.VISIBLE else View.GONE
        binding.userInputControlsView.recognitionModelText.text = "Recognition Model: $type"
    }

    private fun updateBottomPanelViewVisibility(view: View, visible: Boolean, withAnimation: Boolean) {
        if (withAnimation) {
            val parent = binding.bottomPanelView.parent as ViewGroup
            TransitionManager.beginDelayedTransition(parent, ChangeBounds())
        }
        val params = view.layoutParams as ConstraintLayout.LayoutParams
        if (visible) {
            params.topToBottom = ConstraintLayout.LayoutParams.UNSET
            params.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
        } else {
            params.topToBottom = ConstraintLayout.LayoutParams.PARENT_ID
            params.bottomToBottom = ConstraintLayout.LayoutParams.UNSET
        }
        view.layoutParams = params
    }

    override fun displayCleanText() {
        val textView = binding.userInputControlsView.userTextView
        textView.text = textView.text.toString()
    }

    override fun displayCleanTranscription(targetSymbols: List<String>) {
        binding.userInputControlsView.transcriptionView.clearFormatting()
        binding.userInputControlsView.transcriptionView.setTargetSymbols(targetSymbols)
    }

    override fun close() {
        router.close()
    }

    override fun onDestroy() {
        super.onDestroy()
        interactor.onDestroy()
        chatPartnerTextToSpeech?.stop()
        chatPartnerTextToSpeech?.shutdown()
        chatPartnerTextToSpeech = null
        chatPartnerAudioPlayer?.stop()
        chatPartnerAudioPlayer?.release()
        chatPartnerAudioPlayer = null
        hintsTextToSpeech?.stop()
        hintsTextToSpeech?.shutdown()
        hintsTextToSpeech = null
    }

    override fun displayStopPlayingAllRecordings() {
        displayStopPlayingAllRecordingsExcluding(-1)
    }

    override fun displayIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean) {
        router.openIssueReportModal(chatId, chatDifficulty, isFreeSpeaking)
    }

    override fun displayTranscriptionResult(result: ProcessedPronunciationResult) {
        binding.userInputControlsView.transcriptionView.setPronunciationResult(result)
    }

    override fun displayLinkingResult(result: Boolean) {
        binding.userInputControlsView.userTextView.setLinkingResult(result)
    }

    override fun displayMessagesEnabledState(enabled: Boolean) {
        chatMessageAdapter.isEnabled = enabled
        val itemCount = chatMessageAdapter.itemCount
        for (i in 0 until itemCount) {
            val holder = binding.chatRecyclerView.findViewHolderForAdapterPosition(i)
                as? ChatMessageAdapter.EnabledStateChatItemViewHolder
            holder?.setEnabledState(enabled)
        }
    }

    override fun displayWatchVideo(watchVideoId: Int, showFavorites: Boolean) {
        router.openWatchVideo(watchVideoId, showFavorites)
    }

    override fun displayCurrentPlaybackSpeed(speed: ChatMessagePlaybackSpeed) {
        chatMessageAdapter.currentPlaybackSpeed = speed
    }

    override fun displayStopPlayingAllRecordingsExcluding(excludingIndex: Int) {
        val itemCount = chatMessageAdapter.itemCount
        for (i in 0 until itemCount) {
            val holder = binding.chatRecyclerView.findViewHolderForAdapterPosition(i)
                as? ChatMessageAdapter.StopPlayingChatItemViewHolder
            holder?.stopPlaying(excludingIndex)
        }
    }

    override fun displayStopIntonationAudio() {
        binding.userInputControlsView.sampleIntonationPlayer.stopAudio()
        binding.userInputControlsView.userIntonationPlayer.stopAudio()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val CHALLENGE_ID_EXTRA = "CHALLENGE_ID_EXTRA"
        const val CHAT_DIFFICULTY_EXTRA = "CHAT_DIFFICULTY_EXTRA"
        const val CHAT_ID_EXTRA = "CHAT_ID_EXTRA"
        const val IS_FREE_SPEAKING_EXTRA = "IS_FREE_SPEAKING_EXTRA"
        const val IS_USER_GENERATED_EXTRA = "IS_USER_GENERATED_EXTRA"
    }
}