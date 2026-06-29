package com.lolaspeak.lolaspeak.modules.languages.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LanguagesInteractorInput.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/interactor/LanguagesInteractorInput;", "", "initialize", "", "userLanguages", "", "", "chooseLanguage", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "requestApply", "requestClose", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguagesInteractorInput {
    void chooseLanguage(FirstLaunchListItem item);

    void initialize(List<String> userLanguages);

    void requestApply();

    void requestClose();
}
