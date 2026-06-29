package com.lolaspeak.lolaspeak.modules.reward.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SmoothnessIntonationAudio.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/reward/model/SmoothnessIntonationAudio;", "", "resId", "", "<init>", "(Ljava/lang/String;II)V", "getResId", "()I", "CHOPPY", "FLUENT", "MONOTONE", "EXPRESSIVE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SmoothnessIntonationAudio {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SmoothnessIntonationAudio[] $VALUES;
    private final int resId;
    public static final SmoothnessIntonationAudio CHOPPY = new SmoothnessIntonationAudio("CHOPPY", 0, R.raw.choppy_audio_example);
    public static final SmoothnessIntonationAudio FLUENT = new SmoothnessIntonationAudio("FLUENT", 1, R.raw.fluent_audio_example);
    public static final SmoothnessIntonationAudio MONOTONE = new SmoothnessIntonationAudio("MONOTONE", 2, R.raw.monotone_audio_example);
    public static final SmoothnessIntonationAudio EXPRESSIVE = new SmoothnessIntonationAudio("EXPRESSIVE", 3, R.raw.expressive_audio_example);

    private static final /* synthetic */ SmoothnessIntonationAudio[] $values() {
        return new SmoothnessIntonationAudio[]{CHOPPY, FLUENT, MONOTONE, EXPRESSIVE};
    }

    public static EnumEntries<SmoothnessIntonationAudio> getEntries() {
        return $ENTRIES;
    }

    public static SmoothnessIntonationAudio valueOf(String str) {
        return (SmoothnessIntonationAudio) Enum.valueOf(SmoothnessIntonationAudio.class, str);
    }

    public static SmoothnessIntonationAudio[] values() {
        return (SmoothnessIntonationAudio[]) $VALUES.clone();
    }

    private SmoothnessIntonationAudio(String str, int i, int i2) {
        this.resId = i2;
    }

    public final int getResId() {
        return this.resId;
    }

    static {
        SmoothnessIntonationAudio[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
