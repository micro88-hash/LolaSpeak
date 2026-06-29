package com.lolaspeak.lolaspeak.modules.paywall.model;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaywallType.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "", "<init>", "(Ljava/lang/String;I)V", "FREE_TRIAL", "SPECIAL_OFFER", "BEST_OFFER", "WINBACK_OFFER", "NONE", "analyticsName", "", "getAnalyticsName", "()Ljava/lang/String;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PaywallType[] $VALUES;
    public static final PaywallType FREE_TRIAL = new PaywallType("FREE_TRIAL", 0);
    public static final PaywallType SPECIAL_OFFER = new PaywallType("SPECIAL_OFFER", 1);
    public static final PaywallType BEST_OFFER = new PaywallType("BEST_OFFER", 2);
    public static final PaywallType WINBACK_OFFER = new PaywallType("WINBACK_OFFER", 3);
    public static final PaywallType NONE = new PaywallType("NONE", 4);

    /* compiled from: PaywallType.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaywallType.values().length];
            try {
                iArr[PaywallType.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaywallType.SPECIAL_OFFER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaywallType.BEST_OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaywallType.WINBACK_OFFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaywallType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ PaywallType[] $values() {
        return new PaywallType[]{FREE_TRIAL, SPECIAL_OFFER, BEST_OFFER, WINBACK_OFFER, NONE};
    }

    public static EnumEntries<PaywallType> getEntries() {
        return $ENTRIES;
    }

    public static PaywallType valueOf(String str) {
        return (PaywallType) Enum.valueOf(PaywallType.class, str);
    }

    public static PaywallType[] values() {
        return (PaywallType[]) $VALUES.clone();
    }

    private PaywallType(String str, int i) {
    }

    static {
        PaywallType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getAnalyticsName() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "TRIAL";
        }
        if (i == 2) {
            return "SPECIAL";
        }
        if (i == 3) {
            return "BEST";
        }
        if (i == 4) {
            return "WINBACK";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "NONE";
    }
}
