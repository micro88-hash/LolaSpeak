package com.lolaspeak.lolaspeak.modules.main.activity

import android.R
import android.content.BroadcastReceiver
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.result.ActivityResultCaller
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.components.CustomTabLayout
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityMainBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewPager2ExtKt
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
import com.lolaspeak.lolaspeak.modules.main.MainConfigurator
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.main.components.GiftForYouModal
import com.lolaspeak.lolaspeak.modules.main.interactor.MainInteractorInput
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.modules.main.router.MainRouterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragmentInput
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
import java.io.Serializable
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function4
class MainActivity : LocalizedActivity implements MainActivityInput {
    private var k: ,
    private val OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA: String
    private val OPEN_JOURNEY_TAB_EXTRA: String
    private val OPEN_WORDS_TO_LEARN_EXTRA: String
    private var binding: ActivityMainBinding
    private var fadeIn: Animation
    private var fadeOut: Animation
    private var interactor: MainInteractorInput
    private var pagerAdapter: FragmentStateAdapter
    private var router: MainRouterInput
    private val paywallBadgeTimer: CountDownTimerHelper
    private val broadcastReceiver: BroadcastReceiver
    fun openWatch(): Unit {
        val mainInteractorInput: MainInteractorInput = interactor
        if (mainInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        mainInteractorInput = null
        mainInteractorInput.requestNavigationState(TabItemState.WATCH)
        for (ActivityResultCaller activityResultCaller : getSupportFragmentManager().getFragments()) {
        if (activityResultCaller instanceof WatchFragmentInput) {
        ((WatchFragmentInput) activityResultCaller).scrollToTop()
        return
    }
    fun openWordsToLearn(): Unit {
        val mainInteractorInput: MainInteractorInput = interactor
        if (mainInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        mainInteractorInput = null
        mainInteractorInput.requestNavigationState(TabItemState.WORDS)
        for (ActivityResultCaller activityResultCaller : getSupportFragmentManager().getFragments()) {
        if (activityResultCaller instanceof WordsFragmentInput) {
        ((WordsFragmentInput) activityResultCaller).displayWordsToLearn(true)
        return
    }
    fun displayTabs(): Unit {
        val activityMainBinding: ActivityMainBinding = binding
        if (activityMainBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMainBinding = null
        activityMainBinding.container.post(Runnable() {             override // java.lang.Runnable
        void run() {
        MainActivity.displayTabs$lambda$0(MainActivity.this)
        })
    }
    fun ScreenSlidePagerAdapter(fa: FragmentActivity): public {
        super(fa)
    }
    fun createFragment(position: Int): Fragment {
        if (position == 0) {
        return JourneyFragment()
        if (position == 1) {
        return SpeakFragment()
        if (position == 2) {
        return WordsFragment()
        if (position == 3) {
        return GrammarFragment()
        return WatchFragment()
    }
}
