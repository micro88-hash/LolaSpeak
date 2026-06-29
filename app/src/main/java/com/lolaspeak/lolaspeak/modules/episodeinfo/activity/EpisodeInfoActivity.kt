package com.lolaspeak.lolaspeak.modules.episodeinfo.activity

import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodeInfoBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.EpisodeInfoConfigurator
import com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter
import com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.List
class EpisodeInfoActivity {
    private var k: ,
    private val EPISODE_ID_EXTRA: String
    private var adapter: EpisodeInfoViewAdapter
    private var binding: ActivityEpisodeInfoBinding
    private var interactor: EpisodeInfoInteractorInput
    private var router: EpisodeInfoRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityEpisodeInfoBinding = ActivityEpisodeInfoBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        configureView()
        EpisodeInfoConfigurator.INSTANCE.configure(this)
    }
    fun onResume(): Unit {
        super.onResume()
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onResume()
    }
    fun configure(interactor: EpisodeInfoInteractorInput, router: EpisodeInfoRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityEpisodeInfoBinding: ActivityEpisodeInfoBinding = binding
        val activityEpisodeInfoBinding2: ActivityEpisodeInfoBinding = null
        if (activityEpisodeInfoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityEpisodeInfoBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = EpisodeInfoActivity.configureView$lambda$0(EpisodeInfoActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityEpisodeInfoBinding3: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityEpisodeInfoBinding2 = activityEpisodeInfoBinding3
        activityEpisodeInfoBinding2.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EpisodeInfoActivity.configureView$lambda$1(EpisodeInfoActivity.this, view)
        })
    }
    private var insets2: Insets
    private var activityEpisodeInfoBinding: ActivityEpisodeInfoBinding
    private var activityEpisodeInfoBinding2: ActivityEpisodeInfoBinding
    private var contentContainer: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var activityEpisodeInfoBinding3: ActivityEpisodeInfoBinding
    private var recyclerView: RecyclerView
    private var recyclerView2: RecyclerView
    private var insets: return
    private var episodeInfoInteractorInput: EpisodeInfoInteractorInput
    fun displayButtons(title: String, list: List<EpisodeInfoItem>): Unit {
        val activityEpisodeInfoBinding: ActivityEpisodeInfoBinding = binding
        val activityEpisodeInfoBinding2: ActivityEpisodeInfoBinding = null
        if (activityEpisodeInfoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding = null
        activityEpisodeInfoBinding.titleLabel.setText(title)
        val activityEpisodeInfoBinding3: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding3 = null
        activityEpisodeInfoBinding3.loader.setVisibility(8)
        val episodeInfoViewAdapter: EpisodeInfoViewAdapter = adapter
        if (episodeInfoViewAdapter == null) {
        adapter = EpisodeInfoViewAdapter(list, this)
        val activityEpisodeInfoBinding4: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding4 = null
        activityEpisodeInfoBinding4.recyclerView.setLayoutManager(LinearLayoutManager(this))
        val activityEpisodeInfoBinding5: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityEpisodeInfoBinding2 = activityEpisodeInfoBinding5
        activityEpisodeInfoBinding2.recyclerView.setAdapter(adapter)
        return
        Intrinsics.checkNotNull(episodeInfoViewAdapter)
        episodeInfoViewAdapter.update(list)
    }
    fun displayPractice(episodeId: Int, source: Source): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openPractice(episodeId, source)
    }
    fun displayTips(episodeId: Int): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openTips(episodeId)
    }
    fun displayOscar(episodeId: Int): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openOscar(episodeId)
    }
    fun displayLoader(): Unit {
        val activityEpisodeInfoBinding: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding = null
        activityEpisodeInfoBinding.loader.setVisibility(0)
    }
    fun displayReview(episode: EpisodeInfoData): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openReview(episode)
    }
    fun displayPronunciation(episodeId: Int): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openPronunciation(episodeId)
    }
    fun displayAchievement(item: AchievementItem): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openAchievement(item)
    }
    fun displayFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openFeedbackModal(dialogKind, episodeId, courseId)
    }
    fun closeActivity(): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.close()
    }
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val episodeInfoRouterInput: EpisodeInfoRouterInput = router
        if (episodeInfoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        episodeInfoRouterInput = null
        episodeInfoRouterInput.openStreakDayCompleted(streakProgress)
    }
    fun onPracticeRequested(): Unit {
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onPracticeRequested()
    }
    fun onOscarRequested(): Unit {
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onOscarRequested()
    }
    fun onTipsRequested(): Unit {
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onTipsRequested()
    }
    fun onPronunciationRequested(): Unit {
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onPronunciationRequested()
    }
    fun onRecordingRequested(): Unit {
        val episodeInfoInteractorInput: EpisodeInfoInteractorInput = interactor
        if (episodeInfoInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        episodeInfoInteractorInput = null
        episodeInfoInteractorInput.onRecordingRequested()
    }
    fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        val activityEpisodeInfoBinding: ActivityEpisodeInfoBinding = binding
        if (activityEpisodeInfoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEpisodeInfoBinding = null
        val loader: FrameLayout = activityEpisodeInfoBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        if (loader.getVisibility() == 8) {
        return super.dispatchTouchEvent(ev)
        return false
    }
}
