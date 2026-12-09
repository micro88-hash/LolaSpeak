package com.lolaspeak.lolaspeak.modules.halloffame.router

import android.content.Intent
import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity
import java.lang.ref.WeakReference

class HallOfFameRouter(
    private val activity: WeakReference<HallOfFameActivity>
) : HallOfFameRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openAchievementsList(achievementsList: List<Parcelable>) {
        activity.get()?.let { hallOfFameActivity ->
            val intent = Intent(hallOfFameActivity, AchievementListActivity::class.java)
            intent.putExtra(
                AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA,
                achievementsList.toTypedArray()
            )
            hallOfFameActivity.startActivity(intent)
        }
    }

    override fun openAchievement(item: AchievementItem, isNew: Boolean) {
        activity.get()?.let { hallOfFameActivity ->
            val intent = Intent(hallOfFameActivity, AchievementActivity::class.java)
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
            hallOfFameActivity.startActivity(intent)
        }
    }

    override fun openCourse(id: Int) {
        activity.get()?.let { hallOfFameActivity ->
            val intent = Intent(hallOfFameActivity, EpisodesActivity::class.java)
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
            hallOfFameActivity.startActivity(intent)
        }
    }
}
