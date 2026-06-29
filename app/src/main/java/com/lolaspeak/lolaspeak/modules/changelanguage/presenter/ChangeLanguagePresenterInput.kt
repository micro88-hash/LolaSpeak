package com.lolaspeak.lolaspeak.modules.changelanguage.presenter;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import kotlin.Metadata;

/* compiled from: ChangeLanguagePresenterInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/presenter/ChangeLanguagePresenterInput;", "", "close", "", "presentLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentInterfaceLanguage", "languageCode", "", "languageName", "presentNativeLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChangeLanguagePresenterInput {
    void close();

    void presentInterfaceLanguage(String languageCode, String languageName);

    void presentLanguagesScreen(LanguagesScreenType screenType);

    void presentNativeLanguage(String languageCode, String languageName);
}
