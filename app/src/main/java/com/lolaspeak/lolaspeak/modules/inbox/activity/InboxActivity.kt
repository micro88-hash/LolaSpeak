package com.lolaspeak.lolaspeak.modules.inbox.activity

import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityInboxBinding
import com.lolaspeak.lolaspeak.modules.inbox.InboxConfigurator
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxHeaderAdapter
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxItemAdapter
import com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractorInput
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class InboxActivity : LocalizedActivity implements InboxActivityInput {
    private var xi: ,
    private var inboxItemAdapter: InboxItemAdapter
    private var interactor: InboxInteractorInput
    private var router: InboxRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityInboxBinding = ActivityInboxBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        InboxConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun onResume(): Unit {
        super.onResume()
        val inboxInteractorInput: InboxInteractorInput = interactor
        if (inboxInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        inboxInteractorInput = null
        inboxInteractorInput.initialize()
    }
    fun configure(interactor: InboxInteractorInput, router: InboxRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityInboxBinding: ActivityInboxBinding = binding
        val inboxItemAdapter: InboxItemAdapter = null
        if (activityInboxBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityInboxBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityInboxBinding.inboxRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = InboxActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityInboxBinding2: ActivityInboxBinding = binding
        if (activityInboxBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityInboxBinding2 = null
        activityInboxBinding2.inboxRecyclerView.setLayoutManager(LinearLayoutManager(this))
        inboxItemAdapter = InboxItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$1
        configureView$lambda$1 = InboxActivity.configureView$lambda$1(InboxActivity.this, (InboxItem) obj)
        return configureView$lambda$1
        })
        val activityInboxBinding3: ActivityInboxBinding = binding
        if (activityInboxBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityInboxBinding3 = null
        val recyclerView: RecyclerView = activityInboxBinding3.inboxRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr[0] = InboxHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = InboxActivity.configureView$lambda$2(InboxActivity.this)
        return configureView$lambda$2
        })
        val inboxItemAdapter2: InboxItemAdapter = inboxItemAdapter
        if (inboxItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter")
        } else {
        inboxItemAdapter = inboxItemAdapter2
        adapterArr[1] = inboxItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var inboxInteractorInput: InboxInteractorInput
    private var inboxInteractorInput: InboxInteractorInput
    fun hideLoader(): Unit {
        val activityInboxBinding: ActivityInboxBinding = binding
        if (activityInboxBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityInboxBinding = null
        activityInboxBinding.loader.setVisibility(8)
    }
    fun close(): Unit {
        val inboxRouterInput: InboxRouterInput = router
        if (inboxRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        inboxRouterInput = null
        inboxRouterInput.close()
    }
    fun displayInboxItems(items: List<InboxItem>): Unit {
        val inboxItemAdapter: InboxItemAdapter = inboxItemAdapter
        if (inboxItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter")
        inboxItemAdapter = null
        inboxItemAdapter.submitList(items)
    }
    fun displayInboxTip(tipId: Int): Unit {
        val inboxRouterInput: InboxRouterInput = router
        if (inboxRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        inboxRouterInput = null
        inboxRouterInput.openTipsActivity(tipId)
    }
    fun updateInboxItemsAt(index: Int): Unit {
        val inboxItemAdapter: InboxItemAdapter = inboxItemAdapter
        if (inboxItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter")
        inboxItemAdapter = null
        inboxItemAdapter.notifyItemChanged(index)
    }
}
