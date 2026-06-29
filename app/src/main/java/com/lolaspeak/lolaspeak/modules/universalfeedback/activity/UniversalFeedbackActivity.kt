package com.lolaspeak.lolaspeak.modules.universalfeedback.activity

import android.content.res.Resources
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.media3.extractor.ts.TsExtractor
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityUniversalFeedbackBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.universalfeedback.UniversalFeedbackConfigurator
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouterInput
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class UniversalFeedbackActivity : LocalizedActivity implements UniversalFeedbackActivityInput {
    private var xi: ,
    private val FEEDBACK_SOURCE_EXTRA: String
    private val ITEM_ID_EXTRA: String
    private val RATE_EXTRA: String
    private val REASONS_EXTRA: String
    private var binding: ActivityUniversalFeedbackBinding
    private var interactor: UniversalFeedbackInteractorInput
    private var reasonAdapter: UserComplaintReasonAdapter
    private var router: UniversalFeedbackRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityUniversalFeedbackBinding = ActivityUniversalFeedbackBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val universalFeedbackInteractorInput: UniversalFeedbackInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        UniversalFeedbackConfigurator.INSTANCE.configure(this)
        configureView()
        val universalFeedbackInteractorInput2: UniversalFeedbackInteractorInput = interactor
        if (universalFeedbackInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        universalFeedbackInteractorInput = universalFeedbackInteractorInput2
        universalFeedbackInteractorInput.initialize()
    }
    fun configure(interactor: UniversalFeedbackInteractorInput, router: UniversalFeedbackRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityUniversalFeedbackBinding: ActivityUniversalFeedbackBinding = binding
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = null
        if (activityUniversalFeedbackBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityUniversalFeedbackBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = UniversalFeedbackActivity.configureView$lambda$0$0(ActivityUniversalFeedbackBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityUniversalFeedbackBinding.backButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UniversalFeedbackActivity.configureView$lambda$0$1(UniversalFeedbackActivity.this, view)
        })
        val universalFeedbackActivity: UniversalFeedbackActivity = this
        activityUniversalFeedbackBinding.reasonsRecyclerView.setLayoutManager(LinearLayoutManager(universalFeedbackActivity))
        reasonAdapter = UserComplaintReasonAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$2
        configureView$lambda$0$2 = UniversalFeedbackActivity.configureView$lambda$0$2(ActivityUniversalFeedbackBinding.this, this, (UserComplaintReasonItem) obj)
        return configureView$lambda$0$2
        })
        val recyclerView: RecyclerView = activityUniversalFeedbackBinding.reasonsRecyclerView
        val userComplaintReasonAdapter2: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        } else {
        userComplaintReasonAdapter = userComplaintReasonAdapter2
        recyclerView.setAdapter(userComplaintReasonAdapter)
        activityUniversalFeedbackBinding.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, universalFeedbackActivity, 0.0f, 0.0f, 6, null))
        val reasonTextInput: EditText = activityUniversalFeedbackBinding.reasonTextInput
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput")
        reasonTextInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput
        universalFeedbackInteractorInput = UniversalFeedbackActivity.interactor
        if (universalFeedbackInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        universalFeedbackInteractorInput = null
        if (text == null) {
        universalFeedbackInteractorInput.reasonTextChanged(text.toString())
        })
        activityUniversalFeedbackBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, universalFeedbackActivity, 0.0f, 0.0f, 6, null))
        activityUniversalFeedbackBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UniversalFeedbackActivity.configureView$lambda$0$4(ActivityUniversalFeedbackBinding.this, this, view)
        })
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
        UniversalFeedbackActivity.configureView$lambda$0$0$0(ActivityUniversalFeedbackBinding.this)
    }
    private var insets: return
    private var root2: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var insets: return
    private var universalFeedbackInteractorInput: UniversalFeedbackInteractorInput
    private var reasonsRecyclerView: RecyclerView
    private var universalFeedbackInteractorInput: UniversalFeedbackInteractorInput
    private var reasonTextInput: EditText
    private var universalFeedbackInteractorInput: UniversalFeedbackInteractorInput
    fun close(): Unit {
        val universalFeedbackRouterInput: UniversalFeedbackRouterInput = router
        if (universalFeedbackRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        universalFeedbackRouterInput = null
        universalFeedbackRouterInput.close()
    }
    fun displayUserComplaintReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val userComplaintReasonAdapter: UserComplaintReasonAdapter = reasonAdapter
        if (userComplaintReasonAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter")
        userComplaintReasonAdapter = null
        userComplaintReasonAdapter.submitList(reasons)
    }
    fun displayNoComplaintReasons(): Unit {
        val activityUniversalFeedbackBinding: ActivityUniversalFeedbackBinding = binding
        val activityUniversalFeedbackBinding2: ActivityUniversalFeedbackBinding = null
        if (activityUniversalFeedbackBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityUniversalFeedbackBinding = null
        activityUniversalFeedbackBinding.reasonsRecyclerView.setVisibility(8)
        val activityUniversalFeedbackBinding3: ActivityUniversalFeedbackBinding = binding
        if (activityUniversalFeedbackBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityUniversalFeedbackBinding2 = activityUniversalFeedbackBinding3
        val reasonTextInput: EditText = activityUniversalFeedbackBinding2.reasonTextInput
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput")
        val editText: EditText = reasonTextInput
        val layoutParams: LayoutParams = editText.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = UIHelper.dip2px(this, 340.0f)
        editText.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun displayContinueButtonState(enabled: Boolean): Unit {
        val activityUniversalFeedbackBinding: ActivityUniversalFeedbackBinding = binding
        if (activityUniversalFeedbackBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityUniversalFeedbackBinding = null
        activityUniversalFeedbackBinding.continueButton.setEnabled(enabled)
    }
    fun displayActivityResult(): Unit {
        setResult(-1)
    }
}
