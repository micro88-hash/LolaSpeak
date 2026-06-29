package com.lolaspeak.lolaspeak.modules.achievement.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AchievementState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETED", "STARTED", "LOCKED", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AchievementState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final AchievementState COMPLETED = new AchievementState("COMPLETED", 0);
    public static final AchievementState STARTED = new AchievementState("STARTED", 1);
    public static final AchievementState LOCKED = new AchievementState("LOCKED", 2);

    private static final /* synthetic */ AchievementState[] $values() {
        return new AchievementState[]{COMPLETED, STARTED, LOCKED};
    }

    public static EnumEntries<AchievementState> getEntries() {
        return $ENTRIES;
    }

    public static AchievementState valueOf(String str) {
        return (AchievementState) Enum.valueOf(AchievementState.class, str);
    }

    public static AchievementState[] values() {
        return (AchievementState[]) $VALUES.clone();
    }

    private AchievementState(String str, int i) {
    }

    static {
        AchievementState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AchievementState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementState;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AchievementState parse(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int hashCode = value.hashCode();
            if (hashCode != -2044123382) {
                if (hashCode != -1179202463) {
                    if (hashCode == 1383663147 && value.equals("COMPLETED")) {
                        return AchievementState.COMPLETED;
                    }
                } else if (value.equals("STARTED")) {
                    return AchievementState.STARTED;
                }
            } else if (value.equals("LOCKED")) {
                return AchievementState.LOCKED;
            }
            return AchievementState.LOCKED;
        }
    }
}
