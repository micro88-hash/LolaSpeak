package com.lolaspeak.lolaspeak.modules.tips.networking;

import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData;
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData;
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: TipsNetworkingInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/networking/TipsNetworkingInput;", "", "getEpisodeTips", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsData;", "episodeId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEpisodeTipsFromJourney", "unitId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTip", "tipId", "saveTipProgress", "", "tipsProgress", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWatchProgress", "watchProgress", "Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/watchvideo/WatchVideoProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWatchVideo", "videoId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface TipsNetworkingInput {
    Object getEpisodeTips(int i, Continuation<? super TipsData> continuation);

    Object getEpisodeTipsFromJourney(int i, int i2, Continuation<? super TipsData> continuation);

    Object getTip(int i, Continuation<? super TipsData> continuation);

    Object getWatchVideo(int i, Continuation<? super TipsData> continuation);

    Object saveTipProgress(TipsProgressRequestData tipsProgressRequestData, Continuation<? super Unit> continuation);

    Object saveWatchProgress(WatchVideoProgressRequestData watchVideoProgressRequestData, Continuation<? super Unit> continuation);
}
