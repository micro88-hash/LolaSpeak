package com.lolaspeak.lolaspeak.networking.model.familyplan;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FamilyPlanAccountState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccountState;", "", "<init>", "(Ljava/lang/String;I)V", "INVITED", "ACTIVATED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanAccountState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FamilyPlanAccountState[] $VALUES;
    public static final FamilyPlanAccountState INVITED = new FamilyPlanAccountState("INVITED", 0);
    public static final FamilyPlanAccountState ACTIVATED = new FamilyPlanAccountState("ACTIVATED", 1);

    private static final /* synthetic */ FamilyPlanAccountState[] $values() {
        return new FamilyPlanAccountState[]{INVITED, ACTIVATED};
    }

    public static EnumEntries<FamilyPlanAccountState> getEntries() {
        return $ENTRIES;
    }

    public static FamilyPlanAccountState valueOf(String str) {
        return (FamilyPlanAccountState) Enum.valueOf(FamilyPlanAccountState.class, str);
    }

    public static FamilyPlanAccountState[] values() {
        return (FamilyPlanAccountState[]) $VALUES.clone();
    }

    private FamilyPlanAccountState(String str, int i) {
    }

    static {
        FamilyPlanAccountState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
