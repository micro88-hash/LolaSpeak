package com.lolaspeak.lolaspeak.modules.contentfilter.activity

import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityContentFilterBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.contentfilter.ContentFilterConfigurator
import com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouterInput

class ContentFilterActivity : LocalizedActivity(), ContentFilterActivityInput {

    private lateinit var interactor: ContentFilterInteractorInput
    private lateinit var router: ContentFilterRouterInput
    private lateinit var binding: ActivityContentFilterBinding
    private lateinit var contentFilterAdapter: ContentFilterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityContentFilterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ContentFilterConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: ContentFilterInteractorInput, router: ContentFilterRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.contentFilterRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.contentFilterRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(UIHelper.dip2px(this, 12f))
        )
        contentFilterAdapter = ContentFilterAdapter {
            binding.contentFilterRecyclerView.performHapticFeedback()
            interactor.contentFilterSelected(it)
        }
        binding.contentFilterRecyclerView.adapter = contentFilterAdapter
    }

    override fun close() {
        router.close()
    }

    override fun closeWithResult(contentFilter: ContentFilter) {
        router.closeWithResult(contentFilter)
    }

    override fun displayContentFilterItems(items: List<ContentFilter>) {
        contentFilterAdapter.submitList(items)
    }

    companion object {
        const val CONTENT_FILTER_REQUEST_EXTRA = "CONTENT_FILTER_REQUEST_EXTRA"
        const val CONTENT_FILTER_RESULT_EXTRA = "CONTENT_FILTER_RESULT_EXTRA"
    }
}
