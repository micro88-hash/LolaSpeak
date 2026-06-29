package com.lolaspeak.lolaspeak.modules.familyplanadd.presenter

import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
import java.lang.ref.WeakReference
class FamilyPlanAddPresenter : FamilyPlanAddPresenterInput {
    private var xi: ,
    fun FamilyPlanAddPresenter(activity: WeakReference<FamilyPlanAddActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val familyPlanAddActivityInput: FamilyPlanAddActivityInput = activity.get()
        if (familyPlanAddActivityInput != null) {
        familyPlanAddActivityInput.close()
    }
    fun presentSendButtonState(enabled: Boolean): Unit {
        val familyPlanAddActivityInput: FamilyPlanAddActivityInput = activity.get()
        if (familyPlanAddActivityInput != null) {
        familyPlanAddActivityInput.displaySendButtonState(enabled)
    }
    fun presentButtonLoader(visible: Boolean): Unit {
        val familyPlanAddActivityInput: FamilyPlanAddActivityInput = activity.get()
        if (familyPlanAddActivityInput != null) {
        familyPlanAddActivityInput.displayButtonLoader(visible)
    }
    fun presentIncorrectEmailBanner(): Unit {
        val familyPlanAddActivityInput: FamilyPlanAddActivityInput = activity.get()
        if (familyPlanAddActivityInput != null) {
        familyPlanAddActivityInput.displayIncorrectEmailBanner()
    }
    fun presentHideKeyboard(): Unit {
        val familyPlanAddActivityInput: FamilyPlanAddActivityInput = activity.get()
        if (familyPlanAddActivityInput != null) {
        familyPlanAddActivityInput.displayHideKeyboard()
    }
}
