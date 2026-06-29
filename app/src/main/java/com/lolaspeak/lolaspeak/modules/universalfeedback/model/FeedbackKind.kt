package com.lolaspeak.lolaspeak.modules.universalfeedback.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "", "<init>", "(Ljava/lang/String;I)V", "CHAT_CHALLENGE", "CHALLENGE", "CHAT", "FREE_SPEAKING", "UNSPEAKABLE", "STUDY_BUDDY", "GRAMMAR", "UNDEFINED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedbackKind[] $VALUES;
    public static final FeedbackKind CHAT_CHALLENGE = new FeedbackKind("CHAT_CHALLENGE", 0);
    public static final FeedbackKind CHALLENGE = new FeedbackKind("CHALLENGE", 1);
    public static final FeedbackKind CHAT = new FeedbackKind("CHAT", 2);
    public static final FeedbackKind FREE_SPEAKING = new FeedbackKind("FREE_SPEAKING", 3);
    public static final FeedbackKind UNSPEAKABLE = new FeedbackKind("UNSPEAKABLE", 4);
    public static final FeedbackKind STUDY_BUDDY = new FeedbackKind("STUDY_BUDDY", 5);
    public static final FeedbackKind GRAMMAR = new FeedbackKind("GRAMMAR", 6);
    public static final FeedbackKind UNDEFINED = new FeedbackKind("UNDEFINED", 7);

    private static final /* synthetic */ FeedbackKind[] $values() {
        return new FeedbackKind[]{CHAT_CHALLENGE, CHALLENGE, CHAT, FREE_SPEAKING, UNSPEAKABLE, STUDY_BUDDY, GRAMMAR, UNDEFINED};
    }

    public static EnumEntries<FeedbackKind> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackKind valueOf(String str) {
        return (FeedbackKind) Enum.valueOf(FeedbackKind.class, str);
    }

    public static FeedbackKind[] values() {
        return (FeedbackKind[]) $VALUES.clone();
    }

    private FeedbackKind(String str, int i) {
    }

    static {
        FeedbackKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
