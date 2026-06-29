package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor



interface LeaderboardUserInteractorInput {

    fun initialize(): Unit
    fun requestCompetitionStart(): Unit
    fun requestGenerateAvatar(): Unit
    fun requestGenerateScreen(): Unit
    fun requestGenerateUsername(): Unit
    fun requestInvitationScreen(): Unit
    fun requestSaveChanges(): Unit
    fun requestToClose(): Unit
    fun trackLeaderboardJoinCloseEvent(): Unit
    fun trackLeaderboardUserInfoCloseEvent(): Unit
}
