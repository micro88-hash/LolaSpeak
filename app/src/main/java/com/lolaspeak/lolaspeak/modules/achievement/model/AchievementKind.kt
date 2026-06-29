package com.lolaspeak.lolaspeak.modules.achievement.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AchievementKind.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "", "dbName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDbName", "()Ljava/lang/String;", "LOSCAR_AWARDS", "LORD_OF_TIME", "PRONUNCIATION_GURU", "SPEAKING_MASTER", "STREAKS_POWER", "UNSPEAKABLE", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AchievementKind[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String dbName;
    public static final AchievementKind LOSCAR_AWARDS = new AchievementKind("LOSCAR_AWARDS", 0, "LOSCAR_AWARDS");
    public static final AchievementKind LORD_OF_TIME = new AchievementKind("LORD_OF_TIME", 1, "LORD_OF_TIME");
    public static final AchievementKind PRONUNCIATION_GURU = new AchievementKind("PRONUNCIATION_GURU", 2, "PRONUNCIATION_GURU");
    public static final AchievementKind SPEAKING_MASTER = new AchievementKind("SPEAKING_MASTER", 3, "SPEAKING_MASTER");
    public static final AchievementKind STREAKS_POWER = new AchievementKind("STREAKS_POWER", 4, "STREAKS_POWER");
    public static final AchievementKind UNSPEAKABLE = new AchievementKind("UNSPEAKABLE", 5, "UNSPEAKABLE");

    private static final /* synthetic */ AchievementKind[] $values() {
        return new AchievementKind[]{LOSCAR_AWARDS, LORD_OF_TIME, PRONUNCIATION_GURU, SPEAKING_MASTER, STREAKS_POWER, UNSPEAKABLE};
    }

    public static EnumEntries<AchievementKind> getEntries() {
        return $ENTRIES;
    }

    public static AchievementKind valueOf(String str) {
        return (AchievementKind) Enum.valueOf(AchievementKind.class, str);
    }

    public static AchievementKind[] values() {
        return (AchievementKind[]) $VALUES.clone();
    }

    private AchievementKind(String str, int i, String str2) {
        this.dbName = str2;
    }

    public final String getDbName() {
        return this.dbName;
    }

    static {
        AchievementKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AchievementKind.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind$Companion;", "", "<init>", "()V", "fromDbName", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "dbName", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AchievementKind fromDbName(String dbName) {
            Object obj;
            Intrinsics.checkNotNullParameter(dbName, "dbName");
            Iterator<E> it = AchievementKind.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((AchievementKind) obj).getDbName(), dbName)) {
                    break;
                }
            }
            AchievementKind achievementKind = (AchievementKind) obj;
            return achievementKind == null ? AchievementKind.LOSCAR_AWARDS : achievementKind;
        }
    }
}
