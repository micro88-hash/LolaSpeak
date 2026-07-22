package com.lolaspeak.lolaspeak.modules.firstlaunch.model

import android.content.Context
import androidx.annotation.StringRes
import com.lolaspeak.lolaspeak.R

enum class FirstLaunchPageType(@StringRes private val headerResource: Int) {
    HOW_DID_YOU_FIND(R.string.onboarding_how_you_find_us_header),
    NAME(R.string.onboarding_fill_name_header),
    AGE(R.string.onboarding_age_header),
    WELCOME_ABOARD(R.string.onboarding_welcome_screen_greetings),
    ENGLISH_LEVEL(R.string.english_level_title),
    HOWS(R.string.onboarding_source_list_header),
    WHYS(R.string.onboarding_reason_list_header),
    GOOD_HANDS(R.string.onboarding_good_hands_header),
    STRUGGLES(R.string.struggle_options_title),
    LANGUAGE_TEST(R.string.words_test_entrance_header),
    FAVORITE_TOPIC(R.string.onboarding_topic_list_header),
    GOOD_COMPANY(R.string.onboarding_good_company_header),
    PRACTICE_GOAL(R.string.practice_goal_title),
    NOTIFICATION_TIME(R.string.notifications_request_title),
    SUMMARY(R.string.onboarding_summary_header),
    PERSONALIZATION(R.string.personalizing_program_created);

    fun getHeader(context: Context): String = context.resources.getString(headerResource)
}
