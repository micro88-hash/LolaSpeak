package com.lolaspeak.lolaspeak.modules.englishlevel;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity;
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractor;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking;
import com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenter;
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelConfigurator.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/EnglishLevelConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/activity/EnglishLevelActivity;", "getCurrentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelConfigurator {
    public static final EnglishLevelConfigurator INSTANCE = new EnglishLevelConfigurator();

    private EnglishLevelConfigurator() {
    }

    public final void configure(EnglishLevelActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EnglishLevelRouter englishLevelRouter = new EnglishLevelRouter(new WeakReference(activity));
        EnglishLevelPresenter englishLevelPresenter = new EnglishLevelPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new EnglishLevelInteractor(englishLevelPresenter, new EnglishLevelNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), getCurrentEnglishLevel(activity)), englishLevelRouter);
    }

    private final EnglishLevel getCurrentEnglishLevel(EnglishLevelActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(EnglishLevelActivity.CURRENT_ENGLISH_LEVEL_EXTRA);
        if (serializableExtra instanceof EnglishLevel) {
            return (EnglishLevel) serializableExtra;
        }
        return null;
    }
}
