package com.lolaspeak.lolaspeak.modules.giftpurchase.activity

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.content.ClipData
import android.content.ClipboardManager
import android.content.DialogInterface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Property
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.FileProvider
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientBorderView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseBinding
import com.lolaspeak.lolaspeak.databinding.GiftPurchaseScreenBinding
import com.lolaspeak.lolaspeak.databinding.GiftShareScreenBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.giftpurchase.GiftPurchaseConfigurator
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import java.io.File
class GiftPurchaseActivity : LocalizedActivity implements GiftPurchaseActivityInput {
    private var k: ,
    private var binding: ActivityGiftPurchaseBinding
    private var interactor: GiftPurchaseInteractorInput
    private var router: GiftPurchaseRouterInput
    private var starImageAnimator: ObjectAnimator
    private var mv: 3,
    private var iArr: Array<Int>
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGiftPurchaseBinding = ActivityGiftPurchaseBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val giftPurchaseInteractorInput: GiftPurchaseInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GiftPurchaseConfigurator.INSTANCE.configure(this)
        configureView()
        val giftPurchaseInteractorInput2: GiftPurchaseInteractorInput = interactor
        if (giftPurchaseInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        giftPurchaseInteractorInput = giftPurchaseInteractorInput2
        giftPurchaseInteractorInput.initialize()
    }
    fun configure(interactor: GiftPurchaseInteractorInput, router: GiftPurchaseRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGiftPurchaseBinding: ActivityGiftPurchaseBinding = binding
        val activityGiftPurchaseBinding2: ActivityGiftPurchaseBinding = null
        if (activityGiftPurchaseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseBinding = null
        val giftPurchaseScreenBinding: GiftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen
        giftPurchaseScreenBinding.purchaseCloseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$0$0(GiftPurchaseActivity.this, view)
        })
        giftPurchaseScreenBinding.twelveMonthsOption.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$0$1(GiftPurchaseScreenBinding.this, this, view)
        })
        giftPurchaseScreenBinding.threeMonthsOption.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$0$2(GiftPurchaseScreenBinding.this, this, view)
        })
        val giftPurchaseActivity: GiftPurchaseActivity = this
        giftPurchaseScreenBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null))
        giftPurchaseScreenBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$0$3(GiftPurchaseScreenBinding.this, this, view)
        })
        val activityGiftPurchaseBinding3: ActivityGiftPurchaseBinding = binding
        if (activityGiftPurchaseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGiftPurchaseBinding2 = activityGiftPurchaseBinding3
        val giftShareScreenBinding: GiftShareScreenBinding = activityGiftPurchaseBinding2.giftShareScreen
        giftShareScreenBinding.shareCloseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$1$0(GiftPurchaseActivity.this, view)
        })
        giftShareScreenBinding.copyIcon.setBackground(BackgroundFactory.INSTANCE.normalTextInput(giftPurchaseActivity, 12.0f, 1.0f))
        giftShareScreenBinding.copyCodeButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null))
        giftShareScreenBinding.copyCodeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$1$1(GiftPurchaseActivity.this, view)
        })
        giftShareScreenBinding.shareButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null))
        giftShareScreenBinding.shareButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseActivity.configureView$lambda$1$2(GiftPurchaseActivity.this, view)
        })
    }
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var twelveMonthsOption: ConstraintLayout
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var threeMonthsOption: ConstraintLayout
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var continueButton: Button
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    fun close(): Unit {
        val giftPurchaseRouterInput: GiftPurchaseRouterInput = router
        if (giftPurchaseRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftPurchaseRouterInput = null
        giftPurchaseRouterInput.close()
    }
    fun displayRepeatTap(): Unit {
        val giftPurchaseInteractorInput: GiftPurchaseInteractorInput = interactor
        if (giftPurchaseInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        giftPurchaseInteractorInput = null
        giftPurchaseInteractorInput.requestPayment(this)
    }
    fun displayPriceData(annualPrice: String, threeMonthPrice: String): Unit {
        val activityGiftPurchaseBinding: ActivityGiftPurchaseBinding = binding
        if (activityGiftPurchaseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseBinding = null
        val giftPurchaseScreenBinding: GiftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen
        giftPurchaseScreenBinding.twelveMonthsPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months, 12, 12))
        giftPurchaseScreenBinding.threeMonthsPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months, 3, 3))
        giftPurchaseScreenBinding.twelveMonthsPriceText.setText(annualPrice)
        giftPurchaseScreenBinding.threeMonthsPriceText.setText(threeMonthPrice)
    }
    fun displayOptionsAnimation(currentOfferDuration: OfferDuration): Unit {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[currentOfferDuration.ordinal()]
        if (i == 1) {
        animateOption(OfferDuration.ANNUAL, true)
        animateOption(OfferDuration.THREE_MONTH, false)
        } else {
        if (i != 2) {
        return
        animateOption(OfferDuration.THREE_MONTH, true)
        animateOption(OfferDuration.ANNUAL, false)
    }
    fun displayCloseAlert(): Unit {
        AlertDialog.Builder(this, R.style.Dialog).setMessage(R.string.screen_gift_purchase_available_in_profile).setCancelable(false).setPositiveButton(R.string.common_got_it, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        GiftPurchaseActivity.displayCloseAlert$lambda$0(GiftPurchaseActivity.this, dialogInterface, i)
        }).create().show()
    }
    private var giftPurchaseInteractorInput: GiftPurchaseInteractorInput
    fun displayPurchaseCompleted(purchasedDuration: Int, generatedGiftCode: String): Unit {
        val activityGiftPurchaseBinding: ActivityGiftPurchaseBinding = binding
        val activityGiftPurchaseBinding2: ActivityGiftPurchaseBinding = null
        if (activityGiftPurchaseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseBinding = null
        val giftShareScreenBinding: GiftShareScreenBinding = activityGiftPurchaseBinding.giftShareScreen
        if (purchasedDuration == 3) {
        giftShareScreenBinding.giftLogo.setImageResource(R.drawable.gift_purchase_completed_box)
        } else if (purchasedDuration == 12) {
        giftShareScreenBinding.giftLogo.setImageResource(R.drawable.gift_purchase_completed_heart)
        giftShareScreenBinding.purchasedPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months_of_premium, purchasedDuration, Integer.valueOf(purchasedDuration)))
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(giftShareScreenBinding.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        giftShareScreenBinding.activationCodeText.setText(generatedGiftCode)
        val activityGiftPurchaseBinding3: ActivityGiftPurchaseBinding = binding
        if (activityGiftPurchaseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGiftPurchaseBinding2 = activityGiftPurchaseBinding3
        activityGiftPurchaseBinding2.viewPager.setCurrentItem(1)
    }
    fun displayActivationCodeCopy(generatedGiftCode: String): Unit {
        val systemService: Any = getSystemService("clipboard")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager")
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Generated Gift Code", generatedGiftCode))
        if (Build.VERSION.SDK_INT <= 32) {
        Toast.makeText(this, R.string.common_copied_to_clipboard, 0).show()
    }
    fun displayActivationCodeShare(purchasedDuration: Int, generatedGiftCode: String): Unit {
        boolean copyRawFileToFile
        val file: File = File(getFilesDir(), "gift_image.jpg")
        file.deleteOnExit()
        if (purchasedDuration == 3) {
        val i: Int = R.raw.gift_3_months_image
        val absolutePath: String = file.getAbsolutePath()
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)")
        copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i, absolutePath)
        } else if (purchasedDuration != 12) {
        copyRawFileToFile = false
        } else {
        val i2: Int = R.raw.gift_12_months_image
        val absolutePath2: String = file.getAbsolutePath()
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)")
        copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i2, absolutePath2)
        if (copyRawFileToFile) {
        val uriForFile: Uri = FileProvider.getUriForFile(this, getPackageName(), file)
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_months, purchasedDuration, Integer.valueOf(purchasedDuration))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val string: String = getString(R.string.screen_gift_purchase_share_text_content, Object[]{quantityString, generatedGiftCode})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val giftPurchaseRouterInput: GiftPurchaseRouterInput = router
        if (giftPurchaseRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftPurchaseRouterInput = null
        Intrinsics.checkNotNull(uriForFile)
        giftPurchaseRouterInput.openActivationCodeShare(uriForFile, string)
    }
    fun displayContinueButtonState(loading: Boolean): Unit {
        val activityGiftPurchaseBinding: ActivityGiftPurchaseBinding = binding
        if (activityGiftPurchaseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseBinding = null
        val giftPurchaseScreenBinding: GiftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen
        if (loading) {
        giftPurchaseScreenBinding.continueButtonProgress.setVisibility(0)
        giftPurchaseScreenBinding.continueButton.setText("")
        } else {
        giftPurchaseScreenBinding.continueButtonProgress.setVisibility(8)
        giftPurchaseScreenBinding.continueButton.setText(getResources().getString(R.string.common_continue))
    }
    fun animateOption(offerDuration: OfferDuration, selected: Boolean): Unit {
        int dip2px
        val activityGiftPurchaseBinding: ActivityGiftPurchaseBinding = binding
        if (activityGiftPurchaseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseBinding = null
        val giftPurchaseScreenBinding: GiftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen
        val constraintLayout: ConstraintLayout = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsOptionBox : giftPurchaseScreenBinding.threeMonthsOptionBox
        Intrinsics.checkNotNull(constraintLayout)
        val shapeableImageView: ShapeableImageView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBgSelected : giftPurchaseScreenBinding.threeMonthsBgSelected
        Intrinsics.checkNotNull(shapeableImageView)
        val view: View = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBorderSelected : giftPurchaseScreenBinding.threeMonthsBorderSelected
        Intrinsics.checkNotNull(view)
        val gradientBorderView: GradientBorderView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBorderDeselected : giftPurchaseScreenBinding.threeMonthsBorderDeselected
        Intrinsics.checkNotNull(gradientBorderView)
        val view2: View = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsSelectedIcon : giftPurchaseScreenBinding.threeMonthsSelectedIcon
        Intrinsics.checkNotNull(view2)
        val imageView: ImageView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsLogo : giftPurchaseScreenBinding.threeMonthsLogo
        Intrinsics.checkNotNull(imageView)
        if (selected) {
        dip2px = UIHelper.dip2px(this, 240.0f)
        } else {
        dip2px = UIHelper.dip2px(this, 216.0f)
        val ofInt: ValueAnimator = ValueAnimator.ofInt(constraintLayout.getHeight(), dip2px)
        ofInt.setInterpolator(LinearInterpolator())
        ofInt.setDuration(250L)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        GiftPurchaseActivity.animateOption$lambda$0$0(ConstraintLayout.this, valueAnimator)
        })
        ofInt.start()
        shapeableImageView.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start()
        view.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start()
        gradientBorderView.animate().alpha(selected ? 0.0f : 1.0f).setDuration(250L).withLayer().start()
        view2.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start()
        val f: Float = selected ? 1.0f : 0.8f
        imageView.animate().scaleX(f).scaleY(f).setDuration(250L).withLayer().start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var constraintLayout2: ConstraintLayout
    private var layoutParams: LayoutParams
    fun onDestroy(): Unit {
        super.onDestroy()
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
    }
}
