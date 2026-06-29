package com.lolaspeak.lolaspeak.modules.studybuddy.networking;

import com.facebook.login.LoginLogger;
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: StudyBuddyNetworkingInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\tJ0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0002\u0010\t¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;", "", "getStudyBuddyData", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyDataResponse;", "collaborative", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudyBuddyVoiceOvers", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOversResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveStudyBuddyPhraseStatistics", "", "phraseId", "", "skipped", "correct", "attempts", "(IZZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudyBuddyIsAvailable", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyIsAvailableResponse;", "notifyStudyBuddyFinished", "getStudyBuddyLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StudyBuddyNetworkingInput {
    Object getStudyBuddyData(boolean z, Continuation<? super StudyBuddyDataResponse> continuation);

    Object getStudyBuddyIsAvailable(Continuation<? super StudyBuddyIsAvailableResponse> continuation);

    Object getStudyBuddyLanguages(Continuation<? super SupportedLanguagesResponse> continuation);

    Object getStudyBuddyVoiceOvers(Continuation<? super StudyBuddyVoiceOversResponse> continuation);

    Object notifyStudyBuddyFinished(Continuation<? super Unit> continuation);

    Object saveStudyBuddyPhraseStatistics(int i, boolean z, boolean z2, Integer num, Continuation<? super Unit> continuation);
}
