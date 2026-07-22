package com.lolaspeak.lolaspeak.modules.wordspractice.activity

import android.content.Intent
import android.content.res.Resources
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent
import com.lolaspeak.lolaspeak.databinding.ActivityWordsPracticeBinding
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity
import com.lolaspeak.lolaspeak.modules.wordspractice.WordsPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.permissionx.guolindev.PermissionX
import java.util.Locale
import java.util.UUID
import kotlin.math.roundToInt
import androidx.core.net.toUri

class WordsPracticeActivity : LocalizedActivity(), WordsPracticeActivityInput {

    private lateinit var interactor: WordsPracticeInteractorInput
    private lateinit var router: WordsPracticeRouterInput
    private lateinit var binding: ActivityWordsPracticeBinding
    private lateinit var adapter: WordsPracticeItemsAdapter

    private var congratulationAudioPlayer: MediaPlayer? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var textToSpeech: TextToSpeech? = null
    private var wordAudioPlayer: ExoPlayer? = null

    private val wordsRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val completedIds = if (result.resultCode == RESULT_OK && result.data != null) {
                result.data!!.getIntArrayExtra(WordsRewardActivity.COMPLETED_IDS_EXTRA)?.toList().orEmpty()
            } else {
                emptyList()
            }
            interactor.closeAfterReward(completedIds)
        }

    private val languagesLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.initialize()
        }

    private val grammarRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val tryAgain = result.data!!.getBooleanExtra(StudyBuddyRewardActivity.TRY_AGAIN_EXTRA, false)
                val nextPractice = result.data!!.getBooleanExtra(StudyBuddyRewardActivity.NEXT_PRACTICE_EXTRA, false)
                when {
                    tryAgain -> interactor.tryAgainFromReward()
                    nextPractice -> interactor.requestNextPractice()
                    else -> interactor.closeAfterReward(emptyList())
                }
                return@registerForActivityResult
            }
            interactor.closeAfterReward(emptyList())
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsPracticeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsPracticeConfigurator.configure(this)
        configureView()
        interactor.checkSecondLanguage()
    }

    fun configure(interactor: WordsPracticeInteractorInput, router: WordsPracticeRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        textToSpeech = TextToSpeech(this, { status ->
            if (status == TextToSpeech.ERROR) return@TextToSpeech
            textToSpeech?.language = Locale.US
            val voice = textToSpeech?.voices?.firstOrNull { it.name == "en-us-x-tpc-local" }
            if (voice != null) {
                textToSpeech?.voice = voice
            }
        }, "com.google.android.tts")
        textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
            }

            override fun onError(utteranceId: String?) {
            }

            override fun onDone(utteranceId: String?) {
                interactor.requestWordAudioDone()
            }
        })

        wordAudioPlayer = ExoPlayer.Builder(this).build().also { player ->
            player.addListener(object : Player.Listener {
                override fun onPlaybackStateChanged(playbackState: Int) {
                    if (playbackState == Player.STATE_ENDED) {
                        interactor.requestWordAudioDone()
                    }
                }
            })
        }

        val segmentedProgressNormal = BackgroundFactory.segmentedProgressNormal(this)
        val segmentedProgressCurrent = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal)
        binding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent)
        binding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent)

        binding.closeButton.setOnClickListener { interactor.requestClose() }
        binding.issueButton.setOnClickListener { interactor.reportIssue() }

        binding.wordsTaskPager.offscreenPageLimit = 1
        binding.wordsTaskPager.isUserInputEnabled = false
        (binding.wordsTaskPager.getChildAt(0) as? RecyclerView)?.apply {
            clipToPadding = false
            clipChildren = false
        }

        adapter = WordsPracticeItemsAdapter(
            { interactor.checkCurrentItem() },
            { interactor.requestWordAudio(it) },
            { interactor.startRecognition() },
            { interactor.stopRecognition() },
            { interactor.preformExtraRecognition(it) },
            { interactor.requestCantSpeakHint() },
        )
        binding.wordsTaskPager.adapter = adapter
        binding.wordsTaskPager.setPageTransformer(
            MarginPageTransformer((24 * Resources.getSystem().displayMetrics.density).roundToInt())
        )

        binding.nextButton.background = BackgroundFactory.primaryButton(this)
        binding.nextButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestNextItem()
        }
        binding.theoryButton.background = BackgroundFactory.secondaryButton(this, 20f, 1f)
        binding.theoryButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestTheory()
        }

        supportFragmentManager.setFragmentResultListener(
            LockedContentHint.LOCKED_CONTENT_HINT_REQUEST_KEY,
            this
        ) { _, _ ->
            interactor.doNotShowSpeakItems()
        }

        binding.spacedRepetitionModal.startButton.background = BackgroundFactory.primaryButton(this)
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.spacedRepetitionModal.root.isVisible) {
                    interactor.requestSpacedRepetition()
                } else {
                    interactor.requestClose()
                }
            }
        })
    }

    private fun checkPermission(permission: String, result: (Boolean) -> Unit) {
        val builder = PermissionX.init(this)
            .permissions(permission)
            .onExplainRequestReason { scope, deniedList ->
                scope.showRequestReasonDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions),
                    getString(R.string.common_ok),
                    getString(R.string.common_cancel),
                )
            }
        try {
            builder.request { granted, _, _ ->
                result(granted)
            }
        } catch (_: Exception) {
            result(false)
        }
    }

    override fun releaseResources() {
        val recyclerView = binding.wordsTaskPager.getChildAt(0) as? RecyclerView ?: return
        for (i in 0 until adapter.itemCount) {
            val holder = recyclerView.findViewHolderForAdapterPosition(i)
                as? WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
            holder?.releaseResources()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        wordAudioPlayer?.stop()
        wordAudioPlayer?.release()
        wordAudioPlayer = null
        interactor.onDestroy()
    }

    override fun displayCounter() {
        binding.counter.start(
            getString(R.string.common_practice_begins),
            "",
            "android.resource://$packageName/${R.raw.start_counter}",
            object : PracticeCounterComponent.Callback {
                override fun onSkipClicked() {
                    binding.counter.visibility = View.GONE
                    interactor.notifyCounterClosed()
                }

                override fun onCloseClicked() {
                    interactor.close()
                }

                override fun onCompleted() {
                    binding.counter.visibility = View.GONE
                    interactor.notifyCounterClosed()
                }
            },
        )
    }

    override fun displayPermissionRequest() {
        checkPermission(android.Manifest.permission.RECORD_AUDIO) { granted ->
            interactor.onPermissionResult(granted)
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayWordsPracticeItems(items: List<WordsPracticeItem>) {
        binding.segmentedProgressBar.initialize(items.size, 0)
        adapter.submitList(items) {
            interactor.notifyItemsReady()
        }
    }

    override fun displayEmptyPracticeItems() {
        adapter.submitList(null)
        binding.wordsTaskPager.setCurrentItem(0)
        binding.segmentedProgressBar.setProgress(0)
    }

    override fun stopAudio() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.stopAudio()
        }
    }

    private fun getViewHolder(position: Int): WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder? {
        val recyclerView = binding.wordsTaskPager.getChildAt(0) as? RecyclerView ?: return null
        return recyclerView.findViewHolderForAdapterPosition(position)
            as? WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    }

    private fun getViewSpeakItemViewHolder(position: Int): SpeakItemViewHolder? {
        return getViewHolder(position) as? SpeakItemViewHolder
    }

    override fun displayPracticeItem(index: Int) {
        binding.segmentedProgressBar.setProgress(index + 1)
        mainHandler.post {
            binding.wordsTaskPager.setCurrentItem(index)
            mainHandler.postDelayed({
                getViewHolder(index)?.playAudio()
            }, 300L)
        }
    }

    override fun displayPracticeItemCheck(index: Int) {
        val result = getViewHolder(index)?.check() ?: return
            interactor.processWordsPracticeResult(result)
        }

    override fun displayWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String) {
        router.openWordsIssueReportModal(contentId, extendedType, extendedContent)
    }

    override fun displayGrammarIssueReportModal(contentId: Int) {
        router.openGrammarIssueReportModal(contentId)
    }

    override fun displayNextButtonState(visible: Boolean) {
        binding.nextButton.isVisible = visible
    }

    override fun displayBottomGradient(visible: Boolean, correct: Boolean) {
        binding.bottomGradient.animate().cancel()
        if (visible) {
            binding.bottomGradient.setImageResource(
                if (correct) R.drawable.words_correct_bottom_gradient else R.drawable.words_incorrect_bottom_gradient,
            )
            val duration = ((1f - binding.bottomGradient.alpha) * 250f).toLong()
            binding.bottomGradient.animate().alpha(1f).setDuration(duration).withLayer().start()
        } else {
            val duration = (binding.bottomGradient.alpha * 250f).toLong()
            binding.bottomGradient.animate().alpha(0f).setDuration(duration).withLayer().start()
        }
    }

    override fun playCongratulationAudio() {
        congratulationAudioPlayer = MediaPlayer.create(this, R.raw.pronunciation_success)
        congratulationAudioPlayer!!.setVolume(0.1f, 0.1f)
        congratulationAudioPlayer!!.start()
    }

    override fun stopCongratulationAudio() {
        try {
            congratulationAudioPlayer?.stop()
            congratulationAudioPlayer?.release()
        } catch (_: Exception) {
        }
    }

    override fun displayTextToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun displayVoiceOver(audio: String) {
        val mediaItem = MediaItem.fromUri(audio.toUri())
        wordAudioPlayer?.setMediaItem(mediaItem)
        wordAudioPlayer?.prepare()
        wordAudioPlayer?.play()
    }

    override fun displayWordAudioDone() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.onWordAudioDone()
        }
    }

    override fun displaySpacedRepetitionModal(visible: Boolean) {
        if (visible) {
            val titleView = binding.spacedRepetitionModal.titleView
            titleView.animate().cancel()
            titleView.alpha = 0f
            titleView.translationY = UIHelper.dip2px(this, 16f).toFloat()

            val subtitleView = binding.spacedRepetitionModal.subtitleView
            subtitleView.animate().cancel()
            subtitleView.alpha = 0f
            subtitleView.translationY = UIHelper.dip2px(this, 16f).toFloat()

            val graphContainer = binding.spacedRepetitionModal.graphContainer
            graphContainer.animate().cancel()
            graphContainer.alpha = 0f
            graphContainer.scaleX = 0.9f
            graphContainer.scaleY = 0.9f

            val clarificationView = binding.spacedRepetitionModal.clarificationView
            clarificationView.animate().cancel()
            clarificationView.alpha = 0f
            clarificationView.scaleX = 0.9f
            clarificationView.scaleY = 0.9f

            val startButton = binding.spacedRepetitionModal.startButton
            startButton.animate().cancel()
            startButton.setOnClickListener { interactor.requestSpacedRepetition() }
            startButton.alpha = 0f

            binding.spacedRepetitionModal.root.visible()

            titleView.animate().alpha(1f).translationY(0f).setDuration(400L).setStartDelay(300L).withLayer().start()
            subtitleView.animate().alpha(1f).translationY(0f).setDuration(400L).setStartDelay(500L).withLayer().start()
            graphContainer.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(400L).setStartDelay(700L).withLayer().start()
            clarificationView.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(300L).setStartDelay(800L).withLayer().start()
            startButton.animate().alpha(1f).setDuration(400L).setStartDelay(1000L).withLayer().start()
        } else {
            binding.spacedRepetitionModal.root.gone()
        }
    }

    override fun displayRewardScreen(
        words: List<Int>,
        correctAmount: Int,
        exercisesAmount: Int,
        wordsLearnedBeforePractice: Int,
        wordsInProgressBeforePractice: Int,
    ) {
        router.openRewardScreen(
            wordsRewardResultLauncher,
            words,
            correctAmount,
            exercisesAmount,
            wordsLearnedBeforePractice,
            wordsInProgressBeforePractice,
        )
    }

    override fun displayGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean) {
        router.openGrammarRewardScreen(grammarRewardResultLauncher, quality, nextPracticeAvailable)
    }

    override fun displayActivityPackIdAndWordsResult(packId: Int, words: List<Int>) {
        val intent = Intent()
            .putExtra(PACK_ID_EXTRA, packId)
            .putExtra(WORDS_TO_LEARN_EXTRA, words.toIntArray())
        setResult(RESULT_OK, intent)
    }

    override fun displayRecognitionResult(
        index: Int,
        textSource: String,
        hypothesis: String,
        indices: List<WordIndex>,
    ) {
        getViewSpeakItemViewHolder(index)?.onRecognitionResult(textSource, hypothesis, indices)
    }

    override fun displayRecognitionProcessing(index: Int) {
        getViewSpeakItemViewHolder(index)?.showProcessingState()
    }

    override fun displayRecordingFinished(index: Int, filepath: String) {
        getViewSpeakItemViewHolder(index)?.onRecordingFinished(filepath)
    }

    override fun displayFinalRecognitionResult(index: Int) {
        getViewSpeakItemViewHolder(index)?.onFinalResult()
    }

    override fun displayRecognitionError(index: Int) {
        getViewSpeakItemViewHolder(index)?.onRecognitionError()
    }

    override fun displayUserIsSpeaking(index: Int, speaking: Boolean) {
        getViewSpeakItemViewHolder(index)?.onUserIsSpeaking(speaking)
    }

    override fun displayUserSpeechAmplitude(index: Int, amplitude: Int) {
        getViewSpeakItemViewHolder(index)?.onUserSpeechAmplitude(amplitude)
    }

    override fun displayExtraRecognitionText(index: Int, recognizedText: String) {
        getViewSpeakItemViewHolder(index)?.onExtraRecognitionComplete(recognizedText)
    }

    override fun displayCantSpeakHint() {
        router.openCantSpeakHint()
    }

    override fun displayLanguagesScreen() {
        router.openLanguagesScreen(languagesLauncher)
    }

    override fun displayActivityNextPracticeResult(nextPractice: GrammarNextPractice) {
        setResult(RESULT_OK, Intent().putExtra(NEXT_PRACTICE_EXTRA, nextPractice))
    }

    override fun displayTheoryButtonState(visible: Boolean) {
        binding.theoryButton.isVisible = visible
    }

    override fun displayTheory(theoryId: Int) {
        router.openTheory(theoryId)
    }

    override fun showLoader() {
        binding.loader.visibility = View.VISIBLE
    }

    override fun hideLoader() {
        binding.loader.visibility = View.GONE
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val DIFFICULTY_EXTRA = "DIFFICULTY_EXTRA"
        const val GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA"
        const val GRAMMAR_TOPIC_ID_EXTRA = "GRAMMAR_TOPIC_ID_EXTRA"
        const val JOURNEY_ITEM_ID_EXTRA = "JOURNEY_ITEM_ID_EXTRA"
        const val JOURNEY_WORDS_TYPE_EXTRA = "JOURNEY_WORDS_TYPE_EXTRA"
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
        const val PACK_ID_EXTRA = "PACK_ID_EXTRA"
        const val WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA"
        const val WORDS_COUNT_EXTRA = "WORDS_COUNT_EXTRA"
        const val WORDS_TO_LEARN_EXTRA = "WORDS_TO_LEARN_EXTRA"
    }
}
