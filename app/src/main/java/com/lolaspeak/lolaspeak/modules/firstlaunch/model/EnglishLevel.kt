package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EnglishLevel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB'\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "", "imageResource", "", "titleResource", "subtitleResource", "<init>", "(Ljava/lang/String;IIII)V", "getImageResource", "()I", "getTitleResource", "getSubtitleResource", "BEGINNER", "INTERMEDIATE", "ADVANCED", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnglishLevel[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int imageResource;
    private final int subtitleResource;
    private final int titleResource;
    public static final EnglishLevel BEGINNER = new EnglishLevel("BEGINNER", 0, R.drawable.beginner, R.string.english_level_beginner, R.string.english_level_beginner_subtitle);
    public static final EnglishLevel INTERMEDIATE = new EnglishLevel("INTERMEDIATE", 1, R.drawable.intermediate, R.string.english_level_intermediate, R.string.english_level_intermediate_subtitle);
    public static final EnglishLevel ADVANCED = new EnglishLevel("ADVANCED", 2, R.drawable.advanced, R.string.english_level_advanced, R.string.english_level_advanced_subtitle);

    private static final /* synthetic */ EnglishLevel[] $values() {
        return new EnglishLevel[]{BEGINNER, INTERMEDIATE, ADVANCED};
    }

    public static EnumEntries<EnglishLevel> getEntries() {
        return $ENTRIES;
    }

    public static EnglishLevel valueOf(String str) {
        return (EnglishLevel) Enum.valueOf(EnglishLevel.class, str);
    }

    public static EnglishLevel[] values() {
        return (EnglishLevel[]) $VALUES.clone();
    }

    private EnglishLevel(String str, int i, int i2, int i3, int i4) {
        this.imageResource = i2;
        this.titleResource = i3;
        this.subtitleResource = i4;
    }

    public final int getImageResource() {
        return this.imageResource;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final int getSubtitleResource() {
        return this.subtitleResource;
    }

    static {
        EnglishLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: EnglishLevel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel$Companion;", "", "<init>", "()V", "parse", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EnglishLevel parse(String value) {
            if (value != null) {
                int hashCode = value.hashCode();
                if (hashCode != -2022902702) {
                    if (hashCode != 63789090) {
                        if (hashCode == 1457563897 && value.equals("INTERMEDIATE")) {
                            return EnglishLevel.INTERMEDIATE;
                        }
                    } else if (value.equals("ADVANCED")) {
                        return EnglishLevel.ADVANCED;
                    }
                } else if (value.equals("BEGINNER")) {
                    return EnglishLevel.BEGINNER;
                }
            }
            return EnglishLevel.INTERMEDIATE;
        }
    }
}
