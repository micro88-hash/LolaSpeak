package com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor



interface StreakDayCompletedInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestContinue(): Unit
    fun requestShareStreak(): Unit
}
