package com.lolaspeak.lolaspeak.services.analytics.mixpanel.model;

import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PermissionsType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsType;", "", "<init>", "(Ljava/lang/String;I)V", "MICROPHONE", "CAMERA", "MEDIA", "NOTIFICATIONS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PermissionsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PermissionsType[] $VALUES;
    public static final PermissionsType MICROPHONE = new PermissionsType("MICROPHONE", 0);
    public static final PermissionsType CAMERA = new PermissionsType("CAMERA", 1);
    public static final PermissionsType MEDIA = new PermissionsType(ShareConstants.MEDIA, 2);
    public static final PermissionsType NOTIFICATIONS = new PermissionsType("NOTIFICATIONS", 3);

    private static final /* synthetic */ PermissionsType[] $values() {
        return new PermissionsType[]{MICROPHONE, CAMERA, MEDIA, NOTIFICATIONS};
    }

    public static EnumEntries<PermissionsType> getEntries() {
        return $ENTRIES;
    }

    public static PermissionsType valueOf(String str) {
        return (PermissionsType) Enum.valueOf(PermissionsType.class, str);
    }

    public static PermissionsType[] values() {
        return (PermissionsType[]) $VALUES.clone();
    }

    private PermissionsType(String str, int i) {
    }

    static {
        PermissionsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
