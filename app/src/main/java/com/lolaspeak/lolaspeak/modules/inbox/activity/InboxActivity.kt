package com.lolaspeak.lolaspeak.modules.inbox.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityInboxBinding
import com.lolaspeak.lolaspeak.modules.inbox.InboxConfigurator
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxHeaderAdapter
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxItemAdapter
import com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractorInput
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem
import com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouterInput

class InboxActivity : LocalizedActivity(), InboxActivityInput {

    private lateinit var interactor: InboxInteractorInput
    private lateinit var router: InboxRouterInput
    private lateinit var binding: ActivityInboxBinding
    private lateinit var inboxItemAdapter: InboxItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInboxBinding.inflate(layoutInflater)
        setContentView(binding.root)
        InboxConfigurator.configure(this)
        configureView()
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    fun configure(interactor: InboxInteractorInput, router: InboxRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.inboxRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.inboxRecyclerView.layoutManager = LinearLayoutManager(this)
        inboxItemAdapter = InboxItemAdapter {
            interactor.requestInboxTip(it)
        }
        binding.inboxRecyclerView.adapter = ConcatAdapter(
            InboxHeaderAdapter {
                interactor.close()
            },
            inboxItemAdapter
        )
    }

    override fun hideLoader() {
        binding.loader.visibility = View.GONE
    }

    override fun close() {
        router.close()
    }

    override fun displayInboxItems(items: List<InboxItem>) {
        inboxItemAdapter.submitList(items)
    }

    override fun displayInboxTip(tipId: Int) {
        router.openTipsActivity(tipId)
    }

    override fun updateInboxItemsAt(index: Int) {
        inboxItemAdapter.notifyItemChanged(index)
    }
}
