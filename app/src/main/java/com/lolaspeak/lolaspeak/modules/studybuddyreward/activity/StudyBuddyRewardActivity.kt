package com.lolaspeak.lolaspeak.modules.studybuddyreward.activity

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.core.widget.NestedScrollView
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyRewardBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.studybuddyreward.StudyBuddyRewardConfigurator
import com.lolaspeak.lolaspeak.modules.studybuddyreward.adapters.StudyBuddyResultGroupAdapter
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouterInput
import java.util.List
class StudyBuddyRewardActivity : LocalizedActivity implements StudyBuddyRewardActivityInput {
    private var k: ,
    private val RESULT_ITEMS_EXTRA: String
    private val TRY_AGAIN_EXTRA: String
    private var binding: ActivityStudyBuddyRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: StudyBuddyRewardInteractorInput
    private val progressAnimationListener: StudyBuddyRewardActivity$progressAnimationListener$1
    private var router: StudyBuddyRewardRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityStudyBuddyRewardBinding = ActivityStudyBuddyRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val studyBuddyRewardInteractorInput: StudyBuddyRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        StudyBuddyRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val studyBuddyRewardInteractorInput2: StudyBuddyRewardInteractorInput = interactor
        if (studyBuddyRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        studyBuddyRewardInteractorInput = studyBuddyRewardInteractorInput2
        studyBuddyRewardInteractorInput.initialize()
    }
    fun configure(interactor: StudyBuddyRewardInteractorInput, router: StudyBuddyRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val studyBuddyRewardActivity: StudyBuddyRewardActivity = this
        fillingProgressAudioPlayer = MediaPlayer.create(studyBuddyRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(studyBuddyRewardActivity, R.raw.success)
        val activityStudyBuddyRewardBinding: ActivityStudyBuddyRewardBinding = binding
        val activityStudyBuddyRewardBinding2: ActivityStudyBuddyRewardBinding = null
        if (activityStudyBuddyRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding = null
        activityStudyBuddyRewardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyRewardActivity.configureView$lambda$0(StudyBuddyRewardActivity.this, view)
        })
        val activityStudyBuddyRewardBinding3: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding3 = null
        activityStudyBuddyRewardBinding3.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyRewardActivity.configureView$lambda$1(StudyBuddyRewardActivity.this, view)
        })
        val activityStudyBuddyRewardBinding4: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding4 = null
        activityStudyBuddyRewardBinding4.nextPracticeButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, studyBuddyRewardActivity, 0.0f, 0.0f, 6, null))
        val activityStudyBuddyRewardBinding5: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding5 = null
        activityStudyBuddyRewardBinding5.nextPracticeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyRewardActivity.configureView$lambda$2(StudyBuddyRewardActivity.this, view)
        })
        val activityStudyBuddyRewardBinding6: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding6 = null
        activityStudyBuddyRewardBinding6.tryAgainButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyRewardActivity, 0.0f, 0.0f, 6, null))
        val activityStudyBuddyRewardBinding7: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding7 = null
        activityStudyBuddyRewardBinding7.tryAgainButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyRewardActivity.configureView$lambda$3(StudyBuddyRewardActivity.this, view)
        })
        val activityStudyBuddyRewardBinding8: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding8 = null
        activityStudyBuddyRewardBinding8.recyclerView.setLayoutManager(LinearLayoutManager(studyBuddyRewardActivity))
        val activityStudyBuddyRewardBinding9: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding9 = null
        activityStudyBuddyRewardBinding9.recyclerView.setItemAnimator(null)
        val activityStudyBuddyRewardBinding10: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding10 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding10 = null
        activityStudyBuddyRewardBinding10.recyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(UIHelper.dip2px(studyBuddyRewardActivity, 24.0f), 0, false, 6, null))
        val activityStudyBuddyRewardBinding11: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding11 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding11 = null
        val scrollContainer: NestedScrollView = activityStudyBuddyRewardBinding11.scrollContainer
        Intrinsics.checkNotNullExpressionValue(scrollContainer, "scrollContainer")
        val nestedScrollView: NestedScrollView = scrollContainer
        if (nestedScrollView.isLaidOut() && !nestedScrollView.isLayoutRequested()) {
        val activityStudyBuddyRewardBinding12: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding12 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding12 = null
        val edgeToEdgeConstraintLayout: EdgeToEdgeConstraintLayout = activityStudyBuddyRewardBinding12.nestedContainer
        val activityStudyBuddyRewardBinding13: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding13 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyRewardBinding2 = activityStudyBuddyRewardBinding13
        edgeToEdgeConstraintLayout.setMinHeight(activityStudyBuddyRewardBinding2.scrollContainer.getHeight())
        return
        nestedScrollView.addOnLayoutChangeListener(View.OnLayoutChangeListener() {             override // android.view.View.OnLayoutChangeListener
        void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        view.removeOnLayoutChangeListener(this)
        val activityStudyBuddyRewardBinding14: ActivityStudyBuddyRewardBinding = StudyBuddyRewardActivity.binding
        val activityStudyBuddyRewardBinding15: ActivityStudyBuddyRewardBinding = null
        if (activityStudyBuddyRewardBinding14 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding14 = null
        val edgeToEdgeConstraintLayout2: EdgeToEdgeConstraintLayout = activityStudyBuddyRewardBinding14.nestedContainer
        val activityStudyBuddyRewardBinding16: ActivityStudyBuddyRewardBinding = StudyBuddyRewardActivity.binding
        if (activityStudyBuddyRewardBinding16 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyRewardBinding15 = activityStudyBuddyRewardBinding16
        edgeToEdgeConstraintLayout2.setMinHeight(activityStudyBuddyRewardBinding15.scrollContainer.getHeight())
        })
    }
    private var studyBuddyRewardInteractorInput: StudyBuddyRewardInteractorInput
    private var studyBuddyRewardInteractorInput: StudyBuddyRewardInteractorInput
    private var studyBuddyRewardInteractorInput: StudyBuddyRewardInteractorInput
    private var studyBuddyRewardInteractorInput: StudyBuddyRewardInteractorInput
    fun close(): Unit {
        val studyBuddyRewardRouterInput: StudyBuddyRewardRouterInput = router
        if (studyBuddyRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRewardRouterInput = null
        studyBuddyRewardRouterInput.close()
    }
    fun displayTryAgainResult(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        setResult(-1, intent)
    }
    fun displayNextPracticeResult(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("NEXT_PRACTICE_EXTRA", true)
        setResult(-1, intent)
    }
    fun displayScore(score: Int): Unit {
        val activityStudyBuddyRewardBinding: ActivityStudyBuddyRewardBinding = binding
        val activityStudyBuddyRewardBinding2: ActivityStudyBuddyRewardBinding = null
        if (activityStudyBuddyRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding = null
        activityStudyBuddyRewardBinding.progressBar.setListener(progressAnimationListener)
        val activityStudyBuddyRewardBinding3: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding3 = null
        activityStudyBuddyRewardBinding3.progressBar.setDuration(2100)
        val activityStudyBuddyRewardBinding4: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyRewardBinding2 = activityStudyBuddyRewardBinding4
        activityStudyBuddyRewardBinding2.progressBar.setProgress(score)
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.start()
    }
    fun stopProgressAudio(): Unit {
        val activityStudyBuddyRewardBinding: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding = null
        activityStudyBuddyRewardBinding.progressBar.setListener(null)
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
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
    fun playProgressCompletedAudio(): Unit {
        val create: MediaPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer = create
        if (create != null) {
        create.start()
    }
    fun displayResultGroups(groups: List<StudyBuddyResultGroup>): Unit {
        val activityStudyBuddyRewardBinding: ActivityStudyBuddyRewardBinding = binding
        if (activityStudyBuddyRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyRewardBinding = null
        activityStudyBuddyRewardBinding.recyclerView.setAdapter(StudyBuddyResultGroupAdapter(groups))
    }
    fun displayPaywall(): Unit {
        val studyBuddyRewardRouterInput: StudyBuddyRewardRouterInput = router
        if (studyBuddyRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRewardRouterInput = null
        studyBuddyRewardRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val studyBuddyRewardRouterInput: StudyBuddyRewardRouterInput = router
        if (studyBuddyRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRewardRouterInput = null
        studyBuddyRewardRouterInput.openWinbackOffer()
    }
    fun displayIssueReportModal(): Unit {
        val studyBuddyRewardRouterInput: StudyBuddyRewardRouterInput = router
        if (studyBuddyRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRewardRouterInput = null
        studyBuddyRewardRouterInput.openIssueReportModal()
    }
    fun displayFeedbackModal(): Unit {
        Handler(getMainLooper()).postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        StudyBuddyRewardActivity.displayFeedbackModal$lambda$0(StudyBuddyRewardActivity.this)
        }, 500L)
    }
    private var studyBuddyRewardRouterInput: StudyBuddyRewardRouterInput
}
