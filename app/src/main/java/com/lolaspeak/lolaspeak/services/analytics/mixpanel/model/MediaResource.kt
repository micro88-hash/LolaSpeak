package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MediaResource.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/MediaResource;", "", "<init>", "(Ljava/lang/String;I)V", "TELEGRAM", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MediaResource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaResource[] $VALUES;
    public static final MediaResource TELEGRAM = new MediaResource("TELEGRAM", 0);

    private static final /* synthetic */ MediaResource[] $values() {
        return new MediaResource[]{TELEGRAM};
    }

    public static EnumEntries<MediaResource> getEntries() {
        return $ENTRIES;
    }

    public static MediaResource valueOf(String str) {
        return (MediaResource) Enum.valueOf(MediaResource.class, str);
    }

    public static MediaResource[] values() {
        return (MediaResource[]) $VALUES.clone();
    }

    private MediaResource(String str, int i) {
    }

    static {
        MediaResource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
