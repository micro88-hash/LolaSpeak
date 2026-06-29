package com.lolaspeak.lolaspeak.modules.universalfeedback.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: UserComplaintReason.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "", "title", "", "<init>", "(Ljava/lang/String;II)V", "getTitle", "()I", "TOO_DIFFICULT", "DOESNT_UNDERSTAND_ME", "OTHER", "SUBSCRIBED_ACCIDENTALLY", "TOO_EXPENSIVE", "NOT_VALUABLE", "FOUND_BETTER", "DID_NOT_LIKE_THE_QUALITY", "NOT_READY_TO_SUBSCRIBE", "TECHNICAL_ISSUES", "LESSON_IS_TOO_LONG", "LACK_OF_CLARITY", "SPEECH_RECOGNITION_ISSUES", "TOO_EASY", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserComplaintReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UserComplaintReason[] $VALUES;
    private final int title;
    public static final UserComplaintReason TOO_DIFFICULT = new UserComplaintReason("TOO_DIFFICULT", 0, R.string.screen_settings_cancel_subscription_collection_option_1);
    public static final UserComplaintReason DOESNT_UNDERSTAND_ME = new UserComplaintReason("DOESNT_UNDERSTAND_ME", 1, R.string.screen_settings_cancel_subscription_collection_option_2);
    public static final UserComplaintReason OTHER = new UserComplaintReason("OTHER", 2, R.string.screen_settings_cancel_subscription_collection_option_3);
    public static final UserComplaintReason SUBSCRIBED_ACCIDENTALLY = new UserComplaintReason("SUBSCRIBED_ACCIDENTALLY", 3, R.string.screen_settings_cancel_subscription_collection_option_4);
    public static final UserComplaintReason TOO_EXPENSIVE = new UserComplaintReason("TOO_EXPENSIVE", 4, R.string.screen_settings_cancel_subscription_collection_option_5);
    public static final UserComplaintReason NOT_VALUABLE = new UserComplaintReason("NOT_VALUABLE", 5, R.string.screen_settings_cancel_subscription_collection_option_6);
    public static final UserComplaintReason FOUND_BETTER = new UserComplaintReason("FOUND_BETTER", 6, R.string.screen_settings_cancel_subscription_collection_option_7);
    public static final UserComplaintReason DID_NOT_LIKE_THE_QUALITY = new UserComplaintReason("DID_NOT_LIKE_THE_QUALITY", 7, R.string.screen_settings_cancel_subscription_collection_option_8);
    public static final UserComplaintReason NOT_READY_TO_SUBSCRIBE = new UserComplaintReason("NOT_READY_TO_SUBSCRIBE", 8, R.string.screen_settings_cancel_subscription_collection_option_9);
    public static final UserComplaintReason TECHNICAL_ISSUES = new UserComplaintReason("TECHNICAL_ISSUES", 9, R.string.screen_settings_cancel_subscription_collection_option_10);
    public static final UserComplaintReason LESSON_IS_TOO_LONG = new UserComplaintReason("LESSON_IS_TOO_LONG", 10, R.string.user_complaint_reason_lesson_is_too_long);
    public static final UserComplaintReason LACK_OF_CLARITY = new UserComplaintReason("LACK_OF_CLARITY", 11, R.string.user_complaint_reason_lack_of_clarity);
    public static final UserComplaintReason SPEECH_RECOGNITION_ISSUES = new UserComplaintReason("SPEECH_RECOGNITION_ISSUES", 12, R.string.user_complaint_reason_speech_recognition_issues);
    public static final UserComplaintReason TOO_EASY = new UserComplaintReason("TOO_EASY", 13, R.string.user_complaint_reason_too_easy);

    private static final /* synthetic */ UserComplaintReason[] $values() {
        return new UserComplaintReason[]{TOO_DIFFICULT, DOESNT_UNDERSTAND_ME, OTHER, SUBSCRIBED_ACCIDENTALLY, TOO_EXPENSIVE, NOT_VALUABLE, FOUND_BETTER, DID_NOT_LIKE_THE_QUALITY, NOT_READY_TO_SUBSCRIBE, TECHNICAL_ISSUES, LESSON_IS_TOO_LONG, LACK_OF_CLARITY, SPEECH_RECOGNITION_ISSUES, TOO_EASY};
    }

    public static EnumEntries<UserComplaintReason> getEntries() {
        return $ENTRIES;
    }

    public static UserComplaintReason valueOf(String str) {
        return (UserComplaintReason) Enum.valueOf(UserComplaintReason.class, str);
    }

    public static UserComplaintReason[] values() {
        return (UserComplaintReason[]) $VALUES.clone();
    }

    private UserComplaintReason(String str, int i, int i2) {
        this.title = i2;
    }

    public final int getTitle() {
        return this.title;
    }

    static {
        UserComplaintReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
