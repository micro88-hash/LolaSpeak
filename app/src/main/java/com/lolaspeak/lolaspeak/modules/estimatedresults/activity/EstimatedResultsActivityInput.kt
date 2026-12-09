package com.lolaspeak.lolaspeak.modules.estimatedresults.activity

import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem

interface EstimatedResultsActivityInput {

    fun displayPaywall(): Unit
    fun closeActivity(): Unit
    fun displayEstimatedResults(items: List<EstimatedResultItem>): Unit
    fun displayNext(): Unit
    fun displayPrevious(): Unit
}
