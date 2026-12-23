package com.lolaspeak.lolaspeak.modules.paywall.activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.TypedValue
import android.view.Gravity
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.annotation.RawRes
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityPaywallBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.isVisibleOnScreen
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.strikeThrough
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.paywall.PaywallConfigurator
import com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal
import com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory

class PaywallActivity : LocalizedActivity(), PaywallActivityInput {

    private lateinit var interactor: PaywallInteractorInput
    private lateinit var router: PaywallRouterInput
    private lateinit var binding: ActivityPaywallBinding

    private var paywallOptionsModal: PaywallOptionsModal? = null
    private val offerTimer = CountDownTimerHelper()
    private val videoPlayersStates = mutableListOf<VideoPlayerState>()
    private var isFirstStart = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!PLANS_PAGE_ENABLED) {
            // no plans page: nothing is inflated or drawn; the interactor only does the hand-over and finishes
            PaywallConfigurator.configure(this)
            overridePendingTransition(0, 0)
            interactor.initialize()
            return
        }
        binding = ActivityPaywallBinding.inflate(layoutInflater)
        setContentView(binding.root)
        PaywallConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: PaywallInteractorInput, router: PaywallRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.contentScrollView.setOnScrollChangeListener { _, _, _, _, _ ->
            updateVideoPlayersState()
            interactor.onScroll()
        }

        val screenHeight = getFullScreenSize().height

        binding.mainOfferScreen.root.layoutParams = binding.mainOfferScreen.root.layoutParams.apply {
            height = screenHeight
        }
        binding.trialGuideScreen.root.layoutParams = binding.trialGuideScreen.root.layoutParams.apply {
            height = screenHeight
        }

        binding.mainOfferScreen.specialOfferScreen.specialOfferBasePrice.strikeThrough()

        binding.mainOfferScreen.closeButton.setOnClickListener {
            interactor.closeButtonClick()
        }
        binding.trialGuideScreen.closeButtonTrialGuide.setOnClickListener {
            interactor.closeButtonClick()
        }

        binding.mainOfferScreen.continueButton.background =
            BackgroundFactory.primaryButton(this, 24f, 1f)
        binding.mainOfferScreen.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.resetOfferDuration()
            interactor.requestPayment(this)
        }

        binding.mainOfferScreen.allPlansTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestPaywallOptionsModal()
        }
        binding.mainOfferScreen.termsTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestTermsAndConditions()
        }
        binding.mainOfferScreen.conditionsTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestPrivacyPolicy()
        }

        binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.onOptionClick { offerDuration ->
            onMainOfferDurationSelected(offerDuration)
        }

        binding.trialGuideScreen.continueButton.background =
            BackgroundFactory.primaryButton(this, 24f, 1f)
        binding.trialGuideScreen.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.resetOfferDuration()
            interactor.requestPayment(this)
        }

        binding.trialGuideScreen.allPlansTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestPaywallOptionsModal()
        }
        binding.trialGuideScreen.termsTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestTermsAndConditions()
        }
        binding.trialGuideScreen.conditionsTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestPrivacyPolicy()
        }

        binding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.onOptionClick { offerDuration ->
            onTrialGuideOfferDurationSelected(offerDuration)
        }

        binding.successScreen.setOnStartButtonClickListener {
            interactor.requestClose()
        }
        binding.successScreen.setOnVideoCompletionListener {
            interactor.requestClose()
        }

        supportFragmentManager.setFragmentResultListener(
            PaywallOptionsModal.OFFER_DURATION_RESULT_KEY,
            this
        ) { _, bundle ->
            @Suppress("DEPRECATION")
            val offerDuration = bundle.getSerializable(PaywallOptionsModal.OFFER_DURATION_PARAM) as? OfferDuration
                ?: OfferDuration.ANNUAL
            interactor.requestOfferByDuration(offerDuration)
        }

        supportFragmentManager.setFragmentResultListener(
            PaywallOptionsModal.TERMS_RESULT_KEY,
            this
        ) { _, _ ->
            interactor.requestTermsAndConditions()
        }

        supportFragmentManager.setFragmentResultListener(
            PaywallOptionsModal.PRIVACY_RESULT_KEY,
            this
        ) { _, _ ->
            interactor.requestPrivacyPolicy()
        }

        supportFragmentManager.setFragmentResultListener(
            PaywallOptionsModal.CONTINUE_RESULT_KEY,
            this
        ) { _, _ ->
            interactor.requestPayment(this)
        }

        setupBackPressedHandler()
    }

    private fun onMainOfferDurationSelected(offerDuration: OfferDuration) {
        interactor.requestOfferByDuration(offerDuration)
        interactor.requestPriceAndDurationTextUpdate(offerDuration)
        binding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.selectOfferDuration(offerDuration)
    }

    private fun onTrialGuideOfferDurationSelected(offerDuration: OfferDuration) {
        interactor.requestOfferByDuration(offerDuration)
        interactor.requestPriceAndDurationTextUpdate(offerDuration)
        binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.selectOfferDuration(offerDuration)
    }

    private fun setupBackPressedHandler() {
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    // Consume back press without action
                }
            }
        )
    }

    override fun displayFullPriceOfferScreen(isFreeTrialAvailable: Boolean, isDualOptionPaywall: Boolean) {
        binding.mainOfferScreen.specialOfferScreenBg.visibility = View.GONE
        binding.mainOfferScreen.specialOfferScreen.root.visibility = View.GONE

        if (isFreeTrialAvailable) {
            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.showBestOfferLabel(true)
            binding.mainOfferScreen.fullPriceOfferScreen.cheaperThanTutorText.visibility = View.VISIBLE
            binding.mainOfferScreen.fullPriceOfferScreen.notificationSwitch.visibility = View.VISIBLE
            binding.mainOfferScreen.fullPriceOfferScreen.notificationSwitch.background =
                BackgroundFactory.secondaryButton(this, 28f, 1f)

            binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimationContainer.layoutParams =
                binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimationContainer.layoutParams.apply {
                    height = UIHelper.dip2px(this@PaywallActivity, 170f)
                }

            val animationHeight = UIHelper.dip2px(this, 223f)
            binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.setDrawableHeight(animationHeight)
            binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.layoutParams =
                binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.layoutParams.apply {
                    height = animationHeight
                }

            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setTextSize(
                TypedValue.COMPLEX_UNIT_DIP,
                28f
            )
            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.lineHeight =
                UIHelper.dip2px(this, 34f)

            if (isDualOptionPaywall) {
                binding.mainOfferScreen.allPlansTextView.visibility = View.GONE
                binding.trialGuideScreen.allPlansTextView.visibility = View.GONE
                binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.visibility = View.VISIBLE
                binding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.visibility = View.VISIBLE
            }

            binding.mainOfferScreen.fullPriceOfferScreen.trialGuideContainer.visibility = View.GONE
            binding.mainOfferScreen.backgroundVideoSurfaceView.visibility = View.GONE
            binding.mainOfferScreen.backgroundVideoOverlay.visibility = View.GONE
            binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimationContainer.visibility = View.VISIBLE
            binding.mainOfferScreen.root.setBackgroundResource(R.drawable.background_paywall_free_trial)

            AppCompatResources.getDrawable(this, R.drawable.paywall_trial_long_image)?.let { drawable ->
                binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.setDrawable(drawable)
                binding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.play()
            }

            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setText(R.string.paywall_free_trial_guide)

            addVideoPlayer(binding.videoClipsScreen.interactiveVideoSurfaceView, R.raw.paywall_episodes_video)
            addVideoPlayer(binding.videoClipsScreen.pronunciationPracticeSurfaceView, R.raw.paywall_pronunciation_video)
            addVideoPlayer(binding.videoClipsScreen.speakingPracticeSurfaceView, R.raw.paywall_chats_video)
            return
        }

        binding.mainOfferScreen.fullPriceOfferScreen.trialGuideContainer.visibility = View.GONE
        binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setText(R.string.common_subscribe)
        binding.mainOfferScreen.closeButton.setImageResource(R.drawable.ic_close_glassy)

        addVideoPlayer(binding.mainOfferScreen.backgroundVideoSurfaceView, R.raw.paywall_background_video)

        videoPlayersStates.firstOrNull()?.let { state ->
            state.player.play()
            state.isPlaying = true
        }

        (binding.mainOfferScreen.fullPriceOfferScreen.root.layoutParams as ConstraintLayout.LayoutParams).apply {
            topToTop = ConstraintLayout.LayoutParams.UNSET
        }

        (binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.layoutParams as ViewGroup.MarginLayoutParams).apply {
            bottomMargin = UIHelper.dip2px(this@PaywallActivity, 32f)
        }

        (binding.mainOfferScreen.fullPriceOfferScreen.priceTextView.layoutParams as ViewGroup.MarginLayoutParams).apply {
            bottomMargin = UIHelper.dip2px(this@PaywallActivity, 40f)
        }

        hideLongPaywallScreens()
    }

    private fun hideLongPaywallScreens() {
        binding.nextLevelScreen.root.visibility = View.GONE
        binding.videoClipsScreen.root.visibility = View.GONE
        binding.palmsAndStarsScreen.root.visibility = View.GONE
        binding.trialGuideScreen.root.visibility = View.GONE
    }

    private fun addVideoPlayer(surfaceView: SurfaceView, @RawRes videoResource: Int) {
        val mediaItem = MediaItem.fromUri(
            Uri.Builder()
                .scheme("android.resource")
                .path(videoResource.toString())
                .build()
        )
        val player = ExoPlayerFactory.create(this).apply {
            setVideoSurfaceView(surfaceView)
            repeatMode = Player.REPEAT_MODE_ONE
            playWhenReady = false
            volume = 0f
            setMediaItem(mediaItem)
            prepare()
        }
        videoPlayersStates.add(VideoPlayerState(player, surfaceView))
    }

    override fun displaySpecialOfferScreen() {
        showSpecialAndBestOffersCommonUI()
        binding.mainOfferScreen.apply {
            specialOfferScreen.specialOfferTitle.setText(R.string.paywall_special_offer_for_you)
            specialOfferScreenBg.setImageResource(R.drawable.paywall_special_offer_bg)
            allPlansTextView.visibility = View.VISIBLE
        }
    }

    override fun displayBestOfferScreen() {
        showSpecialAndBestOffersCommonUI()
        binding.mainOfferScreen.apply {
            specialOfferScreen.specialOfferTitle.setText(R.string.paywall_one_time_offer)
            specialOfferScreenBg.setImageResource(R.drawable.paywall_best_offer_bg)
            allPlansTextView.visibility = View.GONE
        }
    }

    private fun showSpecialAndBestOffersCommonUI() {
        hideLongPaywallScreens()
        binding.mainOfferScreen.apply {
            backgroundVideoSurfaceView.visibility = View.GONE
            backgroundVideoOverlay.visibility = View.GONE
            fullPriceOfferScreen.root.visibility = View.GONE
            specialOfferScreen.offerEndsView.visibility = View.GONE
            root.visibility = View.VISIBLE
            specialOfferScreen.root.visibility = View.VISIBLE
            continueButton.setText(R.string.common_continue)
        }
    }

    override fun displayOfferTimer(expiresMillis: Long) {
        binding.mainOfferScreen.specialOfferScreen.offerEndsView.visibility = View.VISIBLE
        offerTimer.setOnTickListener { hours, minutes, seconds, isRed ->
            val timeString = "$hours:$minutes:$seconds"
            val label = getString(R.string.screen_winback_paywall_timer_label, timeString)
            val spannableString = SpannableString(label)
            if (isRed) {
                val startIndex = spannableString.indexOf(timeString)
                spannableString.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, R.color.warnings_red)),
                    startIndex,
                    startIndex + timeString.length,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            binding.mainOfferScreen.specialOfferScreen.offerEndsView.setText(spannableString, TextView.BufferType.SPANNABLE)
        }
        offerTimer.start(expiresMillis - System.currentTimeMillis(), 1_800_000L)
    }

    override fun displayFullPriceOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        shortOfferPricePerMonthOrWeek: String,
        shortOfferTrialPeriod: Int,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferPricePerMonthOrWeek: String,
        longOfferTrialPeriod: Int,
        longSubscribeButtonText: Boolean
    ) {
        paywallOptionsModal = PaywallOptionsModal.newInstance(
            shortOfferDuration,
            shortOfferPrice,
            shortOfferPricePerMonthOrWeek,
            shortOfferTrialPeriod,
            longOfferDuration,
            longOfferPrice,
            "",
            longOfferPricePerMonthOrWeek,
            longOfferTrialPeriod,
            false,
            longSubscribeButtonText
        )

        val quantityString = when (longOfferDuration) {
            OfferDuration.THREE_MONTH -> resources.getQuantityString(
                R.plurals.common_plural_months,
                longOfferDuration.duration,
                longOfferDuration.duration
            )
            OfferDuration.ANNUAL -> resources.getQuantityString(
                R.plurals.common_plural_years_without_digits,
                longOfferDuration.duration
            )
            else -> ""
        }

        val pricePerPeriod = "$longOfferPrice / $quantityString"

        if (longOfferTrialPeriod > 0) {
            val trialDays = resources.getQuantityString(
                R.plurals.common_plural_days,
                longOfferTrialPeriod,
                longOfferTrialPeriod
            )
            val freeTrialText = getString(R.string.paywall_some_days_free, trialDays)
            val thenPriceText = getString(R.string.paywall_then_price_per_period, pricePerPeriod)
            val spannableString = SpannableString("$freeTrialText $thenPriceText")
            val startIndex = spannableString.indexOf(freeTrialText)
            spannableString.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)),
                startIndex,
                startIndex + freeTrialText.length,
                Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            binding.mainOfferScreen.fullPriceOfferScreen.priceTextView.text = spannableString
            binding.trialGuideScreen.fullPriceOfferScreen.priceTextView.text = spannableString
            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.setOffersDurations(
                longOfferDuration,
                shortOfferDuration
            )
            binding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.setOffersDurations(
                longOfferDuration,
                shortOfferDuration
            )
            binding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.setPricePerMonthOrWeek(
                longOfferPricePerMonthOrWeek,
                shortOfferPricePerMonthOrWeek,
                shortOfferDuration
            )
            binding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.setPricePerMonthOrWeek(
                longOfferPricePerMonthOrWeek,
                shortOfferPricePerMonthOrWeek,
                shortOfferDuration
            )
            return
        }

        val secondaryPrice = if (shortOfferDuration == OfferDuration.WEEKLY) {
            val weeks = resources.getQuantityString(R.plurals.common_plural_weeks_without_digits, 1)
            "$longOfferPricePerMonthOrWeek / $weeks"
        } else {
            val months = resources.getQuantityString(R.plurals.common_plural_months_without_digits, 1)
            "$longOfferPricePerMonthOrWeek / $months"
        }

        val priceText = getString(R.string.paywall_price_full, pricePerPeriod, secondaryPrice)
        binding.mainOfferScreen.fullPriceOfferScreen.priceTextView.text = priceText
        binding.trialGuideScreen.fullPriceOfferScreen.priceTextView.text = priceText
    }

    override fun displayFreeTrialContinueButton(trialPeriod: Int, longText: Boolean) {
        val days = resources.getQuantityString(R.plurals.common_plural_days, trialPeriod, trialPeriod)
        val buttonText = if (longText) {
            getString(R.string.paywall_free_trial_purchase_button_long, days)
        } else {
            getString(R.string.paywall_free_trial_purchase_button, days)
        }
        binding.mainOfferScreen.continueButton.text = buttonText
        binding.trialGuideScreen.continueButton.text = buttonText
    }

    override fun displaySubscribeButton() {
        binding.mainOfferScreen.continueButton.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 20f)
        binding.mainOfferScreen.continueButton.setText(R.string.common_subscribe)
        binding.trialGuideScreen.continueButton.setText(R.string.common_subscribe)
    }

    override fun displayContinueButton() {
        binding.mainOfferScreen.continueButton.setText(R.string.common_continue)
        binding.trialGuideScreen.continueButton.setText(R.string.common_continue)
    }

    override fun displayNormalCloseButtons() {
        binding.mainOfferScreen.closeButton.setImageResource(R.drawable.ic_close_glassy)
        binding.trialGuideScreen.closeButtonTrialGuide.visibility = View.VISIBLE
    }

    override fun displaySpecialOfferData(
        shortOfferDuration: OfferDuration,
        shortOfferPrice: String,
        longOfferDuration: OfferDuration,
        longOfferPrice: String,
        longOfferBasePrice: String,
        longOfferPricePerMonth: String
    ) {
        paywallOptionsModal = PaywallOptionsModal.newInstance(
            shortOfferDuration,
            shortOfferPrice,
            shortOfferPrice,
            0,
            longOfferDuration,
            longOfferPrice,
            longOfferBasePrice,
            longOfferPricePerMonth,
            0,
            true,
            false
        )
        setSpecialAndBestOffersPrices(longOfferPrice, longOfferBasePrice)
    }

    override fun displayBestOfferData(longOfferPrice: String, longOfferBasePrice: String) {
        setSpecialAndBestOffersPrices(longOfferPrice, longOfferBasePrice)
    }

    private fun setSpecialAndBestOffersPrices(price: String, basePrice: String) {
        val years = resources.getQuantityString(R.plurals.common_plural_years_without_digits, 1)
        val priceText = "$price/$years"
        binding.mainOfferScreen.specialOfferScreen.specialOfferPrice.text = priceText
        binding.mainOfferScreen.specialOfferScreen.specialOfferBasePrice.text = basePrice
    }

    override fun displayDiscountAnimation(discount: Int) {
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

        AppCompatResources.getDrawable(this, drawableRes)?.let { drawable ->
            binding.mainOfferScreen.specialOfferScreen.offerDiscountAnimation.setDrawable(drawable)
            binding.mainOfferScreen.specialOfferScreen.offerDiscountAnimation.play()
        }
    }

    override fun displayRepeatTap() {
        interactor.requestPayment(this)
    }

    override fun displayPaywallOptionsModal() {
        val modal = paywallOptionsModal
        if (modal != null && modal.isAdded) return

        interactor.resetOfferDuration()
        paywallOptionsModal?.show(supportFragmentManager, PaywallOptionsModal.TAG)
    }

    override fun hidePaywallOptions() {
        val modal = paywallOptionsModal ?: return
        if (!modal.isAdded) return
        modal.dismiss()
    }

    override fun displayTermsAndConditions() {
        router.openTermsAndConditions()
    }

    override fun displayPrivacyPolicy() {
        router.openPrivacyPolicy()
    }

    override fun displayConfirmationAlert() {
        val dialog = AlertDialog.Builder(this, R.style.Dialog)
            .setMessage(R.string.paywall_one_time_offer_close_confirmation)
            .setCancelable(false)
            .setPositiveButton(R.string.paywall_close_the_discount) { _, _ ->
                interactor.requestClose()
            }
            .setNegativeButton(R.string.paywall_go_back) { _, _ ->
                // Dismiss only
            }
            .create()

        dialog.show()

        dialog.getButton(AlertDialog.BUTTON_NEGATIVE)?.let { button ->
            button.setTextColor(getColor(R.color.maya_blue))
            (button.layoutParams as? LinearLayout.LayoutParams)?.apply {
                gravity = Gravity.CENTER
                button.layoutParams = this
            }
        }

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)?.let { button ->
            button.setTextColor(getColor(R.color.bittersweet))
            (button.layoutParams as? LinearLayout.LayoutParams)?.apply {
                gravity = Gravity.CENTER
                button.layoutParams = this
            }
        }
    }

    override fun displaySuccessScreen(successVideoUrl: String) {
        releaseBackgroundVideoPlayer()
        binding.successScreen.showSuccessScreen(successVideoUrl)
    }

    override fun setActivityResult(result: Int) {
        setResult(result)
    }

    override fun closeActivity() {
        router.closeActivity()
    }

    override fun displayPriceAndDurationText(trialPeriod: Int, price: String, offerDuration: OfferDuration) {
        val quantityString = when (offerDuration) {
            OfferDuration.THREE_MONTH -> resources.getQuantityString(
                R.plurals.common_plural_months,
                offerDuration.duration,
                offerDuration.duration
            )
            OfferDuration.ANNUAL -> resources.getQuantityString(
                R.plurals.common_plural_years_without_digits,
                offerDuration.duration
            )
            OfferDuration.WEEKLY -> resources.getQuantityString(
                R.plurals.common_plural_weeks_without_digits,
                offerDuration.duration
            )
            OfferDuration.MONTHLY -> resources.getQuantityString(
                R.plurals.common_plural_months_without_digits,
                offerDuration.duration
            )
        }

        val pricePerPeriod = "$price / $quantityString"

        if (trialPeriod <= 0) return

        val trialDays = resources.getQuantityString(
            R.plurals.common_plural_days,
            trialPeriod,
            trialPeriod
        )
        val freeTrialText = getString(R.string.paywall_some_days_free, trialDays)
        val thenPriceText = getString(R.string.paywall_then_price_per_period, pricePerPeriod)
        val spannableString = SpannableString("$freeTrialText $thenPriceText")
        val startIndex = spannableString.indexOf(freeTrialText)
        spannableString.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)),
            startIndex,
            startIndex + freeTrialText.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        binding.mainOfferScreen.fullPriceOfferScreen.priceTextView.text = spannableString
        binding.trialGuideScreen.fullPriceOfferScreen.priceTextView.text = spannableString
    }

    override fun displayFirstPaywallClosedBroadcast() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(Intent(FIRST_PAYWALL_CLOSED_ACTION))
    }

    override fun displayFirstLaunchLanguage() {
        router.openFirstLaunchLanguage()
    }

    override fun onStop() {
        super.onStop()
        for (state in videoPlayersStates) {
            state.player.pause()
            state.isPlaying = false
        }
    }

    override fun onStart() {
        super.onStart()
        if (isFirstStart) {
            isFirstStart = false
        } else {
            updateVideoPlayersState()
        }
    }

    private fun updateVideoPlayersState() {
        for (state in videoPlayersStates) {
            if (state.surfaceView.isVisibleOnScreen()) {
                if (!state.isPlaying) {
                    state.isPlaying = true
                    state.player.play()
                }
            } else if (state.isPlaying) {
                state.isPlaying = false
                state.player.pause()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        offerTimer.stop()
        releaseBackgroundVideoPlayer()
    }

    private fun releaseBackgroundVideoPlayer() {
        for (state in videoPlayersStates) {
            state.player.stop()
            state.player.release()
            state.isPlaying = false
        }
        videoPlayersStates.clear()
    }

    private data class VideoPlayerState(
        val player: ExoPlayer,
        val surfaceView: SurfaceView,
        var isPlaying: Boolean = false
    )

    companion object {
        /** The subscription plans page is removed. */
        const val PLANS_PAGE_ENABLED = false
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val FIRST_PAYWALL_CLOSED_ACTION = "FIRST_PAYWALL_CLOSED_ACTION"
    }
}
