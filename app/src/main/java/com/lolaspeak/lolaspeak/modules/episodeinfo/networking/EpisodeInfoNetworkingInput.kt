package com.lolaspeak.lolaspeak.modules.episodeinfo.networking;

import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: EpisodeInfoNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/networking/EpisodeInfoNetworkingInput;", "", "getEpisodeInfo", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "episodeId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCourseIsCompleted", "Lcom/lolaspeak/lolaspeak/networking/model/progress/CourseCompletedInfo;", "courseId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface EpisodeInfoNetworkingInput {
    Object checkCourseIsCompleted(int i, Continuation<? super CourseCompletedInfo> continuation);

    Object getEpisodeInfo(int i, Continuation<? super EpisodeInfoData> continuation);
}
