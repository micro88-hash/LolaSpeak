package com.lolaspeak.lolaspeak.modules.englishlevel.presenter

import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import java.lang.ref.WeakReference

class EnglishLevelPresenter(
    private val activity: WeakReference<EnglishLevelActivityInput>
) : EnglishLevelPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentEnglishLevelItems(items: List<EnglishLevelItem>) {
        activity.get()?.displayEnglishLevelItems(items)
    }

    override fun presentDetailsScreen(englishLevelDetails: EnglishLevelDetails) {
        activity.get()?.displayDetailsScreen(englishLevelDetails)
    }

    override fun presentActivityResult(selectedEnglishLevel: EnglishLevel) {
        activity.get()?.displayActivityResult(selectedEnglishLevel)
    }

    override fun presentEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel) {
        activity.get()?.displayEnglishLevelChangedBroadcast(selectedEnglishLevel)
    }
}
