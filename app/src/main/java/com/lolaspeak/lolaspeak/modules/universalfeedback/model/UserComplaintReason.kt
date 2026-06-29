package com.lolaspeak.lolaspeak.modules.universalfeedback.model

import com.lolaspeak.lolaspeak.R
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class UserComplaintReason {
    TOO_DIFFICULT("TOO_DIFFICULT", 0, R.string.screen_settings_cancel_subscription_collection_option_1),
    DOESNT_UNDERSTAND_ME("DOESNT_UNDERSTAND_ME", 1, R.string.screen_settings_cancel_subscription_collection_option_2),
    OTHER("OTHER", 2, R.string.screen_settings_cancel_subscription_collection_option_3),
    SUBSCRIBED_ACCIDENTALLY("SUBSCRIBED_ACCIDENTALLY", 3, R.string.screen_settings_cancel_subscription_collection_option_4),
    TOO_EXPENSIVE("TOO_EXPENSIVE", 4, R.string.screen_settings_cancel_subscription_collection_option_5),
    NOT_VALUABLE("NOT_VALUABLE", 5, R.string.screen_settings_cancel_subscription_collection_option_6),
    FOUND_BETTER("FOUND_BETTER", 6, R.string.screen_settings_cancel_subscription_collection_option_7),
    DID_NOT_LIKE_THE_QUALITY("DID_NOT_LIKE_THE_QUALITY", 7, R.string.screen_settings_cancel_subscription_collection_option_8),
    NOT_READY_TO_SUBSCRIBE("NOT_READY_TO_SUBSCRIBE", 8, R.string.screen_settings_cancel_subscription_collection_option_9),
    TECHNICAL_ISSUES("TECHNICAL_ISSUES", 9, R.string.screen_settings_cancel_subscription_collection_option_10),
    LESSON_IS_TOO_LONG("LESSON_IS_TOO_LONG", 10, R.string.user_complaint_reason_lesson_is_too_long),
    LACK_OF_CLARITY("LACK_OF_CLARITY", 11, R.string.user_complaint_reason_lack_of_clarity),
    SPEECH_RECOGNITION_ISSUES("SPEECH_RECOGNITION_ISSUES", 12, R.string.user_complaint_reason_speech_recognition_issues),
    TOO_EASY("TOO_EASY", 13, R.string.user_complaint_reason_too_easy)

}
