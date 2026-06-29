package com.lolaspeak.lolaspeak.modules.readingchatreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractor
import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenter
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouter
import java.lang.ref.WeakReference
object ReadingChatRewardConfigurator {
    private var xi: ,
    private var readingChatRewardRouter: ReadingChatRewardRouter
    private var readingChatRewardPresenter: ReadingChatRewardPresenter
    private var application: Application
    fun getQuality(activity: ReadingChatRewardActivity): Int {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0)
    }
    fun getChatId(activity: ReadingChatRewardActivity): Int {
        return activity.getIntent().getIntExtra("CHAT_ID_EXTRA", 0)
    }
    fun getChallengeId(activity: ReadingChatRewardActivity): Integer {
        if (activity.getIntent().hasExtra("CHALLENGE_ID_EXTRA")) {
        return Integer.valueOf(activity.getIntent().getIntExtra("CHALLENGE_ID_EXTRA", 0))
        return null
    }
    fun getShowGuidedSpeakingButtons(activity: ReadingChatRewardActivity): Boolean {
        return activity.getIntent().getBooleanExtra("CHALLENGE_ID_EXTRA", false)
    }
}
