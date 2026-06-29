package com.lolaspeak.lolaspeak.modules.recent.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RecentPeriodKind.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;", "", "dbName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDbName", "()Ljava/lang/String;", "TODAY", "YESTERDAY", "EARLIER", "labelResId", "", "getLabelResId", "()I", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentPeriodKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecentPeriodKind[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String dbName;
    public static final RecentPeriodKind TODAY = new RecentPeriodKind("TODAY", 0, "TODAY");
    public static final RecentPeriodKind YESTERDAY = new RecentPeriodKind("YESTERDAY", 1, "YESTERDAY");
    public static final RecentPeriodKind EARLIER = new RecentPeriodKind("EARLIER", 2, "EARLIER");

    /* compiled from: RecentPeriodKind.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecentPeriodKind.values().length];
            try {
                iArr[RecentPeriodKind.TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecentPeriodKind.YESTERDAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecentPeriodKind.EARLIER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ RecentPeriodKind[] $values() {
        return new RecentPeriodKind[]{TODAY, YESTERDAY, EARLIER};
    }

    public static EnumEntries<RecentPeriodKind> getEntries() {
        return $ENTRIES;
    }

    public static RecentPeriodKind valueOf(String str) {
        return (RecentPeriodKind) Enum.valueOf(RecentPeriodKind.class, str);
    }

    public static RecentPeriodKind[] values() {
        return (RecentPeriodKind[]) $VALUES.clone();
    }

    private RecentPeriodKind(String str, int i, String str2) {
        this.dbName = str2;
    }

    public final String getDbName() {
        return this.dbName;
    }

    static {
        RecentPeriodKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: RecentPeriodKind.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind$Companion;", "", "<init>", "()V", "fromDbName", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;", "dbName", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RecentPeriodKind fromDbName(String dbName) {
            RecentPeriodKind recentPeriodKind;
            Intrinsics.checkNotNullParameter(dbName, "dbName");
            RecentPeriodKind[] values = RecentPeriodKind.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    recentPeriodKind = null;
                    break;
                }
                recentPeriodKind = values[i];
                if (Intrinsics.areEqual(recentPeriodKind.getDbName(), dbName)) {
                    break;
                }
                i++;
            }
            return recentPeriodKind == null ? RecentPeriodKind.EARLIER : recentPeriodKind;
        }
    }

    public final int getLabelResId() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return R.string.screen_recent_section_today_label;
        }
        if (i == 2) {
            return R.string.screen_recent_section_yesterday_label;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return R.string.screen_recent_section_earlier_label;
    }
}
