package com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor

interface StudyBuddyRewardInteractorInput {
    fun initialize()
    fun requestClose()
    fun requestNextPractice()
    fun requestTryAgain()
    fun notifyProgressAnimationEnd(x: Double, y: Double)
    fun reportIssue()
}
