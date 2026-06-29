package com.lolaspeak.lolaspeak.modules.englishlevel.model

import android.content.Context
import android.content.res.Resources
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetailsItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import java.util.List
import kotlin.collections.CollectionsKt
class EnglishLevelDetails {
    private var xi: ,
    private val items: List<EnglishLevelDetailsItem>
    private val toLevel: EnglishLevel
    fun EnglishLevelDetails(fromLevel: EnglishLevel, toLevel: EnglishLevel): public {
        List<EnglishLevelDetailsItem> listOf
        fromLevel = fromLevel
        toLevel = toLevel
        if (fromLevel == EnglishLevel.BEGINNER && toLevel == EnglishLevel.INTERMEDIATE) {
        listOf = listOf((Object[]) EnglishLevelDetailsItem[]{EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_beginner_to_intermediate_ai_chats), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_beginner_to_intermediate_pronunciation), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_beginner_to_intermediate_words), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.EPISODES, R.string.english_level_description_beginner_to_intermediate_episodes)})
        } else if ((fromLevel == EnglishLevel.BEGINNER || fromLevel == EnglishLevel.INTERMEDIATE) && toLevel == EnglishLevel.ADVANCED) {
        listOf = listOf((Object[]) EnglishLevelDetailsItem[]{EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_to_advanced_ai_chats), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.CHATS, R.string.english_level_description_to_advanced_guided_speaking), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_to_advanced_pronunciation), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_to_advanced_words)})
        } else if (fromLevel == EnglishLevel.ADVANCED && toLevel == EnglishLevel.INTERMEDIATE) {
        listOf = listOf((Object[]) EnglishLevelDetailsItem[]{EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_advanced_to_intermediate_ai_chats), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.CHATS, R.string.english_level_description_advanced_to_intermediate_guided_speaking), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_advanced_to_intermediate_pronunciation), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_advanced_to_intermediate_words)})
        } else if ((fromLevel == EnglishLevel.INTERMEDIATE || fromLevel == EnglishLevel.ADVANCED) && toLevel == EnglishLevel.BEGINNER) {
        listOf = listOf((Object[]) EnglishLevelDetailsItem[]{EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.AI_CHATS, R.string.english_level_description_to_beginner_ai_chats), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.PRONUNCIATION, R.string.english_level_description_to_beginner_pronunciation), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.WORDS, R.string.english_level_description_to_beginner_words), EnglishLevelDetailsItem(EnglishLevelDetailsItem.AnimationType.EPISODES, R.string.english_level_description_to_beginner_episodes)})
        } else {
        listOf = emptyList()
        items = listOf
    }
    fun getTitle(context: Context): String {
        val string: String = context.getResources().getString(fromLevel.getTitleResource())
        val resources: Resources = context.getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        return string + (ResourcesExtKt.isRtl(resources) ? " ← " : " → ") + context.getResources().getString(toLevel.getTitleResource())
    }
    fun getItems(): List<EnglishLevelDetailsItem> {
        return items
    }
}
