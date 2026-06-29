package com.lolaspeak.lolaspeak.modules.userloginmodal;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment;
import com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor;
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenter;
import com.lolaspeak.lolaspeak.modules.userloginmodal.router.UserLoginModalRouter;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserLoginModalConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/UserLoginModalConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragment;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLoginModalConfigurator {
    public static final UserLoginModalConfigurator INSTANCE = new UserLoginModalConfigurator();

    private UserLoginModalConfigurator() {
    }

    public final void configure(UserLoginModalFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        fragment.configure(new UserLoginModalInteractor(new UserLoginModalPresenter(new WeakReference(fragment)), ((com.lolaspeak.lolaspeak.Application) application).getLocalStorage(), new RemoteConfigService()), new UserLoginModalRouter(new WeakReference(fragment)));
    }
}
