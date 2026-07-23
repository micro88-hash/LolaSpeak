package com.lolaspeak.lolaspeak.modules.journeysettings.activity

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySettingsBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.journeysettings.JourneySettingsConfigurator
import com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouterInput

class JourneySettingsActivity : LocalizedActivity(), JourneySettingsActivityInput {

    private lateinit var interactor: JourneySettingsInteractorInput
    private lateinit var router: JourneySettingsRouterInput
    private lateinit var binding: ActivityJourneySettingsBinding
    private lateinit var journeySettingsItemAdapter: JourneySettingsItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJourneySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        JourneySettingsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: JourneySettingsInteractorInput, router: JourneySettingsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close(true)
        }
        binding.saveButton.background = BackgroundFactory.primaryButton(this)
        binding.saveButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.saveJourneyItemTypes()
        }
        journeySettingsItemAdapter = JourneySettingsItemAdapter { item, disabled ->
            binding.journeySettingsRecyclerView.performHapticFeedback()
            interactor.onItemChanged(item, disabled)
        }
        binding.journeySettingsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.journeySettingsRecyclerView.itemAnimator = null
        binding.journeySettingsRecyclerView.adapter = journeySettingsItemAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayJourneySettingsItemList(items: List<JourneySettingsItem>) {
        journeySettingsItemAdapter.submitList(items)
    }

    override fun displayMinTypeCountHint(minAvailableItemTypes: Int) {
        binding.hintTextView.text =
            getString(R.string.screen_journey_settings_hint, minAvailableItemTypes)
    }

    override fun displayMinAvailableItemTypesAlert(minAvailableItemTypes: Int) {
        val message = getString(R.string.screen_journey_settings_alert_text, minAvailableItemTypes)
        AlertDialog.Builder(this, R.style.Dialog)
            .setMessage(message)
            .setCancelable(false)
            .setPositiveButton(R.string.common_ok) { _, _ ->
                interactor.onMinAvailableItemTypesAlertClosed()
            }
            .create()
            .show()
    }

    override fun displayActivityResult() {
        setResult(RESULT_OK)
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
    }
}
