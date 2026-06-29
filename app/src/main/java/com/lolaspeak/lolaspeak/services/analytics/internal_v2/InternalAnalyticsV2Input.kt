package com.lolaspeak.lolaspeak.services.analytics.internal_v2;

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource;
import io.sentry.protocol.Device;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: InternalAnalyticsV2Input.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ.\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ&\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u001b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ6\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010!\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J&\u0010#\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0019J\u001e\u0010$\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010%\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J2\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010(J(\u0010)\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001c\u0010,\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH¦@¢\u0006\u0002\u0010-J(\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u0002002\u0006\u0010\b\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u00102J\u001e\u00103\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ,\u00104\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000e2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u001eH¦@¢\u0006\u0002\u00106J\u0018\u00107\u001a\u00020\u00032\b\u00108\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\"J>\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00072\b\u0010;\u001a\u0004\u0018\u00010\t2\b\u0010<\u001a\u0004\u0018\u00010\u00052\b\u0010=\u001a\u0004\u0018\u00010\u00052\b\u0010>\u001a\u0004\u0018\u00010\u000eH¦@¢\u0006\u0002\u0010?JR\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u000e2\b\u0010C\u001a\u0004\u0018\u00010\t2\b\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\tH¦@¢\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u0016\u0010L\u001a\u00020\u00032\u0006\u0010K\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u0016\u0010M\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u0016\u0010N\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u000e\u0010O\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010PJ\u0016\u0010Q\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010RJ\u000e\u0010S\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010PJ4\u0010T\u001a\u00020\u00032\u0006\u0010/\u001a\u00020U2\b\u0010V\u001a\u0004\u0018\u00010\u00052\b\u0010W\u001a\u0004\u0018\u00010\u00052\b\u0010X\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010YJ\u001e\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\tH¦@¢\u0006\u0002\u0010]J\u001e\u0010^\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010`\u001a\u00020\u00032\u0006\u0010a\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u001e\u0010b\u001a\u00020\u00032\u0006\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010fJ\u0016\u0010g\u001a\u00020\u00032\u0006\u0010h\u001a\u00020\tH¦@¢\u0006\u0002\u0010\"J\u001c\u0010i\u001a\u00020\u00032\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0\u001eH¦@¢\u0006\u0002\u0010-J\u0016\u0010k\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010RJ \u0010l\u001a\u00020\u00032\u0006\u0010m\u001a\u00020\u00052\b\u0010n\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010oJ2\u0010p\u001a\u00020\u00032\u0006\u0010q\u001a\u00020\u00072\f\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u001e2\f\u0010t\u001a\b\u0012\u0004\u0012\u00020u0\u001eH¦@¢\u0006\u0002\u0010v¨\u0006wÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "", "episodeStart", "", "episodeId", "", "nonPauseMode", "", "practiceSessionId", "", "fromJourney", "(IZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "episodeClose", "completionRate", "", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "episodeFinish", "quality", "chatStart", "id", "level", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatClose", "chatFinish", "freeSpeakingChatStart", "(ILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingChatClose", "freeSpeakingChatFinish", "tipsOpen", "ids", "", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tipsClose", "tipsFinish", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchVideoStart", "watchVideoClose", "watchVideoFinish", "pronunciationStart", "phrasePackId", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pronunciationClose", "(Ljava/lang/String;FLjava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pronunciationFinish", "wordsAddToPractice", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wordsStart", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;", "topicId", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wordsClose", "wordsFinish", "wordsLearnedIds", "(Ljava/lang/String;FLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstLaunch", "instanceId", "firstLaunchEventProblem", "error", "errorMessage", "eventVersion", "totalCores", "screenDiagInch", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardingFinished", "totalTimeSeconds", "engagementRate", "age", "how", "userLevel", "preferredPracticeTimeMinutes", "notificationEnabled", "language", "(FFLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "email", "signInTry", "languageChange", "levelChange", "faqListOpen", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "faqTopicOpen", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressInvite", "practiceRate", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;", "rate", "journeyItemId", "journeyPracticeType", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paywallOpen", "paywallSessionId", "paywallType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paywallClose", "paywallTotalTimeSeconds", "paywallLocale", "locale", "wordAlgoTest", "model", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "skipRate", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "journeySettingsDisabledKind", "kind", "journeySettingsSaveDisabledKinds", "kinds", "wordsCreateCollection", "wordsAddToCollection", "wordId", "collectionId", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "studyBuddyNewWordsTest", "advancedFiltering", "words", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "results", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordResult;", "(ZLjava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface InternalAnalyticsV2Input {
    Object chatClose(String str, float f, Continuation<? super Unit> continuation);

    Object chatFinish(String str, float f, Continuation<? super Unit> continuation);

    Object chatStart(int i, String str, String str2, boolean z, Continuation<? super Unit> continuation);

    Object episodeClose(String str, float f, Continuation<? super Unit> continuation);

    Object episodeFinish(String str, float f, Continuation<? super Unit> continuation);

    Object episodeStart(int i, boolean z, String str, boolean z2, Continuation<? super Unit> continuation);

    Object faqListOpen(Continuation<? super Unit> continuation);

    Object faqTopicOpen(int i, Continuation<? super Unit> continuation);

    Object firstLaunch(String str, Continuation<? super Unit> continuation);

    Object firstLaunchEventProblem(boolean z, String str, Integer num, Integer num2, Float f, Continuation<? super Unit> continuation);

    Object freeSpeakingChatClose(String str, float f, Continuation<? super Unit> continuation);

    Object freeSpeakingChatFinish(String str, float f, Continuation<? super Unit> continuation);

    Object freeSpeakingChatStart(int i, String str, boolean z, Continuation<? super Unit> continuation);

    Object journeySettingsDisabledKind(String str, Continuation<? super Unit> continuation);

    Object journeySettingsSaveDisabledKinds(List<String> list, Continuation<? super Unit> continuation);

    Object languageChange(String str, Continuation<? super Unit> continuation);

    Object levelChange(String str, Continuation<? super Unit> continuation);

    Object onboardingFinished(float f, float f2, String str, Integer num, String str2, int i, boolean z, String str3, Continuation<? super Unit> continuation);

    Object paywallClose(String str, float f, Continuation<? super Unit> continuation);

    Object paywallLocale(String str, Continuation<? super Unit> continuation);

    Object paywallOpen(String str, String str2, Continuation<? super Unit> continuation);

    Object practiceRate(PracticeRateSource practiceRateSource, Integer num, Integer num2, String str, Continuation<? super Unit> continuation);

    Object pressInvite(Continuation<? super Unit> continuation);

    Object pronunciationClose(String str, float f, Float f2, Continuation<? super Unit> continuation);

    Object pronunciationFinish(String str, float f, Continuation<? super Unit> continuation);

    Object pronunciationStart(Integer num, Integer num2, String str, boolean z, Continuation<? super Unit> continuation);

    Object signIn(String str, Continuation<? super Unit> continuation);

    Object signInTry(String str, Continuation<? super Unit> continuation);

    Object studyBuddyNewWordsTest(boolean z, List<StudyBuddyWord> list, List<StudyBuddyWordResult> list2, Continuation<? super Unit> continuation);

    Object tipsClose(String str, float f, Continuation<? super Unit> continuation);

    Object tipsFinish(String str, Continuation<? super Unit> continuation);

    Object tipsOpen(List<Integer> list, Integer num, String str, boolean z, Continuation<? super Unit> continuation);

    Object watchVideoClose(String str, float f, Continuation<? super Unit> continuation);

    Object watchVideoFinish(String str, Continuation<? super Unit> continuation);

    Object watchVideoStart(int i, String str, boolean z, Continuation<? super Unit> continuation);

    Object wordAlgoTest(NewOldTestVariant newOldTestVariant, float f, Continuation<? super Unit> continuation);

    Object wordsAddToCollection(int i, Integer num, Continuation<? super Unit> continuation);

    Object wordsAddToPractice(List<Integer> list, Continuation<? super Unit> continuation);

    Object wordsClose(String str, float f, Continuation<? super Unit> continuation);

    Object wordsCreateCollection(int i, Continuation<? super Unit> continuation);

    Object wordsFinish(String str, float f, List<Integer> list, Continuation<? super Unit> continuation);

    Object wordsStart(WordsStartSource wordsStartSource, String str, Integer num, Continuation<? super Unit> continuation);
}
