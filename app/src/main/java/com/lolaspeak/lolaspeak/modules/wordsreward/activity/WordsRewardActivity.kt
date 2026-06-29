package com.lolaspeak.lolaspeak.modules.wordsreward.activity

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityWordsRewardBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordsreward.WordsRewardConfigurator
import com.lolaspeak.lolaspeak.modules.wordsreward.adapters.WordsProgressItemAdapter
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouterInput
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import java.util.List
import kotlin.collections.CollectionsKt
class WordsRewardActivity : LocalizedActivity implements WordsRewardActivityInput {
    private var k: ,
    private val CORRECT_AMOUNT_EXTRA: String
    private val EXERCISES_AMOUNT_EXTRA: String
    private val WORDS_EXTRA: String
    private val WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA: String
    private val WORDS_LEARNED_BEFORE_PRACTICE_EXTRA: String
    private var binding: ActivityWordsRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: WordsRewardInteractorInput
    private var router: WordsRewardRouterInput
    private val progressAnimationListener: WordsRewardActivity$progressAnimationListener$1
    private val learnedWordsAdapter: WordsProgressItemAdapter
    private val inProgressWordsAdapter: WordsProgressItemAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsRewardBinding = ActivityWordsRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val wordsRewardInteractorInput: WordsRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val wordsRewardInteractorInput2: WordsRewardInteractorInput = interactor
        if (wordsRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsRewardInteractorInput = wordsRewardInteractorInput2
        wordsRewardInteractorInput.initialize()
    }
    fun configure(interactor: WordsRewardInteractorInput, router: WordsRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val wordsRewardActivity: WordsRewardActivity = this
        fillingProgressAudioPlayer = MediaPlayer.create(wordsRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(wordsRewardActivity, R.raw.success)
        val activityWordsRewardBinding: ActivityWordsRewardBinding = binding
        val activityWordsRewardBinding2: ActivityWordsRewardBinding = null
        if (activityWordsRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding = null
        activityWordsRewardBinding.learnedWordsContainer.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null))
        val activityWordsRewardBinding3: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding3 = null
        activityWordsRewardBinding3.inProgressWordsContainer.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null))
        val activityWordsRewardBinding4: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding4 = null
        activityWordsRewardBinding4.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsRewardActivity.configureView$lambda$0(WordsRewardActivity.this, view)
        })
        val activityWordsRewardBinding5: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding5 = null
        activityWordsRewardBinding5.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null))
        val activityWordsRewardBinding6: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding6 = null
        activityWordsRewardBinding6.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsRewardActivity.configureView$lambda$1(WordsRewardActivity.this, view)
        })
        val activityWordsRewardBinding7: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding7 = null
        activityWordsRewardBinding7.learnedWordsRecyclerView.setLayoutManager(LinearLayoutManager(wordsRewardActivity))
        val activityWordsRewardBinding8: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding8 = null
        activityWordsRewardBinding8.learnedWordsRecyclerView.setAdapter(learnedWordsAdapter)
        val activityWordsRewardBinding9: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding9 = null
        activityWordsRewardBinding9.inProgressWordsRecyclerView.setLayoutManager(LinearLayoutManager(wordsRewardActivity))
        val activityWordsRewardBinding10: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding10 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding2 = activityWordsRewardBinding10
        activityWordsRewardBinding2.inProgressWordsRecyclerView.setAdapter(inProgressWordsAdapter)
    }
    private var wordsRewardInteractorInput: WordsRewardInteractorInput
    private var wordsRewardInteractorInput: WordsRewardInteractorInput
    fun close(): Unit {
        val wordsRewardRouterInput: WordsRewardRouterInput = router
        if (wordsRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsRewardRouterInput = null
        wordsRewardRouterInput.close()
    }
    fun displayShowTranslations(value: Boolean): Unit {
        learnedWordsAdapter.setShowTranslations(value)
        inProgressWordsAdapter.setShowTranslations(value)
    }
    fun displayActivityResult(completedIds: List<Integer>): Unit {
        val intent: Intent = Intent()
        intent.putExtra(COMPLETED_IDS_EXTRA, toIntArray(completedIds))
        setResult(-1, intent)
    }
    fun displayScore(score: Int): Unit {
        val activityWordsRewardBinding: ActivityWordsRewardBinding = binding
        val activityWordsRewardBinding2: ActivityWordsRewardBinding = null
        if (activityWordsRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding = null
        activityWordsRewardBinding.progressBar.setListener(progressAnimationListener)
        val activityWordsRewardBinding3: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding3 = null
        activityWordsRewardBinding3.progressBar.setDuration(2100)
        val activityWordsRewardBinding4: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding2 = activityWordsRewardBinding4
        activityWordsRewardBinding2.progressBar.setProgress(score)
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.start()
    }
    fun stopProgressAudio(): Unit {
        val activityWordsRewardBinding: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding = null
        activityWordsRewardBinding.progressBar.setListener(null)
        try {
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.stop()
        } catch (Exception unused) {
        try {
        val mediaPlayer2: MediaPlayer = fillingProgressCompletedAudioPlayer
        if (mediaPlayer2 != null) {
        mediaPlayer2.stop()
        } catch (Exception unused2) {
    }
    fun playProgressCompletedAudio(): Unit {
        val create: MediaPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer = create
        if (create != null) {
        create.start()
    }
    fun displayCompletedWords(newLearned: Int, completed: List<WordsProgressPackItem>): Unit {
        if (completed.isEmpty()) {
        return
        val activityWordsRewardBinding: ActivityWordsRewardBinding = null
        if (newLearned > 0) {
        val activityWordsRewardBinding2: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding2 = null
        activityWordsRewardBinding2.learnedWordsTextView.setText("+" + newLearned)
        val activityWordsRewardBinding3: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding = activityWordsRewardBinding3
        activityWordsRewardBinding.learnedWordsTextView.setVisibility(0)
        } else {
        val activityWordsRewardBinding4: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding = activityWordsRewardBinding4
        activityWordsRewardBinding.learnedWordsTextView.setVisibility(8)
        learnedWordsAdapter.submitList(completed, Runnable() {             override // java.lang.Runnable
        void run() {
        WordsRewardActivity.displayCompletedWords$lambda$0(WordsRewardActivity.this)
        })
    }
    private var activityWordsRewardBinding: ActivityWordsRewardBinding
    private var learnedWordsContainer: ConstraintLayout
    fun displayInProgressWords(newInProgress: Int, inProgress: List<WordsProgressPackItem>): Unit {
        if (inProgress.isEmpty()) {
        return
        val activityWordsRewardBinding: ActivityWordsRewardBinding = null
        if (newInProgress > 0) {
        val activityWordsRewardBinding2: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsRewardBinding2 = null
        activityWordsRewardBinding2.inProgressWordsTextView.setText("+" + newInProgress)
        val activityWordsRewardBinding3: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding = activityWordsRewardBinding3
        activityWordsRewardBinding.inProgressWordsTextView.setVisibility(0)
        } else {
        val activityWordsRewardBinding4: ActivityWordsRewardBinding = binding
        if (activityWordsRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsRewardBinding = activityWordsRewardBinding4
        activityWordsRewardBinding.inProgressWordsTextView.setVisibility(8)
        inProgressWordsAdapter.submitList(inProgress, Runnable() {             override // java.lang.Runnable
        void run() {
        WordsRewardActivity.displayInProgressWords$lambda$0(WordsRewardActivity.this)
        })
    }
    private var activityWordsRewardBinding: ActivityWordsRewardBinding
    private var inProgressWordsContainer: ConstraintLayout
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
}
