package com.lolaspeak.lolaspeak.modules.leaderboard.activity

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboard.LeaderboardConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent
import com.lolaspeak.lolaspeak.modules.leaderboard.interactor.LeaderboardInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.router.LeaderboardRouterInput
import io.sentry.rrweb.RRWebSpanEvent
import java.util.List
class LeaderboardActivity : LocalizedActivity implements LeaderboardActivityInput {
    private var xi: ,
    private var interactor: LeaderboardInteractorInput
    private var router: LeaderboardRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityLeaderboardBinding = ActivityLeaderboardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        LeaderboardConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: LeaderboardInteractorInput, router: LeaderboardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityLeaderboardBinding: ActivityLeaderboardBinding = binding
        val activityLeaderboardBinding2: ActivityLeaderboardBinding = null
        if (activityLeaderboardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityLeaderboardBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = LeaderboardActivity.configureView$lambda$0(LeaderboardActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityLeaderboardBinding3: ActivityLeaderboardBinding = binding
        if (activityLeaderboardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardBinding3 = null
        activityLeaderboardBinding3.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardActivity.configureView$lambda$1(LeaderboardActivity.this, view)
        })
        val activityLeaderboardBinding4: ActivityLeaderboardBinding = binding
        if (activityLeaderboardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardBinding4 = null
        activityLeaderboardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityLeaderboardBinding5: ActivityLeaderboardBinding = binding
        if (activityLeaderboardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLeaderboardBinding2 = activityLeaderboardBinding5
        activityLeaderboardBinding2.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardActivity.configureView$lambda$2(LeaderboardActivity.this, view)
        })
    }
    private var insets2: Insets
    private var activityLeaderboardBinding: ActivityLeaderboardBinding
    private var activityLeaderboardBinding2: ActivityLeaderboardBinding
    private var leaderboardComponent: LeaderboardComponent
    private var leaderboardComponent2: LeaderboardComponent
    private var activityLeaderboardBinding3: ActivityLeaderboardBinding
    private var activityLeaderboardBinding4: ActivityLeaderboardBinding
    private var insets: return
    private var leaderboardInteractorInput: LeaderboardInteractorInput
    private var leaderboardInteractorInput: LeaderboardInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val leaderboardInteractorInput: LeaderboardInteractorInput = interactor
        if (leaderboardInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        leaderboardInteractorInput = null
        leaderboardInteractorInput.initialize()
    }
    fun close(): Unit {
        val leaderboardRouterInput: LeaderboardRouterInput = router
        if (leaderboardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        leaderboardRouterInput = null
        leaderboardRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityLeaderboardBinding: ActivityLeaderboardBinding = binding
        if (activityLeaderboardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardBinding = null
        val loader: FrameLayout = activityLeaderboardBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayLeaderboard(endTimestamp: Long, leagues: List<LeaderboardLeagueItem>, users: List<LeaderboardUserItem>): Unit {
        val activityLeaderboardBinding: ActivityLeaderboardBinding = binding
        if (activityLeaderboardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardBinding = null
        activityLeaderboardBinding.leaderboardComponent.setData(endTimestamp, leagues, users)
    }
}
