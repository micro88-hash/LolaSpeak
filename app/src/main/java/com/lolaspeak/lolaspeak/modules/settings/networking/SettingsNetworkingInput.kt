package com.lolaspeak.lolaspeak.modules.settings.networking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: SettingsNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/networking/SettingsNetworkingInput;", "", "deleteAccount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotifications", "enabled", "", "time", "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SettingsNetworkingInput {
    Object deleteAccount(Continuation<? super Unit> continuation);

    Object saveNotifications(boolean z, String str, Continuation<? super Unit> continuation);
}
