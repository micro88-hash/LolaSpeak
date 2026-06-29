package com.lolaspeak.lolaspeak.modules.unitcompleted.router



interface UnitCompletedRouterInput {

    fun close(): Unit
    fun openShareAchievement(shareImage: String): Unit
}
