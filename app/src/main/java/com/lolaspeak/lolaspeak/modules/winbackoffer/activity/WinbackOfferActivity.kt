package com.lolaspeak.lolaspeak.modules.winbackoffer.activity

import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWinbackOfferBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.WinbackOfferConfigurator
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouterInput

class WinbackOfferActivity : LocalizedActivity(), WinbackOfferActivityInput {

    private lateinit var interactor: WinbackOfferInteractorInput
    private lateinit var router: WinbackOfferRouterInput
    private lateinit var binding: ActivityWinbackOfferBinding
    private lateinit var reasonAdapter: UserComplaintReasonAdapter
    private val offerTimer = CountDownTimerHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // offers are removed together with the plans page
        finish()
        overridePendingTransition(0, 0)
        if (true) return
        binding = ActivityWinbackOfferBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WinbackOfferConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: WinbackOfferInteractorInput, router: WinbackOfferRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val binding = binding
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.winBackFeedbackScreen.reasonsContainer.setPadding(
                binding.winBackFeedbackScreen.reasonsContainer.paddingLeft,
                systemInsets.top,
                binding.winBackFeedbackScreen.reasonsContainer.paddingRight,
                binding.winBackFeedbackScreen.reasonsContainer.paddingBottom
            )
            if (imeVisible) {
                binding.winBackFeedbackScreen.root.setPadding(
                    binding.winBackFeedbackScreen.root.paddingLeft,
                    binding.winBackFeedbackScreen.root.paddingTop,
                    binding.winBackFeedbackScreen.root.paddingRight,
                    imeBottom
                )
                binding.winBackFeedbackScreen.reasonsContainer.post {
                    binding.winBackFeedbackScreen.reasonsContainer.fullScroll(View.FOCUS_DOWN)
                }
            } else {
                binding.winBackFeedbackScreen.root.setPadding(
                    binding.winBackFeedbackScreen.root.paddingLeft,
                    binding.winBackFeedbackScreen.root.paddingTop,
                    binding.winBackFeedbackScreen.root.paddingRight,
                    systemInsets.bottom
                )
            }
            insets
        }
        binding.winBackSubscriptionScreen.closeButton.setOnClickListener {
            interactor.trackCloseEvent()
            interactor.close()
        }
        binding.winBackStartScreen.nextButton.background =
            BackgroundFactory.primaryButton(this)
        binding.winBackStartScreen.nextButton.setOnClickListener {
            it.performHapticFeedback()
            interactor.requestFeedbackScreen()
        }
        binding.winBackFeedbackScreen.reasonsRecyclerView.layoutManager =
            LinearLayoutManager(this)
        reasonAdapter = UserComplaintReasonAdapter {
            binding.winBackFeedbackScreen.reasonsRecyclerView.performHapticFeedback()
            interactor.reasonSelected(it)
        }
        binding.winBackFeedbackScreen.reasonsRecyclerView.adapter = reasonAdapter
        binding.winBackFeedbackScreen.reasonTextInput.background =
            BackgroundFactory.textInput(this)
        binding.winBackFeedbackScreen.reasonTextInput.doOnTextChanged { text, _, _, _ ->
            interactor.reasonTextChanged(text?.toString().orEmpty())
        }
        binding.winBackFeedbackScreen.nextButton.background =
            BackgroundFactory.primaryButton(this)
        binding.winBackFeedbackScreen.nextButton.setOnClickListener {
            it.performHapticFeedback()
            binding.winBackFeedbackScreen.reasonTextInput.hideKeyboard()
            interactor.requestSubscriptionScreen()
        }
        binding.winBackSubscriptionScreen.termsConditionsView.setPrivacyPolicyClickListener {
            interactor.requestPrivacyPolicy()
        }
        binding.winBackSubscriptionScreen.termsConditionsView.setTermsAndConditionsClickListener {
            interactor.requestTermsAndConditions()
        }
        binding.winBackSubscriptionScreen.nextButton.background =
            BackgroundFactory.primaryButton(this)
        binding.winBackSubscriptionScreen.nextButton.setOnClickListener {
            interactor.requestPayment(this)
        }
        binding.successScreen.setOnStartButtonClickListener {
            interactor.close()
        }
        binding.successScreen.setOnVideoCompletionListener {
            interactor.close()
        }
        setupBackPressedHandler()
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                }
            }
        )
    }

    override fun close() {
        router.close()
    }

    override fun onDestroy() {
        super.onDestroy()
        offerTimer.stop()
    }

    override fun displayFeedbackScreen() {
        binding.viewPager.currentItem = 1
    }

    override fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>) {
        reasonAdapter.submitList(reasons)
    }

    override fun displayFeedbackNextButtonState(enabled: Boolean) {
        binding.winBackFeedbackScreen.nextButton.isEnabled = enabled
    }

    override fun displaySubscriptionScreen() {
        binding.viewPager.currentItem = 2
    }

    override fun displayOnlyOffer() {
        binding.viewPager.removeViewAt(0)
        binding.viewPager.removeViewAt(0)
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displayPrivacyPolicy() {
        router.openPrivacyPolicy()
    }

    override fun displayTermsAndConditions() {
        router.openTermsAndConditions()
    }

    override fun displayDiscountImage(discount: Int) {
        val drawableRes = when {
            discount >= 70 -> R.drawable.special_offer_70_percent_off
            discount >= 65 -> R.drawable.special_offer_65_percent_off
            discount >= 60 -> R.drawable.special_offer_60_percent_off
            discount >= 55 -> R.drawable.special_offer_55_percent_off
            discount >= 50 -> R.drawable.special_offer_50_percent_off
            discount >= 45 -> R.drawable.special_offer_45_percent_off
            discount >= 40 -> R.drawable.special_offer_40_percent_off
            discount >= 35 -> R.drawable.special_offer_35_percent_off
            discount >= 30 -> R.drawable.special_offer_30_percent_off
            discount >= 27 -> R.drawable.special_offer_27_percent_off
            discount >= 25 -> R.drawable.special_offer_25_percent_off
            discount >= 22 -> R.drawable.special_offer_22_percent_off
            discount >= 20 -> R.drawable.special_offer_20_percent_off
            discount >= 17 -> R.drawable.special_offer_17_percent_off
            discount >= 15 -> R.drawable.special_offer_15_percent_off
            discount >= 12 -> R.drawable.special_offer_12_percent_off
            discount >= 10 -> R.drawable.special_offer_10_percent_off
            discount >= 7 -> R.drawable.special_offer_7_percent_off
            else -> R.drawable.special_offer_5_percent_off
        }
        val drawable = AppCompatResources.getDrawable(this, drawableRes)
        if (drawable != null) {
            binding.winBackSubscriptionScreen.offerDiscountAnimation.setDrawable(drawable)
        }
    }

    override fun displayDiscountImageAnimation() {
        binding.winBackSubscriptionScreen.offerDiscountAnimation.play()
    }

    override fun displayFullPrice(price: String) {
        val monthsLabel = resources.getQuantityString(R.plurals.common_plural_months, 3, 3)
        binding.winBackSubscriptionScreen.fullPriceView.text =
            resources.getString(R.string.screen_winback_paywall_cost_label, monthsLabel, price)
    }

    override fun displayPricePerWeek(pricePerWeek: String) {
        val label = getString(R.string.screen_winback_paywall_per_week_label, pricePerWeek)
        val spannable = SpannableString(label)
        val start = label.indexOf(pricePerWeek)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.blue_diamond)),
            start,
            start + pricePerWeek.length,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        binding.winBackSubscriptionScreen.pricePerWeekView.setText(
            spannable,
            TextView.BufferType.SPANNABLE
        )
    }

    override fun displayOfferTimer(expiresMillis: Long) {
        offerTimer.setOnTickListener { hours, minutes, seconds, isUrgent ->
            val time = "$hours:$minutes:$seconds"
            val label = getString(R.string.screen_winback_paywall_timer_label, time)
            val spannable = SpannableString(label)
            if (isUrgent) {
                val start = label.indexOf(time)
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, R.color.warnings_red)),
                    start,
                    start + time.length,
                    SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            binding.winBackSubscriptionScreen.offerEndsView.setText(
                spannable,
                TextView.BufferType.SPANNABLE
            )
        }
        offerTimer.start(expiresMillis - System.currentTimeMillis(), 1_800_000L)
    }

    override fun displayGratitudeBanner() {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
            .title(getString(R.string.screen_winback_gratitude_title))
            .message(getString(R.string.screen_winback_gratitude_subtitle))
            .show()
    }

    override fun displaySuccessScreen(successVideoUrl: String) {
        binding.successScreen.showSuccessScreen(successVideoUrl)
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val IS_FIRST_OFFER_EXTRA = "IS_FIRST_OFFER_EXTRA"
    }
}
