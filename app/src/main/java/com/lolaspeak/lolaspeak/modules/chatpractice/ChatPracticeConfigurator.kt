package com.lolaspeak.lolaspeak.modules.chatpractice;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor;
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking;
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenter;
import com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouter;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammar.GrammarService;
import com.lolaspeak.lolaspeak.services.intonation.IntonationService;
import com.lolaspeak.lolaspeak.services.linking.LinkingService;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPracticeConfigurator.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/ChatPracticeConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivity;", "getChatId", "", "getChatDifficulty", "", "getChallengeId", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivity;)Ljava/lang/Integer;", "getIsFreeSpeaking", "", "getIsUserGeneratedExtra", "getSource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPracticeConfigurator {
    public static final ChatPracticeConfigurator INSTANCE = new ChatPracticeConfigurator();

    private ChatPracticeConfigurator() {
    }

    public final void configure(ChatPracticeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ChatPracticeRouter chatPracticeRouter = new ChatPracticeRouter(new WeakReference(activity));
        ChatPracticePresenter chatPracticePresenter = new ChatPracticePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new ChatPracticeInteractor(chatPracticePresenter, application2.getLocalStorage(), new ChatPracticeNetworking(NetworkApi.INSTANCE.getService()), new EnglishLevelNetworking(NetworkApi.INSTANCE.getService()), new Recognizer(activity, true), new PronunciationService(false), new LinkingService(), new IntonationService(), new GrammarService(), new RemoteConfigService(), new TextToSpeechService(new WeakReference(activity)), application2.getProxy(), application2.getMixpanelAnalytics(), new InternalAnalytics(new WeakReference(activity)), new InternalAnalyticsV2(new WeakReference(activity)), getChatId(activity), getChatDifficulty(activity), getChallengeId(activity), getIsFreeSpeaking(activity), getIsUserGeneratedExtra(activity), getSource(activity)), chatPracticeRouter);
    }

    private final int getChatId(ChatPracticeActivity activity) {
        return activity.getIntent().getIntExtra("CHAT_ID_EXTRA", 0);
    }

    private final String getChatDifficulty(ChatPracticeActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final Integer getChallengeId(ChatPracticeActivity activity) {
        if (activity.getIntent().hasExtra("CHALLENGE_ID_EXTRA")) {
            return Integer.valueOf(activity.getIntent().getIntExtra("CHALLENGE_ID_EXTRA", 0));
        }
        return null;
    }

    private final boolean getIsFreeSpeaking(ChatPracticeActivity activity) {
        return activity.getIntent().getBooleanExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false);
    }

    private final boolean getIsUserGeneratedExtra(ChatPracticeActivity activity) {
        return activity.getIntent().getBooleanExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, false);
    }

    private final Source getSource(ChatPracticeActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA");
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source");
        return (Source) serializableExtra;
    }
}
