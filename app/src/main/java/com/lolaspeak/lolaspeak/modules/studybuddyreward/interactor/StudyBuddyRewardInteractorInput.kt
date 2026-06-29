package com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor



interface StudyBuddyRewardInteractorInput {

    fun initialize(): Unit
    fun notifyProgressAnimationEnd(x: Double, y: Double): Unit
    fun reportIssue(): Unit
    fun requestClose(): Unit
    fun requestNextPractice(): Unit
    fun requestTryAgain(): Unit
}
