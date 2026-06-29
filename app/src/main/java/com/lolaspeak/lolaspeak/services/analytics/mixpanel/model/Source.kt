package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Source.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b<\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<¨\u0006="}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "", "<init>", "(Ljava/lang/String;I)V", "START_APP", "COURSE_LIST", "PHRASE_PACK_LIST", "BANNER_COURSE_LIST", "PAYWALL", "PAYWALL_BADGE", "GIFT_BADGE", "SETTINGS", "EPISODE_LIST", "BANNER_EPISODE_LIST", "FEED_NEXT_EPISODE_BUTTON", "REWARD_SCREEN_NEXT_EPISODE_BUTTON", "REWARD_SCREEN_ACTION_BUTTON", "REWARD_SCREEN_TRY_AGAIN", "REWARD_SCREEN", "LOCKED_EPISODE", "TAB_BAR", "ONBOARDING", "SHORT_ONBOARDING", "FIRST_LAUNCH", "EPISODE", "EPISODE_INFO", "EPISODE_INFO_NEXT_EPISODE_BUTTON", "BANNER_EPISODE_INFO", "PREVIOUS_TIPS", "VALUES", "JOURNEY", "SPEAK", "WATCH", "INBOX", "DEEP_LINK", "USER_RECENT", "RECENT", "UNIT_COMPLETED", "HALL_OF_FAME", "HALL_OF_FAME_NESTED_LIST", "WATCH_TAB", "WATCH_NESTED_LIST", "LANGUAGES", "PRONUNCIATION", "PRONUNCIATION_DETAILS", "STRUGGLE_TIPS", "CHATS", "CHAT_TOPIC", "PROFILE", "WINBACK", "CHALLENGE_DETAILS", "CHALLENGE_IPA", "FREE_SPEAKING_REWARD_SCREEN", "WORDS", "WORDS_COLLECTIONS", "FREE_SPEAKING_LIST", "BUDDY", "GRAMMAR_DETAILS", "GRAMMAR", "SEARCH_HISTORY", "UNKNOWN", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Source {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Source[] $VALUES;
    public static final Source START_APP = new Source("START_APP", 0);
    public static final Source COURSE_LIST = new Source("COURSE_LIST", 1);
    public static final Source PHRASE_PACK_LIST = new Source("PHRASE_PACK_LIST", 2);
    public static final Source BANNER_COURSE_LIST = new Source("BANNER_COURSE_LIST", 3);
    public static final Source PAYWALL = new Source("PAYWALL", 4);
    public static final Source PAYWALL_BADGE = new Source("PAYWALL_BADGE", 5);
    public static final Source GIFT_BADGE = new Source("GIFT_BADGE", 6);
    public static final Source SETTINGS = new Source("SETTINGS", 7);
    public static final Source EPISODE_LIST = new Source("EPISODE_LIST", 8);
    public static final Source BANNER_EPISODE_LIST = new Source("BANNER_EPISODE_LIST", 9);
    public static final Source FEED_NEXT_EPISODE_BUTTON = new Source("FEED_NEXT_EPISODE_BUTTON", 10);
    public static final Source REWARD_SCREEN_NEXT_EPISODE_BUTTON = new Source("REWARD_SCREEN_NEXT_EPISODE_BUTTON", 11);
    public static final Source REWARD_SCREEN_ACTION_BUTTON = new Source("REWARD_SCREEN_ACTION_BUTTON", 12);
    public static final Source REWARD_SCREEN_TRY_AGAIN = new Source("REWARD_SCREEN_TRY_AGAIN", 13);
    public static final Source REWARD_SCREEN = new Source("REWARD_SCREEN", 14);
    public static final Source LOCKED_EPISODE = new Source("LOCKED_EPISODE", 15);
    public static final Source TAB_BAR = new Source("TAB_BAR", 16);
    public static final Source ONBOARDING = new Source("ONBOARDING", 17);
    public static final Source SHORT_ONBOARDING = new Source("SHORT_ONBOARDING", 18);
    public static final Source FIRST_LAUNCH = new Source("FIRST_LAUNCH", 19);
    public static final Source EPISODE = new Source("EPISODE", 20);
    public static final Source EPISODE_INFO = new Source("EPISODE_INFO", 21);
    public static final Source EPISODE_INFO_NEXT_EPISODE_BUTTON = new Source("EPISODE_INFO_NEXT_EPISODE_BUTTON", 22);
    public static final Source BANNER_EPISODE_INFO = new Source("BANNER_EPISODE_INFO", 23);
    public static final Source PREVIOUS_TIPS = new Source("PREVIOUS_TIPS", 24);
    public static final Source VALUES = new Source("VALUES", 25);
    public static final Source JOURNEY = new Source("JOURNEY", 26);
    public static final Source SPEAK = new Source("SPEAK", 27);
    public static final Source WATCH = new Source("WATCH", 28);
    public static final Source INBOX = new Source("INBOX", 29);
    public static final Source DEEP_LINK = new Source("DEEP_LINK", 30);
    public static final Source USER_RECENT = new Source("USER_RECENT", 31);
    public static final Source RECENT = new Source("RECENT", 32);
    public static final Source UNIT_COMPLETED = new Source("UNIT_COMPLETED", 33);
    public static final Source HALL_OF_FAME = new Source("HALL_OF_FAME", 34);
    public static final Source HALL_OF_FAME_NESTED_LIST = new Source("HALL_OF_FAME_NESTED_LIST", 35);
    public static final Source WATCH_TAB = new Source("WATCH_TAB", 36);
    public static final Source WATCH_NESTED_LIST = new Source("WATCH_NESTED_LIST", 37);
    public static final Source LANGUAGES = new Source("LANGUAGES", 38);
    public static final Source PRONUNCIATION = new Source("PRONUNCIATION", 39);
    public static final Source PRONUNCIATION_DETAILS = new Source("PRONUNCIATION_DETAILS", 40);
    public static final Source STRUGGLE_TIPS = new Source("STRUGGLE_TIPS", 41);
    public static final Source CHATS = new Source("CHATS", 42);
    public static final Source CHAT_TOPIC = new Source("CHAT_TOPIC", 43);
    public static final Source PROFILE = new Source("PROFILE", 44);
    public static final Source WINBACK = new Source("WINBACK", 45);
    public static final Source CHALLENGE_DETAILS = new Source("CHALLENGE_DETAILS", 46);
    public static final Source CHALLENGE_IPA = new Source("CHALLENGE_IPA", 47);
    public static final Source FREE_SPEAKING_REWARD_SCREEN = new Source("FREE_SPEAKING_REWARD_SCREEN", 48);
    public static final Source WORDS = new Source(JourneyWordsProgressRequest.TYPE_WORDS, 49);
    public static final Source WORDS_COLLECTIONS = new Source("WORDS_COLLECTIONS", 50);
    public static final Source FREE_SPEAKING_LIST = new Source("FREE_SPEAKING_LIST", 51);
    public static final Source BUDDY = new Source("BUDDY", 52);
    public static final Source GRAMMAR_DETAILS = new Source("GRAMMAR_DETAILS", 53);
    public static final Source GRAMMAR = new Source("GRAMMAR", 54);
    public static final Source SEARCH_HISTORY = new Source("SEARCH_HISTORY", 55);
    public static final Source UNKNOWN = new Source("UNKNOWN", 56);

    private static final /* synthetic */ Source[] $values() {
        return new Source[]{START_APP, COURSE_LIST, PHRASE_PACK_LIST, BANNER_COURSE_LIST, PAYWALL, PAYWALL_BADGE, GIFT_BADGE, SETTINGS, EPISODE_LIST, BANNER_EPISODE_LIST, FEED_NEXT_EPISODE_BUTTON, REWARD_SCREEN_NEXT_EPISODE_BUTTON, REWARD_SCREEN_ACTION_BUTTON, REWARD_SCREEN_TRY_AGAIN, REWARD_SCREEN, LOCKED_EPISODE, TAB_BAR, ONBOARDING, SHORT_ONBOARDING, FIRST_LAUNCH, EPISODE, EPISODE_INFO, EPISODE_INFO_NEXT_EPISODE_BUTTON, BANNER_EPISODE_INFO, PREVIOUS_TIPS, VALUES, JOURNEY, SPEAK, WATCH, INBOX, DEEP_LINK, USER_RECENT, RECENT, UNIT_COMPLETED, HALL_OF_FAME, HALL_OF_FAME_NESTED_LIST, WATCH_TAB, WATCH_NESTED_LIST, LANGUAGES, PRONUNCIATION, PRONUNCIATION_DETAILS, STRUGGLE_TIPS, CHATS, CHAT_TOPIC, PROFILE, WINBACK, CHALLENGE_DETAILS, CHALLENGE_IPA, FREE_SPEAKING_REWARD_SCREEN, WORDS, WORDS_COLLECTIONS, FREE_SPEAKING_LIST, BUDDY, GRAMMAR_DETAILS, GRAMMAR, SEARCH_HISTORY, UNKNOWN};
    }

    public static EnumEntries<Source> getEntries() {
        return $ENTRIES;
    }

    public static Source valueOf(String str) {
        return (Source) Enum.valueOf(Source.class, str);
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    private Source(String str, int i) {
    }

    static {
        Source[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
