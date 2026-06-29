package com.lolaspeak.lolaspeak.services.analytics.internal_v2

import android.content.Context
import android.content.res.Resources
import androidx.core.app.NotificationCompat
import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator
import com.lolaspeak.lolaspeak.networking.TokenInterceptor
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ApplicationInfo
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartMode
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EventKind
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FaqTopicOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchEventProblemProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsDisabledKindProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsSaveDisabledKindsProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LanguageChangeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LevelChangeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.OnboardingFinishedProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallLocaleProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.SignInProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.StudyBuddyNewWordsTestProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.UserInfo
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordAlgoTestProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToCollectionProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToPracticeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCreateCollectionProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry
import io.sentry.protocol.Device
import java.lang.ref.WeakReference
import java.util.Calendar
import java.util.List
import java.util.Locale
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.Unit
import kotlin.collections.MapsKt
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.text.StringsKt
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST
class InternalAnalyticsV2 : InternalAnalyticsV2Input {
    private var d2: ,
    private var k: ,
    private val appSessionId: String
    private val applicationInfo: ApplicationInfo
    private val isDebugMode: Boolean
    private val userInfo: UserInfo
    private val context: WeakReference<Context>
    fun InternalAnalyticsV2(context: WeakReference<Context>): public {
        context = context
    }
    override suspend fun episodeStart(i: Int, z: Boolean, str: String, z2: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.EPISODE_START, EpisodeStartProperties(i, z ? EpisodeStartMode.ACTION : EpisodeStartMode.PRACTICE, str, z2), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun episodeClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.EPISODE_CLOSE, EpisodeCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun episodeFinish(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.EPISODE_FINISH, EpisodeFinishProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun chatStart(i: Int, str: String, str2: String, z: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.CHAT_START, ChatStartProperties(i, str, str2, z), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun chatClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.CHAT_CLOSE, ChatCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun chatFinish(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.CHAT_FINISH, ChatFinishProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun freeSpeakingChatStart(i: Int, str: String, z: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.FREE_SPEAKING_CHAT_START, FreeSpeakingChatStartProperties(i, str, z), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun freeSpeakingChatClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.FREE_SPEAKING_CHAT_CLOSE, FreeSpeakingChatCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun freeSpeakingChatFinish(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.FREE_SPEAKING_CHAT_FINISH, FreeSpeakingChatFinishProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun tipsOpen(list: List<Integer>, num: Integer, str: String, z: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.TIPS_OPEN, TipsOpenProperties(list, num, str, z), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun tipsClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.TIPS_CLOSE, TipsCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun tipsFinish(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.TIPS_FINISH, TipsFinishProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun watchVideoStart(i: Int, str: String, z: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.WATCH_VIDEO_START, WatchVideoStartProperties(i, str, z), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun watchVideoClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.WATCH_VIDEO_CLOSE, WatchVideoCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun watchVideoFinish(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.WATCH_VIDEO_FINISH, WatchVideoFinishProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun pronunciationStart(num: Integer, num2: Integer, str: String, z: Boolean): Any {
        val sendEvent: Any = sendEvent(EventKind.PRONUNCIATION_START, PronunciationStartProperties(num, num2, str, z), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun pronunciationClose(str: String, f: Float, f2: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.PRONUNCIATION_CLOSE, PronunciationCloseProperties(str, f, f2), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun pronunciationFinish(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.PRONUNCIATION_FINISH, PronunciationFinishProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsAddToPractice(list: List<Integer>): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_ADD_TO_PRACTICE, WordsAddToPracticeProperties(list), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsStart(wordsStartSource: WordsStartSource, str: String, num: Integer): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_START, WordsStartProperties(wordsStartSource, str, num), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_CLOSE, WordsCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsFinish(str: String, f: Float, list: List<Integer>): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_FINISH, WordsFinishProperties(str, f, list), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun firstLaunch(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.FIRST_LAUNCH, FirstLaunchProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun firstLaunchEventProblem(z: Boolean, str: String, num: Integer, num2: Integer, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.ANDROID_FIRST_LAUNCH_EVENT_PROBLEM, FirstLaunchEventProblemProperties(z, str, num, num2, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun onboardingFinished(f: Float, f2: Float, str: String, num: Integer, str2: String, i: Int, z: Boolean, str3: String): Any {
        val sendEvent: Any = sendEvent(EventKind.ONBOARDING_FINISHED, OnboardingFinishedProperties(f, f2, str, num, str2, i, z, str3), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun signIn(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.SIGN_IN, SignInProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun signInTry(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.SIGN_IN_TRY, SignInProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun languageChange(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.LANGUAGE_CHANGE, LanguageChangeProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun levelChange(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.LEVEL_CHANGE, LevelChangeProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun faqListOpen(): Any {
        val sendEvent: Any = sendEvent(EventKind.FAQ_LIST_OPEN, emptyMap(), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun faqTopicOpen(i: Int): Any {
        val sendEvent: Any = sendEvent(EventKind.FAQ_TOPIC_OPEN, FaqTopicOpenProperties(i), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun pressInvite(): Any {
        val sendEvent: Any = sendEvent(EventKind.PRESS_INVITE, emptyMap(), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun practiceRate(practiceRateSource: PracticeRateSource, num: Integer, num2: Integer, str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.PRACTICE_RATE, PracticeRateProperties(practiceRateSource, num, num2, str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun paywallOpen(str: String, str2: String): Any {
        val sendEvent: Any = sendEvent(EventKind.PAYWALL_OPEN, PaywallOpenProperties(str, str2), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun paywallClose(str: String, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.PAYWALL_CLOSE, PaywallCloseProperties(str, f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun paywallLocale(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.PAYWALL_LOCALE, PaywallLocaleProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordAlgoTest(newOldTestVariant: NewOldTestVariant, f: Float): Any {
        val sendEvent: Any = sendEvent(EventKind.ANDROID_WORD_ALGO_TEST_JAN_13_2025, WordAlgoTestProperties(newOldTestVariant.toString(), f), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun journeySettingsDisabledKind(str: String): Any {
        val sendEvent: Any = sendEvent(EventKind.JOURNEY_SETTINGS_DISABLED_KIND, JourneySettingsDisabledKindProperties(str), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun journeySettingsSaveDisabledKinds(list: List<String>): Any {
        val sendEvent: Any = sendEvent(EventKind.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, JourneySettingsSaveDisabledKindsProperties(list), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsCreateCollection(i: Int): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_CREATE_COLLECTION, WordsCreateCollectionProperties(i), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun wordsAddToCollection(i: Int, num: Integer): Any {
        val sendEvent: Any = sendEvent(EventKind.WORDS_ADD_TO_COLLECTION, WordsAddToCollectionProperties(i, num), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun studyBuddyNewWordsTest(z: Boolean, list: List<StudyBuddyWord>, list2: List<StudyBuddyWordResult>): Any {
        val sendEvent: Any = sendEvent(EventKind.STUDY_BUDDY_NEW_WORDS_TEST, StudyBuddyNewWordsTestProperties(z, list, list2), continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun sendEvent(eventKind: EventKind, obj: Any): Any {
        val companion: Companion = Companion
        val weakReference: WeakReference<Context> = context
        val lowerCase: String = eventKind.name().toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        val sendEvent: Any = companion.sendEvent(weakReference, lowerCase, obj, continuation)
        val sendEvent: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? sendEvent : Unit
    }
    override suspend fun sendEvent(r14: WeakReference<Context>, r15: String, r16: Any): Any {
        /*
        r13 = this
        r0 = r17
        val r1: Boolean = r0 instanceof com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1
        if (r1 == 0) goto L16
        r1 = r0
        val r1: InternalAnalyticsV2$Companion$sendEvent$1 = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1) r1
        val r2: Int = r1.label
        r3 = -2147483648(0xffffffff80000000, float:-0.0)
        r2 = r2 & r3
        if (r2 == 0) goto L16
        val r0: Int = r1.label
        val r0: Int = r0 - r3
        r1.label = r0
        goto L1b
        L16:
        val r1: InternalAnalyticsV2$Companion$sendEvent$1 = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2$Companion$sendEvent$1
        r1.<init>(r13, r0)
        L1b:
        val r0: Any = r1.result
        val r2: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r3: Int = r1.label
        r4 = 1
        if (r3 == 0) goto L47
        if (r3 != r4) goto L3f
        val r13: Any = r1.L$4
        val r13: RequestBody = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody) r13
        val r13: Any = r1.L$3
        val r13: DeviceInfo = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo) r13
        val r13: Any = r1.L$2
        val r13: Any = r1.L$1
        val r13: String = (java.lang.String) r13
        val r13: Any = r1.L$0
        val r13: WeakReference = (java.lang.ref.WeakReference) r13
        kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> Le0
        goto Le5
        L3f:
        val r13: IllegalStateException = java.lang.IllegalStateException
        val r14: String = "call to 'resume' before 'invoke' with coroutine"
        r13.<init>(r14)
        throw r13
        L47:
        kotlin.ResultKt.throwOnFailure(r0)
        val r0: Boolean = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$isDebugMode$cp()
        if (r0 == 0) goto L53
        val r13: Unit = kotlin.Unit
        return r13
        L53:
        val r5: DeviceInfo = com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo
        val r7: String = android.os.Build.MANUFACTURER
        val r0: String = "MANUFACTURER"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
        val r8: String = android.os.Build.MODEL
        val r0: String = "MODEL"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
        val r9: String = android.os.Build.VERSION.RELEASE
        val r0: String = "RELEASE"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
        r11 = 0
        val r12: List = kotlin.collections.emptyList()
        val r6: String = ""
        r10 = 0
        r5.<init>(r6, r7, r8, r9, r10, r11, r12)
        val r0: Any = r14.get()
        val r0: Context = (android.content.Context) r0
        if (r0 == 0) goto L9e
        val r3: DeviceInfoUtils = com.lolaspeak.lolaspeak.helpers.DeviceInfoUtils
        r3.<init>(r0)
        val r0: PointF = r3.getScreenSizeInInches()
        val r6: List = r3.getCpuCoresInfo()
        val r3: String = r3.getNetworkType()
        r5.setNetwork(r3)
        val r3: Float = r0.x
        r5.setScreenWidthInch(r3)
        val r0: Float = r0.y
        r5.setScreenHeightInch(r0)
        r5.setCoreFrequencies(r6)
        L9e:
        r9 = r5
        val r5: RequestBody = com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody
        val r8: ApplicationInfo = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getApplicationInfo$cp()
        val r10: UserInfo = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getUserInfo$cp()
        val r11: String = com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.access$getAppSessionId$cp()
        r6 = r15
        r7 = r16
        r5.<init>(r6, r7, r8, r9, r10, r11)
        r0 = r5
        r5 = r9
        val r13: InternalAnalyticsV2$Companion$Service = r13.getService()     // Catch: java.lang.Exception -> Le0
        val r14: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)     // Catch: java.lang.Exception -> Le0
        r1.L$0 = r14     // Catch: java.lang.Exception -> Le0
        val r14: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)     // Catch: java.lang.Exception -> Le0
        r1.L$1 = r14     // Catch: java.lang.Exception -> Le0
        val r14: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)     // Catch: java.lang.Exception -> Le0
        r1.L$2 = r14     // Catch: java.lang.Exception -> Le0
        val r14: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> Le0
        r1.L$3 = r14     // Catch: java.lang.Exception -> Le0
        val r14: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Exception -> Le0
        r1.L$4 = r14     // Catch: java.lang.Exception -> Le0
        r1.label = r4     // Catch: java.lang.Exception -> Le0
        val r13: Any = r13.sendEvent(r0, r1)     // Catch: java.lang.Exception -> Le0
        if (r13 != r2) goto Le5
        return r2
        Le0:
        r0 = move-exception
        r13 = r0
        r13.printStackTrace()
        Le5:
        val r13: Unit = kotlin.Unit
        return r13
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2.Companion.sendEvent(java.lang.ref.WeakReference, java.lang.String, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getHttpClient(): OkHttpClient {
        return (OkHttpClient) InternalAnalyticsV2.httpClient$delegate.getValue()
    }
    fun getRetrofit(): Retrofit {
        val value: Any = InternalAnalyticsV2.retrofit$delegate.getValue()
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)")
        return (Retrofit) value
    }
    fun getService(): Service {
        val value: Any = InternalAnalyticsV2.service$delegate.getValue()
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)")
        return (Service) value
    }
    private var str: String
    private var uuid: String
    private var languageTag: String
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        OkHttpClient httpClient_delegate$lambda$0
        httpClient_delegate$lambda$0 = InternalAnalyticsV2.httpClient_delegate$lambda$0()
        return httpClient_delegate$lambda$0
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        Retrofit retrofit_delegate$lambda$0
        retrofit_delegate$lambda$0 = InternalAnalyticsV2.retrofit_delegate$lambda$0()
        return retrofit_delegate$lambda$0
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        InternalAnalyticsV2.Companion.Service service_delegate$lambda$0
        service_delegate$lambda$0 = InternalAnalyticsV2.service_delegate$lambda$0()
        return service_delegate$lambda$0
    }
}
