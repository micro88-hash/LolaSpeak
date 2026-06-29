package com.lolaspeak.lolaspeak.modules.winbackoffer.activity

import android.graphics.drawable.Drawable
import android.os.Bundle
import android.text.Editable
import android.text.SpannableString
import android.text.TextWatcher
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.media3.extractor.ts.TsExtractor
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.login.widget.ToolTipPopup
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWinbackOfferBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.WinbackOfferConfigurator
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouterInput
import com.revenuecat.purchases.common.Constants
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
import kotlin.text.StringsKt
class WinbackOfferActivity : LocalizedActivity implements WinbackOfferActivityInput {
    private var k: ,
    private val EPISODE_NAME_EXTRA: String
    private val IS_FIRST_OFFER_EXTRA: String
    private var binding: ActivityWinbackOfferBinding
    private var interactor: WinbackOfferInteractorInput
    private val offerTimer: CountDownTimerHelper
    private var reasonAdapter: UserComplaintReasonAdapter
    private var router: WinbackOfferRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWinbackOfferBinding = ActivityWinbackOfferBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val winbackOfferInteractorInput: WinbackOfferInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WinbackOfferConfigurator.INSTANCE.configure(this)
        configureView()
        val winbackOfferInteractorInput2: WinbackOfferInteractorInput = interactor
        if (winbackOfferInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        winbackOfferInteractorInput = winbackOfferInteractorInput2
        winbackOfferInteractorInput.initialize()
    }
    fun configure(interactor: WinbackOfferInteractorInput, router: WinbackOfferRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = null
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = WinbackOfferActivity.configureView$lambda$0$0(ActivityWinbackOfferBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityWinbackOfferBinding.winBackSubscriptionScreen.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WinbackOfferActivity.configureView$lambda$0$1(WinbackOfferActivity.this, view)
        })
        val winbackOfferActivity: WinbackOfferActivity = this
        activityWinbackOfferBinding.winBackStartScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null))
        activityWinbackOfferBinding.winBackStartScreen.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WinbackOfferActivity.configureView$lambda$0$2(WinbackOfferActivity.this, view)
        })
        activityWinbackOfferBinding.winBackFeedbackScreen.reasonsRecyclerView.setLayoutManager(LinearLayoutManager(winbackOfferActivity))
        reasonAdapter = UserComplaintReasonAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$3
        configureView$lambda$0$3 = WinbackOfferActivity.configureView$lambda$0$3(ActivityWinbackOfferBinding.this, this, (UserComplaintReasonItem) obj)
        return configureView$lambda$0$3
        })
        val recyclerView: RecyclerView = activityWinbackOfferBinding.winBackFeedbackScreen.reasonsRecyclerView
        val userComplaintReasonAdapter2: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        } else {
        userComplaintReasonAdapter = userComplaintReasonAdapter2
        recyclerView.setAdapter(userComplaintReasonAdapter)
        activityWinbackOfferBinding.winBackFeedbackScreen.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null))
        val reasonTextInput: EditText = activityWinbackOfferBinding.winBackFeedbackScreen.reasonTextInput
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput")
        reasonTextInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        WinbackOfferInteractorInput winbackOfferInteractorInput
        winbackOfferInteractorInput = WinbackOfferActivity.interactor
        if (winbackOfferInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        winbackOfferInteractorInput = null
        if (text == null) {
        winbackOfferInteractorInput.reasonTextChanged(text.toString())
        })
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null))
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WinbackOfferActivity.configureView$lambda$0$5(ActivityWinbackOfferBinding.this, this, view)
        })
        activityWinbackOfferBinding.winBackSubscriptionScreen.termsConditionsView.setPrivacyPolicyClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = WinbackOfferActivity.configureView$lambda$0$6(WinbackOfferActivity.this)
        return configureView$lambda$0$6
        })
        activityWinbackOfferBinding.winBackSubscriptionScreen.termsConditionsView.setTermsAndConditionsClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = WinbackOfferActivity.configureView$lambda$0$7(WinbackOfferActivity.this)
        return configureView$lambda$0$7
        })
        activityWinbackOfferBinding.winBackSubscriptionScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null))
        activityWinbackOfferBinding.winBackSubscriptionScreen.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WinbackOfferActivity.configureView$lambda$0$8(WinbackOfferActivity.this, view)
        })
        activityWinbackOfferBinding.successScreen.setOnStartButtonClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$9
        configureView$lambda$0$9 = WinbackOfferActivity.configureView$lambda$0$9(WinbackOfferActivity.this)
        return configureView$lambda$0$9
        })
        activityWinbackOfferBinding.successScreen.setOnVideoCompletionListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$10
        configureView$lambda$0$10 = WinbackOfferActivity.configureView$lambda$0$10(WinbackOfferActivity.this)
        return configureView$lambda$0$10
        })
        setupBackPressedHandler()
    }
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var reasonsContainer: NestedScrollView
    private var nestedScrollView: NestedScrollView
    private var root: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        WinbackOfferActivity.configureView$lambda$0$0$0(ActivityWinbackOfferBinding.this)
    }
    private var insets: return
    private var root2: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var insets: return
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput2: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput3: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var reasonsRecyclerView: RecyclerView
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var reasonTextInput: EditText
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    private var winbackOfferInteractorInput: WinbackOfferInteractorInput
    fun setupBackPressedHandler(): Unit {
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {             override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        })
    }
    fun close(): Unit {
        val winbackOfferRouterInput: WinbackOfferRouterInput = router
        if (winbackOfferRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        winbackOfferRouterInput = null
        winbackOfferRouterInput.close()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        offerTimer.stop()
    }
    fun displayFeedbackScreen(): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.viewPager.setCurrentItem(1)
    }
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        userComplaintReasonAdapter = null
        userComplaintReasonAdapter.submitList(reasons)
    }
    fun displayFeedbackNextButtonState(enabled: Boolean): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setEnabled(enabled)
    }
    fun displaySubscriptionScreen(): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.viewPager.setCurrentItem(2)
    }
    fun displayOnlyOffer(): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        val activityWinbackOfferBinding2: ActivityWinbackOfferBinding = null
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.viewPager.removeViewAt(0)
        val activityWinbackOfferBinding3: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWinbackOfferBinding2 = activityWinbackOfferBinding3
        activityWinbackOfferBinding2.viewPager.removeViewAt(0)
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        val loader: LinearLayout = activityWinbackOfferBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayPrivacyPolicy(): Unit {
        val winbackOfferRouterInput: WinbackOfferRouterInput = router
        if (winbackOfferRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        winbackOfferRouterInput = null
        winbackOfferRouterInput.openPrivacyPolicy()
    }
    fun displayTermsAndConditions(): Unit {
        val winbackOfferRouterInput: WinbackOfferRouterInput = router
        if (winbackOfferRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        winbackOfferRouterInput = null
        winbackOfferRouterInput.openTermsAndConditions()
    }
    fun displayDiscountImage(discount: Int): Unit {
        int i
        if (discount >= 70) {
        i = R.drawable.special_offer_70_percent_off
        } else if (discount >= 65) {
        i = R.drawable.special_offer_65_percent_off
        } else if (discount >= 60) {
        i = R.drawable.special_offer_60_percent_off
        } else if (discount >= 55) {
        i = R.drawable.special_offer_55_percent_off
        } else if (discount >= 50) {
        i = R.drawable.special_offer_50_percent_off
        } else if (discount >= 45) {
        i = R.drawable.special_offer_45_percent_off
        } else if (discount >= 40) {
        i = R.drawable.special_offer_40_percent_off
        } else if (discount >= 35) {
        i = R.drawable.special_offer_35_percent_off
        } else if (discount >= 30) {
        i = R.drawable.special_offer_30_percent_off
        } else if (discount >= 27) {
        i = R.drawable.special_offer_27_percent_off
        } else if (discount >= 25) {
        i = R.drawable.special_offer_25_percent_off
        } else if (discount >= 22) {
        i = R.drawable.special_offer_22_percent_off
        } else if (discount >= 20) {
        i = R.drawable.special_offer_20_percent_off
        } else if (discount >= 17) {
        i = R.drawable.special_offer_17_percent_off
        } else if (discount >= 15) {
        i = R.drawable.special_offer_15_percent_off
        } else if (discount >= 12) {
        i = R.drawable.special_offer_12_percent_off
        } else if (discount >= 10) {
        i = R.drawable.special_offer_10_percent_off
        } else if (discount >= 7) {
        i = R.drawable.special_offer_7_percent_off
        } else {
        i = R.drawable.special_offer_5_percent_off
        val drawable: Drawable = AppCompatResources.getDrawable(this, i)
        if (drawable != null) {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.winBackSubscriptionScreen.offerDiscountAnimation.setDrawable(drawable)
    }
    fun displayDiscountImageAnimation(): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.winBackSubscriptionScreen.offerDiscountAnimation.play()
    }
    fun displayFullPrice(price: String): Unit {
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_months, 3, 3)
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.winBackSubscriptionScreen.fullPriceView.setText(getResources().getString(R.string.screen_winback_paywall_cost_label, quantityString, price))
    }
    fun displayPricePerWeek(pricePerWeek: String): Unit {
        val string: String = getResources().getString(R.string.screen_winback_paywall_per_week_label, pricePerWeek)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val spannableString: SpannableString = SpannableString(string)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, pricePerWeek, 0, false, 6, (Object) null)
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(this, R.color.blue_diamond)), indexOf$default, pricePerWeek.length() + indexOf$default, 33)
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.winBackSubscriptionScreen.pricePerWeekView.setText(spannableString2, TextView.BufferType.SPANNABLE)
    }
    fun displayOfferTimer(expiresMillis: Long): Unit {
        offerTimer.setOnTickListener(Function4() {             override // kotlin.jvm.functions.Function4
        Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Unit displayOfferTimer$lambda$0
        displayOfferTimer$lambda$0 = WinbackOfferActivity.displayOfferTimer$lambda$0(WinbackOfferActivity.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue())
        return displayOfferTimer$lambda$0
        })
        offerTimer.start(expiresMillis - System.currentTimeMillis(), 1800000L)
    }
    private var str: String
    private var string: String
    private var spannableString: SpannableString
    private var activityWinbackOfferBinding: ActivityWinbackOfferBinding
    fun displayGratitudeBanner(): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
        val string: String = getString(R.string.screen_winback_gratitude_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val title: Builder = duration.title(string)
        val string2: String = getString(R.string.screen_winback_gratitude_subtitle)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        title.message(string2).show()
    }
    fun displaySuccessScreen(successVideoUrl: String): Unit {
        val activityWinbackOfferBinding: ActivityWinbackOfferBinding = binding
        if (activityWinbackOfferBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWinbackOfferBinding = null
        activityWinbackOfferBinding.successScreen.showSuccessScreen(successVideoUrl)
    }
}
