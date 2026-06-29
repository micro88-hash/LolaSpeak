package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GrammarTestItemType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemType;", "", "<init>", "(Ljava/lang/String;I)V", "MULTIPLE_CHOICE", "FILL_IN_BLANK", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTestItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GrammarTestItemType[] $VALUES;

    @SerializedName("multiple_choice")
    public static final GrammarTestItemType MULTIPLE_CHOICE = new GrammarTestItemType("MULTIPLE_CHOICE", 0);

    @SerializedName("fill_in_blank")
    public static final GrammarTestItemType FILL_IN_BLANK = new GrammarTestItemType("FILL_IN_BLANK", 1);

    private static final /* synthetic */ GrammarTestItemType[] $values() {
        return new GrammarTestItemType[]{MULTIPLE_CHOICE, FILL_IN_BLANK};
    }

    public static EnumEntries<GrammarTestItemType> getEntries() {
        return $ENTRIES;
    }

    public static GrammarTestItemType valueOf(String str) {
        return (GrammarTestItemType) Enum.valueOf(GrammarTestItemType.class, str);
    }

    public static GrammarTestItemType[] values() {
        return (GrammarTestItemType[]) $VALUES.clone();
    }

    private GrammarTestItemType(String str, int i) {
    }

    static {
        GrammarTestItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
