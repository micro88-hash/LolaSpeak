package com.lolaspeak.lolaspeak.modules.languages.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse;
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: LanguagesNetworkingInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;", "", "getSupportedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SelectedLanguagesResponse;", "saveLanguage", "", "currentLanguageId", "", "isFirstStart", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSecondLanguage", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSecondLanguage", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguagesNetworkingInput {
    Object deleteSecondLanguage(Continuation<? super OkResponse> continuation);

    Object getSelectedLanguages(Continuation<? super SelectedLanguagesResponse> continuation);

    Object getSupportedLanguages(Continuation<? super SupportedLanguagesResponse> continuation);

    Object saveLanguage(int i, boolean z, Continuation<? super Unit> continuation);

    Object saveSecondLanguage(int i, Continuation<? super Unit> continuation);
}
