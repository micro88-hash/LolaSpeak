package com.lolaspeak.lolaspeak.modules.paywall.components

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.io.Serializable
import kotlin.NoWhenBranchMatchedException
import kotlin.TuplesKt
import kotlin.text.StringsKt
class PaywallOptionsModal : EdgeToEdgeBottomSheetDialogFragment {
    private var k: ,
    private val INSTANCE: Companion
    private val IS_SPECIAL_OFFER_PARAM: String
    private val LONG_OFFER_BASE_PRICE_PARAM: String
    private val LONG_OFFER_DURATION_PARAM: String
    private val LONG_OFFER_PRICE_PARAM: String
    private val LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM: String
    private val LONG_OFFER_TRIAL_PERIOD_PARAM: String
    private val LONG_SUBSCRIBE_BUTTON_TEXT: String
    private val OFFER_DURATION_PARAM: String
    private val OFFER_DURATION_RESULT_KEY: String
    private val PRIVACY_RESULT_KEY: String
    private val SHORT_OFFER_DURATION_PARAM: String
    private val SHORT_OFFER_PRICE_PARAM: String
    private val SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM: String
    private val SHORT_OFFER_TRIAL_PERIOD_PARAM: String
    private val TAG: String
    private val TERMS_RESULT_KEY: String
    private var _binding: PaywallOptionsModalBinding
    private var mv: 3,
    private var iArr: Array<Int>
    fun getBinding(): PaywallOptionsModalBinding {
        val paywallOptionsModalBinding: PaywallOptionsModalBinding = _binding
        Intrinsics.checkNotNull(paywallOptionsModalBinding)
        return paywallOptionsModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = PaywallOptionsModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        OfferDuration offerDuration
        int i
        String string
        String string2
        String string3
        String string4
        String string5
        val arguments: Bundle = getArguments()
        val serializable: Serializable = arguments != null ? arguments.getSerializable(SHORT_OFFER_DURATION_PARAM) : null
        val offerDuration2: OfferDuration = serializable instanceof OfferDuration ? (OfferDuration) serializable : null
        if (offerDuration2 == null) {
        offerDuration2 = OfferDuration.MONTHLY
        val arguments2: Bundle = getArguments()
        val str: String = (arguments2 == null || (string5 = arguments2.getString(SHORT_OFFER_PRICE_PARAM)) == null) ? "" : string5
        val arguments3: Bundle = getArguments()
        val str2: String = (arguments3 == null || (string4 = arguments3.getString(SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM)) == null) ? "" : string4
        val arguments4: Bundle = getArguments()
        val i2: Int = arguments4 != null ? arguments4.getInt(SHORT_OFFER_TRIAL_PERIOD_PARAM) : 0
        val arguments5: Bundle = getArguments()
        val serializable2: Serializable = arguments5 != null ? arguments5.getSerializable(LONG_OFFER_DURATION_PARAM) : null
        val offerDuration3: OfferDuration = serializable2 instanceof OfferDuration ? (OfferDuration) serializable2 : null
        if (offerDuration3 == null) {
        offerDuration3 = OfferDuration.ANNUAL
        val offerDuration4: OfferDuration = offerDuration3
        val arguments6: Bundle = getArguments()
        val str3: String = (arguments6 == null || (string3 = arguments6.getString(LONG_OFFER_PRICE_PARAM)) == null) ? "" : string3
        val arguments7: Bundle = getArguments()
        val str4: String = (arguments7 == null || (string2 = arguments7.getString(LONG_OFFER_BASE_PRICE_PARAM)) == null) ? "" : string2
        val arguments8: Bundle = getArguments()
        val str5: String = (arguments8 == null || (string = arguments8.getString(LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM)) == null) ? "" : string
        val arguments9: Bundle = getArguments()
        val i3: Int = arguments9 != null ? arguments9.getInt(LONG_OFFER_TRIAL_PERIOD_PARAM) : 0
        val arguments10: Bundle = getArguments()
        val z: Boolean = arguments10 != null ? arguments10.getBoolean(IS_SPECIAL_OFFER_PARAM) : false
        val arguments11: Bundle = getArguments()
        val z2: Boolean = arguments11 != null ? arguments11.getBoolean(LONG_SUBSCRIBE_BUTTON_TEXT) : false
        val binding: PaywallOptionsModalBinding = getBinding()
        binding.termsTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallOptionsModal.configureView$lambda$0$0(PaywallOptionsModal.this, view)
        })
        binding.conditionsTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallOptionsModal.configureView$lambda$0$1(PaywallOptionsModal.this, view)
        })
        if (getContext() != null) {
        val button: Button = binding.continueButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        offerDuration = offerDuration2
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        i = i2
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        } else {
        offerDuration = offerDuration2
        i = i2
        binding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallOptionsModal.configureView$lambda$0$2(PaywallOptionsModal.this, view)
        })
        val offerDuration5: OfferDuration = offerDuration
        val i4: Int = i
        binding.shortOfferContainer.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallOptionsModal.configureView$lambda$0$3(PaywallOptionsModal.this, i4, z2, z, str, str2, offerDuration5, view)
        })
        val constraintLayout: ConstraintLayout = binding.longOfferContainer
        val str6: String = str3
        val i5: Int = i3
        val str7: String = str2
        val str8: String = str5
        val onClickListener: OnClickListener = View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PaywallOptionsModal.configureView$lambda$0$4(PaywallOptionsModal.this, i5, z2, z, str6, str8, offerDuration4, view)
        }
        val z3: Boolean = z
        val z4: Boolean = z2
        constraintLayout.setOnClickListener(onClickListener)
        binding.shortOfferDetailsContainer.setDuration(offerDuration5)
        val shortOfferDetailsContainer: PaywallOptionsModalItem = binding.shortOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(shortOfferDetailsContainer, "shortOfferDetailsContainer")
        PaywallOptionsModalItem.setBasePrice$default(shortOfferDetailsContainer, null, false, 1, null)
        val shortOfferDetailsContainer2: PaywallOptionsModalItem = binding.shortOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(shortOfferDetailsContainer2, "shortOfferDetailsContainer")
        PaywallOptionsModalItem.setPrice$default(shortOfferDetailsContainer2, null, false, 1, null)
        if (offerDuration5 == OfferDuration.WEEKLY) {
        binding.shortOfferDetailsContainer.setPricePerWeek(str7)
        } else {
        binding.shortOfferDetailsContainer.setPricePerMonth(str7)
        binding.longOfferDetailsContainer.setDuration(offerDuration4)
        binding.shortOfferDetailsContainer.getOfferTickSelected().setAlpha(0.0f)
        updateContinueButton(i5, z4)
        updateFreeTrialTextView(z3, i5, str6, str8, offerDuration4)
        setLongOfferOfferPrices(offerDuration5, str6, str4, str8, i5, z3)
    }
    fun updateFreeTrialTextView(isSpecialOffer: Boolean, trialPeriod: Int, price: String, pricePerMonthOrWeek: String, offerDuration: OfferDuration): Unit {
        String quantityString
        String string
        val i: Int = WhenMappings.$EnumSwitchMapping$0[offerDuration.ordinal()]
        if (i == 1) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, offerDuration.getDuration())
        } else if (i == 2) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, offerDuration.getDuration())
        } else if (i == 3) {
        quantityString = getResources().getQuantityString(R.plurals.common_plural_months, offerDuration.getDuration(), Integer.valueOf(offerDuration.getDuration()))
        } else {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        quantityString = getResources().getQuantityString(R.plurals.common_plural_years_without_digits, offerDuration.getDuration())
        Intrinsics.checkNotNull(quantityString)
        val str: String = price + " / " + quantityString
        if (isSpecialOffer) {
        getBinding().freeTrialTextView.setVisibility(8)
        getBinding().freeTrialTextView.setText("")
        return
        if (trialPeriod > 0) {
        val quantityString2: String = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod))
        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)")
        val string2: String = getResources().getString(R.string.paywall_some_days_free, quantityString2)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val string3: String = getResources().getString(R.string.paywall_then_price_per_period, str)
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        val spannableString: SpannableString = SpannableString(string2 + " " + string3)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, string2, 0, false, 6, (Object) null)
        val color: Int = getContext() != null ? ContextCompat.getColor(requireContext(), R.color.text_label01) : -1
        spannableString.setSpan(ForegroundColorSpan(color), indexOf$default, string2.length() + indexOf$default, 33)
        int indexOf$default2 = indexOf$default((CharSequence) spannableString2, price, 0, false, 6, (Object) null)
        spannableString.setSpan(ForegroundColorSpan(color), indexOf$default2, price.length() + indexOf$default2, 33)
        getBinding().freeTrialTextView.setText(spannableString2)
        return
        if (offerDuration == OfferDuration.WEEKLY) {
        val quantityString3: String = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)")
        string = pricePerMonthOrWeek + " / " + quantityString3
        } else {
        val quantityString4: String = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1)
        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)")
        string = getResources().getString(R.string.paywall_price_full, str, pricePerMonthOrWeek + " / " + quantityString4)
        Intrinsics.checkNotNull(string)
        getBinding().freeTrialTextView.setText(string)
    }
    fun updateContinueButton(trialPeriod: Int, longSubscribeButtonText: Boolean): Unit {
        if (trialPeriod != 0) {
        displayFreeTrialContinueButton(trialPeriod, longSubscribeButtonText)
        } else {
        displayNormalContinueButton()
    }
    fun setLongOfferOfferPrices(shortOfferDuration: OfferDuration, price: String, basePrice: String, pricePerMonthOrWeek: String, trialPeriod: Int, isSpecialOffer: Boolean): Unit {
        val binding: PaywallOptionsModalBinding = getBinding()
        if (shortOfferDuration == OfferDuration.WEEKLY) {
        binding.longOfferDetailsContainer.setPricePerWeek(pricePerMonthOrWeek)
        } else {
        binding.longOfferDetailsContainer.setPricePerMonth(pricePerMonthOrWeek)
        binding.trialLabelContainer.setVisibility(8)
        binding.bestOfferLabelContainer.setVisibility(8)
        if (isSpecialOffer) {
        if (basePrice.length() == 0) {
        val longOfferDetailsContainer: PaywallOptionsModalItem = binding.longOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer, "longOfferDetailsContainer")
        PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer, null, false, 1, null)
        } else {
        val longOfferDetailsContainer2: PaywallOptionsModalItem = binding.longOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer2, "longOfferDetailsContainer")
        PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer2, basePrice, false, 2, null)
        val longOfferDetailsContainer3: PaywallOptionsModalItem = binding.longOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer3, "longOfferDetailsContainer")
        PaywallOptionsModalItem.setPrice$default(longOfferDetailsContainer3, price, false, 2, null)
        binding.bestOfferLabelContainer.setVisibility(0)
        return
        val longOfferDetailsContainer4: PaywallOptionsModalItem = binding.longOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer4, "longOfferDetailsContainer")
        PaywallOptionsModalItem.setBasePrice$default(longOfferDetailsContainer4, null, false, 1, null)
        val longOfferDetailsContainer5: PaywallOptionsModalItem = binding.longOfferDetailsContainer
        Intrinsics.checkNotNullExpressionValue(longOfferDetailsContainer5, "longOfferDetailsContainer")
        PaywallOptionsModalItem.setPrice$default(longOfferDetailsContainer5, null, false, 1, null)
        if (trialPeriod > 0) {
        binding.trialLabelText.setText("Free " + trialPeriod + " day trial")
        binding.trialLabelContainer.setVisibility(0)
        if (getContext() != null) {
        val longOfferContainer: ConstraintLayout = binding.longOfferContainer
        Intrinsics.checkNotNullExpressionValue(longOfferContainer, "longOfferContainer")
        val constraintLayout: ConstraintLayout = longOfferContainer
        val layoutParams: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams != null) {
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        layoutParams.height = UIHelper.dip2px(requireContext, 60.0f)
        constraintLayout.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun displayShortOffer(): Unit {
        val binding: PaywallOptionsModalBinding = getBinding()
        binding.shortOfferDetailsContainer.getOfferTickSelected().animate().alpha(1.0f).setDuration(300L).withLayer().start()
        binding.longOfferDetailsContainer.getOfferTickSelected().animate().alpha(0.0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
    }
    fun displayLongOffer(): Unit {
        val binding: PaywallOptionsModalBinding = getBinding()
        binding.longOfferDetailsContainer.getOfferTickSelected().animate().alpha(1.0f).setDuration(300L).withLayer().start()
        binding.shortOfferDetailsContainer.getOfferTickSelected().animate().alpha(0.0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(1.0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(0.0f).setDuration(300L).withLayer().start()
    }
    fun displayFreeTrialContinueButton(trialPeriod: Int, longSubscribeButtonText: Boolean): Unit {
        String string
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val button: Button = getBinding().continueButton
        if (longSubscribeButtonText) {
        string = getResources().getString(R.string.paywall_free_trial_purchase_button_long, quantityString)
        } else {
        string = getResources().getString(R.string.paywall_free_trial_purchase_button, quantityString)
        button.setText(string)
    }
    fun displayNormalContinueButton(): Unit {
        getBinding().continueButton.setText(R.string.common_continue)
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(shortOfferDuration: OfferDuration, shortOfferPrice: String, shortOfferPricePerMonthOrWeek: String, shortOfferTrialPeriod: Int, longOfferDuration: OfferDuration, longOfferPrice: String, longOfferBasePrice: String, longOfferPricePerMonthOrWeek: String, longOfferTrialPeriod: Int, isSpecialOffer: Boolean, longSubscribeButtonText: Boolean): PaywallOptionsModal {
        val paywallOptionsModal: PaywallOptionsModal = PaywallOptionsModal()
        val bundle: Bundle = Bundle()
        bundle.putSerializable(PaywallOptionsModal.SHORT_OFFER_DURATION_PARAM, shortOfferDuration)
        bundle.putString(PaywallOptionsModal.SHORT_OFFER_PRICE_PARAM, shortOfferPrice)
        bundle.putString(PaywallOptionsModal.SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM, shortOfferPricePerMonthOrWeek)
        bundle.putInt(PaywallOptionsModal.SHORT_OFFER_TRIAL_PERIOD_PARAM, shortOfferTrialPeriod)
        bundle.putSerializable(PaywallOptionsModal.LONG_OFFER_DURATION_PARAM, longOfferDuration)
        bundle.putString(PaywallOptionsModal.LONG_OFFER_PRICE_PARAM, longOfferPrice)
        bundle.putString(PaywallOptionsModal.LONG_OFFER_BASE_PRICE_PARAM, longOfferBasePrice)
        bundle.putString(PaywallOptionsModal.LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM, longOfferPricePerMonthOrWeek)
        bundle.putInt(PaywallOptionsModal.LONG_OFFER_TRIAL_PERIOD_PARAM, longOfferTrialPeriod)
        bundle.putBoolean(PaywallOptionsModal.IS_SPECIAL_OFFER_PARAM, isSpecialOffer)
        bundle.putBoolean(PaywallOptionsModal.LONG_SUBSCRIBE_BUTTON_TEXT, longSubscribeButtonText)
        paywallOptionsModal.setArguments(bundle)
        return paywallOptionsModal
    }
}
