package com.lolaspeak.lolaspeak.services.paywall.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SubscriptionSource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "", "<init>", "(Ljava/lang/String;I)V", "REVENUECAT", "STRIPE", "FAMILY_ATTACHMENT", "PROMO", "UNDEFINED", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SubscriptionSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubscriptionSource[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final SubscriptionSource REVENUECAT = new SubscriptionSource("REVENUECAT", 0);
    public static final SubscriptionSource STRIPE = new SubscriptionSource("STRIPE", 1);
    public static final SubscriptionSource FAMILY_ATTACHMENT = new SubscriptionSource("FAMILY_ATTACHMENT", 2);
    public static final SubscriptionSource PROMO = new SubscriptionSource("PROMO", 3);
    public static final SubscriptionSource UNDEFINED = new SubscriptionSource("UNDEFINED", 4);

    private static final /* synthetic */ SubscriptionSource[] $values() {
        return new SubscriptionSource[]{REVENUECAT, STRIPE, FAMILY_ATTACHMENT, PROMO, UNDEFINED};
    }

    public static EnumEntries<SubscriptionSource> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionSource valueOf(String str) {
        return (SubscriptionSource) Enum.valueOf(SubscriptionSource.class, str);
    }

    public static SubscriptionSource[] values() {
        return (SubscriptionSource[]) $VALUES.clone();
    }

    private SubscriptionSource(String str, int i) {
    }

    static {
        SubscriptionSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: SubscriptionSource.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final SubscriptionSource parse(String value) {
            if (value != null) {
                switch (value.hashCode()) {
                    case -1838656435:
                        if (value.equals("STRIPE")) {
                            return SubscriptionSource.STRIPE;
                        }
                        break;
                    case -409771462:
                        if (value.equals("REVENUECAT")) {
                            return SubscriptionSource.REVENUECAT;
                        }
                        break;
                    case 76402927:
                        if (value.equals("PROMO")) {
                            return SubscriptionSource.PROMO;
                        }
                        break;
                    case 673285342:
                        if (value.equals("FAMILY_ATTACHMENT")) {
                            return SubscriptionSource.FAMILY_ATTACHMENT;
                        }
                        break;
                }
            }
            return SubscriptionSource.UNDEFINED;
        }
    }
}
