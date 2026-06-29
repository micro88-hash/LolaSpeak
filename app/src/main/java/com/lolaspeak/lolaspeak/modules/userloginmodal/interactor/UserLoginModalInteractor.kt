package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor;

import com.lolaspeak.lolaspeak.helpers.ValidationHelper;
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: UserLoginModalInteractor.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u00020\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/userloginmodal/interactor/UserLoginModalInteractor;", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/interactor/UserLoginModalInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/userloginmodal/presenter/UserLoginModalPresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/userloginmodal/presenter/UserLoginModalPresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;)V", "isLolaSpeakApp", "", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "initialize", "", "requestAuthorization", "email", "", "packageName", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLoginModalInteractor implements UserLoginModalInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final boolean isLolaSpeakApp;
    private final LocalStorageInput localStorage;
    private final UserLoginModalPresenterInput presenter;
    private final RemoteConfigServiceInput remoteConfigService;
    private final UserInput user;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public UserLoginModalInteractor(UserLoginModalPresenterInput presenter, LocalStorageInput localStorage, RemoteConfigServiceInput remoteConfigService) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.remoteConfigService = remoteConfigService;
        this.isLolaSpeakApp = true;
        this.user = new User();
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput
    public void initialize() {
        this.presenter.presentHeaderUI(this.isLolaSpeakApp);
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput
    public void requestAuthorization(final String email, String packageName) {
        Object obj;
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
            this.presenter.presentButtonLoader(true, this.isLolaSpeakApp);
            this.presenter.presentHideKeyboard();
            Iterator<T> it = this.remoteConfigService.getReviewAccounts().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String lowerCase = ((ReviewAccount) obj).getEmail().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = StringsKt.trim((CharSequence) email).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                    break;
                }
            }
            ReviewAccount reviewAccount = (ReviewAccount) obj;
            if (reviewAccount != null) {
                BuildersKt.launch(this, Dispatchers.getIO(), null, new UserLoginModalInteractor$requestAuthorization$1(this, reviewAccount, null), 2, null);
                return;
            } else {
                this.user.sendSignInLink(email, packageName, new UserInput.AuthorizationCallback() { // from class: com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractor$requestAuthorization$2
                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void success() {
                        LocalStorageInput localStorageInput;
                        UserLoginModalPresenterInput userLoginModalPresenterInput;
                        boolean z;
                        UserLoginModalPresenterInput userLoginModalPresenterInput2;
                        localStorageInput = UserLoginModalInteractor.this.localStorage;
                        localStorageInput.setEmailLinkAuthorization(email);
                        userLoginModalPresenterInput = UserLoginModalInteractor.this.presenter;
                        z = UserLoginModalInteractor.this.isLolaSpeakApp;
                        userLoginModalPresenterInput.presentButtonLoader(false, z);
                        userLoginModalPresenterInput2 = UserLoginModalInteractor.this.presenter;
                        userLoginModalPresenterInput2.presentSuccessEmailSent(email);
                    }

                    @Override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
                    public void failure(Exception e) {
                        UserLoginModalPresenterInput userLoginModalPresenterInput;
                        boolean z;
                        Intrinsics.checkNotNullParameter(e, "e");
                        userLoginModalPresenterInput = UserLoginModalInteractor.this.presenter;
                        z = UserLoginModalInteractor.this.isLolaSpeakApp;
                        userLoginModalPresenterInput.presentButtonLoader(false, z);
                    }
                });
                return;
            }
        }
        this.presenter.presentIncorrectEmail();
    }

    @Override // com.lolaspeak.lolaspeak.modules.userloginmodal.interactor.UserLoginModalInteractorInput
    public void close() {
        this.presenter.close();
    }
}
