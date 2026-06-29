package com.lolaspeak.lolaspeak.modules.speak.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SpeakPracticeType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "", "iconRes", "", "titleRes", "<init>", "(Ljava/lang/String;III)V", "getIconRes", "()I", "getTitleRes", "FREE_SPEAKING", "READING_CHATS", "EXPERIENCES", "PRONUNCIATION", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakPracticeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpeakPracticeType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int iconRes;
    private final int titleRes;
    public static final SpeakPracticeType FREE_SPEAKING = new SpeakPracticeType("FREE_SPEAKING", 0, R.drawable.ic_speak_free_speaking_glassy, R.string.screen_speak_practice_ai_speaking);
    public static final SpeakPracticeType READING_CHATS = new SpeakPracticeType("READING_CHATS", 1, R.drawable.ic_speak_chats_glassy, R.string.screen_speak_practice_reading_chats);
    public static final SpeakPracticeType EXPERIENCES = new SpeakPracticeType("EXPERIENCES", 2, R.drawable.ic_speak_courses_glassy, R.string.screen_speak_practice_experiences);
    public static final SpeakPracticeType PRONUNCIATION = new SpeakPracticeType("PRONUNCIATION", 3, R.drawable.ic_speak_pronunciation_glassy, R.string.screen_speak_practice_pronunciation);

    private static final /* synthetic */ SpeakPracticeType[] $values() {
        return new SpeakPracticeType[]{FREE_SPEAKING, READING_CHATS, EXPERIENCES, PRONUNCIATION};
    }

    public static EnumEntries<SpeakPracticeType> getEntries() {
        return $ENTRIES;
    }

    public static SpeakPracticeType valueOf(String str) {
        return (SpeakPracticeType) Enum.valueOf(SpeakPracticeType.class, str);
    }

    public static SpeakPracticeType[] values() {
        return (SpeakPracticeType[]) $VALUES.clone();
    }

    private SpeakPracticeType(String str, int i, int i2, int i3) {
        this.iconRes = i2;
        this.titleRes = i3;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    static {
        SpeakPracticeType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: SpeakPracticeType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpeakPracticeType parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -521036971:
                    if (value.equals("pronunciation")) {
                        return SpeakPracticeType.PRONUNCIATION;
                    }
                    return null;
                case 94623771:
                    if (value.equals("chats")) {
                        return SpeakPracticeType.READING_CHATS;
                    }
                    return null;
                case 447562563:
                    if (value.equals("free_speaking")) {
                        return SpeakPracticeType.FREE_SPEAKING;
                    }
                    return null;
                case 957948856:
                    if (value.equals("courses")) {
                        return SpeakPracticeType.EXPERIENCES;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
