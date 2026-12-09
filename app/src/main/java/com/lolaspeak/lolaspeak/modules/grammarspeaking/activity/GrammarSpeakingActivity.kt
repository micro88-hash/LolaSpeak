package com.lolaspeak.lolaspeak.modules.grammarspeaking.activity

import android.Manifest
import android.content.Intent
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.os.Bundle
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarSpeakingBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.grammarspeaking.GrammarSpeakingConfigurator
import com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter
import com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import com.permissionx.guolindev.PermissionX

class GrammarSpeakingActivity : LocalizedActivity(), GrammarSpeakingActivityInput {

    private lateinit var interactor: GrammarSpeakingInteractorInput
    private lateinit var router: GrammarSpeakingRouterInput
    private lateinit var binding: ActivityGrammarSpeakingBinding
    private lateinit var taskItemAdapter: GrammarSpeakingTaskItemAdapter

    private var congratulateSound: MediaPlayer? = null
    private var correctAnswerBackground: Drawable? = null
    private var incorrectAnswerBackground: Drawable? = null

    private val languagesLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            interactor.initialize()
        }

    private val grammarRewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val tryAgain = result.data!!.getBooleanExtra(GrammarRewardActivity.TRY_AGAIN_EXTRA, false)
                val nextPractice = result.data!!.getBooleanExtra(GrammarRewardActivity.NEXT_PRACTICE_EXTRA, false)
                when {
                    tryAgain -> interactor.startOverFromReward()
                    nextPractice -> interactor.requestNextPractice()
                    else -> interactor.close()
                }
                return@registerForActivityResult
            }
            interactor.close()
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val packId = result.data!!.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind =
                    result.data!!.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestFavoritesAdd(collectionKind, packId)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrammarSpeakingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        GrammarSpeakingConfigurator.configure(this)
        configureView()
        interactor.checkSecondLanguage()
    }

    fun configure(interactor: GrammarSpeakingInteractorInput, router: GrammarSpeakingRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        correctAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskCorrect(this)
        incorrectAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskIncorrect(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.headerView.setPadding(
                binding.headerView.paddingLeft,
                systemInsets.top,
                binding.headerView.paddingRight,
                binding.headerView.paddingBottom
            )
            binding.userInputControlsContainer.setPadding(
                binding.userInputControlsContainer.paddingLeft,
                binding.userInputControlsContainer.paddingTop,
                binding.userInputControlsContainer.paddingRight,
                systemInsets.bottom
            )
            binding.continueViewControlsContainer.setPadding(
                binding.continueViewControlsContainer.paddingLeft,
                binding.continueViewControlsContainer.paddingTop,
                binding.continueViewControlsContainer.paddingRight,
                systemInsets.bottom
            )
            val spacerParams = binding.bottomPanelViewSpacer.layoutParams
            spacerParams.height = systemInsets.bottom
            binding.bottomPanelViewSpacer.layoutParams = spacerParams
            insets
        }

        taskItemAdapter = GrammarSpeakingTaskItemAdapter { item ->
            binding.taskRecyclerView.performHapticFeedback()
            interactor.requestWordsCollectionSelector(item)
        }

        val segmentedProgressNormal = BackgroundFactory.segmentedProgressNormal(this)
        val segmentedProgressCurrent = BackgroundFactory.segmentedProgressCurrent(this)
        binding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal)
        binding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent)
        binding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent)

        binding.closeButton.setOnClickListener { interactor.onCloseClicked() }
        binding.issueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestIssue()
        }
        binding.theoryButton.background = BackgroundFactory.secondaryButton(this, 20f, 1f)
        binding.theoryButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestTheory()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this, 16f, 1f)
        binding.startOverButton.background = BackgroundFactory.secondaryButton(this, 16f, 1f)
        binding.startOverButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.startOverClicked()
        }

        binding.chatAnswerComponent.setAmplitudeVisualizerView(binding.scalingAmplitudeCirclesView)
        binding.chatAnswerComponent.onStart { interactor.startUserAnswer() }
        binding.chatAnswerComponent.onEnd { interactor.finishUserAnswer() }
        binding.chatAnswerComponent.onSend { interactor.sendUserAnswer() }
        binding.chatAnswerComponent.onCancel { interactor.cancelUserAnswer() }

        binding.replayUserAudioButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.toggleUserAudio()
        }
        binding.hintButton.setOnTouchListener { view, motionEvent ->
            when (motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    view.performHapticFeedback()
                    binding.hintTextView.isVisible = true
                    binding.hintSeparatorView.isVisible = true
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    view.performHapticFeedback()
                    binding.hintTextView.isVisible = false
                    binding.hintSeparatorView.isVisible = false
                }
            }
            view.onTouchEvent(motionEvent)
        }
        binding.grammarButton.background = BackgroundFactory.greenButton(this)
        binding.grammarButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestGrammar()
        }

        binding.taskRecyclerView.itemAnimator = DefaultItemAnimator().apply {
            addDuration = 300L
            changeDuration = 300L
            removeDuration = 300L
            moveDuration = 300L
        }
        binding.taskRecyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, true)
        binding.taskRecyclerView.adapter = taskItemAdapter

        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)
    }

    override fun close() {
        router.close()
    }

    override fun onDestroy() {
        super.onDestroy()
        interactor.onDestroy()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayLanguagesScreen() {
        router.openLanguagesScreen(languagesLauncher)
    }

    override fun displayReplayUserAudioButtonState(isPlaying: Boolean) {
        binding.replayUserAudioButton.setImageResource(
            if (isPlaying) R.drawable.ic_stop_glassy else R.drawable.ic_record_voice_over_glassy
        )
    }

    override fun displayProgressBarTotal(totalPhrasesCount: Int) {
        binding.segmentedProgressBar.initialize(totalPhrasesCount, 0)
    }

    override fun displayProgressBarProgress(progress: Int) {
        binding.segmentedProgressBar.setProgress(progress)
    }

    override fun displayTaskItems(taskItems: List<GrammarSpeakingTaskItem>) {
        taskItemAdapter.submitList(taskItems)
        binding.taskRecyclerView.postDelayed({
            binding.taskRecyclerView.smoothScrollToPosition(0)
        }, 50L)
    }

    override fun displayHintText(currentTask: GrammarSpeakingPhrase) {
        binding.taskTextView.text = currentTask.content.textLocalized
        binding.taskPhraseTextView.text = currentTask.content.textToShow
        binding.hintTextView.text = currentTask.content.englishSentence
    }

    override fun displayHintButtonState(visible: Boolean) {
        binding.hintButton.isVisible = visible
    }

    override fun displayTryAgainView() {
        binding.startOverButton.isVisible = false
        binding.continueButton.setText(R.string.common_try_again)
        binding.continueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.startOverClicked()
        }
        updateBottomPanelViewVisibility(binding.continueView, true)
    }

    override fun displayStartOverView() {
        binding.startOverButton.isVisible = true
        binding.continueButton.setText(R.string.common_continue)
        binding.continueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestContinuePractice()
        }
        updateBottomPanelViewVisibility(binding.continueView, true)
    }

    override fun displayUserInputControlsView() {
        binding.chatAnswerComponent.resetInitialState()
        binding.hintTextView.isVisible = false
        binding.hintSeparatorView.isVisible = false
        updateBottomPanelViewVisibility(binding.userInputControlsView, true)
        binding.bottomPanelView.postDelayed({
            checkPermission { granted ->
                if (!granted) {
                    interactor.close()
                }
            }
        }, 300L)
    }

    override fun displayUserInputControlsViewHidden() {
        updateBottomPanelViewVisibility(binding.userInputControlsView, false)
    }

    override fun displayContinueViewHidden() {
        updateBottomPanelViewVisibility(binding.continueView, false)
    }

    override fun displayEmptyResult() {
        binding.answerContainer.isVisible = false
        binding.replayUserAudioButton.isVisible = false
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        router.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }

    override fun displayRecordingFinished() {
        binding.chatAnswerComponent.setRecordingFinished()
    }

    override fun displayRecognitionError() {
        binding.chatAnswerComponent.resetInitialState()
        binding.replayUserAudioButton.isVisible = false
    }

    override fun displayUserIsSpeaking(isSpeaking: Boolean) {
        binding.chatAnswerComponent.onUserIsSpeaking(isSpeaking)
    }

    override fun displayUserSpeechAmplitude(amplitude: Int) {
        binding.chatAnswerComponent.updateUserSpeechAmplitude(amplitude)
    }

    override fun displayUserAudioPreview(filepath: String) {
        binding.chatAnswerComponent.recordingIsReadyToSend()
        binding.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_glassy)
        binding.replayUserAudioButton.isVisible = true
    }

    override fun displayTaskResult(recognizedText: String, isCorrect: Boolean) {
        binding.answerContainer.isVisible = true
        binding.grammarButton.isVisible = !isCorrect
        binding.answerTextView.text = recognizedText
        if (isCorrect) {
            binding.answerTextView.background = correctAnswerBackground
            binding.answerTextView.setPadding(
                binding.answerTextView.paddingLeft,
                binding.answerTextView.paddingTop,
                binding.answerTextView.paddingRight,
                UIHelper.dip2px(this, 20f)
            )
        } else {
            binding.answerTextView.background = incorrectAnswerBackground
            binding.answerTextView.setPadding(
                binding.answerTextView.paddingLeft,
                binding.answerTextView.paddingTop,
                binding.answerTextView.paddingRight,
                UIHelper.dip2px(this, 40f)
            )
        }
    }

    override fun displayFinishView() {
        binding.startOverButton.isVisible = false
        binding.continueButton.setText(R.string.screen_practice_modal_exit_button_close)
        binding.continueButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requireRewardScreen()
        }
        updateBottomPanelViewVisibility(binding.userInputControlsView, false)
        updateBottomPanelViewVisibility(binding.continueView, true)
    }

    override fun displayRewardScreen(quality: Int, nextPracticeAvailable: Boolean) {
        router.openRewardScreen(grammarRewardResultLauncher, quality, nextPracticeAvailable)
    }

    override fun displayChatComponentWaiting() {
        binding.chatAnswerComponent.showWaitingState()
    }

    override fun displayChatComponentReset() {
        binding.chatAnswerComponent.resetInitialState()
    }

    override fun displayGrammar(
        sentence: String,
        targetSentence: String,
        grammarTask: String,
        assignmentText: String
    ) {
        router.openGrammar(sentence, targetSentence, grammarTask, assignmentText)
    }

    override fun displayIssueReportModal(grammarSpeakingId: Int) {
        router.openIssueReportModal(grammarSpeakingId)
    }

    override fun displayTheoryButtonState(visible: Boolean) {
        binding.theoryButton.isVisible = visible
    }

    override fun displayTheory(theoryId: Int, isAiContent: Boolean) {
        router.openTheory(theoryId, isAiContent)
    }

    override fun displayActivityResult(nextPractice: GrammarNextPractice) {
        setResult(RESULT_OK, Intent().putExtra(NEXT_PRACTICE_EXTRA, nextPractice))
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
        congratulateSound?.start()
        binding.fire.performHapticFeedback()
        binding.fire.post { binding.fire.isVisible = true }
        congratulateSound?.setOnCompletionListener {
            binding.fire.isVisible = false
        }
    }

    private fun updateBottomPanelViewVisibility(view: View, visible: Boolean) {
        val parent = binding.bottomPanelView.parent as ViewGroup
        TransitionManager.beginDelayedTransition(parent, ChangeBounds())
        val layoutParams = view.layoutParams as ConstraintLayout.LayoutParams
        if (visible) {
            layoutParams.topToBottom = ConstraintLayout.LayoutParams.UNSET
            layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
        } else {
            layoutParams.topToBottom = ConstraintLayout.LayoutParams.PARENT_ID
            layoutParams.bottomToBottom = ConstraintLayout.LayoutParams.UNSET
        }
        view.layoutParams = layoutParams
    }

    private fun checkPermission(result: (Boolean) -> Unit) {
        val builder = PermissionX.init(this)
            .permissions(Manifest.permission.RECORD_AUDIO)
            .onExplainRequestReason { scope, deniedList ->
                scope.showRequestReasonDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions),
                    getString(R.string.common_ok),
                    getString(R.string.common_cancel)
                )
            }
            .onForwardToSettings { scope, deniedList ->
                scope.showForwardToSettingsDialog(
                    deniedList,
                    getString(R.string.screen_chats_enable_permissions_in_settings),
                    getString(R.string.common_settings),
                    getString(R.string.common_cancel)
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

    companion object {
        const val GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA"
        const val GRAMMAR_SPEAKING_ID_EXTRA = "GRAMMAR_SPEAKING_ID_EXTRA"
        const val IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA"
        const val NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA"
    }
}
