package com.lolaspeak.lolaspeak.modules.contentfilter.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ContentFilterKind.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "", "<init>", "(Ljava/lang/String;I)V", "LEVEL", "CATEGORY", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ContentFilterKind[] $VALUES;
    public static final ContentFilterKind LEVEL = new ContentFilterKind("LEVEL", 0);
    public static final ContentFilterKind CATEGORY = new ContentFilterKind("CATEGORY", 1);

    private static final /* synthetic */ ContentFilterKind[] $values() {
        return new ContentFilterKind[]{LEVEL, CATEGORY};
    }

    public static EnumEntries<ContentFilterKind> getEntries() {
        return $ENTRIES;
    }

    public static ContentFilterKind valueOf(String str) {
        return (ContentFilterKind) Enum.valueOf(ContentFilterKind.class, str);
    }

    public static ContentFilterKind[] values() {
        return (ContentFilterKind[]) $VALUES.clone();
    }

    private ContentFilterKind(String str, int i) {
    }

    static {
        ContentFilterKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
