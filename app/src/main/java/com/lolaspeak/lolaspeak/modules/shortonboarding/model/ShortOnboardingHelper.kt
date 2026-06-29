package com.lolaspeak.lolaspeak.modules.shortonboarding.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: ShortOnboardingHelper.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingHelper;", "", "<init>", "()V", "screensScenarioBase", "", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageType;", "getScreensScenarioBase", "()Ljava/util/List;", "getScreenScenario", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingHelper {
    public static final ShortOnboardingHelper INSTANCE = new ShortOnboardingHelper();
    private static final List<ShortOnboardingPageType> screensScenarioBase = CollectionsKt.listOf((Object[]) new ShortOnboardingPageType[]{ShortOnboardingPageType.AI_POWERED, ShortOnboardingPageType.GET_FEEDBACK, ShortOnboardingPageType.LEARN_NEW_WORDS, ShortOnboardingPageType.IMPROVE_PRONUNCIATION, ShortOnboardingPageType.PROGRESS_GROW, ShortOnboardingPageType.EXERCISE_YOUR_BRAIN, ShortOnboardingPageType.WHAT_YOU_GET, ShortOnboardingPageType.FREE_TRIAL_ENABLED});

    private ShortOnboardingHelper() {
    }

    public final List<ShortOnboardingPageType> getScreensScenarioBase() {
        return screensScenarioBase;
    }

    public final List<ShortOnboardingPageType> getScreenScenario() {
        return screensScenarioBase;
    }
}
