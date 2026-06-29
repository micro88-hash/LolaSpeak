package com.lolaspeak.lolaspeak.modules.familyplanlist.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aitsuki.swipe.SwipeMenuRecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.familyplanlist.FamilyPlanListConfigurator
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountIconAdapter
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter
import com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.modules.familyplanlist.router.FamilyPlanListRouterInput
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FamilyPlanListActivity : LocalizedActivity implements FamilyPlanListActivityInput {
    private var xi: ,
    private var familyPlanAccountIconAdapter: FamilyPlanAccountIconAdapter
    private var familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter
    private var interactor: FamilyPlanListInteractorInput
    private var router: FamilyPlanListRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFamilyPlanListBinding = ActivityFamilyPlanListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        FamilyPlanListConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun onResume(): Unit {
        super.onResume()
        val familyPlanListInteractorInput: FamilyPlanListInteractorInput = interactor
        if (familyPlanListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        familyPlanListInteractorInput = null
        familyPlanListInteractorInput.initialize()
    }
    fun configure(interactor: FamilyPlanListInteractorInput, router: FamilyPlanListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFamilyPlanListBinding: ActivityFamilyPlanListBinding = binding
        val familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter = null
        if (activityFamilyPlanListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanListBinding = null
        activityFamilyPlanListBinding.backButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanListActivity.configureView$lambda$0$0(FamilyPlanListActivity.this, view)
        })
        val familyPlanListActivity: FamilyPlanListActivity = this
        activityFamilyPlanListBinding.accountsIconRecyclerView.setLayoutManager(LinearLayoutManager(familyPlanListActivity, 0, false))
        activityFamilyPlanListBinding.accountsIconRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(familyPlanListActivity, 12.0f), false, 5, null))
        familyPlanAccountIconAdapter = FamilyPlanAccountIconAdapter()
        val recyclerView: RecyclerView = activityFamilyPlanListBinding.accountsIconRecyclerView
        val familyPlanAccountIconAdapter: FamilyPlanAccountIconAdapter = familyPlanAccountIconAdapter
        if (familyPlanAccountIconAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountIconAdapter")
        familyPlanAccountIconAdapter = null
        recyclerView.setAdapter(familyPlanAccountIconAdapter)
        familyPlanAccountItemAdapter = FamilyPlanAccountItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = FamilyPlanListActivity.configureView$lambda$0$1(ActivityFamilyPlanListBinding.this, this, (FamilyPlanAccount) obj)
        return configureView$lambda$0$1
        })
        activityFamilyPlanListBinding.accountsDataRecyclerView.setLayoutManager(LinearLayoutManager(familyPlanListActivity))
        val swipeMenuRecyclerView: SwipeMenuRecyclerView = activityFamilyPlanListBinding.accountsDataRecyclerView
        val familyPlanAccountItemAdapter2: FamilyPlanAccountItemAdapter = familyPlanAccountItemAdapter
        if (familyPlanAccountItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountItemAdapter")
        } else {
        familyPlanAccountItemAdapter = familyPlanAccountItemAdapter2
        swipeMenuRecyclerView.setAdapter(familyPlanAccountItemAdapter)
        activityFamilyPlanListBinding.addButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, familyPlanListActivity, 0.0f, 0.0f, 6, null))
        activityFamilyPlanListBinding.addButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FamilyPlanListActivity.configureView$lambda$0$2(FamilyPlanListActivity.this, view)
        })
    }
    private var familyPlanListInteractorInput: FamilyPlanListInteractorInput
    private var accountsDataRecyclerView: SwipeMenuRecyclerView
    private var familyPlanListInteractorInput: FamilyPlanListInteractorInput
    private var familyPlanListInteractorInput: FamilyPlanListInteractorInput
    fun close(): Unit {
        val familyPlanListRouterInput: FamilyPlanListRouterInput = router
        if (familyPlanListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        familyPlanListRouterInput = null
        familyPlanListRouterInput.close()
    }
    fun displayAddButtonState(enabled: Boolean): Unit {
        val activityFamilyPlanListBinding: ActivityFamilyPlanListBinding = binding
        if (activityFamilyPlanListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanListBinding = null
        activityFamilyPlanListBinding.addButton.setEnabled(enabled)
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityFamilyPlanListBinding: ActivityFamilyPlanListBinding = binding
        if (activityFamilyPlanListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanListBinding = null
        val loader: FrameLayout = activityFamilyPlanListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayAccountIcons(accountIcons: List<FamilyPlanAccountIcon>): Unit {
        val familyPlanAccountIconAdapter: FamilyPlanAccountIconAdapter = familyPlanAccountIconAdapter
        if (familyPlanAccountIconAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountIconAdapter")
        familyPlanAccountIconAdapter = null
        familyPlanAccountIconAdapter.submitList(accountIcons)
    }
    fun displayAccountItems(accounts: List<FamilyPlanAccount>): Unit {
        val familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter = familyPlanAccountItemAdapter
        if (familyPlanAccountItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountItemAdapter")
        familyPlanAccountItemAdapter = null
        familyPlanAccountItemAdapter.submitList(accounts)
    }
    fun displayUsageText(usedAmount: Int, totalAmount: Int): Unit {
        String str
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        str = totalAmount + DomExceptionUtils.SEPARATOR + usedAmount
        } else {
        str = usedAmount + DomExceptionUtils.SEPARATOR + totalAmount
        val activityFamilyPlanListBinding: ActivityFamilyPlanListBinding = binding
        if (activityFamilyPlanListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFamilyPlanListBinding = null
        activityFamilyPlanListBinding.accountsUsageText.setText(getString(R.string.settings_family_members_main_description, Object[]{str}))
    }
    fun displayAddAccount(): Unit {
        val familyPlanListRouterInput: FamilyPlanListRouterInput = router
        if (familyPlanListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        familyPlanListRouterInput = null
        familyPlanListRouterInput.openAddAccount()
    }
}
