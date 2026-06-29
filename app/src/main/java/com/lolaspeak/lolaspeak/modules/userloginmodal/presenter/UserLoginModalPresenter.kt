package com.lolaspeak.lolaspeak.modules.userloginmodal.presenter;

import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserLoginModalPresenter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/presenter/UserLoginModalPresenter;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/presenter/UserLoginModalPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/fragment/UserLoginModalFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentHeaderUI", "", "isLolaSpeakApp", "", "close", "presentButtonLoader", "visible", "presentHideKeyboard", "presentSuccessEmailSent", "email", "", "presentIncorrectEmail", "presentMainActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLoginModalPresenter implements UserLoginModalPresenterInput {
    private final WeakReference<UserLoginModalFragmentInput> fragment;

    public UserLoginModalPresenter(WeakReference<UserLoginModalFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentHeaderUI(boolean isLolaSpeakApp) {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displayHeaderUI(isLolaSpeakApp);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void close() {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentButtonLoader(boolean visible, boolean isLolaSpeakApp) {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displayButtonLoader(visible, isLolaSpeakApp);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentHideKeyboard() {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displayHideKeyboard();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentSuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displaySuccessEmailSent(email);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentIncorrectEmail() {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displayIncorrectEmail();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
    public void presentMainActivity() {
        UserLoginModalFragmentInput userLoginModalFragmentInput = this.fragment.get();
        if (userLoginModalFragmentInput != null) {
            userLoginModalFragmentInput.displayMainActivity();
        }
    }
}
