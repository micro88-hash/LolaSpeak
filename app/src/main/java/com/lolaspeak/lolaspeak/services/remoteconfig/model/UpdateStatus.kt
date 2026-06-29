package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: UpdateStatus.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/UpdateStatus;", "", "minimalVersionStr", "", "newestVersionStr", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "minimalVersion", "", "getMinimalVersion", "()I", "newestVersion", "getNewestVersion", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UpdateStatus {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int minimalVersion;
    private final int newestVersion;

    public UpdateStatus(String minimalVersionStr, String newestVersionStr) {
        Intrinsics.checkNotNullParameter(minimalVersionStr, "minimalVersionStr");
        Intrinsics.checkNotNullParameter(newestVersionStr, "newestVersionStr");
        Companion companion = INSTANCE;
        this.minimalVersion = companion.getAppVersionFromString(minimalVersionStr);
        this.newestVersion = companion.getAppVersionFromString(newestVersionStr);
    }

    public final int getMinimalVersion() {
        return this.minimalVersion;
    }

    public final int getNewestVersion() {
        return this.newestVersion;
    }

    /* compiled from: UpdateStatus.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/UpdateStatus$Companion;", "", "<init>", "()V", "getAppVersionFromString", "", "version", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getAppVersionFromString(String version) {
            int i;
            int i2;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(version, "version");
            int i3 = 0;
            List split$default = StringsKt.split$default((CharSequence) version, new String[]{"."}, false, 0, 6, (Object) null);
            if (split$default.size() > 0) {
                Integer intOrNull2 = StringsKt.toIntOrNull((String) split$default.get(0));
                i = (intOrNull2 != null ? intOrNull2.intValue() : 0) * 10000;
            } else {
                i = 0;
            }
            if (split$default.size() > 1) {
                Integer intOrNull3 = StringsKt.toIntOrNull((String) split$default.get(1));
                i2 = (intOrNull3 != null ? intOrNull3.intValue() : 0) * 100;
            } else {
                i2 = 0;
            }
            if (split$default.size() > 2 && (intOrNull = StringsKt.toIntOrNull((String) split$default.get(2))) != null) {
                i3 = intOrNull.intValue();
            }
            return i + i2 + i3;
        }
    }
}
