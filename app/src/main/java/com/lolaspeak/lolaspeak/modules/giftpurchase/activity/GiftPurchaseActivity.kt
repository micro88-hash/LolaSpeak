package com.lolaspeak.lolaspeak.modules.giftpurchase.activity

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.FileProvider
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseBinding
import com.lolaspeak.lolaspeak.extensions.copyRawFileToFile
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.giftpurchase.GiftPurchaseConfigurator
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.io.File

class GiftPurchaseActivity : LocalizedActivity(), GiftPurchaseActivityInput {

    private lateinit var interactor: GiftPurchaseInteractorInput
    private lateinit var router: GiftPurchaseRouterInput
    private lateinit var binding: ActivityGiftPurchaseBinding
    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGiftPurchaseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GiftPurchaseConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GiftPurchaseInteractorInput, router: GiftPurchaseRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        val giftPurchaseScreen = binding.giftPurchaseScreen
        giftPurchaseScreen.purchaseCloseButton.setOnClickListener {
            interactor.requestToClose()
        }
        giftPurchaseScreen.twelveMonthsOption.setOnClickListener {
            giftPurchaseScreen.twelveMonthsOption.performHapticFeedback()
            interactor.requestOfferByDuration(OfferDuration.ANNUAL)
        }
        giftPurchaseScreen.threeMonthsOption.setOnClickListener {
            giftPurchaseScreen.threeMonthsOption.performHapticFeedback()
            interactor.requestOfferByDuration(OfferDuration.THREE_MONTH)
        }
        giftPurchaseScreen.continueButton.background =
            BackgroundFactory.primaryButton(this)
        giftPurchaseScreen.continueButton.setOnClickListener {
            giftPurchaseScreen.continueButton.performHapticFeedback()
            interactor.requestPayment(this)
        }

        val giftShareScreen = binding.giftShareScreen
        giftShareScreen.shareCloseButton.setOnClickListener {
            interactor.close()
        }
        giftShareScreen.copyIcon.background =
            BackgroundFactory.normalTextInput(this, 12f, 1f)
        giftShareScreen.copyCodeButton.background =
            BackgroundFactory.secondaryButton(this)
        giftShareScreen.copyCodeButton.setOnClickListener {
            interactor.requestActivationCodeCopy()
        }
        giftShareScreen.shareButton.background =
            BackgroundFactory.primaryButton(this)
        giftShareScreen.shareButton.setOnClickListener {
            interactor.requestActivationCodeShare()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayRepeatTap() {
        interactor.requestPayment(this)
    }

    override fun displayPriceData(annualPrice: String, threeMonthPrice: String) {
        val giftPurchaseScreen = binding.giftPurchaseScreen
        giftPurchaseScreen.twelveMonthsPeriodText.text =
            resources.getQuantityString(R.plurals.common_plural_months, 12, 12)
        giftPurchaseScreen.threeMonthsPeriodText.text =
            resources.getQuantityString(R.plurals.common_plural_months, 3, 3)
        giftPurchaseScreen.twelveMonthsPriceText.text = annualPrice
        giftPurchaseScreen.threeMonthsPriceText.text = threeMonthPrice
    }

    override fun displayOptionsAnimation(currentOfferDuration: OfferDuration) {
        when (currentOfferDuration) {
            OfferDuration.ANNUAL -> {
                animateOption(OfferDuration.ANNUAL, true)
                animateOption(OfferDuration.THREE_MONTH, false)
            }
            OfferDuration.THREE_MONTH -> {
                animateOption(OfferDuration.THREE_MONTH, true)
                animateOption(OfferDuration.ANNUAL, false)
            }
            else -> {
            }
        }
    }

    override fun displayCloseAlert() {
        AlertDialog.Builder(this, R.style.Dialog)
            .setMessage(R.string.screen_gift_purchase_available_in_profile)
            .setCancelable(false)
            .setPositiveButton(R.string.common_got_it) { _, _ ->
                interactor.close()
            }
            .create()
            .show()
    }

    override fun displayPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String) {
        val giftShareScreen = binding.giftShareScreen
        when (purchasedDuration) {
            3 -> giftShareScreen.giftLogo.setImageResource(R.drawable.gift_purchase_completed_box)
            12 -> giftShareScreen.giftLogo.setImageResource(R.drawable.gift_purchase_completed_heart)
        }
        giftShareScreen.purchasedPeriodText.text = resources.getQuantityString(
            R.plurals.common_plural_months_of_premium,
            purchasedDuration,
            purchasedDuration
        )
        val animator = ObjectAnimator.ofFloat(giftShareScreen.starImage, View.ROTATION, 0f, 360f)
        animator.duration = 30000L
        animator.repeatCount = ObjectAnimator.INFINITE
        animator.interpolator = LinearInterpolator()
        animator.start()
        starImageAnimator = animator
        giftShareScreen.activationCodeText.text = generatedGiftCode
        binding.viewPager.currentItem = 1
    }

    override fun displayActivationCodeCopy(generatedGiftCode: String) {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Generated Gift Code", generatedGiftCode))
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(this, R.string.common_copied_to_clipboard, Toast.LENGTH_SHORT).show()
        }
    }

    override fun displayActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String) {
        val file = File(filesDir, "gift_image.jpg")
        file.deleteOnExit()
        val copied = when (purchasedDuration) {
            3 -> copyRawFileToFile(R.raw.gift_3_months_image, file.absolutePath)
            12 -> copyRawFileToFile(R.raw.gift_12_months_image, file.absolutePath)
            else -> false
        }
        if (copied) {
            val uri = FileProvider.getUriForFile(this, packageName, file)
            val months = resources.getQuantityString(
                R.plurals.common_plural_months,
                purchasedDuration,
                purchasedDuration
            )
            val text = getString(
                R.string.screen_gift_purchase_share_text_content,
                months,
                generatedGiftCode
            )
            router.openActivationCodeShare(uri, text)
        }
    }

    override fun displayContinueButtonState(loading: Boolean) {
        val giftPurchaseScreen = binding.giftPurchaseScreen
        if (loading) {
            giftPurchaseScreen.continueButtonProgress.visibility = View.VISIBLE
            giftPurchaseScreen.continueButton.text = ""
        } else {
            giftPurchaseScreen.continueButtonProgress.visibility = View.GONE
            giftPurchaseScreen.continueButton.text = resources.getString(R.string.common_continue)
        }
    }

    private fun animateOption(offerDuration: OfferDuration, selected: Boolean) {
        val giftPurchaseScreen = binding.giftPurchaseScreen
        val optionBox = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsOptionBox
        } else {
            giftPurchaseScreen.threeMonthsOptionBox
        }
        val bgSelected = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsBgSelected
        } else {
            giftPurchaseScreen.threeMonthsBgSelected
        }
        val borderSelected = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsBorderSelected
        } else {
            giftPurchaseScreen.threeMonthsBorderSelected
        }
        val borderDeselected = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsBorderDeselected
        } else {
            giftPurchaseScreen.threeMonthsBorderDeselected
        }
        val selectedIcon = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsSelectedIcon
        } else {
            giftPurchaseScreen.threeMonthsSelectedIcon
        }
        val logo = if (offerDuration == OfferDuration.ANNUAL) {
            giftPurchaseScreen.twelveMonthsLogo
        } else {
            giftPurchaseScreen.threeMonthsLogo
        }
        val targetHeight = if (selected) {
            UIHelper.dip2px(this, 240f)
        } else {
            UIHelper.dip2px(this, 216f)
        }
        val heightAnimator = ValueAnimator.ofInt(optionBox.height, targetHeight)
        heightAnimator.interpolator = LinearInterpolator()
        heightAnimator.duration = 250L
        heightAnimator.addUpdateListener { animator ->
            val height = animator.animatedValue as Int
            val layoutParams = optionBox.layoutParams
            layoutParams.height = height
            optionBox.layoutParams = layoutParams
        }
        heightAnimator.start()
        val alpha = if (selected) 1f else 0f
        bgSelected.animate().alpha(alpha).setDuration(250L).withLayer().start()
        borderSelected.animate().alpha(alpha).setDuration(250L).withLayer().start()
        borderDeselected.animate().alpha(if (selected) 0f else 1f).setDuration(250L).withLayer().start()
        selectedIcon.animate().alpha(alpha).setDuration(250L).withLayer().start()
        val scale = if (selected) 1f else 0.8f
        logo.animate().scaleX(scale).scaleY(scale).setDuration(250L).withLayer().start()
    }

    override fun onDestroy() {
        super.onDestroy()
        starImageAnimator?.cancel()
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
    }
}
