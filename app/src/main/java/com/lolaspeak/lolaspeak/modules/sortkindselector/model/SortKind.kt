package com.lolaspeak.lolaspeak.modules.sortkindselector.model;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SortKind.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000ej\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "", "value", "", "analyticsValue", "iconRes", "", "titleRes", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;II)V", "getValue", "()Ljava/lang/String;", "getAnalyticsValue", "getIconRes", "()I", "getTitleRes", "CREATED_ASC", "CREATED_DESC", "WORD_AZ", "WORD_ZA", "PHRASE_AZ", "PHRASE_ZA", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SortKind[] $VALUES;
    private final String analyticsValue;
    private final int iconRes;
    private final int titleRes;
    private final String value;
    public static final SortKind CREATED_ASC = new SortKind("CREATED_ASC", 0, MixpanelDbKeys.KEY_CREATED_AT, "OLDEST", R.drawable.ic_sort_oldest_glassy, R.string.screen_favorites_sort_oldest);
    public static final SortKind CREATED_DESC = new SortKind("CREATED_DESC", 1, "-created_at", "NEWEST", R.drawable.ic_sort_newest_glassy, R.string.screen_favorites_sort_newest);
    public static final SortKind WORD_AZ = new SortKind("WORD_AZ", 2, "word__word", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc);
    public static final SortKind WORD_ZA = new SortKind("WORD_ZA", 3, "-word__word", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc);
    public static final SortKind PHRASE_AZ = new SortKind("PHRASE_AZ", 4, "phrase__text", "A-Z SORTING", R.drawable.ic_sort_az_glassy, R.string.screen_favorites_sort_letter_asc);
    public static final SortKind PHRASE_ZA = new SortKind("PHRASE_ZA", 5, "-phrase__text", "Z-A SORTING", R.drawable.ic_sort_za_glassy, R.string.screen_favorites_sort_letter_desc);

    private static final /* synthetic */ SortKind[] $values() {
        return new SortKind[]{CREATED_ASC, CREATED_DESC, WORD_AZ, WORD_ZA, PHRASE_AZ, PHRASE_ZA};
    }

    public static EnumEntries<SortKind> getEntries() {
        return $ENTRIES;
    }

    public static SortKind valueOf(String str) {
        return (SortKind) Enum.valueOf(SortKind.class, str);
    }

    public static SortKind[] values() {
        return (SortKind[]) $VALUES.clone();
    }

    private SortKind(String str, int i, String str2, String str3, int i2, int i3) {
        this.value = str2;
        this.analyticsValue = str3;
        this.iconRes = i2;
        this.titleRes = i3;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getAnalyticsValue() {
        return this.analyticsValue;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    static {
        SortKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
