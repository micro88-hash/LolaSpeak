package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NewOldTestVariant.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "", "<init>", "(Ljava/lang/String;I)V", "NEW", "OLD", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NewOldTestVariant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NewOldTestVariant[] $VALUES;
    public static final NewOldTestVariant NEW = new NewOldTestVariant("NEW", 0);
    public static final NewOldTestVariant OLD = new NewOldTestVariant("OLD", 1);

    private static final /* synthetic */ NewOldTestVariant[] $values() {
        return new NewOldTestVariant[]{NEW, OLD};
    }

    public static EnumEntries<NewOldTestVariant> getEntries() {
        return $ENTRIES;
    }

    public static NewOldTestVariant valueOf(String str) {
        return (NewOldTestVariant) Enum.valueOf(NewOldTestVariant.class, str);
    }

    public static NewOldTestVariant[] values() {
        return (NewOldTestVariant[]) $VALUES.clone();
    }

    private NewOldTestVariant(String str, int i) {
    }

    static {
        NewOldTestVariant[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    @Override // java.lang.Enum
    public String toString() {
        String lowerCase = super.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
