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
/* compiled from: RecentActivityKind.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind;", "", "dbName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDbName", "()Ljava/lang/String;", "EPISODE", "TIP", "JOURNEY_VIDEO", "INBOX_VIDEO", "WATCH_VIDEO", "JOURNEY_PRONUNCIATION_PACK", "SPEAK_PRONUNCIATION_PACK", "labelResId", "", "getLabelResId", "()I", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentActivityKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RecentActivityKind[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String dbName;
    public static final RecentActivityKind EPISODE = new RecentActivityKind("EPISODE", 0, "EPISODE");
    public static final RecentActivityKind TIP = new RecentActivityKind("TIP", 1, "TIP");
    public static final RecentActivityKind JOURNEY_VIDEO = new RecentActivityKind("JOURNEY_VIDEO", 2, "JOURNEY_VIDEO");
    public static final RecentActivityKind INBOX_VIDEO = new RecentActivityKind("INBOX_VIDEO", 3, "INBOX_VIDEO");
    public static final RecentActivityKind WATCH_VIDEO = new RecentActivityKind("WATCH_VIDEO", 4, "WATCH_VIDEO");
    public static final RecentActivityKind JOURNEY_PRONUNCIATION_PACK = new RecentActivityKind("JOURNEY_PRONUNCIATION_PACK", 5, "JOURNEY_PRONUNCIATION_PACK");
    public static final RecentActivityKind SPEAK_PRONUNCIATION_PACK = new RecentActivityKind("SPEAK_PRONUNCIATION_PACK", 6, "SPEAK_PRONUNCIATION_PACK");

    /* compiled from: RecentActivityKind.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecentActivityKind.values().length];
            try {
                iArr[RecentActivityKind.EPISODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecentActivityKind.TIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecentActivityKind.JOURNEY_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecentActivityKind.INBOX_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecentActivityKind.WATCH_VIDEO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecentActivityKind.JOURNEY_PRONUNCIATION_PACK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RecentActivityKind.SPEAK_PRONUNCIATION_PACK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ RecentActivityKind[] $values() {
        return new RecentActivityKind[]{EPISODE, TIP, JOURNEY_VIDEO, INBOX_VIDEO, WATCH_VIDEO, JOURNEY_PRONUNCIATION_PACK, SPEAK_PRONUNCIATION_PACK};
    }

    public static EnumEntries<RecentActivityKind> getEntries() {
        return $ENTRIES;
    }

    public static RecentActivityKind valueOf(String str) {
        return (RecentActivityKind) Enum.valueOf(RecentActivityKind.class, str);
    }

    public static RecentActivityKind[] values() {
        return (RecentActivityKind[]) $VALUES.clone();
    }

    private RecentActivityKind(String str, int i, String str2) {
        this.dbName = str2;
    }

    public final String getDbName() {
        return this.dbName;
    }

    static {
        RecentActivityKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    public final int getLabelResId() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return R.string.content_kind_episode;
            case 2:
                return R.string.content_kind_tips;
            case 3:
                return R.string.content_kind_watch;
            case 4:
                return R.string.content_kind_watch;
            case 5:
                return R.string.content_kind_watch;
            case 6:
                return R.string.content_kind_pronunciation;
            case 7:
                return R.string.content_kind_pronunciation;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* compiled from: RecentActivityKind.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind$Companion;", "", "<init>", "()V", "fromDbName", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityKind;", "dbName", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RecentActivityKind fromDbName(String dbName) {
            RecentActivityKind recentActivityKind;
            Intrinsics.checkNotNullParameter(dbName, "dbName");
            RecentActivityKind[] values = RecentActivityKind.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    recentActivityKind = null;
                    break;
                }
                recentActivityKind = values[i];
                if (Intrinsics.areEqual(recentActivityKind.getDbName(), dbName)) {
                    break;
                }
                i++;
            }
            return recentActivityKind == null ? RecentActivityKind.EPISODE : recentActivityKind;
        }
    }
}
