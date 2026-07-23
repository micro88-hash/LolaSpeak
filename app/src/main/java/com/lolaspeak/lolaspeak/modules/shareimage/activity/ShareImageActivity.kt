package com.lolaspeak.lolaspeak.modules.shareimage.activity

import android.net.Uri
import android.os.Bundle
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityShareImageBinding
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.shareimage.ShareImageConfigurator
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouterInput

class ShareImageActivity : LocalizedActivity(), ShareImageActivityInput {

    private lateinit var interactor: ShareImageInteractorInput
    private lateinit var router: ShareImageRouterInput
    private lateinit var binding: ActivityShareImageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShareImageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ShareImageConfigurator.configure(this)
        configureView()
        interactor.initialize(this)
    }

    fun configure(interactor: ShareImageInteractorInput, router: ShareImageRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestShareImage()
        }
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayShareImage(imageUri: Uri) {
        router.openShareImage(imageUri)
    }

    override fun displayImage(imageUri: Uri) {
        binding.shareImageView.setImageURI(imageUri)
        binding.loader.gone()
    }

    companion object {
        const val IMAGE_URL_EXTRA = "IMAGE_URL_EXTRA"
        const val STREAK_COUNT_EXTRA = "STREAK_COUNT_EXTRA"
    }
}
