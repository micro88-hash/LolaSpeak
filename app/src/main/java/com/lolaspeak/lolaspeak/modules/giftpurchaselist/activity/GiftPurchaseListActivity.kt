package com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity

import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.core.content.FileProvider
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseListBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.GiftPurchaseListConfigurator
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractorInput
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import java.io.File
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class GiftPurchaseListActivity : LocalizedActivity implements GiftPurchaseListActivityInput {
    private var xi: ,
    private var giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter
    private var interactor: GiftPurchaseListInteractorInput
    private var router: GiftPurchaseListRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGiftPurchaseListBinding = ActivityGiftPurchaseListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val giftPurchaseListInteractorInput: GiftPurchaseListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GiftPurchaseListConfigurator.INSTANCE.configure(this)
        configureView()
        val giftPurchaseListInteractorInput2: GiftPurchaseListInteractorInput = interactor
        if (giftPurchaseListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        giftPurchaseListInteractorInput = giftPurchaseListInteractorInput2
        giftPurchaseListInteractorInput.initialize()
    }
    fun configure(interactor: GiftPurchaseListInteractorInput, router: GiftPurchaseListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGiftPurchaseListBinding: ActivityGiftPurchaseListBinding = binding
        val giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter = null
        if (activityGiftPurchaseListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityGiftPurchaseListBinding.giftPurchaseRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = GiftPurchaseListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityGiftPurchaseListBinding2: ActivityGiftPurchaseListBinding = binding
        if (activityGiftPurchaseListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseListBinding2 = null
        activityGiftPurchaseListBinding2.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseListActivity.configureView$lambda$1(GiftPurchaseListActivity.this, view)
        })
        giftPurchaseListItemAdapter = GiftPurchaseListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$2
        configureView$lambda$2 = GiftPurchaseListActivity.configureView$lambda$2(GiftPurchaseListActivity.this, (GiftPurchase) obj)
        return configureView$lambda$2
        })
        val activityGiftPurchaseListBinding3: ActivityGiftPurchaseListBinding = binding
        if (activityGiftPurchaseListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseListBinding3 = null
        activityGiftPurchaseListBinding3.giftPurchaseRecyclerView.setLayoutManager(LinearLayoutManager(this))
        val activityGiftPurchaseListBinding4: ActivityGiftPurchaseListBinding = binding
        if (activityGiftPurchaseListBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseListBinding4 = null
        val recyclerView: RecyclerView = activityGiftPurchaseListBinding4.giftPurchaseRecyclerView
        val giftPurchaseListItemAdapter2: GiftPurchaseListItemAdapter = giftPurchaseListItemAdapter
        if (giftPurchaseListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("giftPurchaseListItemAdapter")
        } else {
        giftPurchaseListItemAdapter = giftPurchaseListItemAdapter2
        recyclerView.setAdapter(giftPurchaseListItemAdapter)
    }
    private var insets2: Insets
    private var insets: return
    private var giftPurchaseListInteractorInput: GiftPurchaseListInteractorInput
    private var activityGiftPurchaseListBinding: ActivityGiftPurchaseListBinding
    private var giftPurchaseListInteractorInput: GiftPurchaseListInteractorInput
    private var giftPurchaseRecyclerView: RecyclerView
    private var giftPurchaseListInteractorInput2: GiftPurchaseListInteractorInput
    fun close(): Unit {
        val giftPurchaseListRouterInput: GiftPurchaseListRouterInput = router
        if (giftPurchaseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftPurchaseListRouterInput = null
        giftPurchaseListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityGiftPurchaseListBinding: ActivityGiftPurchaseListBinding = binding
        if (activityGiftPurchaseListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGiftPurchaseListBinding = null
        activityGiftPurchaseListBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayGiftPurchaseList(purchases: List<GiftPurchase>): Unit {
        val giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter = giftPurchaseListItemAdapter
        if (giftPurchaseListItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("giftPurchaseListItemAdapter")
        giftPurchaseListItemAdapter = null
        giftPurchaseListItemAdapter.submitList(purchases)
    }
    fun displayActivationCodeShare(totalMonths: Int, code: String): Unit {
        boolean copyRawFileToFile
        val file: File = File(getFilesDir(), "gift_image.jpg")
        file.deleteOnExit()
        if (totalMonths == 3) {
        val i: Int = R.raw.gift_3_months_image
        val absolutePath: String = file.getAbsolutePath()
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)")
        copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i, absolutePath)
        } else if (totalMonths != 12) {
        copyRawFileToFile = false
        } else {
        val i2: Int = R.raw.gift_12_months_image
        val absolutePath2: String = file.getAbsolutePath()
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)")
        copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i2, absolutePath2)
        if (copyRawFileToFile) {
        val uriForFile: Uri = FileProvider.getUriForFile(this, getPackageName(), file)
        val quantityString: String = getResources().getQuantityString(R.plurals.common_plural_months, totalMonths, Integer.valueOf(totalMonths))
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)")
        val string: String = getString(R.string.screen_gift_purchase_share_text_content, Object[]{quantityString, code})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val giftPurchaseListRouterInput: GiftPurchaseListRouterInput = router
        if (giftPurchaseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        giftPurchaseListRouterInput = null
        Intrinsics.checkNotNull(uriForFile)
        giftPurchaseListRouterInput.openActivationCodeShare(uriForFile, string)
    }
}
