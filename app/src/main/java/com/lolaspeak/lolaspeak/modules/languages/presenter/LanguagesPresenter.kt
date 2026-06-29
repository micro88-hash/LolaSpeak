package com.lolaspeak.lolaspeak.modules.languages.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivityInput;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguagesPresenter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0016\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/presenter/LanguagesPresenter;", "Lcom/lolaspeak/lolaspeak/modules/languages/presenter/LanguagesPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/languages/activity/LanguagesActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentSkipButtonState", "", "visible", "", "presentHeadersAndList", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentLanguages", "languageList", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "presentMainActivity", "isFirstStart", "presentContinueButtonEnabledState", "enabled", "presentActivityResult", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesPresenter implements LanguagesPresenterInput {
    private final WeakReference<LanguagesActivityInput> activity;

    public LanguagesPresenter(WeakReference<LanguagesActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentSkipButtonState(boolean visible) {
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displaySkipButtonState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentHeadersAndList(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displayHeadersAndList(screenType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentLanguages(List<FirstLaunchListItem> languageList) {
        Intrinsics.checkNotNullParameter(languageList, "languageList");
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displayLanguages(languageList);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentMainActivity(boolean isFirstStart) {
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displayMainActivity(isFirstStart);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentContinueButtonEnabledState(boolean enabled) {
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displayContinueButtonEnabledState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void presentActivityResult() {
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.displayActivityResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languages.presenter.LanguagesPresenterInput
    public void close() {
        LanguagesActivityInput languagesActivityInput = this.activity.get();
        if (languagesActivityInput != null) {
            languagesActivityInput.close();
        }
    }
}
