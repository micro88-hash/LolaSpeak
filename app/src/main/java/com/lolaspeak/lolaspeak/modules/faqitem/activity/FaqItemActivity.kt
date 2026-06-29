package com.lolaspeak.lolaspeak.modules.faqitem.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFaqItemBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.modules.faqitem.FaqItemConfigurator
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractorInput
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.r0adkll.slidr.Slidr
class FaqItemActivity : LocalizedActivity implements FaqItemActivityInput {
    private var xi: ,
    private var binding: ActivityFaqItemBinding
    private var interactor: FaqItemInteractorInput
    private var router: FaqItemRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFaqItemBinding = ActivityFaqItemBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val faqItemInteractorInput: FaqItemInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        FaqItemConfigurator.INSTANCE.configure(this)
        configureView()
        val faqItemInteractorInput2: FaqItemInteractorInput = interactor
        if (faqItemInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        faqItemInteractorInput = faqItemInteractorInput2
        faqItemInteractorInput.initialize()
    }
    fun configure(interactor: FaqItemInteractorInput, router: FaqItemRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFaqItemBinding: ActivityFaqItemBinding = binding
        if (activityFaqItemBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqItemBinding = null
        activityFaqItemBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FaqItemActivity.configureView$lambda$0(FaqItemActivity.this, view)
        })
    }
    private var faqItemInteractorInput: FaqItemInteractorInput
    fun close(): Unit {
        val faqItemRouterInput: FaqItemRouterInput = router
        if (faqItemRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        faqItemRouterInput = null
        faqItemRouterInput.close()
    }
    fun displayFaqItem(item: FaqItem): Unit {
        val activityFaqItemBinding: ActivityFaqItemBinding = binding
        val activityFaqItemBinding2: ActivityFaqItemBinding = null
        if (activityFaqItemBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFaqItemBinding = null
        activityFaqItemBinding.titleTextView.setText(item.getName())
        val activityFaqItemBinding3: ActivityFaqItemBinding = binding
        if (activityFaqItemBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFaqItemBinding2 = activityFaqItemBinding3
        activityFaqItemBinding2.descriptionTextView.setText(item.getDescription())
    }
}
