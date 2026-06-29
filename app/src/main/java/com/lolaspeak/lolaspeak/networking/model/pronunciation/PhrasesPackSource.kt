package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PhrasesPackSource.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PhrasesPackSource;", "", "<init>", "(Ljava/lang/String;I)V", "JOURNEY", "SPEAK", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasesPackSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhrasesPackSource[] $VALUES;
    public static final PhrasesPackSource JOURNEY = new PhrasesPackSource("JOURNEY", 0);
    public static final PhrasesPackSource SPEAK = new PhrasesPackSource("SPEAK", 1);

    /* compiled from: PhrasesPackSource.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhrasesPackSource.values().length];
            try {
                iArr[PhrasesPackSource.JOURNEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhrasesPackSource.SPEAK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ PhrasesPackSource[] $values() {
        return new PhrasesPackSource[]{JOURNEY, SPEAK};
    }

    public static EnumEntries<PhrasesPackSource> getEntries() {
        return $ENTRIES;
    }

    public static PhrasesPackSource valueOf(String str) {
        return (PhrasesPackSource) Enum.valueOf(PhrasesPackSource.class, str);
    }

    public static PhrasesPackSource[] values() {
        return (PhrasesPackSource[]) $VALUES.clone();
    }

    private PhrasesPackSource(String str, int i) {
    }

    static {
        PhrasesPackSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "journey";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "speak";
    }
}
