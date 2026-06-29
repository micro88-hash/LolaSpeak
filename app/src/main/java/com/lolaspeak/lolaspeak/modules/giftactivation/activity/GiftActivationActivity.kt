package com.lolaspeak.lolaspeak.modules.giftactivation.activity

import android.content.DialogInterface
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftActivationBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.giftactivation.GiftActivationConfigurator
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouterInput
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.text.StringsKt
class GiftActivationActivity : LocalizedActivity implements GiftActivationActivityInput {
    private var xi: ,
    private var interactor: GiftActivationInteractorInput
    private var router: GiftActivationRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGiftActivationBinding = ActivityGiftActivationBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GiftActivationConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: GiftActivationInteractorInput, router: GiftActivationRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGiftActivationBinding: ActivityGiftActivationBinding = binding
        if (activityGiftActivationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding = null
        activityGiftActivationBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftActivationActivity.configureView$lambda$0$0(GiftActivationActivity.this, view)
        })
        val giftActivationActivity: GiftActivationActivity = this
        activityGiftActivationBinding.codeInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, giftActivationActivity, 0.0f, 0.0f, 6, null))
        activityGiftActivationBinding.codeInput.setOnEditorActionListener(TextView.OnEditorActionListener() {             override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean configureView$lambda$0$1
        configureView$lambda$0$1 = GiftActivationActivity.configureView$lambda$0$1(GiftActivationActivity.this, textView, i, keyEvent)
        return configureView$lambda$0$1
        })
        activityGiftActivationBinding.applyButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftActivationActivity, 0.0f, 0.0f, 6, null))
        activityGiftActivationBinding.applyButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftActivationActivity.processActivationCode()
        })
        activityGiftActivationBinding.successScreen.setOnStartButtonClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$3
        configureView$lambda$0$3 = GiftActivationActivity.configureView$lambda$0$3(GiftActivationActivity.this)
        return configureView$lambda$0$3
        })
        activityGiftActivationBinding.successScreen.setOnVideoCompletionListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = GiftActivationActivity.configureView$lambda$0$4(GiftActivationActivity.this)
        return configureView$lambda$0$4
        })
    }
    fun processActivationCode(): Unit {
        val activityGiftActivationBinding: ActivityGiftActivationBinding = binding
        val giftActivationInteractorInput: GiftActivationInteractorInput = null
        if (activityGiftActivationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding = null
        val codeInput: EditText = activityGiftActivationBinding.codeInput
        Intrinsics.checkNotNullExpressionValue(codeInput, "codeInput")
        ViewExtKt.performHapticFeedback(codeInput)
        val activityGiftActivationBinding2: ActivityGiftActivationBinding = binding
        if (activityGiftActivationBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding2 = null
        val codeInput2: EditText = activityGiftActivationBinding2.codeInput
        Intrinsics.checkNotNullExpressionValue(codeInput2, "codeInput")
        ViewExtKt.hideKeyboard(codeInput2)
        val activityGiftActivationBinding3: ActivityGiftActivationBinding = binding
        if (activityGiftActivationBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding3 = null
        val text: CharSequence = activityGiftActivationBinding3.codeInput.getText()
        if (text == null) {
        text = ""
        val obj: String = trim(text).toString()
        if (obj.length() > 0) {
        val giftActivationInteractorInput2: GiftActivationInteractorInput = interactor
        if (giftActivationInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        giftActivationInteractorInput = giftActivationInteractorInput2
        giftActivationInteractorInput.requestCodeActivation(obj)
    }
    fun close(): Unit {
        val giftActivationRouterInput: GiftActivationRouterInput = router
        if (giftActivationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftActivationRouterInput = null
        giftActivationRouterInput.close()
    }
    fun displayApplyButtonState(loading: Boolean): Unit {
        val activityGiftActivationBinding: ActivityGiftActivationBinding = binding
        if (activityGiftActivationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding = null
        if (loading) {
        activityGiftActivationBinding.applyButtonProgress.setVisibility(0)
        activityGiftActivationBinding.applyButton.setText("")
        } else {
        activityGiftActivationBinding.applyButtonProgress.setVisibility(8)
        activityGiftActivationBinding.applyButton.setText(getResources().getString(R.string.common_apply))
    }
    fun displaySuccessDialog(totalMonths: Int): Unit {
        val string: String = getString(R.string.screen_gift_activation_successful_message, Object[]{Integer.valueOf(totalMonths)})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_gift_activation_successful_title).setMessage(string).setCancelable(false).setPositiveButton(R.string.common_ok, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        GiftActivationActivity.displaySuccessDialog$lambda$0(GiftActivationActivity.this, dialogInterface, i)
        }).create().show()
    }
    private var giftActivationInteractorInput: GiftActivationInteractorInput
    fun displayFailedDialog(): Unit {
        AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_gift_activation_failed_title).setMessage(R.string.screen_gift_activation_failed_message).setCancelable(false).setPositiveButton(R.string.common_ok, (DialogInterface.OnClickListener) null).create().show()
    }
    fun displaySuccessScreen(successVideoUrl: String): Unit {
        val activityGiftActivationBinding: ActivityGiftActivationBinding = binding
        if (activityGiftActivationBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftActivationBinding = null
        activityGiftActivationBinding.successScreen.showSuccessScreen(successVideoUrl)
    }
    fun displayJourneyScreen(): Unit {
        val giftActivationRouterInput: GiftActivationRouterInput = router
        if (giftActivationRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftActivationRouterInput = null
        giftActivationRouterInput.openMainActivity()
    }
}
