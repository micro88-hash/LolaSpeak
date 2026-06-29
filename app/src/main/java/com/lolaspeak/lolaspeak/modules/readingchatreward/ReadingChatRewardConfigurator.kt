package com.lolaspeak.lolaspeak.modules.readingchatreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity;
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractor;
import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenter;
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatRewardConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/ReadingChatRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity;", "getQuality", "", "getChatId", "getChallengeId", "(Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity;)Ljava/lang/Integer;", "getShowGuidedSpeakingButtons", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatRewardConfigurator {
    public static final ReadingChatRewardConfigurator INSTANCE = new ReadingChatRewardConfigurator();

    private ReadingChatRewardConfigurator() {
    }

    public final void configure(ReadingChatRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ReadingChatRewardRouter readingChatRewardRouter = new ReadingChatRewardRouter(new WeakReference(activity));
        ReadingChatRewardPresenter readingChatRewardPresenter = new ReadingChatRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new ReadingChatRewardInteractor(readingChatRewardPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getQuality(activity), getChatId(activity), getChallengeId(activity), getShowGuidedSpeakingButtons(activity)), readingChatRewardRouter);
    }

    private final int getQuality(ReadingChatRewardActivity activity) {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0);
    }

    private final int getChatId(ReadingChatRewardActivity activity) {
        return activity.getIntent().getIntExtra("CHAT_ID_EXTRA", 0);
    }

    private final Integer getChallengeId(ReadingChatRewardActivity activity) {
        if (activity.getIntent().hasExtra("CHALLENGE_ID_EXTRA")) {
            return Integer.valueOf(activity.getIntent().getIntExtra("CHALLENGE_ID_EXTRA", 0));
        }
        return null;
    }

    private final boolean getShowGuidedSpeakingButtons(ReadingChatRewardActivity activity) {
        return activity.getIntent().getBooleanExtra("CHALLENGE_ID_EXTRA", false);
    }
}
