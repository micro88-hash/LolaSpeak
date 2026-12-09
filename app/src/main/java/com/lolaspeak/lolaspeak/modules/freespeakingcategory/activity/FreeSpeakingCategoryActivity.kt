package com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingCategoryBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.FreeSpeakingCategoryConfigurator
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor.FreeSpeakingCategoryInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
import com.r0adkll.slidr.Slidr

class FreeSpeakingCategoryActivity : LocalizedActivity(), FreeSpeakingCategoryActivityInput {

    private lateinit var interactor: FreeSpeakingCategoryInteractorInput
    private lateinit var router: FreeSpeakingCategoryRouterInput
    private lateinit var binding: ActivityFreeSpeakingCategoryBinding
    private lateinit var freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter
    private lateinit var freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFreeSpeakingCategoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FreeSpeakingCategoryConfigurator.configure(this)
        configureView()
    }

    fun configure(
        interactor: FreeSpeakingCategoryInteractorInput,
        router: FreeSpeakingCategoryRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.topicsRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.topicsRecyclerView.itemAnimator = null
        binding.topicsRecyclerView.layoutManager = LinearLayoutManager(this)
        freeSpeakingCategoryTopicItemAdapter = FreeSpeakingCategoryTopicItemAdapter { item ->
            binding.topicsRecyclerView.performHapticFeedback()
            interactor.requestTopic(item)
        }
        freeSpeakingCategoryHeaderAdapter = FreeSpeakingCategoryHeaderAdapter {
            interactor.close()
        }
        binding.topicsRecyclerView.adapter = ConcatAdapter(
            freeSpeakingCategoryHeaderAdapter,
            freeSpeakingCategoryTopicItemAdapter
        )
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayTopic(topicId: Int, difficulty: String, isUserGenerated: Boolean) {
        router.openTopic(topicId, difficulty, isUserGenerated)
    }

    override fun displayFeedbackModal(topicId: Int) {
        if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            router.openFeedbackModal(topicId)
        }
    }

    override fun displayPaywall() {
        router.openPaywall()
    }

    override fun displayWinbackOffer() {
        router.openWinbackOffer()
    }

    override fun displayCategoryList(
        categoryImage: String,
        categoryName: String,
        items: List<FreeSpeakingCategoryTopicItem>
    ) {
        freeSpeakingCategoryHeaderAdapter.setData(categoryImage, categoryName)
        freeSpeakingCategoryTopicItemAdapter.submitList(items)
    }

    override fun displayMyTopicsList(items: List<FreeSpeakingCategoryTopicItem>) {
        freeSpeakingCategoryHeaderAdapter.setIsMyItems()
        freeSpeakingCategoryTopicItemAdapter.submitList(items)
    }

    companion object {
        const val CATEGORY_ID_EXTRA = "CATEGORY_ID_EXTRA"
        const val CATEGORY_NAME_EXTRA = "CATEGORY_NAME_EXTRA"
        const val CATEGORY_IMAGE_EXTRA = "CATEGORY_IMAGE_EXTRA"
        const val IS_MY_TOPICS_EXTRA = "IS_MY_TOPICS_EXTRA"
    }
}
