package com.lolaspeak.lolaspeak.services.analytics.internal_v2

import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource
import io.sentry.protocol.Device
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface InternalAnalyticsV2Input {

    suspend fun chatClose(str: String, f: Float): Any
    suspend fun chatFinish(str: String, f: Float): Any
    suspend fun chatStart(i: Int, str: String, str2: String, z: Boolean): Any
    suspend fun episodeClose(str: String, f: Float): Any
    suspend fun episodeFinish(str: String, f: Float): Any
    suspend fun episodeStart(i: Int, z: Boolean, str: String, z2: Boolean): Any
    suspend fun faqListOpen(): Any
    suspend fun faqTopicOpen(i: Int): Any
    suspend fun firstLaunch(str: String): Any
    suspend fun firstLaunchEventProblem(z: Boolean, str: String, num: Integer, num2: Integer, f: Float): Any
    suspend fun freeSpeakingChatClose(str: String, f: Float): Any
    suspend fun freeSpeakingChatFinish(str: String, f: Float): Any
    suspend fun freeSpeakingChatStart(i: Int, str: String, z: Boolean): Any
    suspend fun journeySettingsDisabledKind(str: String): Any
    suspend fun journeySettingsSaveDisabledKinds(list: List<String>): Any
    suspend fun languageChange(str: String): Any
    suspend fun levelChange(str: String): Any
    suspend fun onboardingFinished(f: Float, f2: Float, str: String, num: Integer, str2: String, i: Int, z: Boolean, str3: String): Any
    suspend fun paywallClose(str: String, f: Float): Any
    suspend fun paywallLocale(str: String): Any
    suspend fun paywallOpen(str: String, str2: String): Any
    suspend fun practiceRate(practiceRateSource: PracticeRateSource, num: Integer, num2: Integer, str: String): Any
    suspend fun pressInvite(): Any
    suspend fun pronunciationClose(str: String, f: Float, f2: Float): Any
    suspend fun pronunciationFinish(str: String, f: Float): Any
    suspend fun pronunciationStart(num: Integer, num2: Integer, str: String, z: Boolean): Any
    suspend fun signIn(str: String): Any
    suspend fun signInTry(str: String): Any
    suspend fun studyBuddyNewWordsTest(z: Boolean, list: List<StudyBuddyWord>, list2: List<StudyBuddyWordResult>): Any
    suspend fun tipsClose(str: String, f: Float): Any
    suspend fun tipsFinish(str: String): Any
    suspend fun tipsOpen(list: List<Integer>, num: Integer, str: String, z: Boolean): Any
    suspend fun watchVideoClose(str: String, f: Float): Any
    suspend fun watchVideoFinish(str: String): Any
    suspend fun watchVideoStart(i: Int, str: String, z: Boolean): Any
    suspend fun wordAlgoTest(newOldTestVariant: NewOldTestVariant, f: Float): Any
    suspend fun wordsAddToCollection(i: Int, num: Integer): Any
    suspend fun wordsAddToPractice(list: List<Integer>): Any
    suspend fun wordsClose(str: String, f: Float): Any
    suspend fun wordsCreateCollection(i: Int): Any
    suspend fun wordsFinish(str: String, f: Float, list: List<Integer>): Any
    suspend fun wordsStart(wordsStartSource: WordsStartSource, str: String, num: Integer): Any
}
