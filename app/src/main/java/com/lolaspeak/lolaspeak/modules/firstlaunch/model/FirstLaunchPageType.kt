package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import android.content.Context;
import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FirstLaunchPageType.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "", "headerResource", "", "<init>", "(Ljava/lang/String;II)V", "HOW_DID_YOU_FIND", "NAME", "AGE", "WELCOME_ABOARD", "ENGLISH_LEVEL", "HOWS", "WHYS", "GOOD_HANDS", "STRUGGLES", "LANGUAGE_TEST", "FAVORITE_TOPIC", "GOOD_COMPANY", "PRACTICE_GOAL", "NOTIFICATION_TIME", "SUMMARY", "PERSONALIZATION", "getHeader", "", "context", "Landroid/content/Context;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FirstLaunchPageType[] $VALUES;
    private final int headerResource;
    public static final FirstLaunchPageType HOW_DID_YOU_FIND = new FirstLaunchPageType("HOW_DID_YOU_FIND", 0, R.string.onboarding_how_you_find_us_header);
    public static final FirstLaunchPageType NAME = new FirstLaunchPageType("NAME", 1, R.string.onboarding_fill_name_header);
    public static final FirstLaunchPageType AGE = new FirstLaunchPageType("AGE", 2, R.string.onboarding_age_header);
    public static final FirstLaunchPageType WELCOME_ABOARD = new FirstLaunchPageType("WELCOME_ABOARD", 3, R.string.onboarding_welcome_screen_greetings);
    public static final FirstLaunchPageType ENGLISH_LEVEL = new FirstLaunchPageType("ENGLISH_LEVEL", 4, R.string.english_level_title);
    public static final FirstLaunchPageType HOWS = new FirstLaunchPageType("HOWS", 5, R.string.onboarding_source_list_header);
    public static final FirstLaunchPageType WHYS = new FirstLaunchPageType("WHYS", 6, R.string.onboarding_reason_list_header);
    public static final FirstLaunchPageType GOOD_HANDS = new FirstLaunchPageType("GOOD_HANDS", 7, R.string.onboarding_good_hands_header);
    public static final FirstLaunchPageType STRUGGLES = new FirstLaunchPageType("STRUGGLES", 8, R.string.struggle_options_title);
    public static final FirstLaunchPageType LANGUAGE_TEST = new FirstLaunchPageType("LANGUAGE_TEST", 9, R.string.words_test_entrance_header);
    public static final FirstLaunchPageType FAVORITE_TOPIC = new FirstLaunchPageType("FAVORITE_TOPIC", 10, R.string.onboarding_topic_list_header);
    public static final FirstLaunchPageType GOOD_COMPANY = new FirstLaunchPageType("GOOD_COMPANY", 11, R.string.onboarding_good_company_header);
    public static final FirstLaunchPageType PRACTICE_GOAL = new FirstLaunchPageType("PRACTICE_GOAL", 12, R.string.practice_goal_title);
    public static final FirstLaunchPageType NOTIFICATION_TIME = new FirstLaunchPageType("NOTIFICATION_TIME", 13, R.string.notifications_request_title);
    public static final FirstLaunchPageType SUMMARY = new FirstLaunchPageType("SUMMARY", 14, R.string.onboarding_summary_header);
    public static final FirstLaunchPageType PERSONALIZATION = new FirstLaunchPageType("PERSONALIZATION", 15, R.string.personalizing_program_created);

    private static final /* synthetic */ FirstLaunchPageType[] $values() {
        return new FirstLaunchPageType[]{HOW_DID_YOU_FIND, NAME, AGE, WELCOME_ABOARD, ENGLISH_LEVEL, HOWS, WHYS, GOOD_HANDS, STRUGGLES, LANGUAGE_TEST, FAVORITE_TOPIC, GOOD_COMPANY, PRACTICE_GOAL, NOTIFICATION_TIME, SUMMARY, PERSONALIZATION};
    }

    public static EnumEntries<FirstLaunchPageType> getEntries() {
        return $ENTRIES;
    }

    public static FirstLaunchPageType valueOf(String str) {
        return (FirstLaunchPageType) Enum.valueOf(FirstLaunchPageType.class, str);
    }

    public static FirstLaunchPageType[] values() {
        return (FirstLaunchPageType[]) $VALUES.clone();
    }

    private FirstLaunchPageType(String str, int i, int i2) {
        this.headerResource = i2;
    }

    static {
        FirstLaunchPageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getHeader(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(this.headerResource);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
