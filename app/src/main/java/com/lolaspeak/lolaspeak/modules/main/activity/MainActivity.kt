package com.lolaspeak.lolaspeak.modules.main.activity

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.networking.ApiTraceInterceptor
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityMainBinding
import com.lolaspeak.lolaspeak.extensions.currentView
import com.lolaspeak.lolaspeak.extensions.openGooglePlayAppDetails
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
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

class MainActivity : LocalizedActivity(), MainActivityInput {

    private lateinit var interactor: MainInteractorInput
    private lateinit var router: MainRouterInput
    private lateinit var binding: ActivityMainBinding
    private lateinit var pagerAdapter: FragmentStateAdapter
    private lateinit var fadeIn: Animation
    private lateinit var fadeOut: Animation

    private val paywallBadgeTimer = CountDownTimerHelper()

    private val broadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action != StreakAwardActivity.STREAK_AWARD_CONTINUE_ACTION) return
            val type = intent.getSerializableExtra(StreakAwardActivity.STREAK_AWARD_TYPE) as? StreaksReachedGoalType
            if (type == StreaksReachedGoalType.VIDEOS) {
                openWatch()
            } else {
                interactor.requestProfileStreak()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        MainConfigurator.configure(this)
        configureView()
        interactor.initialize()
        trackAppNotificationEvent(intent)

        // Dev START / Stop buttons (API capture): only when the app talks to the server,
        // hidden in the simulated offline mode (ApiTraceInterceptor.SIMULATE_OFFLINE, debug builds).
        val online = !(BuildConfig.DEBUG && ApiTraceInterceptor.SIMULATE_OFFLINE)
        binding.actionStart.isVisible = online
        binding.actionStop.isVisible = online
        binding.actionStart.setOnClickListener { interactor.actionStart() }
        binding.actionStop.setOnClickListener { interactor.actionStop() }
    }

    fun configure(interactor: MainInteractorInput, router: MainRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
        fadeOut.duration = 150L
        fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        fadeIn.duration = 150L

        binding.container.offscreenPageLimit = 4
        binding.container.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (!binding.loader.isVisible) {
                    binding.container.performHapticFeedback()
                }
                binding.bottomNavigation.selectTab(position, animate = false, withListener = false)
                InnerNotificationBanner.close()
                interactor.requestPaywallUpdate()
            }
        })

        binding.successScreen.setOnStartButtonClickListener {
            interactor.successScreenVideoFinished()
        }
        binding.successScreen.setOnVideoCompletionListener {
            interactor.successScreenVideoFinished()
        }

        binding.bottomNavigation.setOnTabSelectedListener { position, _ ->
            interactor.requestNavigationState(TabItemState.getByPosition(position))
        }
        binding.bottomNavigation.setOnSelectedTabClickListener { position, _ ->
            interactor.requestNavigationState(TabItemState.getByPosition(position))
        }

        val filter = IntentFilter(StreakAwardActivity.STREAK_AWARD_CONTINUE_ACTION)
        LocalBroadcastManager.getInstance(this).registerReceiver(broadcastReceiver, filter)

        supportFragmentManager.setFragmentResultListener(GiftForYouModal.CONTINUE_RESULT_KEY, this) { _, bundle ->
            val source = bundle.getSerializable(GiftForYouModal.ACTIVITY_SOURCE_PARAM) as? Source
                ?: Source.UNKNOWN
            interactor.requestPaywall(source)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        trackAppNotificationEvent(intent)
        val data = intent.data
        val openJourneyTab = intent.getBooleanExtra(OPEN_JOURNEY_TAB_EXTRA, false)
        val openWordsToLearn = intent.getBooleanExtra(OPEN_WORDS_TO_LEARN_EXTRA, false)

        when {
            data != null -> {
                binding.loader.isVisible = true
                displayLoaderTitle("", true)
                displayLoaderMessage("")
                interactor.requestNavigationState(TabItemState.JOURNEY)
                binding.container.postDelayed({
                    binding.container.adapter = null
                    interactor.requestAuthorizeByEmailLink(data)
                }, 300L)
            }
            openWordsToLearn -> {
                interactor.requestWordsToLearn()
                interactor.trackWidgetAppOpenedEvent(WidgetAppOpenedSource.PRACTICE)
            }
            openJourneyTab -> {
                interactor.requestNavigationState(TabItemState.JOURNEY)
                interactor.trackWidgetAppOpenedEvent(WidgetAppOpenedSource.STREAK)
            }
            else -> interactor.checkOnboardingOnNewIntent()
        }
    }

    override fun onResume() {
        super.onResume()
        interactor.requestPaywallUpdate()
        interactor.requestDailyWidgetUpdate()
    }

    override fun onPause() {
        super.onPause()
        paywallBadgeTimer.stop()
    }

    private fun trackAppNotificationEvent(intent: Intent?) {
        val extras = intent?.extras ?: return
        val text = extras.getString(ScheduledNotificationHelper.NOTIFICATION_TEXT_EXTRA, "")
        if (TextUtils.isEmpty(text)) return
        interactor.trackApplicationOpenedFromNotificationEvent(text)
    }

    private fun openWatch() {
        interactor.requestNavigationState(TabItemState.WATCH)
        supportFragmentManager.fragments.filterIsInstance<WatchFragmentInput>().firstOrNull()?.scrollToTop()
    }

    private fun openWordsToLearn() {
        interactor.requestNavigationState(TabItemState.WORDS)
        supportFragmentManager.fragments.filterIsInstance<WordsFragmentInput>().firstOrNull()
            ?.displayWordsToLearn(true)
    }

    override fun displayTabs() {
        binding.container.post {
            pagerAdapter = ScreenSlidePagerAdapter(this)
            binding.container.adapter = pagerAdapter
            binding.container.setCurrentItem(0, false)
        }
    }

    override fun displayNavigationState(state: TabItemState) {
        binding.container.post {
            val position = when (state) {
                TabItemState.JOURNEY -> 0
                TabItemState.SPEAK -> 1
                TabItemState.WORDS -> 2
                TabItemState.GRAMMAR -> 3
                TabItemState.WATCH -> 4
            }
            if (position == binding.container.currentItem) {
                if (position == 0) {
                    supportFragmentManager.fragments.filterIsInstance<JourneyFragmentInput>()
                        .firstOrNull()?.displayCurrentPosition()
                }
                return@post
            }
            binding.container.currentView?.startAnimation(fadeOut)
            binding.container.setCurrentItem(position, false)
            binding.container.currentView?.startAnimation(fadeIn)
        }
    }

    override fun displayAuthorizedWithLink(email: String) {
        Handler(Looper.getMainLooper()).postDelayed({
            Toast.makeText(this, getString(R.string.screen_setting_auth_success), Toast.LENGTH_LONG).show()
        }, 100L)
    }

    override fun displayFirstLaunchLanguage() {
        router.openFirstLaunchLanguage()
    }

    override fun displayGetStartedActivity() {
        router.openGetStartedActivity()
    }

    override fun displayShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int) {
        router.openShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }

    override fun displayOnboardingActivity() {
        Handler(Looper.getMainLooper()).postDelayed({
            router.openOnboardingActivity()
        }, 100L)
    }

    override fun displayFirstLaunchActivity() {
        Handler(Looper.getMainLooper()).postDelayed({
            router.openFirstLaunchActivity()
        }, 100L)
    }

    override fun showLoader() {
        binding.loader.isVisible = true
    }

    override fun hideLoader() {
        binding.loader.isVisible = false
        interactor.stopLoaderAnimation()
    }

    override fun displayPaywall(source: Source) {
        router.openPaywall(source)
    }

    override fun displayWinbackOffer(source: Source, isFirstOffer: Boolean) {
        router.openWinbackOffer(source, isFirstOffer)
    }

    override fun showMinimalVersionAlert() {
        val dialog = AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_start_update_fixed_critical_title)
            .setMessage(R.string.screen_start_update_fixed_critical_message)
            .setCancelable(false)
            .setPositiveButton(R.string.screen_start_update_button_update) { _, _ -> }
            .create()
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            interactor.requestUpdate()
        }
    }

    override fun showNewestVersionAlert() {
        val dialog = AlertDialog.Builder(this, R.style.Dialog)
            .setTitle(R.string.screen_start_update_new_version_title)
            .setMessage(R.string.screen_start_update_fixed_critical_message)
            .setCancelable(false)
            .setPositiveButton(R.string.screen_start_update_button_update) { _, _ -> }
            .setNegativeButton(R.string.screen_start_update_button_not_now) { _, _ ->
                interactor.requestContinueWithoutUpdate()
            }
            .create()
        dialog.show()
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            interactor.requestUpdate()
        }
    }

    override fun openGooglePlayUpdatePage() {
        openGooglePlayAppDetails()
    }

    override fun displayLoaderTitle(title: String, showProgress: Boolean) {
        binding.loaderTitle.text = title
        binding.loaderProgress.isVisible = showProgress
    }

    override fun displayLoaderMessage(message: String) {
        if (message.isEmpty()) {
            binding.loaderMessage.animate().cancel()
            binding.loaderMessage.text = message
            return
        }
        binding.loaderMessage.animate()
            .alpha(0f)
            .setDuration(200L)
            .withLayer()
            .withEndAction {
                binding.loaderMessage.text = message
                binding.loaderMessage.animate().alpha(1f).setDuration(200L).withLayer().start()
            }
            .start()
    }

    override fun hidePaywallBadge() {
        paywallBadgeTimer.stop()
        supportFragmentManager.fragments.filterIsInstance<BadgesAwareComponent>().forEach {
            it.hidePaywallBadge()
        }
    }

    override fun showPaywallBadge(
        currentPaywallType: PaywallType,
        trialAvailable: Boolean,
        expirationMillis: Long,
        discount: Int
    ) {
        if (expirationMillis != 0L) {
            paywallBadgeTimer.setOnFinishListener {
                interactor.paywallBadgeTimeExpired()
            }
            paywallBadgeTimer.setOnTickListener { hours, minutes, seconds, showSeconds ->
                supportFragmentManager.fragments.filterIsInstance<BadgesAwareComponent>().forEach {
                    it.updatePaywallBadgeTimer(hours, minutes, seconds, showSeconds)
                }
            }
            paywallBadgeTimer.start(expirationMillis - System.currentTimeMillis(), 1_800_000L)
        } else {
            paywallBadgeTimer.stop()
        }
        supportFragmentManager.fragments.filterIsInstance<BadgesAwareComponent>().forEach {
            it.showPaywallBadge(currentPaywallType, trialAvailable, expirationMillis, discount)
        }
    }

    override fun hideGiftBadge() {
        supportFragmentManager.fragments.filterIsInstance<BadgesAwareComponent>().forEach {
            it.hideGiftBadge()
        }
    }

    override fun showGiftBadge(image: String, text: String) {
        supportFragmentManager.fragments.filterIsInstance<BadgesAwareComponent>().forEach {
            it.showGiftBadge(image, text)
        }
    }

    override fun paywallRequestedFromChildFragment(source: Source) {
        interactor.requestPaywall(source)
    }

    override fun displayGiftForYouModal(source: Source) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openGiftForYouModal(source)
        }
    }

    override fun giftPurchaseRequestedFromChildFragment() {
        hideGiftBadge()
        router.openGiftPurchaseScreen()
    }

    override fun firstLoadStarted() {
        interactor.firstLoadStarted()
    }

    override fun firstLoadCompleted() {
        interactor.firstLoadCompleted()
    }

    override fun displayProfileStreak() {
        router.openProfileStreak()
    }

    override fun displayMainActivityRestart() {
        router.restartMainActivity()
    }

    override fun displayWordsToLearn() {
        openWordsToLearn()
    }

    override fun displayDailyWidgetUpdate() {
        DailyWordsWidget.redrawWidgets(this)
    }

    override fun displaySuccessScreen(successVideoUrl: String) {
        binding.successScreen.showSuccessScreen(successVideoUrl)
    }

    private class ScreenSlidePagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {
        override fun getItemCount(): Int = 5

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> JourneyFragment()
                1 -> SpeakFragment()
                2 -> WordsFragment()
                3 -> GrammarFragment()
                4 -> WatchFragment()
                else -> WatchFragment()
            }
        }
    }

    companion object {
        const val OPENED_FROM_LOGOUT_EXTRA = "OPENED_FROM_LOGOUT_EXTRA"
        const val OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA = "OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA"
        const val OPEN_JOURNEY_TAB_EXTRA = "OPEN_JOURNEY_TAB_EXTRA"
        const val OPEN_WORDS_TO_LEARN_EXTRA = "OPEN_WORDS_TO_LEARN_EXTRA"
    }
}
