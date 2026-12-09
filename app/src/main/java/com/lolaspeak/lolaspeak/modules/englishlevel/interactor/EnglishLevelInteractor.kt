package com.lolaspeak.lolaspeak.modules.englishlevel.interactor

import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput
import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EnglishLevelInteractor(
    private val presenter: EnglishLevelPresenterInput,
    private val networking: EnglishLevelNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    currentEnglishLevel: EnglishLevel?
) : EnglishLevelInteractorInput, CoroutineScope by MainScope() {

    private var currentEnglishLevel: EnglishLevel? = currentEnglishLevel
    private var selectedEnglishLevel: EnglishLevel? = currentEnglishLevel

    override fun initialize() {
        showEnglishLevelList()
        if (currentEnglishLevel == null) {
            launch(Dispatchers.IO) {
                currentEnglishLevel = EnglishLevel.parse(networking.getUsersLevel()?.level)
                selectedEnglishLevel = currentEnglishLevel
                withContext(Dispatchers.Main) {
                    showEnglishLevelList()
                }
            }
        }
    }

    private fun showEnglishLevelList() {
        val items = EnglishLevel.entries.map { level ->
            EnglishLevelItem(level, level == selectedEnglishLevel)
        }
        presenter.presentEnglishLevelItems(items)
    }

    override fun requestToClose() {
        presenter.close()
    }

    override fun selectEnglishLevel(selectedEnglishLevel: EnglishLevel) {
        this.selectedEnglishLevel = selectedEnglishLevel
        showEnglishLevelList()
    }

    override fun applySelectedEnglishLevel() {
        val selected = selectedEnglishLevel
        val current = currentEnglishLevel
        if (selected != null && current != null && selected != current) {
            presenter.presentActivityResult(selected)
            presenter.presentDetailsScreen(EnglishLevelDetails(current, selected))
            launch(Dispatchers.IO) {
                networking.saveUsersLevel(selected.name)
                withContext(Dispatchers.Main) {
                    presenter.presentEnglishLevelChangedBroadcast(selected)
                }
                internalAnalyticsV2.levelChange(selected.name)
            }
            mixpanelAnalytics.SETTINGS_LEVEL_SELECTED(selected.toString())
            return
        }
        requestToClose()
    }
}
