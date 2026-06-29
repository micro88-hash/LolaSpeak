package com.lolaspeak.lolaspeak.modules.pronunciationdetails;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenter;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationDetailsConfigurator.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/PronunciationDetailsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivity;", "getPhraseText", "", "getPhraseId", "", "getPhraseTranscription", "getPronunciationResults", "", "", "getSensitivity", "getTranscriptionElements", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationDetailsConfigurator {
    public static final PronunciationDetailsConfigurator INSTANCE = new PronunciationDetailsConfigurator();

    private PronunciationDetailsConfigurator() {
    }

    public final void configure(PronunciationDetailsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        PronunciationDetailsRouter pronunciationDetailsRouter = new PronunciationDetailsRouter(new WeakReference(activity));
        PronunciationDetailsPresenter pronunciationDetailsPresenter = new PronunciationDetailsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new PronunciationDetailsInteractor(pronunciationDetailsPresenter, new FavoritesAddNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getPhraseText(activity), getPhraseId(activity), getPhraseTranscription(activity), getPronunciationResults(activity), getSensitivity(activity), getTranscriptionElements(activity)), pronunciationDetailsRouter);
    }

    private final String getPhraseText(PronunciationDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra("PHRASE_TEXT_EXTRA");
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getPhraseId(PronunciationDetailsActivity activity) {
        return activity.getIntent().getIntExtra("PHRASE_ID_EXTRA", -1);
    }

    private final String getPhraseTranscription(PronunciationDetailsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final List<Float> getPronunciationResults(PronunciationDetailsActivity activity) {
        List<Float> list;
        float[] floatArrayExtra = activity.getIntent().getFloatArrayExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA);
        return (floatArrayExtra == null || (list = ArraysKt.toList(floatArrayExtra)) == null) ? CollectionsKt.emptyList() : list;
    }

    private final int getSensitivity(PronunciationDetailsActivity activity) {
        return activity.getIntent().getIntExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, -1);
    }

    private final List<TranscriptionElement> getTranscriptionElements(PronunciationDetailsActivity activity) {
        ArrayList parcelableArrayListExtra = activity.getIntent().getParcelableArrayListExtra(PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA);
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : CollectionsKt.emptyList();
    }
}
