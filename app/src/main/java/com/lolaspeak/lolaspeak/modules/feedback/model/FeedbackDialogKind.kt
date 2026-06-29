package com.lolaspeak.lolaspeak.modules.feedback.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackDialogKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "", "<init>", "(Ljava/lang/String;I)V", "FEEDBACK_EPISODE", "FEEDBACK_COURSE", "FEEDBACK_CHAT", "FEEDBACK_FREE_SPEAKING", "FEEDBACK_WORDS", "FEEDBACK_NEW_JOURNEY", "FEEDBACK_STUDY_BUDDY", "FEEDBACK_GRAMMAR", "REPORT", "EMAIL", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackDialogKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedbackDialogKind[] $VALUES;
    public static final FeedbackDialogKind FEEDBACK_EPISODE = new FeedbackDialogKind("FEEDBACK_EPISODE", 0);
    public static final FeedbackDialogKind FEEDBACK_COURSE = new FeedbackDialogKind("FEEDBACK_COURSE", 1);
    public static final FeedbackDialogKind FEEDBACK_CHAT = new FeedbackDialogKind("FEEDBACK_CHAT", 2);
    public static final FeedbackDialogKind FEEDBACK_FREE_SPEAKING = new FeedbackDialogKind("FEEDBACK_FREE_SPEAKING", 3);
    public static final FeedbackDialogKind FEEDBACK_WORDS = new FeedbackDialogKind("FEEDBACK_WORDS", 4);
    public static final FeedbackDialogKind FEEDBACK_NEW_JOURNEY = new FeedbackDialogKind("FEEDBACK_NEW_JOURNEY", 5);
    public static final FeedbackDialogKind FEEDBACK_STUDY_BUDDY = new FeedbackDialogKind("FEEDBACK_STUDY_BUDDY", 6);
    public static final FeedbackDialogKind FEEDBACK_GRAMMAR = new FeedbackDialogKind("FEEDBACK_GRAMMAR", 7);
    public static final FeedbackDialogKind REPORT = new FeedbackDialogKind("REPORT", 8);
    public static final FeedbackDialogKind EMAIL = new FeedbackDialogKind("EMAIL", 9);

    private static final /* synthetic */ FeedbackDialogKind[] $values() {
        return new FeedbackDialogKind[]{FEEDBACK_EPISODE, FEEDBACK_COURSE, FEEDBACK_CHAT, FEEDBACK_FREE_SPEAKING, FEEDBACK_WORDS, FEEDBACK_NEW_JOURNEY, FEEDBACK_STUDY_BUDDY, FEEDBACK_GRAMMAR, REPORT, EMAIL};
    }

    public static EnumEntries<FeedbackDialogKind> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackDialogKind valueOf(String str) {
        return (FeedbackDialogKind) Enum.valueOf(FeedbackDialogKind.class, str);
    }

    public static FeedbackDialogKind[] values() {
        return (FeedbackDialogKind[]) $VALUES.clone();
    }

    private FeedbackDialogKind(String str, int i) {
    }

    static {
        FeedbackDialogKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
