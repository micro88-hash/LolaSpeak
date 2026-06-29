package com.lolaspeak.lolaspeak.modules.custompractice.model;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AiContentType.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "", "titleRes", "", "activeIcon", "inactiveIcon", "coverImage", "typeForAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SpeakSearchType;", "<init>", "(Ljava/lang/String;IIIIILcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SpeakSearchType;)V", "getTitleRes", "()I", "getActiveIcon", "getInactiveIcon", "getCoverImage", "getTypeForAnalytics", "()Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SpeakSearchType;", "AI_CHAT", "PHRASES", "GRAMMAR_EXERCISE", "GRAMMAR_SPEAKING", "WORDS", "UNKNOWN", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AiContentType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiContentType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int activeIcon;
    private final int coverImage;
    private final int inactiveIcon;
    private final int titleRes;
    private final SpeakSearchType typeForAnalytics;
    public static final AiContentType AI_CHAT = new AiContentType("AI_CHAT", 0, R.string.screen_speak_search_ai_chat, R.drawable.ic_ai_chat_yellow, R.drawable.ic_ai_chat_glassy, 0, SpeakSearchType.AI_SPEAKING);
    public static final AiContentType PHRASES = new AiContentType("PHRASES", 1, R.string.screen_speak_search_accent, R.drawable.ic_ai_pronunciation_yellow, R.drawable.ic_ai_pronunciation_glassy, R.drawable.ai_pronunciation_cover, SpeakSearchType.PRONUNCIATION);
    public static final AiContentType GRAMMAR_EXERCISE = new AiContentType("GRAMMAR_EXERCISE", 2, R.string.screen_speak_search_grammar, R.drawable.ic_ai_grammar_yellow, R.drawable.ic_ai_grammar_glassy, R.drawable.ai_grammar_exercise_cover, SpeakSearchType.GRAMMAR_EXERCISE);
    public static final AiContentType GRAMMAR_SPEAKING = new AiContentType("GRAMMAR_SPEAKING", 3, R.string.screen_speak_search_grammar, R.drawable.ic_ai_grammar_yellow, R.drawable.ic_ai_grammar_glassy, R.drawable.ai_grammar_speaking_cover, SpeakSearchType.GRAMMAR_SPEAKING);
    public static final AiContentType WORDS = new AiContentType(JourneyWordsProgressRequest.TYPE_WORDS, 4, R.string.screen_speak_search_words, R.drawable.ic_ai_words_yellow, R.drawable.ic_ai_words_glassy, R.drawable.ai_words_cover, SpeakSearchType.WORDS);
    public static final AiContentType UNKNOWN = new AiContentType("UNKNOWN", 5, 0, R.drawable.ic_ai_stars_gradient_48, 0, 0, SpeakSearchType.UNKNOWN);

    private static final /* synthetic */ AiContentType[] $values() {
        return new AiContentType[]{AI_CHAT, PHRASES, GRAMMAR_EXERCISE, GRAMMAR_SPEAKING, WORDS, UNKNOWN};
    }

    public static EnumEntries<AiContentType> getEntries() {
        return $ENTRIES;
    }

    public static AiContentType valueOf(String str) {
        return (AiContentType) Enum.valueOf(AiContentType.class, str);
    }

    public static AiContentType[] values() {
        return (AiContentType[]) $VALUES.clone();
    }

    private AiContentType(String str, int i, int i2, int i3, int i4, int i5, SpeakSearchType speakSearchType) {
        this.titleRes = i2;
        this.activeIcon = i3;
        this.inactiveIcon = i4;
        this.coverImage = i5;
        this.typeForAnalytics = speakSearchType;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final int getActiveIcon() {
        return this.activeIcon;
    }

    public final int getInactiveIcon() {
        return this.inactiveIcon;
    }

    public final int getCoverImage() {
        return this.coverImage;
    }

    public final SpeakSearchType getTypeForAnalytics() {
        return this.typeForAnalytics;
    }

    static {
        AiContentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AiContentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final AiContentType parse(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -2125798264:
                        if (value.equals("GRAMMAR_SPEAKING")) {
                            return AiContentType.GRAMMAR_SPEAKING;
                        }
                        break;
                    case -262073073:
                        if (value.equals("AI_CHAT")) {
                            return AiContentType.AI_CHAT;
                        }
                        break;
                    case 82780809:
                        if (value.equals(JourneyWordsProgressRequest.TYPE_WORDS)) {
                            return AiContentType.WORDS;
                        }
                        break;
                    case 124896442:
                        if (value.equals("PHRASES")) {
                            return AiContentType.PHRASES;
                        }
                        break;
                    case 2065184656:
                        if (value.equals("GRAMMAR_EXERCISE")) {
                            return AiContentType.GRAMMAR_EXERCISE;
                        }
                        break;
                }
            }
            return AiContentType.UNKNOWN;
        }
    }
}
