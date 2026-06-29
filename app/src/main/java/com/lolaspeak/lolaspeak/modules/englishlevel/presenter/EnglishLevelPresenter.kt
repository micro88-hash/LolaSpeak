package com.lolaspeak.lolaspeak.modules.englishlevel.presenter

import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import java.lang.ref.WeakReference
import java.util.List
class EnglishLevelPresenter : EnglishLevelPresenterInput {
    private var xi: ,
    fun EnglishLevelPresenter(activity: WeakReference<EnglishLevelActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val englishLevelActivityInput: EnglishLevelActivityInput = activity.get()
        if (englishLevelActivityInput != null) {
        englishLevelActivityInput.close()
    }
    fun presentEnglishLevelItems(items: List<EnglishLevelItem>): Unit {
        val englishLevelActivityInput: EnglishLevelActivityInput = activity.get()
        if (englishLevelActivityInput != null) {
        englishLevelActivityInput.displayEnglishLevelItems(items)
    }
    fun presentDetailsScreen(englishLevelDetails: EnglishLevelDetails): Unit {
        val englishLevelActivityInput: EnglishLevelActivityInput = activity.get()
        if (englishLevelActivityInput != null) {
        englishLevelActivityInput.displayDetailsScreen(englishLevelDetails)
    }
    fun presentActivityResult(selectedEnglishLevel: EnglishLevel): Unit {
        val englishLevelActivityInput: EnglishLevelActivityInput = activity.get()
        if (englishLevelActivityInput != null) {
        englishLevelActivityInput.displayActivityResult(selectedEnglishLevel)
    }
    fun presentEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel): Unit {
        val englishLevelActivityInput: EnglishLevelActivityInput = activity.get()
        if (englishLevelActivityInput != null) {
        englishLevelActivityInput.displayEnglishLevelChangedBroadcast(selectedEnglishLevel)
    }
}
