package com.lolaspeak.lolaspeak.modules.firstlaunch.activity

import android.content.Intent
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.ViewGroupKt
import androidx.core.view.WindowInsetsCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityFirstLaunchBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.firstlaunch.FirstLaunchConfigurator
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.tips.TipData
import com.lolaspeak.lolaspeak.notifications.NotificationHelper
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper
import io.sentry.protocol.User
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FirstLaunchActivity : LocalizedActivity implements FirstLaunchActivityInput {
    private var k: ,
    private var interactor: FirstLaunchInteractorInput
    private val languageTestResultLauncher: ActivityResultLauncher<Intent>
    private var router: FirstLaunchRouterInput
    private val tipsResultLauncher: ActivityResultLauncher<Intent>
    fun FirstLaunchActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        FirstLaunchActivity.tipsResultLauncher$lambda$0(FirstLaunchActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        tipsResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        FirstLaunchActivity.languageTestResultLauncher$lambda$0(FirstLaunchActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        languageTestResultLauncher = registerForActivityResult2
    }
    private var i: Int
    private var data: Intent
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var data: Intent
    private var booleanExtra: Boolean
    private var firstLaunchInteractorInput2: FirstLaunchInteractorInput
    private var firstLaunchInteractorInput3: FirstLaunchInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFirstLaunchBinding = ActivityFirstLaunchBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val firstLaunchInteractorInput: FirstLaunchInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        configureView()
        FirstLaunchConfigurator.INSTANCE.configure(this)
        val firstLaunchInteractorInput2: FirstLaunchInteractorInput = interactor
        if (firstLaunchInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        firstLaunchInteractorInput = firstLaunchInteractorInput2
        firstLaunchInteractorInput.initialize()
    }
    fun configureView(): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.framesContainer.setOffscreenPageLimit(1)
        activityFirstLaunchBinding.framesContainer.setUserInputEnabled(false)
        activityFirstLaunchBinding.framesContainer.registerOnPageChangeCallback(ViewPager2.OnPageChangeCallback() {             override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        void onPageSelected(int position) {
        FirstLaunchInteractorInput firstLaunchInteractorInput
        super.onPageSelected(position)
        firstLaunchInteractorInput = FirstLaunchActivity.interactor
        if (firstLaunchInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        firstLaunchInteractorInput = null
        firstLaunchInteractorInput.onPageSelected(position)
        })
        val firstLaunchActivity: FirstLaunchActivity = this
        activityFirstLaunchBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null))
        activityFirstLaunchBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FirstLaunchActivity.configureView$lambda$0$0(ActivityFirstLaunchBinding.this, this, view)
        })
        activityFirstLaunchBinding.skipTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FirstLaunchActivity.configureView$lambda$0$1(ActivityFirstLaunchBinding.this, this, view)
        })
        activityFirstLaunchBinding.prevButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FirstLaunchActivity.configureView$lambda$0$2(ActivityFirstLaunchBinding.this, this, view)
        })
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null)
        activityFirstLaunchBinding.progressBar.setNormalBackground(segmentedProgressNormal$default)
        activityFirstLaunchBinding.progressBar.setCurrentBackground(segmentedProgressCurrent$default)
        activityFirstLaunchBinding.progressBar.setPassedBackground(segmentedProgressCurrent$default)
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$1
        configureView$lambda$1 = FirstLaunchActivity.configureView$lambda$1(FirstLaunchActivity.this, view, windowInsetsCompat)
        return configureView$lambda$1
        })
        setupBackPressedHandler()
    }
    private var continueButton: Button
    private var continueButton2: Button
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var skipTextView: TextView
    private var skipTextView2: TextView
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var prevButton: ImageButton
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var activityFirstLaunchBinding: ActivityFirstLaunchBinding
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var dip2px: Int
    private var buttonsContainer: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var buttonsContainer2: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var firstLaunchInteractorInput2: FirstLaunchInteractorInput
    private var insets: return
    fun setupBackPressedHandler(): Unit {
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {             {
        super(true)
        override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        FirstLaunchInteractorInput firstLaunchInteractorInput
        firstLaunchInteractorInput = FirstLaunchActivity.interactor
        if (firstLaunchInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        firstLaunchInteractorInput = null
        firstLaunchInteractorInput.prevStep()
        })
    }
    fun configure(interactor: FirstLaunchInteractorInput, router: FirstLaunchRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun displayPager(pages: List<FirstLaunchPageItem>): Unit {
        val firstLaunchPageAdapter: FirstLaunchPageAdapter = FirstLaunchPageAdapter(pages, Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit displayPager$lambda$0
        displayPager$lambda$0 = FirstLaunchActivity.displayPager$lambda$0(FirstLaunchActivity.this, (FirstLaunchPageType) obj, (List) obj2)
        return displayPager$lambda$0
        }, Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit displayPager$lambda$1
        displayPager$lambda$1 = FirstLaunchActivity.displayPager$lambda$1(FirstLaunchActivity.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue())
        return displayPager$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayPager$lambda$2
        displayPager$lambda$2 = FirstLaunchActivity.displayPager$lambda$2(FirstLaunchActivity.this, (String) obj)
        return displayPager$lambda$2
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPager$lambda$3
        displayPager$lambda$3 = FirstLaunchActivity.displayPager$lambda$3(FirstLaunchActivity.this)
        return displayPager$lambda$3
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayPager$lambda$4
        displayPager$lambda$4 = FirstLaunchActivity.displayPager$lambda$4(FirstLaunchActivity.this)
        return displayPager$lambda$4
        })
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        val activityFirstLaunchBinding2: ActivityFirstLaunchBinding = null
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.framesContainer.setAdapter(firstLaunchPageAdapter)
        val activityFirstLaunchBinding3: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding3 = null
        val progressBar: SegmentedProgressBar = activityFirstLaunchBinding3.progressBar
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar")
        SegmentedProgressBar.initialize$default(progressBar, pages.size() - 1, 0, 2, null)
        updateTopProgress(0)
        val activityFirstLaunchBinding4: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFirstLaunchBinding2 = activityFirstLaunchBinding4
        activityFirstLaunchBinding2.loader.setVisibility(8)
    }
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    private var activityFirstLaunchBinding: ActivityFirstLaunchBinding
    private var continueButton: Button
    fun displayScreen(step: Int): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.framesContainer.setCurrentItem(step)
        updateTopProgress(step)
    }
    fun updateTopProgress(step: Int): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.progressBar.setProgress(step + 1)
    }
    fun requestNotification(): Unit {
        NotificationHelper.INSTANCE.requestPermission(this, false, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit requestNotification$lambda$0
        requestNotification$lambda$0 = FirstLaunchActivity.requestNotification$lambda$0(FirstLaunchActivity.this, ((Boolean) obj).booleanValue())
        return requestNotification$lambda$0
        })
    }
    private var firstLaunchActivity2: FirstLaunchActivity
    private var firstLaunchInteractorInput: FirstLaunchInteractorInput
    fun displayHowDidYouFindStep(): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        val continueButton: Button = activityFirstLaunchBinding.continueButton
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton")
        ViewExtKt.hideKeyboard(continueButton)
    }
    fun displayPersonalizingStep(position: Int, topics: List<Topic>): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.continueButton.setVisibility(8)
        val activityFirstLaunchBinding2: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding2 = null
        activityFirstLaunchBinding2.progressBar.setVisibility(8)
        val it: Iterator<T> = topics.iterator()
        while (it.hasNext()) {
        DownloadImageTask.INSTANCE.preload(this, ((Topic) it.next()).getCoverImage())
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchPersonalizationViewHolder: FirstLaunchPersonalizationViewHolder = viewHolder instanceof FirstLaunchPersonalizationViewHolder ? (FirstLaunchPersonalizationViewHolder) viewHolder : null
        if (firstLaunchPersonalizationViewHolder != null) {
        firstLaunchPersonalizationViewHolder.startPersonalizing(topics)
        Handler(Looper.getMainLooper()).postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchActivity.displayPersonalizingStep$lambda$1(FirstLaunchActivity.this)
        }, 1000L)
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit unit
        unit = Unit
        return unit
    }
    fun displayNameStep(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchNameViewHolder: FirstLaunchNameViewHolder = viewHolder instanceof FirstLaunchNameViewHolder ? (FirstLaunchNameViewHolder) viewHolder : null
        if (firstLaunchNameViewHolder != null) {
        firstLaunchNameViewHolder.initialize()
    }
    fun displayWelcomeAboardHeader(position: Int, name: String): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchWelcomeAboardViewHolder: FirstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null
        if (firstLaunchWelcomeAboardViewHolder != null) {
        firstLaunchWelcomeAboardViewHolder.updateWelcomeText(name)
    }
    fun displayWelcomeVideoPlay(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchWelcomeAboardViewHolder: FirstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null
        if (firstLaunchWelcomeAboardViewHolder != null) {
        firstLaunchWelcomeAboardViewHolder.playVideo()
    }
    fun displayWelcomeVideoPause(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchWelcomeAboardViewHolder: FirstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null
        if (firstLaunchWelcomeAboardViewHolder != null) {
        firstLaunchWelcomeAboardViewHolder.pauseVideo()
    }
    fun displayGoodHandsStep(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchGoodHandsViewHolder: FirstLaunchGoodHandsViewHolder = viewHolder instanceof FirstLaunchGoodHandsViewHolder ? (FirstLaunchGoodHandsViewHolder) viewHolder : null
        if (firstLaunchGoodHandsViewHolder != null) {
        firstLaunchGoodHandsViewHolder.startPlayback()
    }
    fun displayGoodHandsVideoPause(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchGoodHandsViewHolder: FirstLaunchGoodHandsViewHolder = viewHolder instanceof FirstLaunchGoodHandsViewHolder ? (FirstLaunchGoodHandsViewHolder) viewHolder : null
        if (firstLaunchGoodHandsViewHolder != null) {
        firstLaunchGoodHandsViewHolder.pausePlayback()
    }
    fun displayGoodCompanyStep(position: Int): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchGoodCompanyViewHolder: FirstLaunchGoodCompanyViewHolder = viewHolder instanceof FirstLaunchGoodCompanyViewHolder ? (FirstLaunchGoodCompanyViewHolder) viewHolder : null
        if (firstLaunchGoodCompanyViewHolder != null) {
        firstLaunchGoodCompanyViewHolder.playAnimation()
    }
    fun displaySummaryStep(position: Int, username: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchSummaryViewHolder: FirstLaunchSummaryViewHolder = viewHolder instanceof FirstLaunchSummaryViewHolder ? (FirstLaunchSummaryViewHolder) viewHolder : null
        if (firstLaunchSummaryViewHolder != null) {
        firstLaunchSummaryViewHolder.setSummaryData(username, englishLevel, practiceGoal, currentLanguage, currentLanguageName, struggleItems, whysItems, topicItems, howsItems)
    }
    fun getViewHolder(position: Int): FirstLaunchPageViewHolder {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        val framesContainer: ViewPager2 = activityFirstLaunchBinding.framesContainer
        Intrinsics.checkNotNullExpressionValue(framesContainer, "framesContainer")
        val view: View = ViewGroupKt.get(framesContainer, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof FirstLaunchPageAdapter.FirstLaunchPageViewHolder) {
        return (FirstLaunchPageAdapter.FirstLaunchPageViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun displayContinueButtonAsStart(showStartText: Boolean): Unit {
        int i
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        val button: Button = activityFirstLaunchBinding.continueButton
        if (showStartText) {
        i = R.string.personalizing_button_start
        } else {
        i = R.string.screen_practice_guide_control_next
        button.setText(i)
    }
    fun displayContinueButtonEnabled(enabled: Boolean): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        activityFirstLaunchBinding.continueButton.setEnabled(enabled)
    }
    fun displaySkipButtonVisible(visible: Boolean): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        val skipTextView: TextView = activityFirstLaunchBinding.skipTextView
        Intrinsics.checkNotNullExpressionValue(skipTextView, "skipTextView")
        skipTextView.setVisibility(visible ? 0 : 8)
    }
    fun displayBackButtonVisible(visible: Boolean): Unit {
        val activityFirstLaunchBinding: ActivityFirstLaunchBinding = binding
        if (activityFirstLaunchBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFirstLaunchBinding = null
        val prevButton: ImageButton = activityFirstLaunchBinding.prevButton
        Intrinsics.checkNotNullExpressionValue(prevButton, "prevButton")
        prevButton.setVisibility(visible ? 0 : 8)
    }
    fun displayTips(tips: List<TipData>): Unit {
        val firstLaunchRouterInput: FirstLaunchRouterInput = router
        if (firstLaunchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        firstLaunchRouterInput = null
        firstLaunchRouterInput.openTips(tipsResultLauncher, tips)
    }
    fun displayLanguageTest(showExtendedTest: Boolean): Unit {
        val firstLaunchRouterInput: FirstLaunchRouterInput = router
        if (firstLaunchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        firstLaunchRouterInput = null
        firstLaunchRouterInput.openLanguageTest(languageTestResultLauncher, showExtendedTest)
    }
    fun displayEstimatedResults(practiceGoal: PracticeGoal, engagementRate: Float, ageTitle: String, howId: Integer, userLevel: String): Unit {
        val firstLaunchRouterInput: FirstLaunchRouterInput = router
        if (firstLaunchRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        firstLaunchRouterInput = null
        firstLaunchRouterInput.openEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel)
    }
    fun displayKeyboardStateChanged(position: Int, visible: Boolean): Unit {
        val viewHolder: FirstLaunchPageViewHolder = getViewHolder(position)
        val firstLaunchNameViewHolder: FirstLaunchNameViewHolder = viewHolder instanceof FirstLaunchNameViewHolder ? (FirstLaunchNameViewHolder) viewHolder : null
        if (firstLaunchNameViewHolder != null) {
        firstLaunchNameViewHolder.onKeyboardStateChanged(visible)
    }
    fun displayEnglishLevelChangedBroadcast(englishLevel: EnglishLevel): Unit {
        val intent: Intent = Intent(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)
        intent.putExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA, englishLevel)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }
}
