package com.lolaspeak.lolaspeak.modules.firstlaunch.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: FirstLaunchNetworkingInput.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0019\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH¦@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001c\u0010 \u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH¦@¢\u0006\u0002\u0010\u001dJ\u001c\u0010\"\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH¦@¢\u0006\u0002\u0010\u001dJ\u001c\u0010$\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH¦@¢\u0006\u0002\u0010\u001dJ\u0016\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010(J\u0018\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/networking/FirstLaunchNetworkingInput;", "", "getData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/FirstLaunchResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirstLaunchHows", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsResponse;", "getFirstLaunchWhys", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysResponse;", "getStruggles", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/StruggleResponse;", "getHowDidYouFindAndAge", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindAndAgeResponse;", "saveUsername", "", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotifications", "enabled", "", "time", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUsersLevel", "level", "saveFavoriteTopics", "ids", "", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePracticeGoal", "practiceGoal", "saveUserStruggles", "struggles", "saveFirstLaunchHows", "hows", "saveFirstLaunchWhys", "whys", "saveHowYouFind", "howYouFind", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAge", "age", "saveOnboardingFinished", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "id", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FirstLaunchNetworkingInput {
    Object getData(Continuation<? super FirstLaunchResponse> continuation);

    Object getFirstLaunchHows(Continuation<? super HowsResponse> continuation);

    Object getFirstLaunchWhys(Continuation<? super WhysResponse> continuation);

    Object getHowDidYouFindAndAge(Continuation<? super HowDidYouFindAndAgeResponse> continuation);

    Object getStruggles(Continuation<? super StruggleResponse> continuation);

    Object saveAge(int i, Continuation<? super Unit> continuation);

    Object saveFavoriteTopics(List<Integer> list, Continuation<? super Unit> continuation);

    Object saveFirstLaunchHows(List<Integer> list, Continuation<? super Unit> continuation);

    Object saveFirstLaunchWhys(List<Integer> list, Continuation<? super Unit> continuation);

    Object saveHowYouFind(int i, Continuation<? super Unit> continuation);

    Object saveNotifications(boolean z, String str, Continuation<? super Unit> continuation);

    Object saveOnboardingFinished(String str, Continuation<? super OkResponse> continuation);

    Object savePracticeGoal(String str, Continuation<? super Unit> continuation);

    Object saveUserStruggles(List<Integer> list, Continuation<? super Unit> continuation);

    Object saveUsername(String str, Continuation<? super Unit> continuation);

    Object saveUsersLevel(String str, Continuation<? super Unit> continuation);
}
