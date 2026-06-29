package com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter

import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivityInput
import io.sentry.protocol.User
import java.lang.ref.WeakReference
class LeaderboardUserPresenter : LeaderboardUserPresenterInput {
    private var xi: ,
    fun LeaderboardUserPresenter(activity: WeakReference<LeaderboardUserActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.close()
    }
    fun presentOnboardingMode(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayOnboardingMode()
    }
    fun presentEditMode(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayEditMode()
    }
    fun presentGenerateScreen(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayGenerateScreen()
    }
    fun presentInvitationScreen(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayInvitationScreen()
    }
    fun presentLeaderboardScreen(): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayLeaderboardScreen()
    }
    fun presentAvatar(avatarUrl: String): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayAvatar(avatarUrl)
    }
    fun presentUsername(username: String): Unit {
        val leaderboardUserActivityInput: LeaderboardUserActivityInput = activity.get()
        if (leaderboardUserActivityInput != null) {
        leaderboardUserActivityInput.displayUsername(username)
    }
}
