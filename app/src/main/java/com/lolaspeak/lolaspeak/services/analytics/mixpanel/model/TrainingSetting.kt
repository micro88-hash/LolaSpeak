package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TrainingSetting.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/TrainingSetting;", "", "<init>", "(Ljava/lang/String;I)V", "READ_SPEAK", "LISTEN_SPEAK", "HIDDEN_WORDS", "HIDDEN_PHRASE", "ACTION_MODE", "SHUFFLE_MODE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TrainingSetting {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TrainingSetting[] $VALUES;
    public static final TrainingSetting READ_SPEAK = new TrainingSetting("READ_SPEAK", 0);
    public static final TrainingSetting LISTEN_SPEAK = new TrainingSetting("LISTEN_SPEAK", 1);
    public static final TrainingSetting HIDDEN_WORDS = new TrainingSetting("HIDDEN_WORDS", 2);
    public static final TrainingSetting HIDDEN_PHRASE = new TrainingSetting("HIDDEN_PHRASE", 3);
    public static final TrainingSetting ACTION_MODE = new TrainingSetting("ACTION_MODE", 4);
    public static final TrainingSetting SHUFFLE_MODE = new TrainingSetting("SHUFFLE_MODE", 5);

    private static final /* synthetic */ TrainingSetting[] $values() {
        return new TrainingSetting[]{READ_SPEAK, LISTEN_SPEAK, HIDDEN_WORDS, HIDDEN_PHRASE, ACTION_MODE, SHUFFLE_MODE};
    }

    public static EnumEntries<TrainingSetting> getEntries() {
        return $ENTRIES;
    }

    public static TrainingSetting valueOf(String str) {
        return (TrainingSetting) Enum.valueOf(TrainingSetting.class, str);
    }

    public static TrainingSetting[] values() {
        return (TrainingSetting[]) $VALUES.clone();
    }

    private TrainingSetting(String str, int i) {
    }

    static {
        TrainingSetting[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
