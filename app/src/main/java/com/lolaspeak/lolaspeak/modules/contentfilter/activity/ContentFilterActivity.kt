package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityContentFilterBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.contentfilter.ContentFilterConfigurator
import com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class ContentFilterActivity : LocalizedActivity implements ContentFilterActivityInput {
    private var xi: ,
    private val CONTENT_FILTER_RESULT_EXTRA: String
    private var binding: ActivityContentFilterBinding
    private var contentFilterAdapter: ContentFilterAdapter
    private var interactor: ContentFilterInteractorInput
    private var router: ContentFilterRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityContentFilterBinding = ActivityContentFilterBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val contentFilterInteractorInput: ContentFilterInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        ContentFilterConfigurator.INSTANCE.configure(this)
        configureView()
        val contentFilterInteractorInput2: ContentFilterInteractorInput = interactor
        if (contentFilterInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        contentFilterInteractorInput = contentFilterInteractorInput2
        contentFilterInteractorInput.initialize()
    }
    fun configure(interactor: ContentFilterInteractorInput, router: ContentFilterRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityContentFilterBinding: ActivityContentFilterBinding = binding
        val contentFilterAdapter: ContentFilterAdapter = null
        if (activityContentFilterBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityContentFilterBinding = null
        activityContentFilterBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ContentFilterActivity.configureView$lambda$0$0(ContentFilterActivity.this, view)
        })
        val contentFilterActivity: ContentFilterActivity = this
        activityContentFilterBinding.contentFilterRecyclerView.setLayoutManager(LinearLayoutManager(contentFilterActivity))
        activityContentFilterBinding.contentFilterRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(UIHelper.dip2px(contentFilterActivity, 12.0f), 0, false, 6, null))
        contentFilterAdapter = ContentFilterAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = ContentFilterActivity.configureView$lambda$0$1(ActivityContentFilterBinding.this, this, (ContentFilter) obj)
        return configureView$lambda$0$1
        })
        val recyclerView: RecyclerView = activityContentFilterBinding.contentFilterRecyclerView
        val contentFilterAdapter2: ContentFilterAdapter = contentFilterAdapter
        if (contentFilterAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("contentFilterAdapter")
        } else {
        contentFilterAdapter = contentFilterAdapter2
        recyclerView.setAdapter(contentFilterAdapter)
    }
    private var contentFilterInteractorInput: ContentFilterInteractorInput
    private var contentFilterRecyclerView: RecyclerView
    private var contentFilterInteractorInput: ContentFilterInteractorInput
    fun close(): Unit {
        val contentFilterRouterInput: ContentFilterRouterInput = router
        if (contentFilterRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        contentFilterRouterInput = null
        contentFilterRouterInput.close()
    }
    fun closeWithResult(contentFilter: ContentFilter): Unit {
        val contentFilterRouterInput: ContentFilterRouterInput = router
        if (contentFilterRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        contentFilterRouterInput = null
        contentFilterRouterInput.closeWithResult(contentFilter)
    }
    fun displayContentFilterItems(items: List<ContentFilter>): Unit {
        val contentFilterAdapter: ContentFilterAdapter = contentFilterAdapter
        if (contentFilterAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("contentFilterAdapter")
        contentFilterAdapter = null
        contentFilterAdapter.submitList(items)
    }
}
