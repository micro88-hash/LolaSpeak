package com.lolaspeak.lolaspeak.modules.familyplanadd.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.common.C
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanAddBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.familyplanadd.FamilyPlanAddConfigurator
import com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractorInput
import com.lolaspeak.lolaspeak.modules.familyplanadd.router.FamilyPlanAddRouterInput
import com.r0adkll.slidr.Slidr
class FamilyPlanAddActivity : LocalizedActivity implements FamilyPlanAddActivityInput {
    private var xi: ,
    private var interactor: FamilyPlanAddInteractorInput
    private var router: FamilyPlanAddRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFamilyPlanAddBinding = ActivityFamilyPlanAddBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        FamilyPlanAddConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: FamilyPlanAddInteractorInput, router: FamilyPlanAddRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFamilyPlanAddBinding: ActivityFamilyPlanAddBinding = binding
        if (activityFamilyPlanAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanAddBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = FamilyPlanAddActivity.configureView$lambda$0$0(FamilyPlanAddActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityFamilyPlanAddBinding.backButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanAddActivity.configureView$lambda$0$1(FamilyPlanAddActivity.this, view)
        })
        val familyPlanAddActivity: FamilyPlanAddActivity = this
        activityFamilyPlanAddBinding.textEdit.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, familyPlanAddActivity, 0.0f, 0.0f, 6, null))
        activityFamilyPlanAddBinding.textEdit.setOnEditorActionListener(TextView.OnEditorActionListener() {             override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean configureView$lambda$0$2
        configureView$lambda$0$2 = FamilyPlanAddActivity.configureView$lambda$0$2(ActivityFamilyPlanAddBinding.this, this, textView, i, keyEvent)
        return configureView$lambda$0$2
        })
        activityFamilyPlanAddBinding.sendButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, familyPlanAddActivity, 0.0f, 0.0f, 6, null))
        activityFamilyPlanAddBinding.sendButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanAddActivity.configureView$lambda$0$3(FamilyPlanAddActivity.this, activityFamilyPlanAddBinding, view)
        })
    }
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var activityFamilyPlanAddBinding: ActivityFamilyPlanAddBinding
    private var activityFamilyPlanAddBinding2: ActivityFamilyPlanAddBinding
    private var root: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var insets: return
    private var activityFamilyPlanAddBinding3: ActivityFamilyPlanAddBinding
    private var root2: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var insets: return
    private var familyPlanAddInteractorInput: FamilyPlanAddInteractorInput
    private var false: return
    private var sendButton: Button
    private var familyPlanAddInteractorInput: FamilyPlanAddInteractorInput
    private var true: return
    private var familyPlanAddInteractorInput: FamilyPlanAddInteractorInput
    private var text: CharSequence
    fun close(): Unit {
        val familyPlanAddRouterInput: FamilyPlanAddRouterInput = router
        if (familyPlanAddRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        familyPlanAddRouterInput = null
        familyPlanAddRouterInput.close()
    }
    fun displaySendButtonState(enabled: Boolean): Unit {
        val activityFamilyPlanAddBinding: ActivityFamilyPlanAddBinding = binding
        if (activityFamilyPlanAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanAddBinding = null
        activityFamilyPlanAddBinding.sendButton.setEnabled(enabled)
    }
    fun displayButtonLoader(visible: Boolean): Unit {
        val activityFamilyPlanAddBinding: ActivityFamilyPlanAddBinding = binding
        if (activityFamilyPlanAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanAddBinding = null
        if (visible) {
        activityFamilyPlanAddBinding.progressButton.setVisibility(0)
        activityFamilyPlanAddBinding.sendButton.setText("")
        } else {
        activityFamilyPlanAddBinding.progressButton.setVisibility(8)
        activityFamilyPlanAddBinding.sendButton.setText(R.string.settings_family_members_sending_action_button)
    }
    fun displayIncorrectEmailBanner(): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.ERROR).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
        val string: String = getString(R.string.screen_setting_auth_error_incorrect_email)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        duration.title(string).show()
    }
    fun displayHideKeyboard(): Unit {
        val activityFamilyPlanAddBinding: ActivityFamilyPlanAddBinding = binding
        if (activityFamilyPlanAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanAddBinding = null
        val textEdit: EditText = activityFamilyPlanAddBinding.textEdit
        Intrinsics.checkNotNullExpressionValue(textEdit, "textEdit")
        ViewExtKt.hideKeyboard(textEdit)
    }
}
