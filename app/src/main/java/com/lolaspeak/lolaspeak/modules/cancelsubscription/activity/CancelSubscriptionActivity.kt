package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity

import android.content.DialogInterface
import android.content.res.Resources
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.media3.extractor.ts.TsExtractor
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityCancelSubscriptionBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.cancelsubscription.CancelSubscriptionConfigurator
import com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput
import com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class CancelSubscriptionActivity : LocalizedActivity implements CancelSubscriptionActivityInput {
    private var xi: ,
    private var interactor: CancelSubscriptionInteractorInput
    private var reasonAdapter: UserComplaintReasonAdapter
    private var router: CancelSubscriptionRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityCancelSubscriptionBinding = ActivityCancelSubscriptionBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        CancelSubscriptionConfigurator.INSTANCE.configure(this)
        configureView()
        val cancelSubscriptionInteractorInput2: CancelSubscriptionInteractorInput = interactor
        if (cancelSubscriptionInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        cancelSubscriptionInteractorInput = cancelSubscriptionInteractorInput2
        cancelSubscriptionInteractorInput.initialize()
    }
    fun configure(interactor: CancelSubscriptionInteractorInput, router: CancelSubscriptionRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = CancelSubscriptionActivity.configureView$lambda$0(CancelSubscriptionActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding = binding
        val activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding = null
        if (activityCancelSubscriptionBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding = null
        activityCancelSubscriptionBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CancelSubscriptionActivity.configureView$lambda$1(CancelSubscriptionActivity.this, view)
        })
        val activityCancelSubscriptionBinding3: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding3 = null
        activityCancelSubscriptionBinding3.backButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CancelSubscriptionActivity.configureView$lambda$2(CancelSubscriptionActivity.this, view)
        })
        val activityCancelSubscriptionBinding4: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding4 = null
        val cancelSubscriptionActivity: CancelSubscriptionActivity = this
        activityCancelSubscriptionBinding4.reasonsRecyclerView.setLayoutManager(LinearLayoutManager(cancelSubscriptionActivity))
        reasonAdapter = UserComplaintReasonAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$3
        configureView$lambda$3 = CancelSubscriptionActivity.configureView$lambda$3(CancelSubscriptionActivity.this, (UserComplaintReasonItem) obj)
        return configureView$lambda$3
        })
        val activityCancelSubscriptionBinding5: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding5 = null
        val recyclerView: RecyclerView = activityCancelSubscriptionBinding5.reasonsRecyclerView
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        userComplaintReasonAdapter = null
        recyclerView.setAdapter(userComplaintReasonAdapter)
        val activityCancelSubscriptionBinding6: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding6 = null
        activityCancelSubscriptionBinding6.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, cancelSubscriptionActivity, 0.0f, 0.0f, 6, null))
        val activityCancelSubscriptionBinding7: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding7 = null
        val reasonTextInput: EditText = activityCancelSubscriptionBinding7.reasonTextInput
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput")
        reasonTextInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput
        cancelSubscriptionInteractorInput = CancelSubscriptionActivity.interactor
        if (cancelSubscriptionInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        cancelSubscriptionInteractorInput = null
        if (text == null) {
        cancelSubscriptionInteractorInput.reasonTextChanged(text.toString())
        })
        val activityCancelSubscriptionBinding8: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding8 = null
        activityCancelSubscriptionBinding8.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, cancelSubscriptionActivity, 0.0f, 0.0f, 6, null))
        val activityCancelSubscriptionBinding9: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding9
        activityCancelSubscriptionBinding2.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CancelSubscriptionActivity.configureView$lambda$5(CancelSubscriptionActivity.this, view)
        })
    }
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding
    private var activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding
    private var root: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var activityCancelSubscriptionBinding3: ActivityCancelSubscriptionBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        CancelSubscriptionActivity.configureView$lambda$0$0(CancelSubscriptionActivity.this)
    }
    private var insets: return
    private var activityCancelSubscriptionBinding4: ActivityCancelSubscriptionBinding
    private var root2: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var insets: return
    private var activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    private var activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    private var reasonsRecyclerView: RecyclerView
    private var cancelSubscriptionInteractorInput2: CancelSubscriptionInteractorInput
    private var activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    private var reasonTextInput: EditText
    private var activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding
    private var continueButton: Button
    private var cancelSubscriptionInteractorInput2: CancelSubscriptionInteractorInput
    fun close(): Unit {
        val cancelSubscriptionRouterInput: CancelSubscriptionRouterInput = router
        if (cancelSubscriptionRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        cancelSubscriptionRouterInput = null
        cancelSubscriptionRouterInput.close()
    }
    fun displayCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        userComplaintReasonAdapter = null
        userComplaintReasonAdapter.submitList(reasons)
    }
    fun displayContinueButtonState(enabled: Boolean): Unit {
        val activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding = null
        activityCancelSubscriptionBinding.continueButton.setEnabled(enabled)
    }
    fun displayConfirmationAlert(): Unit {
        AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_settings_cancel_subscription_alert_title).setMessage(R.string.screen_settings_cancel_subscription_alert_message).setCancelable(false).setPositiveButton(R.string.common_ok, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        CancelSubscriptionActivity.displayConfirmationAlert$lambda$0(CancelSubscriptionActivity.this, dialogInterface, i)
        }).setNegativeButton(R.string.common_cancel, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        CancelSubscriptionActivity.displayConfirmationAlert$lambda$1(dialogInterface, i)
        }).create().show()
    }
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    fun displayStoreInstructions(): Unit {
        val activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding = binding
        val activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding = null
        if (activityCancelSubscriptionBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding = null
        activityCancelSubscriptionBinding.continueButton.setText(R.string.screen_settings_cancel_subscription_open_google_play)
        val activityCancelSubscriptionBinding3: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding3 = null
        activityCancelSubscriptionBinding3.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CancelSubscriptionActivity.displayStoreInstructions$lambda$0(CancelSubscriptionActivity.this, view)
        })
        val activityCancelSubscriptionBinding4: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding4
        val storeInstructionsContainer: LinearLayout = activityCancelSubscriptionBinding2.storeInstructionsContainer
        Intrinsics.checkNotNullExpressionValue(storeInstructionsContainer, "storeInstructionsContainer")
        displayInstructions(storeInstructionsContainer)
    }
    private var activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding
    private var cancelSubscriptionInteractorInput: CancelSubscriptionInteractorInput
    private var continueButton: Button
    private var cancelSubscriptionInteractorInput2: CancelSubscriptionInteractorInput
    fun displayWebInstructions(): Unit {
        val activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding = binding
        val activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding = null
        if (activityCancelSubscriptionBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding = null
        activityCancelSubscriptionBinding.continueButton.setVisibility(8)
        val activityCancelSubscriptionBinding3: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding3
        val webInstructionsContainer: ConstraintLayout = activityCancelSubscriptionBinding2.webInstructionsContainer
        Intrinsics.checkNotNullExpressionValue(webInstructionsContainer, "webInstructionsContainer")
        displayInstructions(webInstructionsContainer)
    }
    fun displayInstructions(instructionsContainer: View): Unit {
        val activityCancelSubscriptionBinding: ActivityCancelSubscriptionBinding = binding
        val activityCancelSubscriptionBinding2: ActivityCancelSubscriptionBinding = null
        if (activityCancelSubscriptionBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding = null
        val continueButton: Button = activityCancelSubscriptionBinding.continueButton
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton")
        ViewExtKt.performHapticFeedback(continueButton)
        val activityCancelSubscriptionBinding3: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding3 = null
        activityCancelSubscriptionBinding3.reasonsContainer.setVisibility(8)
        instructionsContainer.setVisibility(0)
        val activityCancelSubscriptionBinding4: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCancelSubscriptionBinding4 = null
        activityCancelSubscriptionBinding4.backButton.setVisibility(8)
        val activityCancelSubscriptionBinding5: ActivityCancelSubscriptionBinding = binding
        if (activityCancelSubscriptionBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding5
        activityCancelSubscriptionBinding2.closeButton.setVisibility(0)
    }
    fun displayGooglePlayStartScreen(): Unit {
        ContextExtKt.openGooglePlayStartScreen(this)
    }
}
