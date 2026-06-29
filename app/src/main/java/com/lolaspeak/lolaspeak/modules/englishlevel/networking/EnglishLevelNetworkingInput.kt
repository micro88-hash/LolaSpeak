package com.lolaspeak.lolaspeak.modules.englishlevel.networking;

import com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: EnglishLevelNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;", "", "getUsersLevel", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersLevelResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUsersLevel", "", "level", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EnglishLevelNetworkingInput {
    Object getUsersLevel(Continuation<? super UsersLevelResponse> continuation);

    Object saveUsersLevel(String str, Continuation<? super Unit> continuation);
}
