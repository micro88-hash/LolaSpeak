package com.lolaspeak.lolaspeak.modules.changelanguage.interactor;

import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import kotlin.Metadata;

/* compiled from: ChangeLanguageInteractorInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/changelanguage/interactor/ChangeLanguageInteractorInput;", "", "close", "", "initialize", "requestLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "deleteNativeLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChangeLanguageInteractorInput {
    void close();

    void deleteNativeLanguage();

    void initialize();

    void requestLanguagesScreen(LanguagesScreenType screenType);
}
