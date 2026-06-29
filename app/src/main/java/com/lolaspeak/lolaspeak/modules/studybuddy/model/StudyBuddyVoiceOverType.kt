package com.lolaspeak.lolaspeak.modules.studybuddy.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StudyBuddyVoiceOverType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyVoiceOverType;", "", "<init>", "(Ljava/lang/String;I)V", "NEW_WORDS_START", "PROGRESS_WORDS_START", "TRY_AGAIN", "WELCOME_TO_SB", "GOOD_JOB", "FINISH_PRACTICE", "PHRASES_START", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyVoiceOverType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StudyBuddyVoiceOverType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final StudyBuddyVoiceOverType NEW_WORDS_START = new StudyBuddyVoiceOverType("NEW_WORDS_START", 0);
    public static final StudyBuddyVoiceOverType PROGRESS_WORDS_START = new StudyBuddyVoiceOverType("PROGRESS_WORDS_START", 1);
    public static final StudyBuddyVoiceOverType TRY_AGAIN = new StudyBuddyVoiceOverType("TRY_AGAIN", 2);
    public static final StudyBuddyVoiceOverType WELCOME_TO_SB = new StudyBuddyVoiceOverType("WELCOME_TO_SB", 3);
    public static final StudyBuddyVoiceOverType GOOD_JOB = new StudyBuddyVoiceOverType("GOOD_JOB", 4);
    public static final StudyBuddyVoiceOverType FINISH_PRACTICE = new StudyBuddyVoiceOverType("FINISH_PRACTICE", 5);
    public static final StudyBuddyVoiceOverType PHRASES_START = new StudyBuddyVoiceOverType("PHRASES_START", 6);

    private static final /* synthetic */ StudyBuddyVoiceOverType[] $values() {
        return new StudyBuddyVoiceOverType[]{NEW_WORDS_START, PROGRESS_WORDS_START, TRY_AGAIN, WELCOME_TO_SB, GOOD_JOB, FINISH_PRACTICE, PHRASES_START};
    }

    public static EnumEntries<StudyBuddyVoiceOverType> getEntries() {
        return $ENTRIES;
    }

    public static StudyBuddyVoiceOverType valueOf(String str) {
        return (StudyBuddyVoiceOverType) Enum.valueOf(StudyBuddyVoiceOverType.class, str);
    }

    public static StudyBuddyVoiceOverType[] values() {
        return (StudyBuddyVoiceOverType[]) $VALUES.clone();
    }

    private StudyBuddyVoiceOverType(String str, int i) {
    }

    static {
        StudyBuddyVoiceOverType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: StudyBuddyVoiceOverType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyVoiceOverType$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyVoiceOverType;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StudyBuddyVoiceOverType parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1388764901:
                    if (value.equals("GOOD_JOB")) {
                        return StudyBuddyVoiceOverType.GOOD_JOB;
                    }
                    return null;
                case -1293674649:
                    if (value.equals("FINISH_PRACTICE")) {
                        return StudyBuddyVoiceOverType.FINISH_PRACTICE;
                    }
                    return null;
                case -160365668:
                    if (value.equals("TRY_AGAIN")) {
                        return StudyBuddyVoiceOverType.TRY_AGAIN;
                    }
                    return null;
                case 179163853:
                    if (value.equals("NEW_WORDS_START")) {
                        return StudyBuddyVoiceOverType.NEW_WORDS_START;
                    }
                    return null;
                case 235715578:
                    if (value.equals("PROGRESS_WORDS_START")) {
                        return StudyBuddyVoiceOverType.PROGRESS_WORDS_START;
                    }
                    return null;
                case 760127318:
                    if (value.equals("WELCOME_TO_SB")) {
                        return StudyBuddyVoiceOverType.WELCOME_TO_SB;
                    }
                    return null;
                case 1244332157:
                    if (value.equals("PHRASES_START")) {
                        return StudyBuddyVoiceOverType.PHRASES_START;
                    }
                    return null;
                default:
                    return null;
            }
        }
    }
}
