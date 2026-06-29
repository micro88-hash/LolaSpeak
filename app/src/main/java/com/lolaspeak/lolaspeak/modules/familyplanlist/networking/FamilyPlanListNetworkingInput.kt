package com.lolaspeak.lolaspeak.modules.familyplanlist.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: FamilyPlanListNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/networking/FamilyPlanListNetworkingInput;", "", "getFamilyplanData", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFamilyPlanAccount", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FamilyPlanListNetworkingInput {
    Object deleteFamilyPlanAccount(int i, Continuation<? super OkResponse> continuation);

    Object getFamilyplanData(Continuation<? super FamilyPlanDataResponse> continuation);
}
