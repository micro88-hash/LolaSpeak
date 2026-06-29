package com.lolaspeak.lolaspeak.modules.profile.networking;

import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData;
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData;
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: ProfileNetworkingInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/networking/ProfileNetworkingInput;", "", "getProgressData", "Lcom/lolaspeak/lolaspeak/networking/model/progress/ProgressData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "increaseActivityTime", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/activitytime/ActivityTimeResponseData;", "(Lcom/lolaspeak/lolaspeak/networking/model/activitytime/ActivityTimeResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAchievementsProgress", "Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProfileNetworkingInput {
    Object getAchievementsProgress(Continuation<? super AchievementsProgressData> continuation);

    Object getProgressData(Continuation<? super ProgressData> continuation);

    Object increaseActivityTime(ActivityTimeResponseData activityTimeResponseData, Continuation<? super Unit> continuation);
}
