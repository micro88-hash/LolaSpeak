package com.lolaspeak.lolaspeak.modules.englishlevel.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityEnglishLevelBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.EnglishLevelConfigurator
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

class EnglishLevelActivity : LocalizedActivity(), EnglishLevelActivityInput {

    private lateinit var interactor: EnglishLevelInteractorInput
    private lateinit var router: EnglishLevelRouterInput
    private lateinit var binding: ActivityEnglishLevelBinding
    private var englishLevelItemAdapter: EnglishLevelItemAdapter? = null
    private var englishLevelDetailsItemAdapter: EnglishLevelDetailsItemAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEnglishLevelBinding.inflate(layoutInflater)
        setContentView(binding.root)
        EnglishLevelConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: EnglishLevelInteractorInput, router: EnglishLevelRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.requestToClose()
        }
        binding.nextButton.background = BackgroundFactory.primaryButton(this)
        binding.nextButton.setOnClickListener {
            binding.nextButton.performHapticFeedback()
            interactor.applySelectedEnglishLevel()
        }
        binding.finishButton.background = BackgroundFactory.primaryButton(this)
        binding.finishButton.setOnClickListener {
            binding.finishButton.performHapticFeedback()
            interactor.requestToClose()
        }
        englishLevelItemAdapter = EnglishLevelItemAdapter { item ->
            interactor.selectEnglishLevel(item.englishLevel)
        }
        binding.englishLevelRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.englishLevelRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(UIHelper.dip2px(this, 16f))
        )
        binding.englishLevelRecyclerView.adapter = englishLevelItemAdapter
        englishLevelDetailsItemAdapter = EnglishLevelDetailsItemAdapter()
        binding.detailsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.detailsRecyclerView.itemAnimator = null
        binding.detailsRecyclerView.adapter = englishLevelDetailsItemAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayEnglishLevelItems(items: List<EnglishLevelItem>) {
        englishLevelItemAdapter?.submitList(items)
    }

    override fun displayDetailsScreen(englishLevelDetails: EnglishLevelDetails) {
        binding.nextButton.visibility = View.GONE
        binding.mainPager.currentItem = 1
        binding.detailsTitleView.text = englishLevelDetails.getTitle(this)
        englishLevelDetailsItemAdapter?.submitList(englishLevelDetails.items)
        binding.finishButton.postDelayed({
            binding.finishButton.isEnabled = true
        }, 6300L)
    }

    override fun displayActivityResult(selectedEnglishLevel: EnglishLevel) {
        setResult(
            Activity.RESULT_OK,
            Intent().putExtra(SELECTED_ENGLISH_LEVEL_EXTRA, selectedEnglishLevel)
        )
    }

    override fun displayEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel) {
        LocalBroadcastManager.getInstance(this).sendBroadcast(
            Intent(ACTION_SELECTED_ENGLISH_LEVEL_CHANGED).putExtra(
                SELECTED_ENGLISH_LEVEL_EXTRA,
                selectedEnglishLevel
            )
        )
    }

    companion object {
        const val CURRENT_ENGLISH_LEVEL_EXTRA = "CURRENT_ENGLISH_LEVEL_EXTRA"
        const val SELECTED_ENGLISH_LEVEL_EXTRA = "SELECTED_ENGLISH_LEVEL_EXTRA"
        const val ACTION_SELECTED_ENGLISH_LEVEL_CHANGED = "ACTION_SELECTED_ENGLISH_LEVEL_CHANGED"
    }
}
