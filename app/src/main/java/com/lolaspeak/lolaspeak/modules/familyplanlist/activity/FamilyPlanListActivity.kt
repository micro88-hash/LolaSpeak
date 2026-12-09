package com.lolaspeak.lolaspeak.modules.familyplanlist.activity

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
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

class FamilyPlanListActivity : LocalizedActivity(), FamilyPlanListActivityInput {

    private lateinit var interactor: FamilyPlanListInteractorInput
    private lateinit var router: FamilyPlanListRouterInput
    private lateinit var binding: ActivityFamilyPlanListBinding
    private lateinit var familyPlanAccountIconAdapter: FamilyPlanAccountIconAdapter
    private lateinit var familyPlanAccountItemAdapter: FamilyPlanAccountItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFamilyPlanListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FamilyPlanListConfigurator.configure(this)
        configureView()
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    fun configure(interactor: FamilyPlanListInteractorInput, router: FamilyPlanListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.backButton.setOnClickListener {
            interactor.close()
        }
        binding.accountsIconRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.accountsIconRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(
                horizontalSpacing = UIHelper.dip2px(this, 12.0f)
            )
        )
        familyPlanAccountIconAdapter = FamilyPlanAccountIconAdapter()
        binding.accountsIconRecyclerView.adapter = familyPlanAccountIconAdapter
        familyPlanAccountItemAdapter = FamilyPlanAccountItemAdapter { account ->
            binding.accountsDataRecyclerView.performHapticFeedback()
            interactor.requestDeleteAccount(account)
        }
        binding.accountsDataRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.accountsDataRecyclerView.adapter = familyPlanAccountItemAdapter
        binding.addButton.background = BackgroundFactory.primaryButton(this)
        binding.addButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestAddAccount()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayAddButtonState(enabled: Boolean) {
        binding.addButton.isEnabled = enabled
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayAccountIcons(accountIcons: List<FamilyPlanAccountIcon>) {
        familyPlanAccountIconAdapter.submitList(accountIcons)
    }

    override fun displayAccountItems(accounts: List<FamilyPlanAccount>) {
        familyPlanAccountItemAdapter.submitList(accounts)
    }

    override fun displayUsageText(usedAmount: Int, totalAmount: Int) {
        val usage = if (resources.isRtl) {
            "$totalAmount/$usedAmount"
        } else {
            "$usedAmount/$totalAmount"
        }
        binding.accountsUsageText.text =
            getString(R.string.settings_family_members_main_description, usage)
    }

    override fun displayAddAccount() {
        router.openAddAccount()
    }
}
