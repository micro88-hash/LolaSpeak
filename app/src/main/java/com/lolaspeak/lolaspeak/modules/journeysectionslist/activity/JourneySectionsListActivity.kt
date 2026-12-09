package com.lolaspeak.lolaspeak.modules.journeysectionslist.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySectionsListBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.JourneySectionsListConfigurator
import com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouterInput

class JourneySectionsListActivity : LocalizedActivity(), JourneySectionsListActivityInput {

    private lateinit var interactor: JourneySectionsListInteractorInput
    private lateinit var router: JourneySectionsListRouterInput
    private lateinit var binding: ActivityJourneySectionsListBinding
    private var journeySectionsListItemAdapter: JourneySectionsListItemAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityJourneySectionsListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        JourneySectionsListConfigurator.configure(this)
        configureView()

        interactor.initialize()
    }

    fun configure(
        interactor: JourneySectionsListInteractorInput,
        router: JourneySectionsListRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.sectionsRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, systemBars.bottom)
            insets
        }

        binding.closeButton.setOnClickListener {
            interactor.close()
        }

        journeySectionsListItemAdapter = JourneySectionsListItemAdapter { item ->
            binding.sectionsRecyclerView.performHapticFeedback()
            interactor.requestJourneySection(item)
        }

        binding.sectionsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.sectionsRecyclerView.adapter = journeySectionsListItemAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayEnglishLevel(currentEnglishLevel: EnglishLevel) {
        binding.titleTextView.setText(currentEnglishLevel.titleResource)
    }

    override fun displayJourneySections(journeySections: List<JourneySectionsListItem>) {
        journeySectionsListItemAdapter?.submitList(journeySections)
    }

    override fun displaySelectedSectionResult(selectedSectionId: Int) {
        val intent = Intent()
        intent.putExtra(SELECTED_SECTION_ID_EXTRA, selectedSectionId)
        setResult(RESULT_OK, intent)
    }

    override fun displayFutureContentHint() {
        router.openFutureContentHint()
    }

    override fun displayCurrentSection(currentSectionIndex: Int) {
        binding.sectionsRecyclerView.scrollToPosition(currentSectionIndex)
    }

    companion object {
        const val SELECTED_SECTION_ID_EXTRA = "SELECTED_SECTION_ID_EXTRA"
    }
}
