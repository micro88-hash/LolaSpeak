package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import android.content.Context
import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class FirstLaunchPageType {
    HOW_DID_YOU_FIND("HOW_DID_YOU_FIND", 0, R.string.onboarding_how_you_find_us_header),
    NAME("NAME", 1, R.string.onboarding_fill_name_header),
    AGE("AGE", 2, R.string.onboarding_age_header),
    WELCOME_ABOARD("WELCOME_ABOARD", 3, R.string.onboarding_welcome_screen_greetings),
    ENGLISH_LEVEL("ENGLISH_LEVEL", 4, R.string.english_level_title),
    HOWS("HOWS", 5, R.string.onboarding_source_list_header),
    WHYS("WHYS", 6, R.string.onboarding_reason_list_header),
    GOOD_HANDS("GOOD_HANDS", 7, R.string.onboarding_good_hands_header),
    STRUGGLES("STRUGGLES", 8, R.string.struggle_options_title),
    LANGUAGE_TEST("LANGUAGE_TEST", 9, R.string.words_test_entrance_header),
    FAVORITE_TOPIC("FAVORITE_TOPIC", 10, R.string.onboarding_topic_list_header),
    GOOD_COMPANY("GOOD_COMPANY", 11, R.string.onboarding_good_company_header),
    PRACTICE_GOAL("PRACTICE_GOAL", 12, R.string.practice_goal_title),
    NOTIFICATION_TIME("NOTIFICATION_TIME", 13, R.string.notifications_request_title),
    SUMMARY("SUMMARY", 14, R.string.onboarding_summary_header),
    PERSONALIZATION("PERSONALIZATION", 15, R.string.personalizing_program_created)

}
