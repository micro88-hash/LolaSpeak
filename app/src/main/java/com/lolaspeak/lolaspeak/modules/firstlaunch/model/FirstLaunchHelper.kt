package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import android.content.Context
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.OnboardingReview
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Struggle
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysItem

class FirstLaunchHelper(context: Context) {

    private val levelItems: List<FirstLaunchListItem> = EnglishLevel.entries.map { level ->
        FirstLaunchListItem(
            id = 0,
            value = level.name,
            label = "",
            labelResource = level.titleResource,
            selected = false,
            iconUrl = "",
            iconResource = level.imageResource
        )
    }

    private val practiceGoals: List<FirstLaunchListItem> = PracticeGoal.entries.map { goal ->
        FirstLaunchListItem(
            id = 0,
            value = goal.name,
            label = goal.getTitle(context),
            labelResource = 0,
            selected = false,
            iconUrl = "",
            iconResource = goal.iconResource
        )
    }

    // GOOD_HANDS ("You are in good hands") is hidden as well (not in the scenarios below).
    // GOOD_COMPANY ("You're in good company!": 2+ million users, 125,000+ ratings, 4.8 average rating) is hidden:
    // it is not in the scenarios below. Put FirstLaunchPageType.GOOD_COMPANY back after FAVORITE_TOPIC to show it.
    var screensScenario: List<FirstLaunchPageType> = emptyList()

    private val screensScenarioBase = listOf(
        FirstLaunchPageType.HOW_DID_YOU_FIND,
        FirstLaunchPageType.NAME,
        FirstLaunchPageType.AGE,
        FirstLaunchPageType.WELCOME_ABOARD,
        FirstLaunchPageType.ENGLISH_LEVEL,
        FirstLaunchPageType.HOWS,
        FirstLaunchPageType.WHYS,
        FirstLaunchPageType.STRUGGLES,
        FirstLaunchPageType.LANGUAGE_TEST,
        FirstLaunchPageType.FAVORITE_TOPIC,
        FirstLaunchPageType.PRACTICE_GOAL,
        FirstLaunchPageType.NOTIFICATION_TIME,
        FirstLaunchPageType.SUMMARY,
        FirstLaunchPageType.PERSONALIZATION,
    )

    private val screensScenarioNew = listOf(
        FirstLaunchPageType.ENGLISH_LEVEL,
        FirstLaunchPageType.LANGUAGE_TEST,
        FirstLaunchPageType.FAVORITE_TOPIC,
        FirstLaunchPageType.NOTIFICATION_TIME,
        FirstLaunchPageType.PERSONALIZATION,
    )

    fun getLevelsItems(selectedLevel: EnglishLevel): List<FirstLaunchListItem> {
        return levelItems.map { item ->
            item.copy(selected = item.value == selectedLevel.name)
        }
    }

    fun getPracticeGoalsItems(selectedGoal: PracticeGoal): List<FirstLaunchListItem> {
        return practiceGoals.map { item ->
            item.copy(selected = item.value == selectedGoal.name)
        }
    }

    fun getTopicItems(topics: List<Topic>, selectedTopics: List<Int>): List<FirstLaunchListItem> {
        return topics.map { topic ->
            FirstLaunchListItem(
                id = topic.id,
                value = "",
                label = topic.title,
                labelResource = 0,
                selected = selectedTopics.contains(topic.id),
                iconUrl = topic.icon ?: "",
                iconResource = 0,
                showCheckBox = false
            )
        }
    }

    fun getStruggleItems(struggles: List<Struggle>, selectedStruggles: List<Int>): List<FirstLaunchListItem> {
        return struggles.map { struggle ->
            FirstLaunchListItem(
                id = struggle.id,
                value = "",
                label = struggle.title,
                labelResource = 0,
                selected = selectedStruggles.contains(struggle.id),
                iconUrl = struggle.image ?: "",
                iconResource = 0
            )
        }
    }

    fun getHowsItems(hows: List<HowsItem>, selectedHows: List<Int>): List<FirstLaunchListItem> {
        return hows.map { how ->
            FirstLaunchListItem(
                id = how.id,
                value = "",
                label = how.title,
                labelResource = 0,
                selected = selectedHows.contains(how.id),
                iconUrl = how.image ?: "",
                iconResource = 0
            )
        }
    }

    fun getWhysItems(whys: List<WhysItem>, selectedWhys: List<Int>): List<FirstLaunchListItem> {
        return whys.map { why ->
            FirstLaunchListItem(
                id = why.id,
                value = "",
                label = why.title,
                labelResource = 0,
                selected = selectedWhys.contains(why.id),
                iconUrl = why.image ?: "",
                iconResource = 0
            )
        }
    }

    fun getReviewItems(reviews: List<OnboardingReview>): List<FirstLaunchListItem> {
        return reviews.map { review ->
            FirstLaunchListItem(
                id = review.id,
                value = review.message,
                label = review.name,
                labelResource = 0,
                selected = false,
                iconUrl = review.image ?: "",
                iconResource = 0
            )
        }
    }

    fun getHowDidYouFindItems(
        items: List<HowDidYouFindAndAgeResponse.Item>,
        selectedId: Int
    ): List<FirstLaunchListItem> {
        return items.map { item ->
            FirstLaunchListItem(
                id = item.id,
                value = "",
                label = item.title,
                labelResource = 0,
                selected = item.id == selectedId,
                iconUrl = item.image ?: "",
                iconResource = 0
            )
        }
    }

    fun getAgeItems(
        items: List<HowDidYouFindAndAgeResponse.Item>,
        selectedId: Int
    ): List<FirstLaunchListItem> {
        return items.map { item ->
            FirstLaunchListItem(
                id = item.id,
                value = "",
                label = item.title,
                labelResource = 0,
                selected = item.id == selectedId,
                iconUrl = "",
                iconResource = 0,
                centerText = true
            )
        }
    }

    fun setScreenScenario(isNew: Boolean) {
        screensScenario = if (isNew) screensScenarioNew else screensScenarioBase
    }
}
