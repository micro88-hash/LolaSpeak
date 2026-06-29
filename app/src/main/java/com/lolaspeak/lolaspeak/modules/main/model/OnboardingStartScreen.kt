package com.lolaspeak.lolaspeak.modules.main.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OnboardingStartScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/model/OnboardingStartScreen;", "", "<init>", "(Ljava/lang/String;I)V", "GET_STARTED", "LANGUAGES", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnboardingStartScreen {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OnboardingStartScreen[] $VALUES;
    public static final OnboardingStartScreen GET_STARTED = new OnboardingStartScreen("GET_STARTED", 0);
    public static final OnboardingStartScreen LANGUAGES = new OnboardingStartScreen("LANGUAGES", 1);

    private static final /* synthetic */ OnboardingStartScreen[] $values() {
        return new OnboardingStartScreen[]{GET_STARTED, LANGUAGES};
    }

    public static EnumEntries<OnboardingStartScreen> getEntries() {
        return $ENTRIES;
    }

    public static OnboardingStartScreen valueOf(String str) {
        return (OnboardingStartScreen) Enum.valueOf(OnboardingStartScreen.class, str);
    }

    public static OnboardingStartScreen[] values() {
        return (OnboardingStartScreen[]) $VALUES.clone();
    }

    private OnboardingStartScreen(String str, int i) {
    }

    static {
        OnboardingStartScreen[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
