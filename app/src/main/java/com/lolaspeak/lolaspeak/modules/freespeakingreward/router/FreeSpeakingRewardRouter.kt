package com.lolaspeak.lolaspeak.modules.freespeakingreward.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingRewardRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/router/FreeSpeakingRewardRouter;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/router/FreeSpeakingRewardRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingreward/activity/FreeSpeakingRewardActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "closeAndTryAgain", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingRewardRouter implements FreeSpeakingRewardRouterInput {
    private final WeakReference<FreeSpeakingRewardActivity> activity;

    public FreeSpeakingRewardRouter(WeakReference<FreeSpeakingRewardActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
    public void close() {
        FreeSpeakingRewardActivity freeSpeakingRewardActivity = this.activity.get();
        if (freeSpeakingRewardActivity != null) {
            freeSpeakingRewardActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
    public void closeAndTryAgain() {
        Intent intent = new Intent();
        intent.putExtra("TRY_AGAIN_EXTRA", true);
        FreeSpeakingRewardActivity freeSpeakingRewardActivity = this.activity.get();
        if (freeSpeakingRewardActivity != null) {
            freeSpeakingRewardActivity.setResult(-1, intent);
        }
        FreeSpeakingRewardActivity freeSpeakingRewardActivity2 = this.activity.get();
        if (freeSpeakingRewardActivity2 != null) {
            freeSpeakingRewardActivity2.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN);
        FreeSpeakingRewardActivity freeSpeakingRewardActivity = this.activity.get();
        if (freeSpeakingRewardActivity != null) {
            freeSpeakingRewardActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_REWARD_SCREEN);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        FreeSpeakingRewardActivity freeSpeakingRewardActivity = this.activity.get();
        if (freeSpeakingRewardActivity != null) {
            freeSpeakingRewardActivity.startActivity(intent);
        }
    }
}
