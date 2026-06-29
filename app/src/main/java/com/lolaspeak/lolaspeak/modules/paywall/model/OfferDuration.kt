package com.lolaspeak.lolaspeak.modules.paywall.model;

import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OfferDuration.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "", "duration", "", "unit", "Ljava/time/temporal/ChronoUnit;", "<init>", "(Ljava/lang/String;IILjava/time/temporal/ChronoUnit;)V", "getDuration", "()I", "getUnit", "()Ljava/time/temporal/ChronoUnit;", "WEEKLY", "MONTHLY", "THREE_MONTH", "ANNUAL", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OfferDuration {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OfferDuration[] $VALUES;
    private final int duration;
    private final ChronoUnit unit;
    public static final OfferDuration WEEKLY = new OfferDuration("WEEKLY", 0, 1, ChronoUnit.WEEKS);
    public static final OfferDuration MONTHLY = new OfferDuration("MONTHLY", 1, 1, ChronoUnit.MONTHS);
    public static final OfferDuration THREE_MONTH = new OfferDuration("THREE_MONTH", 2, 3, ChronoUnit.MONTHS);
    public static final OfferDuration ANNUAL = new OfferDuration("ANNUAL", 3, 1, ChronoUnit.YEARS);

    private static final /* synthetic */ OfferDuration[] $values() {
        return new OfferDuration[]{WEEKLY, MONTHLY, THREE_MONTH, ANNUAL};
    }

    public static EnumEntries<OfferDuration> getEntries() {
        return $ENTRIES;
    }

    public static OfferDuration valueOf(String str) {
        return (OfferDuration) Enum.valueOf(OfferDuration.class, str);
    }

    public static OfferDuration[] values() {
        return (OfferDuration[]) $VALUES.clone();
    }

    private OfferDuration(String str, int i, int i2, ChronoUnit chronoUnit) {
        this.duration = i2;
        this.unit = chronoUnit;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final ChronoUnit getUnit() {
        return this.unit;
    }

    static {
        OfferDuration[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
