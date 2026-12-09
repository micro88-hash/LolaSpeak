package com.lolaspeak.lolaspeak.modules.paywall.components

import android.app.Dialog
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.PaywallOptionsModalBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration

class PaywallOptionsModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: PaywallOptionsModalBinding? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = PaywallOptionsModalBinding.inflate(inflater, container, false)
        _binding = binding
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val binding = _binding ?: return
        val shortOfferDuration = arguments?.getSerializable(SHORT_OFFER_DURATION_PARAM) as? OfferDuration
            ?: OfferDuration.MONTHLY
        val shortOfferPrice = arguments?.getString(SHORT_OFFER_PRICE_PARAM).orEmpty()
        val shortOfferPricePerMonthOrWeek =
            arguments?.getString(SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM).orEmpty()
        val shortOfferTrialPeriod = arguments?.getInt(SHORT_OFFER_TRIAL_PERIOD_PARAM) ?: 0

        val longOfferDuration = arguments?.getSerializable(LONG_OFFER_DURATION_PARAM) as? OfferDuration
            ?: OfferDuration.ANNUAL
        val longOfferPrice = arguments?.getString(LONG_OFFER_PRICE_PARAM).orEmpty()
        val longOfferBasePrice = arguments?.getString(LONG_OFFER_BASE_PRICE_PARAM).orEmpty()
        val longOfferPricePerMonthOrWeek =
            arguments?.getString(LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM).orEmpty()
        val longOfferTrialPeriod = arguments?.getInt(LONG_OFFER_TRIAL_PERIOD_PARAM) ?: 0

        val isSpecialOffer = arguments?.getBoolean(IS_SPECIAL_OFFER_PARAM) ?: false
        val longSubscribeButtonText = arguments?.getBoolean(LONG_SUBSCRIBE_BUTTON_TEXT) ?: false

        binding.termsTextView.setOnClickListener {
            setFragmentResult(TERMS_RESULT_KEY, bundleOf())
        }
        binding.conditionsTextView.setOnClickListener {
            setFragmentResult(PRIVACY_RESULT_KEY, bundleOf())
        }
        context?.let {
            binding.continueButton.background = BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            setFragmentResult(CONTINUE_RESULT_KEY, bundleOf())
        }
        binding.shortOfferContainer.setOnClickListener { view ->
            view.performHapticFeedback()
            displayShortOffer()
            updateContinueButton(shortOfferTrialPeriod, longSubscribeButtonText)
            updateFreeTrialTextView(
                isSpecialOffer,
                shortOfferTrialPeriod,
                shortOfferPrice,
                shortOfferPricePerMonthOrWeek,
                shortOfferDuration
            )
            setFragmentResult(
                OFFER_DURATION_RESULT_KEY,
                bundleOf(OFFER_DURATION_PARAM to shortOfferDuration)
            )
        }
        binding.longOfferContainer.setOnClickListener { view ->
            view.performHapticFeedback()
            displayLongOffer()
            updateContinueButton(longOfferTrialPeriod, longSubscribeButtonText)
            updateFreeTrialTextView(
                isSpecialOffer,
                longOfferTrialPeriod,
                longOfferPrice,
                longOfferPricePerMonthOrWeek,
                longOfferDuration
            )
            setFragmentResult(
                OFFER_DURATION_RESULT_KEY,
                bundleOf(OFFER_DURATION_PARAM to longOfferDuration)
            )
        }
        binding.shortOfferDetailsContainer.setDuration(shortOfferDuration)
        binding.shortOfferDetailsContainer.setBasePrice()
        binding.shortOfferDetailsContainer.setPrice()
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            binding.shortOfferDetailsContainer.setPricePerWeek(shortOfferPricePerMonthOrWeek)
        } else {
            binding.shortOfferDetailsContainer.setPricePerMonth(shortOfferPricePerMonthOrWeek)
        }
        binding.longOfferDetailsContainer.setDuration(longOfferDuration)
        binding.shortOfferDetailsContainer.offerTickSelected.alpha = 0f
        updateContinueButton(longOfferTrialPeriod, longSubscribeButtonText)
        updateFreeTrialTextView(
            isSpecialOffer,
            longOfferTrialPeriod,
            longOfferPrice,
            longOfferPricePerMonthOrWeek,
            longOfferDuration
        )
        setLongOfferOfferPrices(
            shortOfferDuration,
            longOfferPrice,
            longOfferBasePrice,
            longOfferPricePerMonthOrWeek,
            longOfferTrialPeriod,
            isSpecialOffer
        )
    }

    private fun updateFreeTrialTextView(
        isSpecialOffer: Boolean,
        trialPeriod: Int,
        price: String,
        pricePerMonthOrWeek: String,
        offerDuration: OfferDuration
    ) {
        val binding = _binding ?: return
        val periodLabel = when (offerDuration) {
            OfferDuration.WEEKLY -> resources.getQuantityString(
                R.plurals.common_plural_weeks_without_digits,
                offerDuration.duration
            )
            OfferDuration.MONTHLY -> resources.getQuantityString(
                R.plurals.common_plural_months_without_digits,
                offerDuration.duration
            )
            OfferDuration.THREE_MONTH -> resources.getQuantityString(
                R.plurals.common_plural_months,
                offerDuration.duration,
                offerDuration.duration
            )
            OfferDuration.ANNUAL -> resources.getQuantityString(
                R.plurals.common_plural_years_without_digits,
                offerDuration.duration
            )
        }
        val pricePerPeriod = "$price / $periodLabel"
        if (isSpecialOffer) {
            binding.freeTrialTextView.isVisible = false
            binding.freeTrialTextView.text = ""
            return
        }
        if (trialPeriod > 0) {
            val daysText = resources.getQuantityString(
                R.plurals.common_plural_days,
                trialPeriod,
                trialPeriod
            )
            val freeTrialText = resources.getString(R.string.paywall_some_days_free, daysText)
            val thenPriceText = resources.getString(R.string.paywall_then_price_per_period, pricePerPeriod)
            val fullText = "$freeTrialText $thenPriceText"
            val spannable = SpannableString(fullText)
            val color = context?.let { ContextCompat.getColor(it, R.color.text_label01) } ?: -1
            val freeTrialStart = fullText.indexOf(freeTrialText)
            spannable.setSpan(
                ForegroundColorSpan(color),
                freeTrialStart,
                freeTrialStart + freeTrialText.length,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            val priceStart = fullText.indexOf(price)
            spannable.setSpan(
                ForegroundColorSpan(color),
                priceStart,
                priceStart + price.length,
                SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            binding.freeTrialTextView.text = spannable
            return
        }
        val displayText = if (offerDuration == OfferDuration.WEEKLY) {
            val weekLabel = resources.getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
            "$pricePerMonthOrWeek / $weekLabel"
        } else {
            val monthLabel = resources.getQuantityString(R.plurals.common_plural_months_without_digits, 1)
            resources.getString(
                R.string.paywall_price_full,
                pricePerPeriod,
                "$pricePerMonthOrWeek / $monthLabel"
            )
        }
        binding.freeTrialTextView.text = displayText
    }

    private fun updateContinueButton(trialPeriod: Int, longSubscribeButtonText: Boolean) {
        if (trialPeriod != 0) {
            displayFreeTrialContinueButton(trialPeriod, longSubscribeButtonText)
        } else {
            displayNormalContinueButton()
        }
    }

    private fun setLongOfferOfferPrices(
        shortOfferDuration: OfferDuration,
        price: String,
        basePrice: String,
        pricePerMonthOrWeek: String,
        trialPeriod: Int,
        isSpecialOffer: Boolean
    ) {
        val binding = _binding ?: return
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            binding.longOfferDetailsContainer.setPricePerWeek(pricePerMonthOrWeek)
        } else {
            binding.longOfferDetailsContainer.setPricePerMonth(pricePerMonthOrWeek)
        }
        binding.trialLabelContainer.isVisible = false
        binding.bestOfferLabelContainer.isVisible = false
        if (isSpecialOffer) {
            if (basePrice.isEmpty()) {
                binding.longOfferDetailsContainer.setBasePrice()
            } else {
                binding.longOfferDetailsContainer.setBasePrice(basePrice)
            }
            binding.longOfferDetailsContainer.setPrice(price)
            binding.bestOfferLabelContainer.isVisible = true
            return
        }
        binding.longOfferDetailsContainer.setBasePrice()
        binding.longOfferDetailsContainer.setPrice()
        if (trialPeriod > 0) {
            binding.trialLabelText.text = "Free $trialPeriod day trial"
            binding.trialLabelContainer.isVisible = true
        }
        context?.let {
            binding.longOfferContainer.layoutParams = binding.longOfferContainer.layoutParams.apply {
                height = UIHelper.dip2px(it, 60f)
            }
        }
    }

    private fun displayShortOffer() {
        val binding = _binding ?: return
        binding.shortOfferDetailsContainer.offerTickSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferDetailsContainer.offerTickSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
    }

    private fun displayLongOffer() {
        val binding = _binding ?: return
        binding.longOfferDetailsContainer.offerTickSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.shortOfferDetailsContainer.offerTickSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderSelected.animate().alpha(0f).setDuration(300L).withLayer().start()
        binding.longOfferBorderSelected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.shortOfferBorderDeselected.animate().alpha(1f).setDuration(300L).withLayer().start()
        binding.longOfferBorderDeselected.animate().alpha(0f).setDuration(300L).withLayer().start()
    }

    private fun displayFreeTrialContinueButton(trialPeriod: Int, longSubscribeButtonText: Boolean) {
        val binding = _binding ?: return
        val daysText = resources.getQuantityString(R.plurals.common_plural_days, trialPeriod, trialPeriod)
        binding.continueButton.text = if (longSubscribeButtonText) {
            resources.getString(R.string.paywall_free_trial_purchase_button_long, daysText)
        } else {
            resources.getString(R.string.paywall_free_trial_purchase_button, daysText)
        }
    }

    private fun displayNormalContinueButton() {
        val binding = _binding ?: return
        binding.continueButton.setText(R.string.common_continue)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "PaywallOptionsModal"
        const val OFFER_DURATION_RESULT_KEY = "OFFER_DURATION_RESULT_KEY"
        const val TERMS_RESULT_KEY = "TERMS_RESULT_KEY"
        const val PRIVACY_RESULT_KEY = "PRIVACY_RESULT_KEY"
        const val CONTINUE_RESULT_KEY = "CONTINUE_RESULT_KEY"
        const val OFFER_DURATION_PARAM = "OFFER_DURATION_PARAM"
        const val SHORT_OFFER_DURATION_PARAM = "SHORT_OFFER_DURATION_PARAM"
        const val SHORT_OFFER_PRICE_PARAM = "SHORT_OFFER_PRICE_PARAM"
        const val SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM = "SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM"
        const val SHORT_OFFER_TRIAL_PERIOD_PARAM = "SHORT_OFFER_TRIAL_PERIOD_PARAM"
        const val LONG_OFFER_DURATION_PARAM = "LONG_OFFER_DURATION_PARAM"
        const val LONG_OFFER_PRICE_PARAM = "LONG_OFFER_PRICE_PARAM"
        const val LONG_OFFER_BASE_PRICE_PARAM = "LONG_OFFER_BASE_PRICE_PARAM"
        const val LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM = "LONG_OFFER_PRICE_PER_MONTH_PARAM"
        const val LONG_OFFER_TRIAL_PERIOD_PARAM = "LONG_OFFER_TRIAL_PERIOD_PARAM"
        const val IS_SPECIAL_OFFER_PARAM = "IS_SPECIAL_OFFER_PARAM"
        const val LONG_SUBSCRIBE_BUTTON_TEXT = "LONG_SUBSCRIBE_BUTTON_TEXT"

        fun newInstance(
            shortOfferDuration: OfferDuration,
            shortOfferPrice: String,
            shortOfferPricePerMonthOrWeek: String,
            shortOfferTrialPeriod: Int,
            longOfferDuration: OfferDuration,
            longOfferPrice: String,
            longOfferBasePrice: String,
            longOfferPricePerMonthOrWeek: String,
            longOfferTrialPeriod: Int,
            isSpecialOffer: Boolean,
            longSubscribeButtonText: Boolean
        ): PaywallOptionsModal {
            return PaywallOptionsModal().apply {
                arguments = bundleOf(
                    SHORT_OFFER_DURATION_PARAM to shortOfferDuration,
                    SHORT_OFFER_PRICE_PARAM to shortOfferPrice,
                    SHORT_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM to shortOfferPricePerMonthOrWeek,
                    SHORT_OFFER_TRIAL_PERIOD_PARAM to shortOfferTrialPeriod,
                    LONG_OFFER_DURATION_PARAM to longOfferDuration,
                    LONG_OFFER_PRICE_PARAM to longOfferPrice,
                    LONG_OFFER_BASE_PRICE_PARAM to longOfferBasePrice,
                    LONG_OFFER_PRICE_PER_MONTH_OR_WEEK_PARAM to longOfferPricePerMonthOrWeek,
                    LONG_OFFER_TRIAL_PERIOD_PARAM to longOfferTrialPeriod,
                    IS_SPECIAL_OFFER_PARAM to isSpecialOffer,
                    LONG_SUBSCRIBE_BUTTON_TEXT to longSubscribeButtonText
                )
            }
        }
    }
}
