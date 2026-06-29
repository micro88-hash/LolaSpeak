package com.lolaspeak.lolaspeak.modules.moreaboutcourse.model;

import kotlin.Metadata;

/* compiled from: StatsItem.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/model/StatsItem;", "", "labelId", "", "gradientId", "value", "percentage", "<init>", "(IIII)V", "getLabelId", "()I", "getGradientId", "getValue", "getPercentage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StatsItem {
    private final int gradientId;
    private final int labelId;
    private final int percentage;
    private final int value;

    public StatsItem(int i, int i2, int i3, int i4) {
        this.labelId = i;
        this.gradientId = i2;
        this.value = i3;
        this.percentage = i4;
    }

    public final int getLabelId() {
        return this.labelId;
    }

    public final int getGradientId() {
        return this.gradientId;
    }

    public final int getValue() {
        return this.value;
    }

    public final int getPercentage() {
        return this.percentage;
    }
}
