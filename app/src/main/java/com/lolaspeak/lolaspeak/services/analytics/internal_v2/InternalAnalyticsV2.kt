package com.lolaspeak.lolaspeak.services.analytics.internal_v2;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.app.NotificationCompat;
import com.google.gson.GsonBuilder;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult;
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator;
import com.lolaspeak.lolaspeak.networking.TokenInterceptor;
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ApplicationInfo;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartMode;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EventKind;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FaqTopicOpenProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchEventProblemProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsDisabledKindProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsSaveDisabledKindsProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LanguageChangeProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LevelChangeProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.OnboardingFinishedProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallLocaleProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallOpenProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.SignInProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.StudyBuddyNewWordsTestProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsOpenProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.UserInfo;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordAlgoTestProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToCollectionProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToPracticeProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCloseProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCreateCollectionProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsFinishProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartProperties;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.sentry.protocol.Device;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* compiled from: InternalAnalyticsV2.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J.\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u001c\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J&\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001e\u0010 \u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J6\u0010!\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010$J\u001e\u0010%\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010&\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J&\u0010(\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010)\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010*\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J2\u0010+\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010-J(\u0010.\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u001c\u00101\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#H\u0096@¢\u0006\u0002\u00102J(\u00103\u001a\u00020\b2\u0006\u00104\u001a\u0002052\u0006\u0010\r\u001a\u00020\u000e2\b\u00106\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u00107J\u001e\u00108\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J,\u00109\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00132\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0#H\u0096@¢\u0006\u0002\u0010;J\u0018\u0010<\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010'J>\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010\u000e2\b\u0010A\u001a\u0004\u0018\u00010\n2\b\u0010B\u001a\u0004\u0018\u00010\n2\b\u0010C\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010DJR\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010\u000e2\b\u0010I\u001a\u0004\u0018\u00010\n2\u0006\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\n2\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010NJ\u0016\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u0016\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u0016\u0010R\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u0016\u0010S\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u000e\u0010T\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010UJ\u0016\u0010V\u001a\u00020\b2\u0006\u00106\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010WJ\u000e\u0010X\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010UJ4\u0010Y\u001a\u00020\b2\u0006\u00104\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\n2\b\u0010\\\u001a\u0004\u0018\u00010\n2\b\u0010]\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010^J\u001e\u0010_\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u000e2\u0006\u0010a\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010bJ\u001e\u0010c\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u000e2\u0006\u0010d\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010e\u001a\u00020\b2\u0006\u0010f\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u001e\u0010g\u001a\u00020\b2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010kJ\u0016\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010'J\u001c\u0010n\u001a\u00020\b2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u000e0#H\u0096@¢\u0006\u0002\u00102J\u0016\u0010p\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010WJ \u0010q\u001a\u00020\b2\u0006\u0010r\u001a\u00020\n2\b\u0010s\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010tJ2\u0010u\u001a\u00020\b2\u0006\u0010v\u001a\u00020\f2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020x0#2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020z0#H\u0096@¢\u0006\u0002\u0010{J \u0010|\u001a\u00020\b2\u0006\u0010}\u001a\u00020~2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0082@¢\u0006\u0003\u0010\u0081\u0001R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0083\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2;", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "episodeStart", "", "episodeId", "", "nonPauseMode", "", "practiceSessionId", "", "fromJourney", "(IZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "episodeClose", "completionRate", "", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "episodeFinish", "quality", "chatStart", "id", "level", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatClose", "chatFinish", "freeSpeakingChatStart", "(ILjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingChatClose", "freeSpeakingChatFinish", "tipsOpen", "ids", "", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tipsClose", "tipsFinish", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchVideoStart", "watchVideoClose", "watchVideoFinish", "pronunciationStart", "phrasePackId", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pronunciationClose", "(Ljava/lang/String;FLjava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pronunciationFinish", "wordsAddToPractice", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wordsStart", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;", "topicId", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsStartSource;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wordsClose", "wordsFinish", "wordsLearnedIds", "(Ljava/lang/String;FLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstLaunch", "instanceId", "firstLaunchEventProblem", "error", "errorMessage", "eventVersion", "totalCores", "screenDiagInch", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardingFinished", "totalTimeSeconds", "engagementRate", "age", "how", "userLevel", "preferredPracticeTimeMinutes", "notificationEnabled", "language", "(FFLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;IZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "email", "signInTry", "languageChange", "levelChange", "faqListOpen", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "faqTopicOpen", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pressInvite", "practiceRate", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;", "rate", "journeyItemId", "journeyPracticeType", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PracticeRateSource;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paywallOpen", "paywallSessionId", "paywallType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paywallClose", "paywallTotalTimeSeconds", "paywallLocale", "locale", "wordAlgoTest", "model", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "skipRate", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "journeySettingsDisabledKind", "kind", "journeySettingsSaveDisabledKinds", "kinds", "wordsCreateCollection", "wordsAddToCollection", "wordId", "collectionId", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "studyBuddyNewWordsTest", "advancedFiltering", "words", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyWord;", "results", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordResult;", "(ZLjava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEvent", "event", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EventKind;", "properties", "", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EventKind;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InternalAnalyticsV2 implements InternalAnalyticsV2Input {
    private static final Companion Companion = new Companion(null);
    private static final String appSessionId;
    private static final ApplicationInfo applicationInfo;
    private static final Lazy<OkHttpClient> httpClient$delegate;
    private static final boolean isDebugMode = false;
    private static final Lazy<Retrofit> retrofit$delegate;
    private static final Lazy<Companion.Service> service$delegate;
    private static final UserInfo userInfo;
    private final WeakReference<Context> context;

    public InternalAnalyticsV2(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object episodeStart(int i, boolean z, String str, boolean z2, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.EPISODE_START, new EpisodeStartProperties(i, z ? EpisodeStartMode.ACTION : EpisodeStartMode.PRACTICE, str, z2), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object episodeClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.EPISODE_CLOSE, new EpisodeCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object episodeFinish(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.EPISODE_FINISH, new EpisodeFinishProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object chatStart(int i, String str, String str2, boolean z, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.CHAT_START, new ChatStartProperties(i, str, str2, z), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object chatClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.CHAT_CLOSE, new ChatCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object chatFinish(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.CHAT_FINISH, new ChatFinishProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object freeSpeakingChatStart(int i, String str, boolean z, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FREE_SPEAKING_CHAT_START, new FreeSpeakingChatStartProperties(i, str, z), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object freeSpeakingChatClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FREE_SPEAKING_CHAT_CLOSE, new FreeSpeakingChatCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object freeSpeakingChatFinish(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FREE_SPEAKING_CHAT_FINISH, new FreeSpeakingChatFinishProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object tipsOpen(List<Integer> list, Integer num, String str, boolean z, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.TIPS_OPEN, new TipsOpenProperties(list, num, str, z), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object tipsClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.TIPS_CLOSE, new TipsCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object tipsFinish(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.TIPS_FINISH, new TipsFinishProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object watchVideoStart(int i, String str, boolean z, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WATCH_VIDEO_START, new WatchVideoStartProperties(i, str, z), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object watchVideoClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WATCH_VIDEO_CLOSE, new WatchVideoCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object watchVideoFinish(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WATCH_VIDEO_FINISH, new WatchVideoFinishProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object pronunciationStart(Integer num, Integer num2, String str, boolean z, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PRONUNCIATION_START, new PronunciationStartProperties(num, num2, str, z), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object pronunciationClose(String str, float f, Float f2, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PRONUNCIATION_CLOSE, new PronunciationCloseProperties(str, f, f2), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object pronunciationFinish(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PRONUNCIATION_FINISH, new PronunciationFinishProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsAddToPractice(List<Integer> list, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_ADD_TO_PRACTICE, new WordsAddToPracticeProperties(list), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsStart(WordsStartSource wordsStartSource, String str, Integer num, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_START, new WordsStartProperties(wordsStartSource, str, num), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_CLOSE, new WordsCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsFinish(String str, float f, List<Integer> list, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_FINISH, new WordsFinishProperties(str, f, list), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object firstLaunch(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FIRST_LAUNCH, new FirstLaunchProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object firstLaunchEventProblem(boolean z, String str, Integer num, Integer num2, Float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.ANDROID_FIRST_LAUNCH_EVENT_PROBLEM, new FirstLaunchEventProblemProperties(z, str, num, num2, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object onboardingFinished(float f, float f2, String str, Integer num, String str2, int i, boolean z, String str3, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.ONBOARDING_FINISHED, new OnboardingFinishedProperties(f, f2, str, num, str2, i, z, str3), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object signIn(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.SIGN_IN, new SignInProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object signInTry(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.SIGN_IN_TRY, new SignInProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object languageChange(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.LANGUAGE_CHANGE, new LanguageChangeProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object levelChange(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.LEVEL_CHANGE, new LevelChangeProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object faqListOpen(Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FAQ_LIST_OPEN, MapsKt.emptyMap(), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object faqTopicOpen(int i, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.FAQ_TOPIC_OPEN, new FaqTopicOpenProperties(i), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object pressInvite(Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PRESS_INVITE, MapsKt.emptyMap(), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object practiceRate(PracticeRateSource practiceRateSource, Integer num, Integer num2, String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PRACTICE_RATE, new PracticeRateProperties(practiceRateSource, num, num2, str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object paywallOpen(String str, String str2, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PAYWALL_OPEN, new PaywallOpenProperties(str, str2), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object paywallClose(String str, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PAYWALL_CLOSE, new PaywallCloseProperties(str, f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object paywallLocale(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.PAYWALL_LOCALE, new PaywallLocaleProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordAlgoTest(NewOldTestVariant newOldTestVariant, float f, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.ANDROID_WORD_ALGO_TEST_JAN_13_2025, new WordAlgoTestProperties(newOldTestVariant.toString(), f), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object journeySettingsDisabledKind(String str, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.JOURNEY_SETTINGS_DISABLED_KIND, new JourneySettingsDisabledKindProperties(str), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object journeySettingsSaveDisabledKinds(List<String> list, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, new JourneySettingsSaveDisabledKindsProperties(list), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsCreateCollection(int i, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_CREATE_COLLECTION, new WordsCreateCollectionProperties(i), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object wordsAddToCollection(int i, Integer num, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.WORDS_ADD_TO_COLLECTION, new WordsAddToCollectionProperties(i, num), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
    public Object studyBuddyNewWordsTest(boolean z, List<StudyBuddyWord> list, List<StudyBuddyWordResult> list2, Continuation<? super Unit> continuation) {
        Object sendEvent = sendEvent(EventKind.STUDY_BUDDY_NEW_WORDS_TEST, new StudyBuddyNewWordsTestProperties(z, list, list2), continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendEvent(EventKind eventKind, Object obj, Continuation<? super Unit> continuation) {
        Companion companion = Companion;
        WeakReference<Context> weakReference = this.context;
        String lowerCase = eventKind.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Object sendEvent = companion.sendEvent(weakReference, lowerCase, obj, continuation);
        return sendEvent == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InternalAnalyticsV2.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2$Companion;", "", "<init>", "()V", "isDebugMode", "", "appSessionId", "", "applicationInfo", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ApplicationInfo;", "userInfo", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/UserInfo;", "sendEvent", "", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "event", "properties", "(Ljava/lang/ref/WeakReference;Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "service", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2$Companion$Service;", "getService", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2$Companion$Service;", "service$delegate", "Service", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Companion {

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: InternalAnalyticsV2.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bb\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2$Companion$Service;", "", "sendEvent", "", "body", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/RequestBody;", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        interface Service {
            @POST("/api/events")
            Object sendEvent(@Body RequestBody requestBody, Continuation<? super Unit> continuation);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(5:23|(1:25)|26|27|(1:29)))|12|13|14))|32|6|7|(0)(0)|12|13|14) */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00e0, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00e1, code lost:
        
            r0.printStackTrace();
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object sendEvent(java.lang.ref.WeakReference<android.content.Context> r14, java.lang.String r15, java.lang.Object r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
            /*
                r13 = this;
                r0 = r17
                boolean r1 = r0 instanceof com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1
                if (r1 == 0) goto L16
                r1 = r0
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1 r1 = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L16
                int r0 = r1.label
                int r0 = r0 - r3
                r1.label = r0
                goto L1b
            L16:
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1 r1 = new com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1
                r1.<init>(r13, r0)
            L1b:
                java.lang.Object r0 = r1.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L47
                if (r3 != r4) goto L3f
                java.lang.Object r13 = r1.L$4
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody r13 = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody) r13
                java.lang.Object r13 = r1.L$3
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo r13 = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo) r13
                java.lang.Object r13 = r1.L$2
                java.lang.Object r13 = r1.L$1
                java.lang.String r13 = (java.lang.String) r13
                java.lang.Object r13 = r1.L$0
                java.lang.ref.WeakReference r13 = (java.lang.ref.WeakReference) r13
                kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> Le0
                goto Le5
            L3f:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L47:
                kotlin.ResultKt.throwOnFailure(r0)
                boolean r0 = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$isDebugMode$cp()
                if (r0 == 0) goto L53
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            L53:
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo r5 = new com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo
                java.lang.String r7 = android.os.Build.MANUFACTURER
                java.lang.String r0 = "MANUFACTURER"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
                java.lang.String r8 = android.os.Build.MODEL
                java.lang.String r0 = "MODEL"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
                java.lang.String r9 = android.os.Build.VERSION.RELEASE
                java.lang.String r0 = "RELEASE"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
                r11 = 0
                java.util.List r12 = kotlin.collections.CollectionsKt.emptyList()
                java.lang.String r6 = ""
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                java.lang.Object r0 = r14.get()
                android.content.Context r0 = (android.content.Context) r0
                if (r0 == 0) goto L9e
                com.lolaspeak.lolaspeak.helpers.DeviceInfoUtils r3 = new com.lolaspeak.lolaspeak.helpers.DeviceInfoUtils
                r3.<init>(r0)
                android.graphics.PointF r0 = r3.getScreenSizeInInches()
                java.util.List r6 = r3.getCpuCoresInfo()
                java.lang.String r3 = r3.getNetworkType()
                r5.setNetwork(r3)
                float r3 = r0.x
                r5.setScreenWidthInch(r3)
                float r0 = r0.y
                r5.setScreenHeightInch(r0)
                r5.setCoreFrequencies(r6)
            L9e:
                r9 = r5
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody r5 = new com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ApplicationInfo r8 = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getApplicationInfo$cp()
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.UserInfo r10 = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getUserInfo$cp()
                java.lang.String r11 = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getAppSessionId$cp()
                r6 = r15
                r7 = r16
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r0 = r5
                r5 = r9
                com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$Service r13 = r13.getService()     // Catch: java.lang.Exception -> Le0
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)     // Catch: java.lang.Exception -> Le0
                r1.L$0 = r14     // Catch: java.lang.Exception -> Le0
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)     // Catch: java.lang.Exception -> Le0
                r1.L$1 = r14     // Catch: java.lang.Exception -> Le0
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)     // Catch: java.lang.Exception -> Le0
                r1.L$2 = r14     // Catch: java.lang.Exception -> Le0
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> Le0
                r1.L$3 = r14     // Catch: java.lang.Exception -> Le0
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Exception -> Le0
                r1.L$4 = r14     // Catch: java.lang.Exception -> Le0
                r1.label = r4     // Catch: java.lang.Exception -> Le0
                java.lang.Object r13 = r13.sendEvent(r0, r1)     // Catch: java.lang.Exception -> Le0
                if (r13 != r2) goto Le5
                return r2
            Le0:
                r0 = move-exception
                r13 = r0
                r13.printStackTrace()
            Le5:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.Companion.sendEvent(java.lang.ref.WeakReference, java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getHttpClient() {
            return (OkHttpClient) InternalAnalyticsV2.httpClient$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Retrofit getRetrofit() {
            Object value = InternalAnalyticsV2.retrofit$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Retrofit) value;
        }

        private final Service getService() {
            Object value = InternalAnalyticsV2.service$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Service) value;
        }
    }

    static {
        String str;
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        appSessionId = uuid;
        applicationInfo = new ApplicationInfo(BuildConfig.VERSION_NAME, "607");
        try {
            String languageTag = Resources.getSystem().getConfiguration().getLocales().get(0).toLanguageTag();
            Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
            str = StringsKt.replace$default(languageTag, "-", "_", false, 4, (Object) null);
        } catch (Exception unused) {
            str = "";
        }
        userInfo = new UserInfo(str, Calendar.getInstance().getTimeZone().getRawOffset() / 1000);
        httpClient$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                OkHttpClient httpClient_delegate$lambda$0;
                httpClient_delegate$lambda$0 = InternalAnalyticsV2.httpClient_delegate$lambda$0();
                return httpClient_delegate$lambda$0;
            }
        });
        retrofit$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Retrofit retrofit_delegate$lambda$0;
                retrofit_delegate$lambda$0 = InternalAnalyticsV2.retrofit_delegate$lambda$0();
                return retrofit_delegate$lambda$0;
            }
        });
        service$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InternalAnalyticsV2.Companion.Service service_delegate$lambda$0;
                service_delegate$lambda$0 = InternalAnalyticsV2.service_delegate$lambda$0();
                return service_delegate$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(2L, TimeUnit.MINUTES).readTimeout(2L, TimeUnit.MINUTES).writeTimeout(2L, TimeUnit.MINUTES).addInterceptor(new TokenInterceptor()).authenticator(new TokenAuthenticator()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit retrofit_delegate$lambda$0() {
        return new Retrofit.Builder().baseUrl("https://quickgrowthcapital.com:88").client(Companion.getHttpClient()).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().serializeNulls().create())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Companion.Service service_delegate$lambda$0() {
        return (Companion.Service) Companion.getRetrofit().create(Companion.Service.class);
    }
}
