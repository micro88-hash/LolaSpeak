package com.lolaspeak.lolaspeak.modules.shareimage.activity

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityShareImageBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.shareimage.ShareImageConfigurator
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouterInput
class ShareImageActivity : LocalizedActivity implements ShareImageActivityInput {
    private var xi: ,
    private val STREAK_COUNT_EXTRA: String
    private var binding: ActivityShareImageBinding
    private var interactor: ShareImageInteractorInput
    private var router: ShareImageRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityShareImageBinding = ActivityShareImageBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val shareImageInteractorInput: ShareImageInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        ShareImageConfigurator.INSTANCE.configure(this)
        configureView()
        val shareImageInteractorInput2: ShareImageInteractorInput = interactor
        if (shareImageInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        shareImageInteractorInput = shareImageInteractorInput2
        shareImageInteractorInput.initialize(this)
    }
    fun configure(interactor: ShareImageInteractorInput, router: ShareImageRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityShareImageBinding: ActivityShareImageBinding = binding
        val activityShareImageBinding2: ActivityShareImageBinding = null
        if (activityShareImageBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShareImageBinding = null
        activityShareImageBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityShareImageBinding3: ActivityShareImageBinding = binding
        if (activityShareImageBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShareImageBinding3 = null
        activityShareImageBinding3.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ShareImageActivity.configureView$lambda$0(ShareImageActivity.this, view)
        })
        val activityShareImageBinding4: ActivityShareImageBinding = binding
        if (activityShareImageBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityShareImageBinding2 = activityShareImageBinding4
        activityShareImageBinding2.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ShareImageActivity.configureView$lambda$1(ShareImageActivity.this, view)
        })
    }
    private var shareImageInteractorInput: ShareImageInteractorInput
    private var shareImageInteractorInput: ShareImageInteractorInput
    fun close(): Unit {
        val shareImageRouterInput: ShareImageRouterInput = router
        if (shareImageRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        shareImageRouterInput = null
        shareImageRouterInput.close()
    }
    fun displayShareImage(imageUri: Uri): Unit {
        val shareImageRouterInput: ShareImageRouterInput = router
        if (shareImageRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        shareImageRouterInput = null
        shareImageRouterInput.openShareImage(imageUri)
    }
    fun displayImage(imageUri: Uri): Unit {
        val activityShareImageBinding: ActivityShareImageBinding = binding
        val activityShareImageBinding2: ActivityShareImageBinding = null
        if (activityShareImageBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityShareImageBinding = null
        activityShareImageBinding.shareImageView.setImageURI(imageUri)
        val activityShareImageBinding3: ActivityShareImageBinding = binding
        if (activityShareImageBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityShareImageBinding2 = activityShareImageBinding3
        val loader: LinearLayout = activityShareImageBinding2.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        ViewExtKt.gone$default(loader, false, 0L, 3, null)
    }
}
