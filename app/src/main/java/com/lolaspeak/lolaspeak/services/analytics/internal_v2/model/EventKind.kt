package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b.\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EventKind;", "", "<init>", "(Ljava/lang/String;I)V", "EPISODE_START", "EPISODE_CLOSE", "EPISODE_FINISH", "CHAT_START", "CHAT_CLOSE", "CHAT_FINISH", "FREE_SPEAKING_CHAT_START", "FREE_SPEAKING_CHAT_CLOSE", "FREE_SPEAKING_CHAT_FINISH", "TIPS_OPEN", "TIPS_CLOSE", "TIPS_FINISH", "WATCH_VIDEO_START", "WATCH_VIDEO_CLOSE", "WATCH_VIDEO_FINISH", "PRONUNCIATION_START", "PRONUNCIATION_CLOSE", "PRONUNCIATION_FINISH", "WORDS_ADD_TO_PRACTICE", "WORDS_START", "WORDS_CLOSE", "WORDS_FINISH", "FIRST_LAUNCH", "ONBOARDING_FINISHED", "SIGN_IN", "SIGN_IN_TRY", "LANGUAGE_CHANGE", "LEVEL_CHANGE", "FAQ_LIST_OPEN", "FAQ_TOPIC_OPEN", "PRESS_INVITE", "WORDS_CREATE_COLLECTION", "WORDS_ADD_TO_COLLECTION", "PRACTICE_RATE", "ERROR", "PAYWALL_OPEN", "PAYWALL_CLOSE", "PAYWALL_LOCALE", "ANDROID_WORD_ALGO_TEST_JAN_13_2025", "ANDROID_FIRST_LAUNCH_EVENT_PROBLEM", "JOURNEY_SETTINGS_DISABLED_KIND", "JOURNEY_SETTINGS_SAVE_DISABLED_KINDS", "STUDY_BUDDY_NEW_WORDS_TEST", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventKind[] $VALUES;
    public static final EventKind EPISODE_START = new EventKind("EPISODE_START", 0);
    public static final EventKind EPISODE_CLOSE = new EventKind("EPISODE_CLOSE", 1);
    public static final EventKind EPISODE_FINISH = new EventKind("EPISODE_FINISH", 2);
    public static final EventKind CHAT_START = new EventKind("CHAT_START", 3);
    public static final EventKind CHAT_CLOSE = new EventKind("CHAT_CLOSE", 4);
    public static final EventKind CHAT_FINISH = new EventKind("CHAT_FINISH", 5);
    public static final EventKind FREE_SPEAKING_CHAT_START = new EventKind("FREE_SPEAKING_CHAT_START", 6);
    public static final EventKind FREE_SPEAKING_CHAT_CLOSE = new EventKind("FREE_SPEAKING_CHAT_CLOSE", 7);
    public static final EventKind FREE_SPEAKING_CHAT_FINISH = new EventKind("FREE_SPEAKING_CHAT_FINISH", 8);
    public static final EventKind TIPS_OPEN = new EventKind("TIPS_OPEN", 9);
    public static final EventKind TIPS_CLOSE = new EventKind("TIPS_CLOSE", 10);
    public static final EventKind TIPS_FINISH = new EventKind("TIPS_FINISH", 11);
    public static final EventKind WATCH_VIDEO_START = new EventKind("WATCH_VIDEO_START", 12);
    public static final EventKind WATCH_VIDEO_CLOSE = new EventKind("WATCH_VIDEO_CLOSE", 13);
    public static final EventKind WATCH_VIDEO_FINISH = new EventKind("WATCH_VIDEO_FINISH", 14);
    public static final EventKind PRONUNCIATION_START = new EventKind("PRONUNCIATION_START", 15);
    public static final EventKind PRONUNCIATION_CLOSE = new EventKind("PRONUNCIATION_CLOSE", 16);
    public static final EventKind PRONUNCIATION_FINISH = new EventKind("PRONUNCIATION_FINISH", 17);
    public static final EventKind WORDS_ADD_TO_PRACTICE = new EventKind("WORDS_ADD_TO_PRACTICE", 18);
    public static final EventKind WORDS_START = new EventKind("WORDS_START", 19);
    public static final EventKind WORDS_CLOSE = new EventKind("WORDS_CLOSE", 20);
    public static final EventKind WORDS_FINISH = new EventKind("WORDS_FINISH", 21);
    public static final EventKind FIRST_LAUNCH = new EventKind("FIRST_LAUNCH", 22);
    public static final EventKind ONBOARDING_FINISHED = new EventKind("ONBOARDING_FINISHED", 23);
    public static final EventKind SIGN_IN = new EventKind("SIGN_IN", 24);
    public static final EventKind SIGN_IN_TRY = new EventKind("SIGN_IN_TRY", 25);
    public static final EventKind LANGUAGE_CHANGE = new EventKind("LANGUAGE_CHANGE", 26);
    public static final EventKind LEVEL_CHANGE = new EventKind("LEVEL_CHANGE", 27);
    public static final EventKind FAQ_LIST_OPEN = new EventKind("FAQ_LIST_OPEN", 28);
    public static final EventKind FAQ_TOPIC_OPEN = new EventKind("FAQ_TOPIC_OPEN", 29);
    public static final EventKind PRESS_INVITE = new EventKind("PRESS_INVITE", 30);
    public static final EventKind WORDS_CREATE_COLLECTION = new EventKind("WORDS_CREATE_COLLECTION", 31);
    public static final EventKind WORDS_ADD_TO_COLLECTION = new EventKind("WORDS_ADD_TO_COLLECTION", 32);
    public static final EventKind PRACTICE_RATE = new EventKind("PRACTICE_RATE", 33);
    public static final EventKind ERROR = new EventKind("ERROR", 34);
    public static final EventKind PAYWALL_OPEN = new EventKind("PAYWALL_OPEN", 35);
    public static final EventKind PAYWALL_CLOSE = new EventKind("PAYWALL_CLOSE", 36);
    public static final EventKind PAYWALL_LOCALE = new EventKind("PAYWALL_LOCALE", 37);
    public static final EventKind ANDROID_WORD_ALGO_TEST_JAN_13_2025 = new EventKind("ANDROID_WORD_ALGO_TEST_JAN_13_2025", 38);
    public static final EventKind ANDROID_FIRST_LAUNCH_EVENT_PROBLEM = new EventKind("ANDROID_FIRST_LAUNCH_EVENT_PROBLEM", 39);
    public static final EventKind JOURNEY_SETTINGS_DISABLED_KIND = new EventKind("JOURNEY_SETTINGS_DISABLED_KIND", 40);
    public static final EventKind JOURNEY_SETTINGS_SAVE_DISABLED_KINDS = new EventKind("JOURNEY_SETTINGS_SAVE_DISABLED_KINDS", 41);
    public static final EventKind STUDY_BUDDY_NEW_WORDS_TEST = new EventKind("STUDY_BUDDY_NEW_WORDS_TEST", 42);

    private static final /* synthetic */ EventKind[] $values() {
        return new EventKind[]{EPISODE_START, EPISODE_CLOSE, EPISODE_FINISH, CHAT_START, CHAT_CLOSE, CHAT_FINISH, FREE_SPEAKING_CHAT_START, FREE_SPEAKING_CHAT_CLOSE, FREE_SPEAKING_CHAT_FINISH, TIPS_OPEN, TIPS_CLOSE, TIPS_FINISH, WATCH_VIDEO_START, WATCH_VIDEO_CLOSE, WATCH_VIDEO_FINISH, PRONUNCIATION_START, PRONUNCIATION_CLOSE, PRONUNCIATION_FINISH, WORDS_ADD_TO_PRACTICE, WORDS_START, WORDS_CLOSE, WORDS_FINISH, FIRST_LAUNCH, ONBOARDING_FINISHED, SIGN_IN, SIGN_IN_TRY, LANGUAGE_CHANGE, LEVEL_CHANGE, FAQ_LIST_OPEN, FAQ_TOPIC_OPEN, PRESS_INVITE, WORDS_CREATE_COLLECTION, WORDS_ADD_TO_COLLECTION, PRACTICE_RATE, ERROR, PAYWALL_OPEN, PAYWALL_CLOSE, PAYWALL_LOCALE, ANDROID_WORD_ALGO_TEST_JAN_13_2025, ANDROID_FIRST_LAUNCH_EVENT_PROBLEM, JOURNEY_SETTINGS_DISABLED_KIND, JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, STUDY_BUDDY_NEW_WORDS_TEST};
    }

    public static EnumEntries<EventKind> getEntries() {
        return $ENTRIES;
    }

    public static EventKind valueOf(String str) {
        return (EventKind) Enum.valueOf(EventKind.class, str);
    }

    public static EventKind[] values() {
        return (EventKind[]) $VALUES.clone();
    }

    private EventKind(String str, int i) {
    }

    static {
        EventKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
