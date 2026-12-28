package com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity

import android.os.Bundle
import android.view.View
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseListBinding
import com.lolaspeak.lolaspeak.extensions.copyRawFileToFile
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.GiftPurchaseListConfigurator
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractorInput
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.io.File

class GiftPurchaseListActivity : LocalizedActivity(), GiftPurchaseListActivityInput {

    private lateinit var interactor: GiftPurchaseListInteractorInput
    private lateinit var router: GiftPurchaseListRouterInput
    private lateinit var binding: ActivityGiftPurchaseListBinding
    private lateinit var giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGiftPurchaseListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GiftPurchaseListConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GiftPurchaseListInteractorInput, router: GiftPurchaseListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.giftPurchaseRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        giftPurchaseListItemAdapter = GiftPurchaseListItemAdapter { item ->
            binding.giftPurchaseRecyclerView.performHapticFeedback()
            interactor.requestActivationCodeShare(item)
        }
        binding.giftPurchaseRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.giftPurchaseRecyclerView.adapter = giftPurchaseListItemAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayGiftPurchaseList(purchases: List<GiftPurchase>) {
        giftPurchaseListItemAdapter.submitList(purchases)
    }

    override fun displayActivationCodeShare(totalMonths: Int, code: String) {
        val file = File(filesDir, "gift_image.jpg")
        file.deleteOnExit()
        val copied = when (totalMonths) {
            3 -> copyRawFileToFile(R.raw.gift_3_months_image, file.absolutePath)
            12 -> copyRawFileToFile(R.raw.gift_12_months_image, file.absolutePath)
            else -> false
        }
        if (copied) {
            val uri = FileProvider.getUriForFile(this, packageName, file)
            val monthsText = resources.getQuantityString(
                R.plurals.common_plural_months,
                totalMonths,
                totalMonths
            )
            val shareText = getString(
                R.string.screen_gift_purchase_share_text_content,
                monthsText,
                code
            )
            router.openActivationCodeShare(uri, shareText)
        }
    }
}
