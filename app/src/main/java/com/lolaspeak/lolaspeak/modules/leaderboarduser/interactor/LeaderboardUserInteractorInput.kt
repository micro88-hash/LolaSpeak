package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor

interface LeaderboardUserInteractorInput {
    fun initialize()
    fun requestToClose()
    fun requestGenerateScreen()
    fun requestInvitationScreen()
    fun requestCompetitionStart()
    fun requestSaveChanges()
    fun requestGenerateAvatar()
    fun requestGenerateUsername()
    fun trackLeaderboardJoinCloseEvent()
    fun trackLeaderboardUserInfoCloseEvent()
}
