package com.lolaspeak.lolaspeak.modules.studybuddy;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking;
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity;
import com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor;
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking;
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenter;
import com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouter;
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking;
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService;
import com.lolaspeak.lolaspeak.services.grammar.GrammarService;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizer;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/StudyBuddyConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyConfigurator {
    public static final StudyBuddyConfigurator INSTANCE = new StudyBuddyConfigurator();

    private StudyBuddyConfigurator() {
    }

    public final void configure(StudyBuddyActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StudyBuddyRouter studyBuddyRouter = new StudyBuddyRouter(new WeakReference(activity));
        StudyBuddyPresenter studyBuddyPresenter = new StudyBuddyPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        StudyBuddyActivity studyBuddyActivity = activity;
        activity.configure(new StudyBuddyInteractor(studyBuddyPresenter, new StudyBuddyNetworking(NetworkApi.INSTANCE.getService()), new FavoritesAddNetworking(NetworkApi.INSTANCE.getService()), new WordsToLearnNetworking(NetworkApi.INSTANCE.getService()), new WordsPracticeNetworking(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), new AudioRecorderService(studyBuddyActivity), new SimpleRecognizer(studyBuddyActivity), new GrammarService(), new RemoteConfigService(), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity))), studyBuddyRouter);
    }
}
