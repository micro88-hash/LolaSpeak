package com.lolaspeak.lolaspeak.modules.languages.presenter;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LanguagesPresenterInput.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/presenter/LanguagesPresenterInput;", "", "presentSkipButtonState", "", "visible", "", "presentHeadersAndList", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentLanguages", "languageList", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "presentMainActivity", "isFirstStart", "presentContinueButtonEnabledState", "enabled", "presentActivityResult", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguagesPresenterInput {
    void close();

    void presentActivityResult();

    void presentContinueButtonEnabledState(boolean enabled);

    void presentHeadersAndList(LanguagesScreenType screenType);

    void presentLanguages(List<FirstLaunchListItem> languageList);

    void presentMainActivity(boolean isFirstStart);

    void presentSkipButtonState(boolean visible);
}
