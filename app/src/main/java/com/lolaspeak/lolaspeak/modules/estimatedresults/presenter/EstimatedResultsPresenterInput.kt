package com.lolaspeak.lolaspeak.modules.estimatedresults.presenter

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal

interface EstimatedResultsPresenterInput {

    fun presentPaywall(): Unit
    fun closeActivity(): Unit
    fun presentEstimatedResults(practiceGoal: PracticeGoal): Unit
    fun presentNext(): Unit
    fun presentPrevious(): Unit
}
