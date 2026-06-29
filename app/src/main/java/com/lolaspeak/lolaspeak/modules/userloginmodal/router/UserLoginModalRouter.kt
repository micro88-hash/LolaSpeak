package com.lolaspeak.lolaspeak.modules.userloginmodal.router;

import android.content.Intent;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserLoginModalRouter.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/router/UserLoginModalRouter;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/router/UserLoginModalRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openMainActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLoginModalRouter implements UserLoginModalRouterInput {
    private final WeakReference<UserLoginModalFragment> fragment;

    public UserLoginModalRouter(WeakReference<UserLoginModalFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouterInput
    public void close() {
        UserLoginModalFragment userLoginModalFragment = this.fragment.get();
        if (userLoginModalFragment != null) {
            userLoginModalFragment.dismiss();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouterInput
    public void openMainActivity() {
        FragmentActivity activity;
        UserLoginModalFragment userLoginModalFragment = this.fragment.get();
        if (userLoginModalFragment == null || (activity = userLoginModalFragment.getActivity()) == null) {
            return;
        }
        activity.finishAffinity();
        try {
            PackageManager packageManager = activity.getPackageManager();
            Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(activity.getPackageName()) : null;
            if (launchIntentForPackage != null) {
                activity.startActivity(launchIntentForPackage);
            }
        } catch (Exception unused) {
        }
    }
}
