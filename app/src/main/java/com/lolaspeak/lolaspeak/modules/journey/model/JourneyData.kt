package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneySection
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUnit
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyNextSection
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import io.sentry.protocol.Response
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
class JourneyData {
    private var k: ,
    private val currentSectionImage: String
    private val currentSectionLessons: Int
    private val currentSectionName: String
    private val hasRecentActivity: Boolean
    private val itemTypesDisablingAllowed: Boolean
    private val journeySections: List<JourneySection>
    private val nextSection: JourneyNextSection
    private val streakActivated: Boolean
    private val streaksCount: Int
    private val unitsPassedCount: Int
    fun getCurrentSectionName(): String {
        return currentSectionName
    }
    fun getCurrentSectionImage(): String {
        return currentSectionImage
    }
    fun getCurrentSectionLessons(): Int {
        return currentSectionLessons
    }
    fun getJourneySections(): List<JourneySection> {
        return journeySections
    }
    fun getNextSection(): JourneyNextSection {
        return nextSection
    }
    fun getItemTypesDisablingAllowed(): Boolean {
        return itemTypesDisablingAllowed
    }
    fun getHasRecentActivity(): Boolean {
        return hasRecentActivity
    }
    fun getStreaksCount(): Int {
        return streaksCount
    }
    fun getStreakActivated(): Boolean {
        return streakActivated
    }
    fun getCongratulationNeeded(): Boolean {
        return congratulationNeeded
    }
    fun getUnitsPassedCount(): Int {
        return unitsPassedCount
    }
    fun JourneyData(response: JourneyResponse): public {
        currentSectionName = ""
        currentSectionImage = ""
        currentSectionLessons = 0
        journeySections = response.getJourneySections()
        nextSection = null
        itemTypesDisablingAllowed = false
        hasRecentActivity = response.getHasRecentActivity()
        streaksCount = response.getStreaksCount()
        streakActivated = response.getStreakActivated()
        congratulationNeeded = response.getCongratulationNeeded()
        unitsPassedCount = response.getUnitsPassedCount()
    }
    fun JourneyData(response: JourneyResponseV4): public {
        currentSectionName = response.getJourneySections().getCurrentSection().getName()
        val image: String = response.getJourneySections().getCurrentSection().getImage()
        currentSectionImage = image == null ? "" : image
        val units: List<JourneyUnit> = response.getJourneySections().getCurrentSection().getUnits()
        val arrayList: ArrayList = ArrayList()
        val it: Iterator<T> = units.iterator()
        while (it.hasNext()) {
        addAll(arrayList, ((JourneyUnit) it.next()).getItems())
        currentSectionLessons = arrayList.size()
        journeySections = listOf(response.getJourneySections().getCurrentSection())
        nextSection = response.getJourneySections().getNextSection()
        itemTypesDisablingAllowed = response.getJourneySections().getItemTypesDisablingAllowed()
        hasRecentActivity = response.getHasRecentActivity()
        streaksCount = response.getStreaksCount()
        streakActivated = response.getStreakActivated()
        congratulationNeeded = response.getCongratulationNeeded()
        unitsPassedCount = response.getUnitsPassedCount()
    }
}
