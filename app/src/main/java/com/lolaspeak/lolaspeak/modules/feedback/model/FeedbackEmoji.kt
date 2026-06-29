package com.lolaspeak.lolaspeak.modules.feedback.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackEmoji.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackEmoji;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MEH", "OKAY", "SUPER", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackEmoji {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedbackEmoji[] $VALUES;
    public static final FeedbackEmoji MEH = new FeedbackEmoji("MEH", 0, 0);
    public static final FeedbackEmoji OKAY = new FeedbackEmoji("OKAY", 1, 1);
    public static final FeedbackEmoji SUPER = new FeedbackEmoji("SUPER", 2, 2);
    private final int value;

    private static final /* synthetic */ FeedbackEmoji[] $values() {
        return new FeedbackEmoji[]{MEH, OKAY, SUPER};
    }

    public static EnumEntries<FeedbackEmoji> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackEmoji valueOf(String str) {
        return (FeedbackEmoji) Enum.valueOf(FeedbackEmoji.class, str);
    }

    public static FeedbackEmoji[] values() {
        return (FeedbackEmoji[]) $VALUES.clone();
    }

    private FeedbackEmoji(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        FeedbackEmoji[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
