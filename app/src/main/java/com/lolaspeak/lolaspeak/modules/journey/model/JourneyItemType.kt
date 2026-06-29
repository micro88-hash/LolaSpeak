package com.lolaspeak.lolaspeak.modules.journey.model;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: JourneyItemType.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B;\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b \u0010\u001ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "", "icon32Res", "", "icon24Res", "backgroundRes", "titleTextRes", "titleColorRes", "<init>", "(Ljava/lang/String;IIIIII)V", "getIcon32Res", "()I", "getIcon24Res", "getBackgroundRes", "getTitleTextRes", "getTitleColorRes", "WORDS", "WORDS_IN_PROGRESS", "EPISODES", "TIPS", "PHRASES", "WATCH_VIDEO", "CHATS", "GUIDED_SPEAKING", "FREE_SPEAKING", "UNIT", "UNIT_NEW", "analyticsValue", "", "getAnalyticsValue", "()Ljava/lang/String;", "settingsValue", "getSettingsValue", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ JourneyItemType[] $VALUES;
    private static final String ANALYTICS_ITEM_TYPE_CHATS = "CHAT";
    private static final String ANALYTICS_ITEM_TYPE_EPISODES = "EPISODE";
    private static final String ANALYTICS_ITEM_TYPE_FREE_SPEAKING = "FREE_SPEAKING";
    private static final String ANALYTICS_ITEM_TYPE_PHRASES = "PHRASE";
    private static final String ANALYTICS_ITEM_TYPE_TIPS = "TIP";
    private static final String ANALYTICS_ITEM_TYPE_WATCH_VIDEO = "WATCH_VIDEO";
    private static final String ANALYTICS_ITEM_TYPE_WORDS = "WORDS";
    private static final String ANALYTICS_ITEM_TYPE_WORDS_IN_PROGRESS = "WORDS_IN_PROGRESS";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String JOURNEY_ITEM_TYPE_FREE_SPEAKING = "FREE_SPEAKING";
    private static final String JOURNEY_ITEM_TYPE_WATCH_VIDEO = "WATCH_VIDEO";
    private static final String JOURNEY_ITEM_TYPE_WORDS = "WORDS";
    private static final String JOURNEY_ITEM_TYPE_WORDS_IN_PROGRESS = "WORDS_IN_PROGRESS";
    private static final String SETTINGS_ITEM_TYPE_CHATS = "CHAT";
    private static final String SETTINGS_ITEM_TYPE_EPISODES = "EPISODE";
    private static final String SETTINGS_ITEM_TYPE_FREE_SPEAKING = "FREE_SPEAKING";
    private static final String SETTINGS_ITEM_TYPE_GUIDED_SPEAKING = "GUIDED_CHAT";
    private static final String SETTINGS_ITEM_TYPE_PHRASES = "PHRASE_PACK";
    private static final String SETTINGS_ITEM_TYPE_TIPS = "TIP";
    private static final String SETTINGS_ITEM_TYPE_WATCH_VIDEO = "WATCH_VIDEO";
    private static final String SETTINGS_ITEM_TYPE_WORDS = "WORDS";
    private final int backgroundRes;
    private final int icon24Res;
    private final int icon32Res;
    private final int titleColorRes;
    private final int titleTextRes;
    public static final JourneyItemType WORDS = new JourneyItemType(JourneyWordsProgressRequest.TYPE_WORDS, 0, R.drawable.ic_journey_new_words_32, R.drawable.ic_journey_new_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_new_words, R.color.journey_color_words);
    public static final JourneyItemType WORDS_IN_PROGRESS = new JourneyItemType(JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS, 1, R.drawable.ic_journey_review_words_32, R.drawable.ic_journey_review_words_24, R.drawable.journey_words_item_bg, R.string.content_kind_review_words, R.color.journey_color_words);
    private static final String JOURNEY_ITEM_TYPE_EPISODES = "EPISODES";
    public static final JourneyItemType EPISODES = new JourneyItemType(JOURNEY_ITEM_TYPE_EPISODES, 2, R.drawable.ic_journey_episode_32, R.drawable.ic_journey_episode_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_episode, R.color.journey_color_episodes);
    private static final String JOURNEY_ITEM_TYPE_TIPS = "TIPS";
    public static final JourneyItemType TIPS = new JourneyItemType(JOURNEY_ITEM_TYPE_TIPS, 3, R.drawable.ic_journey_tips_32, R.drawable.ic_journey_tips_24, R.drawable.journey_episodes_item_bg, R.string.content_kind_tips, R.color.journey_color_episodes);
    private static final String JOURNEY_ITEM_TYPE_PHRASES = "PHRASES";
    public static final JourneyItemType PHRASES = new JourneyItemType(JOURNEY_ITEM_TYPE_PHRASES, 4, R.drawable.ic_journey_pronunciation_32, R.drawable.ic_journey_pronunciation_24, R.drawable.journey_pronunciation_item_bg, R.string.content_kind_pronunciation, R.color.journey_color_pronunciation);
    public static final JourneyItemType WATCH_VIDEO = new JourneyItemType("WATCH_VIDEO", 5, R.drawable.ic_journey_video_32, R.drawable.ic_journey_video_24, R.drawable.journey_watch_item_bg, R.string.content_kind_watch, R.color.journey_color_watch);
    private static final String JOURNEY_ITEM_TYPE_CHATS = "CHATS";
    public static final JourneyItemType CHATS = new JourneyItemType(JOURNEY_ITEM_TYPE_CHATS, 6, R.drawable.ic_journey_chats_32, R.drawable.ic_journey_chats_24, R.drawable.journey_chats_item_bg, R.string.content_kind_chat, R.color.journey_color_chats);
    private static final String ANALYTICS_ITEM_TYPE_GUIDED_SPEAKING = "GUIDED_SPEAKING";
    public static final JourneyItemType GUIDED_SPEAKING = new JourneyItemType(ANALYTICS_ITEM_TYPE_GUIDED_SPEAKING, 7, R.drawable.ic_journey_guided_speaking_32, R.drawable.ic_journey_guided_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_guided_speaking, R.color.journey_color_chats);
    public static final JourneyItemType FREE_SPEAKING = new JourneyItemType("FREE_SPEAKING", 8, R.drawable.ic_journey_free_speaking_32, R.drawable.ic_journey_free_speaking_24, R.drawable.journey_chats_item_bg, R.string.content_kind_free_speaking, R.color.journey_color_chats);
    public static final JourneyItemType UNIT = new JourneyItemType("UNIT", 9, 0, 0, 0, 0, 0);
    public static final JourneyItemType UNIT_NEW = new JourneyItemType("UNIT_NEW", 10, 0, 0, 0, 0, 0);

    /* compiled from: JourneyItemType.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JourneyItemType.values().length];
            try {
                iArr[JourneyItemType.WORDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JourneyItemType.WORDS_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JourneyItemType.EPISODES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JourneyItemType.TIPS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JourneyItemType.PHRASES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[JourneyItemType.WATCH_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[JourneyItemType.CHATS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[JourneyItemType.GUIDED_SPEAKING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[JourneyItemType.FREE_SPEAKING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[JourneyItemType.UNIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[JourneyItemType.UNIT_NEW.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ JourneyItemType[] $values() {
        return new JourneyItemType[]{WORDS, WORDS_IN_PROGRESS, EPISODES, TIPS, PHRASES, WATCH_VIDEO, CHATS, GUIDED_SPEAKING, FREE_SPEAKING, UNIT, UNIT_NEW};
    }

    public static EnumEntries<JourneyItemType> getEntries() {
        return $ENTRIES;
    }

    public static JourneyItemType valueOf(String str) {
        return (JourneyItemType) Enum.valueOf(JourneyItemType.class, str);
    }

    public static JourneyItemType[] values() {
        return (JourneyItemType[]) $VALUES.clone();
    }

    private JourneyItemType(String str, int i, int i2, int i3, int i4, int i5, int i6) {
        this.icon32Res = i2;
        this.icon24Res = i3;
        this.backgroundRes = i4;
        this.titleTextRes = i5;
        this.titleColorRes = i6;
    }

    public final int getIcon32Res() {
        return this.icon32Res;
    }

    public final int getIcon24Res() {
        return this.icon24Res;
    }

    public final int getBackgroundRes() {
        return this.backgroundRes;
    }

    public final int getTitleTextRes() {
        return this.titleTextRes;
    }

    public final int getTitleColorRes() {
        return this.titleColorRes;
    }

    static {
        JourneyItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final String getAnalyticsValue() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return JourneyWordsProgressRequest.TYPE_WORDS;
            case 2:
                return JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS;
            case 3:
                return "EPISODE";
            case 4:
                return "TIP";
            case 5:
                return ANALYTICS_ITEM_TYPE_PHRASES;
            case 6:
                return "WATCH_VIDEO";
            case 7:
                return "CHAT";
            case 8:
                return ANALYTICS_ITEM_TYPE_GUIDED_SPEAKING;
            case 9:
                return "FREE_SPEAKING";
            case 10:
            case 11:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getSettingsValue() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
                return JourneyWordsProgressRequest.TYPE_WORDS;
            case 3:
                return "EPISODE";
            case 4:
                return "TIP";
            case 5:
                return SETTINGS_ITEM_TYPE_PHRASES;
            case 6:
                return "WATCH_VIDEO";
            case 7:
                return "CHAT";
            case 8:
                return SETTINGS_ITEM_TYPE_GUIDED_SPEAKING;
            case 9:
                return "FREE_SPEAKING";
            case 10:
            case 11:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: JourneyItemType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"J\u0010\u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType$Companion;", "", "<init>", "()V", "JOURNEY_ITEM_TYPE_WORDS", "", "JOURNEY_ITEM_TYPE_WORDS_IN_PROGRESS", "JOURNEY_ITEM_TYPE_EPISODES", "JOURNEY_ITEM_TYPE_TIPS", "JOURNEY_ITEM_TYPE_PHRASES", "JOURNEY_ITEM_TYPE_WATCH_VIDEO", "JOURNEY_ITEM_TYPE_CHATS", "JOURNEY_ITEM_TYPE_FREE_SPEAKING", "SETTINGS_ITEM_TYPE_WORDS", "SETTINGS_ITEM_TYPE_EPISODES", "SETTINGS_ITEM_TYPE_TIPS", "SETTINGS_ITEM_TYPE_PHRASES", "SETTINGS_ITEM_TYPE_WATCH_VIDEO", "SETTINGS_ITEM_TYPE_CHATS", "SETTINGS_ITEM_TYPE_GUIDED_SPEAKING", "SETTINGS_ITEM_TYPE_FREE_SPEAKING", "ANALYTICS_ITEM_TYPE_WORDS", "ANALYTICS_ITEM_TYPE_WORDS_IN_PROGRESS", "ANALYTICS_ITEM_TYPE_EPISODES", "ANALYTICS_ITEM_TYPE_TIPS", "ANALYTICS_ITEM_TYPE_PHRASES", "ANALYTICS_ITEM_TYPE_WATCH_VIDEO", "ANALYTICS_ITEM_TYPE_CHATS", "ANALYTICS_ITEM_TYPE_GUIDED_SPEAKING", "ANALYTICS_ITEM_TYPE_FREE_SPEAKING", "parseFromJourney", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "itemType", "isGuidedSpeaking", "", "newJourney", "parseFromSettings", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final JourneyItemType parseFromJourney(String itemType, boolean isGuidedSpeaking, boolean newJourney) {
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            switch (itemType.hashCode()) {
                case -665956527:
                    if (itemType.equals(JourneyWordsProgressRequest.TYPE_WORDS_IN_PROGRESS)) {
                        return JourneyItemType.WORDS_IN_PROGRESS;
                    }
                    break;
                case -25375541:
                    if (itemType.equals("WATCH_VIDEO")) {
                        return JourneyItemType.WATCH_VIDEO;
                    }
                    break;
                case 2575160:
                    if (itemType.equals(JourneyItemType.JOURNEY_ITEM_TYPE_TIPS)) {
                        return JourneyItemType.TIPS;
                    }
                    break;
                case 64086011:
                    if (itemType.equals(JourneyItemType.JOURNEY_ITEM_TYPE_CHATS)) {
                        return isGuidedSpeaking ? JourneyItemType.GUIDED_SPEAKING : JourneyItemType.CHATS;
                    }
                    break;
                case 82780809:
                    if (itemType.equals(JourneyWordsProgressRequest.TYPE_WORDS)) {
                        return JourneyItemType.WORDS;
                    }
                    break;
                case 124896442:
                    if (itemType.equals(JourneyItemType.JOURNEY_ITEM_TYPE_PHRASES)) {
                        return JourneyItemType.PHRASES;
                    }
                    break;
                case 149680600:
                    if (itemType.equals(JourneyItemType.JOURNEY_ITEM_TYPE_EPISODES)) {
                        return JourneyItemType.EPISODES;
                    }
                    break;
                case 1559837507:
                    if (itemType.equals("FREE_SPEAKING")) {
                        return JourneyItemType.FREE_SPEAKING;
                    }
                    break;
            }
            return newJourney ? JourneyItemType.UNIT_NEW : JourneyItemType.UNIT;
        }

        public final JourneyItemType parseFromSettings(String itemType) {
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            switch (itemType.hashCode()) {
                case -1141158945:
                    if (itemType.equals(JourneyItemType.SETTINGS_ITEM_TYPE_PHRASES)) {
                        return JourneyItemType.PHRASES;
                    }
                    return null;
                case -826455589:
                    if (itemType.equals("EPISODE")) {
                        return JourneyItemType.EPISODES;
                    }
                    return null;
                case -25375541:
                    if (itemType.equals("WATCH_VIDEO")) {
                        return JourneyItemType.WATCH_VIDEO;
                    }
                    return null;
                case 83067:
                    if (itemType.equals("TIP")) {
                        return JourneyItemType.TIPS;
                    }
                    return null;
                case 2067288:
                    if (itemType.equals("CHAT")) {
                        return JourneyItemType.CHATS;
                    }
                    return null;
                case 43351119:
                    if (itemType.equals(JourneyItemType.SETTINGS_ITEM_TYPE_GUIDED_SPEAKING)) {
                        return JourneyItemType.GUIDED_SPEAKING;
                    }
                    return null;
                case 82780809:
                    if (itemType.equals(JourneyWordsProgressRequest.TYPE_WORDS)) {
                        return JourneyItemType.WORDS;
                    }
                    return null;
                case 1559837507:
                    if (itemType.equals("FREE_SPEAKING")) {
                        return JourneyItemType.FREE_SPEAKING;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
