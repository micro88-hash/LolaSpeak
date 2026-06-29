package com.lolaspeak.lolaspeak.modules.shortonboarding.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ShortOnboardingPageType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageType;", "", "bgVideoResId", "", "loopVideoResId", "<init>", "(Ljava/lang/String;III)V", "getBgVideoResId", "()I", "getLoopVideoResId", "AI_POWERED", "GET_FEEDBACK", "LEARN_NEW_WORDS", "IMPROVE_PRONUNCIATION", "PROGRESS_GROW", "EXERCISE_YOUR_BRAIN", "WHAT_YOU_GET", "FREE_TRIAL_ENABLED", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingPageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShortOnboardingPageType[] $VALUES;
    private final int bgVideoResId;
    private final int loopVideoResId;
    public static final ShortOnboardingPageType AI_POWERED = new ShortOnboardingPageType("AI_POWERED", 0, R.raw.short_onboarding_ai_powered, R.raw.short_onboarding_ai_powered_loop);
    public static final ShortOnboardingPageType GET_FEEDBACK = new ShortOnboardingPageType("GET_FEEDBACK", 1, R.raw.short_onboarding_speaking, R.raw.short_onboarding_speaking_loop);
    public static final ShortOnboardingPageType LEARN_NEW_WORDS = new ShortOnboardingPageType("LEARN_NEW_WORDS", 2, R.raw.short_onboarding_words, R.raw.short_onboarding_words_loop);
    public static final ShortOnboardingPageType IMPROVE_PRONUNCIATION = new ShortOnboardingPageType("IMPROVE_PRONUNCIATION", 3, R.raw.short_onboarding_pronunciation, R.raw.short_onboarding_pronunciation_loop);
    public static final ShortOnboardingPageType PROGRESS_GROW = new ShortOnboardingPageType("PROGRESS_GROW", 4, R.raw.short_onboarding_progress_grow, R.raw.short_onboarding_progress_grow_loop);
    public static final ShortOnboardingPageType EXERCISE_YOUR_BRAIN = new ShortOnboardingPageType("EXERCISE_YOUR_BRAIN", 5, R.raw.short_onboarding_brain, R.raw.short_onboarding_brain_loop);
    public static final ShortOnboardingPageType WHAT_YOU_GET = new ShortOnboardingPageType("WHAT_YOU_GET", 6, 0, 0);
    public static final ShortOnboardingPageType FREE_TRIAL_ENABLED = new ShortOnboardingPageType("FREE_TRIAL_ENABLED", 7, 0, 0);

    private static final /* synthetic */ ShortOnboardingPageType[] $values() {
        return new ShortOnboardingPageType[]{AI_POWERED, GET_FEEDBACK, LEARN_NEW_WORDS, IMPROVE_PRONUNCIATION, PROGRESS_GROW, EXERCISE_YOUR_BRAIN, WHAT_YOU_GET, FREE_TRIAL_ENABLED};
    }

    public static EnumEntries<ShortOnboardingPageType> getEntries() {
        return $ENTRIES;
    }

    public static ShortOnboardingPageType valueOf(String str) {
        return (ShortOnboardingPageType) Enum.valueOf(ShortOnboardingPageType.class, str);
    }

    public static ShortOnboardingPageType[] values() {
        return (ShortOnboardingPageType[]) $VALUES.clone();
    }

    private ShortOnboardingPageType(String str, int i, int i2, int i3) {
        this.bgVideoResId = i2;
        this.loopVideoResId = i3;
    }

    public final int getBgVideoResId() {
        return this.bgVideoResId;
    }

    public final int getLoopVideoResId() {
        return this.loopVideoResId;
    }

    static {
        ShortOnboardingPageType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
