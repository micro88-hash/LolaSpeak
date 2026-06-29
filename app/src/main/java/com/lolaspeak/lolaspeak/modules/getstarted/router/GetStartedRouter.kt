package com.lolaspeak.lolaspeak.modules.getstarted.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity;
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetStartedRouter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J \u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/router/GetStartedRouter;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/router/GetStartedRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/activity/GetStartedActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openLanguagesActivity", "", "openUserLoginModal", "openShortOnboardingActivity", "isSubscribed", "", "freeTrialAvailable", "freeTrialDays", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetStartedRouter implements GetStartedRouterInput {
    private final WeakReference<GetStartedActivity> activity;

    public GetStartedRouter(WeakReference<GetStartedActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput
    public void openLanguagesActivity() {
        GetStartedActivity getStartedActivity = this.activity.get();
        if (getStartedActivity != null) {
            Intent intent = new Intent(getStartedActivity, (Class<?>) LanguagesActivity.class);
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH);
            getStartedActivity.startActivity(intent);
            getStartedActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput
    public void openUserLoginModal() {
        GetStartedActivity getStartedActivity = this.activity.get();
        if (getStartedActivity == null || getStartedActivity.getSupportFragmentManager().findFragmentByTag(UserLoginModalFragment.TAG) != null) {
            return;
        }
        UserLoginModalFragment.INSTANCE.newInstance().show(getStartedActivity.getSupportFragmentManager(), UserLoginModalFragment.TAG);
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput
    public void openShortOnboardingActivity(boolean isSubscribed, boolean freeTrialAvailable, int freeTrialDays) {
        GetStartedActivity getStartedActivity = this.activity.get();
        if (getStartedActivity != null) {
            Intent intent = new Intent(getStartedActivity, (Class<?>) ShortOnboardingActivity.class);
            intent.putExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, isSubscribed);
            intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, freeTrialAvailable);
            intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, freeTrialDays);
            getStartedActivity.startActivity(intent);
            getStartedActivity.finish();
        }
    }
}
