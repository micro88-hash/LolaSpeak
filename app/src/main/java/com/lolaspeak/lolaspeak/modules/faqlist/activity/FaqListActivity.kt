package com.lolaspeak.lolaspeak.modules.faqlist.activity

import android.content.res.Resources
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.media3.extractor.ts.TsExtractor
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFaqListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.faqlist.FaqListConfigurator
import com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter
import com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
import com.lolaspeak.lolaspeak.modules.faqlist.router.FaqListRouterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FaqListActivity : LocalizedActivity implements FaqListActivityInput {
    private var xi: ,
    private var faqListItemAdapter: FaqListItemAdapter
    private var interactor: FaqListInteractorInput
    private var router: FaqListRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFaqListBinding = ActivityFaqListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val faqListInteractorInput: FaqListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        FaqListConfigurator.INSTANCE.configure(this)
        configureView()
        val faqListInteractorInput2: FaqListInteractorInput = interactor
        if (faqListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        faqListInteractorInput = faqListInteractorInput2
        faqListInteractorInput.initialize()
    }
    fun configure(interactor: FaqListInteractorInput, router: FaqListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFaqListBinding: ActivityFaqListBinding = binding
        val faqListItemAdapter: FaqListItemAdapter = null
        if (activityFaqListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqListBinding = null
        activityFaqListBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FaqListActivity.configureView$lambda$0$0(FaqListActivity.this, view)
        })
        val faqListActivity: FaqListActivity = this
        activityFaqListBinding.faqRecyclerView.setLayoutManager(LinearLayoutManager(faqListActivity))
        faqListItemAdapter = FaqListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = FaqListActivity.configureView$lambda$0$1(FaqListActivity.this, activityFaqListBinding, (FaqItem) obj)
        return configureView$lambda$0$1
        })
        val recyclerView: RecyclerView = activityFaqListBinding.faqRecyclerView
        val faqListItemAdapter2: FaqListItemAdapter = faqListItemAdapter
        if (faqListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("faqListItemAdapter")
        } else {
        faqListItemAdapter = faqListItemAdapter2
        recyclerView.setAdapter(faqListItemAdapter)
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$2
        configureView$lambda$0$2 = FaqListActivity.configureView$lambda$0$2(ActivityFaqListBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$2
        })
        activityFaqListBinding.questionTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, faqListActivity, 0.0f, 0.0f, 6, null))
        val questionTextInput: EditText = activityFaqListBinding.questionTextInput
        Intrinsics.checkNotNullExpressionValue(questionTextInput, "questionTextInput")
        questionTextInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        override // android.text.TextWatcher
        void beforeTextChanged(CharSequence text, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence text, int start, int before, int count) {
        FaqListInteractorInput faqListInteractorInput
        faqListInteractorInput = FaqListActivity.interactor
        if (faqListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        faqListInteractorInput = null
        if (text == null) {
        faqListInteractorInput.questionTextChanged(text.toString())
        })
        activityFaqListBinding.sendButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, faqListActivity, 0.0f, 0.0f, 6, null))
        activityFaqListBinding.sendButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FaqListActivity.configureView$lambda$0$4(FaqListActivity.this, activityFaqListBinding, view)
        })
        activityFaqListBinding.contentScrollView.setOnTouchListener(View.OnTouchListener() {             override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean configureView$lambda$0$5
        configureView$lambda$0$5 = FaqListActivity.configureView$lambda$0$5(ActivityFaqListBinding.this, this, view, motionEvent)
        return configureView$lambda$0$5
        })
    }
    private var faqListInteractorInput: FaqListInteractorInput
    private var faqRecyclerView: RecyclerView
    private var faqListInteractorInput: FaqListInteractorInput
    private var isVisible: Boolean
    private var i: Int
    private var insets2: Insets
    private var contentScrollView: NestedScrollView
    private var nestedScrollView: NestedScrollView
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        FaqListActivity.configureView$lambda$0$2$0(ActivityFaqListBinding.this)
    }
    private var insets: return
    private var contentScrollView2: NestedScrollView
    private var nestedScrollView2: NestedScrollView
    private var insets: return
    private var sendButton: Button
    private var faqListInteractorInput: FaqListInteractorInput
    private var text: CharSequence
    private var false: return
    private var false: return
    fun textInputClearFocus(): Unit {
        val activityFaqListBinding: ActivityFaqListBinding = binding
        val activityFaqListBinding2: ActivityFaqListBinding = null
        if (activityFaqListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqListBinding = null
        val questionTextInput: EditText = activityFaqListBinding.questionTextInput
        Intrinsics.checkNotNullExpressionValue(questionTextInput, "questionTextInput")
        ViewExtKt.hideKeyboard(questionTextInput)
        val activityFaqListBinding3: ActivityFaqListBinding = binding
        if (activityFaqListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFaqListBinding2 = activityFaqListBinding3
        activityFaqListBinding2.questionTextInput.clearFocus()
    }
    fun close(): Unit {
        val faqListRouterInput: FaqListRouterInput = router
        if (faqListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        faqListRouterInput = null
        faqListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityFaqListBinding: ActivityFaqListBinding = binding
        if (activityFaqListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqListBinding = null
        val loader: FrameLayout = activityFaqListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displaySendButtonState(enabled: Boolean): Unit {
        val activityFaqListBinding: ActivityFaqListBinding = binding
        if (activityFaqListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqListBinding = null
        activityFaqListBinding.sendButton.setEnabled(enabled)
    }
    fun displayFaqItems(items: List<FaqItem>): Unit {
        val faqListItemAdapter: FaqListItemAdapter = faqListItemAdapter
        if (faqListItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("faqListItemAdapter")
        faqListItemAdapter = null
        faqListItemAdapter.submitList(items)
    }
    fun displayFaqItem(item: FaqItem): Unit {
        val faqListRouterInput: FaqListRouterInput = router
        if (faqListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        faqListRouterInput = null
        faqListRouterInput.openFaqItem(item)
    }
    fun displayGratitudeBanner(): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
        val string: String = getString(R.string.banner_issue_gratitude_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val title: Builder = duration.title(string)
        val string2: String = getString(R.string.banner_issue_gratitude_subtitle)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        title.message(string2).show()
    }
}
