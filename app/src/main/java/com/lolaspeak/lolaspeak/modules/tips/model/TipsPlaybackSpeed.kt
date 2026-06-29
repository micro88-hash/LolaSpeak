package com.lolaspeak.lolaspeak.modules.tips.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TipsPlaybackSpeed.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "", "iconRes", "", "textRes", "value", "", "<init>", "(Ljava/lang/String;IIIF)V", "getIconRes", "()I", "getTextRes", "getValue", "()F", "SLOW", "NORMAL", "FAST", "next", "getNext", "()Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsPlaybackSpeed {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TipsPlaybackSpeed[] $VALUES;
    private final int iconRes;
    private final int textRes;
    private final float value;
    public static final TipsPlaybackSpeed SLOW = new TipsPlaybackSpeed("SLOW", 0, R.drawable.ic_speed_slow, R.string.playback_speed_0_75x, 0.75f);
    public static final TipsPlaybackSpeed NORMAL = new TipsPlaybackSpeed("NORMAL", 1, R.drawable.ic_speed_normal, R.string.playback_speed_1x, 1.0f);
    public static final TipsPlaybackSpeed FAST = new TipsPlaybackSpeed("FAST", 2, R.drawable.ic_speed_fast, R.string.playback_speed_1_25x, 1.25f);

    /* compiled from: TipsPlaybackSpeed.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TipsPlaybackSpeed.values().length];
            try {
                iArr[TipsPlaybackSpeed.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TipsPlaybackSpeed.SLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TipsPlaybackSpeed.FAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ TipsPlaybackSpeed[] $values() {
        return new TipsPlaybackSpeed[]{SLOW, NORMAL, FAST};
    }

    public static EnumEntries<TipsPlaybackSpeed> getEntries() {
        return $ENTRIES;
    }

    public static TipsPlaybackSpeed valueOf(String str) {
        return (TipsPlaybackSpeed) Enum.valueOf(TipsPlaybackSpeed.class, str);
    }

    public static TipsPlaybackSpeed[] values() {
        return (TipsPlaybackSpeed[]) $VALUES.clone();
    }

    private TipsPlaybackSpeed(String str, int i, int i2, int i3, float f) {
        this.iconRes = i2;
        this.textRes = i3;
        this.value = f;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getTextRes() {
        return this.textRes;
    }

    public final float getValue() {
        return this.value;
    }

    static {
        TipsPlaybackSpeed[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final TipsPlaybackSpeed getNext() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return SLOW;
        }
        if (i == 2) {
            return FAST;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return NORMAL;
    }
}
