package com.lolaspeak.lolaspeak.modules.journey.networking;

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData;
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4;
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: JourneyNetworkingInput.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ(\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010\u001eJ \u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#H¦@¢\u0006\u0002\u0010$J \u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\n2\u0006\u0010&\u001a\u00020'H¦@¢\u0006\u0002\u0010(J\u0018\u0010)\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020*H¦@¢\u0006\u0002\u0010+¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;", "", "getJourneyFlowVersion", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneysOldFlow", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;", "getJourneysNewFlow", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;", "sectionId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startStreakChallenge", "", "checkCourseIsCompleted", "Lcom/lolaspeak/lolaspeak/networking/model/progress/CourseCompletedInfo;", "courseId", "checkJourneyUpdates", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUpdates;", "unitId", "currentItemType", "", "currentItemState", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendJourneyItemFeedback", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "itemId", "request", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyV3ItemProgress", "includeTips", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyItemType", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneyNetworkingInput {
    Object checkCourseIsCompleted(int i, Continuation<? super CourseCompletedInfo> continuation);

    Object checkJourneyUpdates(int i, String str, String str2, Continuation<? super JourneyUpdates> continuation);

    Object getJourneyFlowVersion(Continuation<? super JourneyFlowData> continuation);

    Object getJourneysNewFlow(int i, Continuation<? super JourneyResponseV4> continuation);

    Object getJourneysNewFlow(Continuation<? super JourneyResponseV4> continuation);

    Object getJourneysOldFlow(Continuation<? super JourneyResponse> continuation);

    Object saveJourneyItemType(JourneyItemTypeData journeyItemTypeData, Continuation<? super OkResponse> continuation);

    Object saveJourneyV3ItemProgress(int i, boolean z, Continuation<? super OkResponse> continuation);

    Object saveJourneyWordsState(int i, JourneyWordsProgressRequest journeyWordsProgressRequest, Continuation<? super OkResponse> continuation);

    Object sendJourneyItemFeedback(JourneyItemFeedbackRequestData journeyItemFeedbackRequestData, Continuation<? super Unit> continuation);

    Object sendNewJourneyItemFeedback(NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData, Continuation<? super Unit> continuation);

    Object startStreakChallenge(Continuation<? super Unit> continuation);
}
