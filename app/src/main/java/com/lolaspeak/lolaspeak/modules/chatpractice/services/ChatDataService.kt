package com.lolaspeak.lolaspeak.modules.chatpractice.services

import com.danikula.videocache.HttpProxyCacheServer
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.PartnerMessageTheme
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput
import io.sentry.SentryReplayEvent
import java.io.File
import java.util.LinkedHashMap
import java.util.List
import java.util.Map
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
class ChatDataService {
    private var k: ,
    private var chatDifficulty: ChatDifficulty
    private val chatId: Int
    private val chatPracticeNetworking: ChatPracticeNetworkingInput
    private val freeSpeakingConfig: FreeSpeakingConfig
    private var freeSpeakingPartnerImage: String
    private var freeSpeakingPartnerVoice: String
    private val isFreeSpeaking: Boolean
    private val isLolaSpeakApp: Boolean
    private val isUserGenerated: Boolean
    private var partnerMessageTheme: PartnerMessageTheme
    private val pronunciationSettings: PronunciationSettings
    private val proxy: HttpProxyCacheServer
    private var showAudioOnly: Boolean
    private val textToSpeechService: TextToSpeechServiceInput
    private var translationsEnabled: Boolean
    private var freeSpeakingHints: String>
    private var freeSpeakingTranslations: String>
    fun getIsLolaSpeakApp(): Boolean {
        return isLolaSpeakApp
    }
    fun setTranslationsEnabled(enabled: Boolean): Unit {
        translationsEnabled = enabled
    }
    fun setChatDifficulty(difficulty: ChatDifficulty): Unit {
        chatDifficulty = difficulty
    }
    fun setShowAudioOnly(showAudioOnly: Boolean): Unit {
        showAudioOnly = showAudioOnly
    }
    override suspend fun getRegularChatStartData(): Any {
        /*
        Method dump skipped, instructions count: 941
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.getRegularChatStartData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun precacheUsersMediaData(r11: List<String>): Any {
        /*
        r10 = this
        val r0: Boolean = r12 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1
        if (r0 == 0) goto L14
        r0 = r12
        val r0: ChatDataService$precacheUsersMediaData$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r12: Int = r0.label
        val r12: Int = r12 - r2
        r0.label = r12
        goto L19
        L14:
        val r0: ChatDataService$precacheUsersMediaData$1 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1
        r0.<init>(r10, r12)
        L19:
        val r12: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 0
        r4 = 1
        if (r2 == 0) goto L49
        if (r2 != r4) goto L41
        val r11: Int = r0.I$1
        val r11: Int = r0.I$0
        val r2: Any = r0.L$4
        val r2: String = (java.lang.String) r2
        val r2: Any = r0.L$3
        val r2: Any = r0.L$2
        val r2: Iterator = (java.util.Iterator) r2
        val r5: Any = r0.L$1
        val r5: Iterable = (java.lang.Iterable) r5
        val r6: Any = r0.L$0
        val r6: List = (java.util.List) r6
        kotlin.ResultKt.throwOnFailure(r12)
        goto La4
        L41:
        val r10: IllegalStateException = java.lang.IllegalStateException
        val r11: String = "call to 'resume' before 'invoke' with coroutine"
        r10.<init>(r11)
        throw r10
        L49:
        kotlin.ResultKt.throwOnFailure(r12)
        r12 = r11
        val r12: Iterable = (java.lang.Iterable) r12
        val r2: Iterator = r12.iterator()
        r5 = r12
        r12 = r3
        L55:
        val r6: Boolean = r2.hasNext()
        if (r6 == 0) goto La7
        val r6: Any = r2.next()
        r7 = r6
        val r7: String = (java.lang.String) r7
        r8 = r7
        val r8: CharSequence = (java.lang.CharSequence) r8
        val r8: Int = r8.length()
        if (r8 <= 0) goto L55
        val r8: HttpProxyCacheServer = r10.proxy
        val r8: Boolean = r8.isCached(r7)
        if (r8 != 0) goto L55
        val r8: ChatDataService$precacheUsersMediaData$2$1 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$2$1
        r9 = 0
        r8.<init>(r10, r7, r9)
        val r8: Function2 = (kotlin.jvm.functions.Function2) r8
        val r9: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
        r0.L$0 = r9
        val r9: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
        r0.L$1 = r9
        r0.L$2 = r2
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
        r0.L$3 = r6
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
        r0.L$4 = r6
        r0.I$0 = r12
        r0.I$1 = r3
        r0.label = r4
        val r6: Any = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r8, r0)
        if (r6 != r1) goto La2
        return r1
        La2:
        r6 = r11
        r11 = r12
        La4:
        r12 = r11
        r11 = r6
        goto L55
        La7:
        val r10: Unit = kotlin.Unit
        return r10
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.precacheUsersMediaData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun setPartnerMessageFields(message: ChatMessageItem, phrase: ChatPhrase): Unit {
        String str
        String str2
        String str3
        String str4
        val i: Int = WhenMappings.$EnumSwitchMapping$0[message.getContentType().ordinal()]
        str = ""
        if (i == 1) {
        val id: Integer = phrase.getContent().getId()
        message.setWatchVideoId(id != null ? id.intValue() : 0)
        val duration: Float = phrase.getContent().getDuration()
        message.setWatchVideoDuration(duration != null ? duration.floatValue() : 0.0f)
        val name: String = phrase.getContent().getName()
        if (name == null) {
        name = ""
        message.setText(name)
        val preview: String = phrase.getContent().getPreview()
        message.setCoverImage(preview != null ? preview : "")
        return
        if (i == 2) {
        val fileSource: String = phrase.getContent().getFileSource()
        message.setCoverImage(fileSource != null ? fileSource : "")
        return
        if (i == 3) {
        val coverSource: String = phrase.getContent().getCoverSource()
        if (coverSource == null) {
        coverSource = ""
        message.setCoverImage(coverSource)
        val fileSource2: String = phrase.getContent().getFileSource()
        if (fileSource2 != null && fileSource2.length() != 0) {
        str = proxy.getProxyUrl(phrase.getContent().getFileSource())
        Intrinsics.checkNotNullExpressionValue(str, "getProxyUrl(...)")
        message.setVideoSource(str)
        return
        val textSource: String = phrase.getContent().getTextSource()
        if (textSource == null) {
        textSource = ""
        message.setText(textSource)
        if (!translationsEnabled || (str2 = phrase.getContent().getTextLocalized()) == null) {
        str2 = ""
        message.setTranslation(str2)
        val audioSource: String = phrase.getContent().getAudioSource()
        if (audioSource == null || audioSource.length() == 0) {
        str3 = ""
        } else {
        str3 = proxy.getProxyUrl(phrase.getContent().getAudioSource())
        Intrinsics.checkNotNullExpressionValue(str3, "getProxyUrl(...)")
        message.setAudioSource(str3)
        val fileSource3: String = phrase.getContent().getFileSource()
        if (fileSource3 == null || fileSource3.length() == 0) {
        str4 = ""
        } else {
        str4 = proxy.getProxyUrl(phrase.getContent().getFileSource())
        Intrinsics.checkNotNullExpressionValue(str4, "getProxyUrl(...)")
        message.setVideoSource(str4)
        val alignedText: List<AlignedTextItem> = phrase.getContent().getAlignedText()
        if (alignedText == null) {
        alignedText = emptyList()
        message.setAlignedTextItems(alignedText)
        val coverSource2: String = phrase.getContent().getCoverSource()
        message.setCoverImage(coverSource2 != null ? coverSource2 : "")
    }
    override suspend fun getFreeSpeakingChatStartData(): Any {
        /*
        Method dump skipped, instructions count: 842
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.getFreeSpeakingChatStartData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun createUserAnswerMessage(nextPhrase: NextPhraseItem, recordedAudioPath: String, recordedVideoPath: String, recordedImagePath: String, recognizedText: String, recognizedIndices: List<WordIndex>, processedRecognitionResult: ProcessedPronunciationResult, grammarResult: GrammarResult, quality: Float): ChatMessageItem {
        return ChatMessageItem(nextPhrase.getId(), nextPhrase.getPhraseId(), true, chatDifficulty, false, null, recordedVideoPath, recordedAudioPath, recordedImagePath, (isFreeSpeaking || chatDifficulty == ChatDifficulty.GUIDED_SPEAKING) ? recognizedText : nextPhrase.getText(), nextPhrase.getText(), nextPhrase.getTranslation(), translationsEnabled, recognizedIndices, processedRecognitionResult, grammarResult, nextPhrase.getContentType(), quality, null, 0, 0.0f, nextPhrase.getShowFavorites(), partnerMessageTheme, 0, null, showAudioOnly, 27000864, null)
    }
    override suspend fun deleteChat(): Any {
        if (isFreeSpeaking) {
        val deleteFreeSpeakingChat: Any = chatPracticeNetworking.deleteFreeSpeakingChat(chatId, isUserGenerated, continuation)
        val deleteFreeSpeakingChat: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteFreeSpeakingChat : Unit
        val deleteChat: Any = chatPracticeNetworking.deleteChat(chatId, chatDifficulty.toString(), continuation)
        val deleteChat: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteChat : Unit
    }
    override suspend fun sendRegularChatProgress(r36: RegularChatProgressRequestParams): Any {
        /*
        Method dump skipped, instructions count: 284
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.sendRegularChatProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendFreeSpeakingProgress(r42: FreeSpeakingChatProgressRequestParams): Any {
        /*
        Method dump skipped, instructions count: 512
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.sendFreeSpeakingProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getCachedFreeSpeakingHint(request: FreeSpeakingHintRequest): String {
        return freeSpeakingHints.get(request)
    }
    override suspend fun cacheFreeSpeakingHint(r5: FreeSpeakingHintRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: ChatDataService$cacheFreeSpeakingHint$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: ChatDataService$cacheFreeSpeakingHint$1 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L37
        if (r2 != r3) goto L2f
        val r4: Any = r0.L$0
        r5 = r4
        val r5: FreeSpeakingHintRequest = (com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest) r5
        kotlin.ResultKt.throwOnFailure(r6)
        goto L49
        L2f:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L37:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: ChatPracticeNetworkingInput = r4.chatPracticeNetworking
        val r4: Boolean = r4.isUserGenerated
        r0.L$0 = r5
        r0.label = r3
        val r6: Any = r6.freeSpeakingHint(r5, r4, r0)
        if (r6 != r1) goto L49
        return r1
        L49:
        val r6: StringResponse = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r6
        if (r6 == 0) goto L62
        val r4: String = r6.getResult()
        val r4: CharSequence = (java.lang.CharSequence) r4
        val r4: Int = r4.length()
        if (r4 <= 0) goto L62
        java.util.Map<com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest, java.lang.String> r4 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.freeSpeakingHints
        val r6: String = r6.getResult()
        r4.put(r5, r6)
        L62:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.cacheFreeSpeakingHint(com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun getCachedFreeSpeakingTranslation(text: String): String {
        return freeSpeakingTranslations.get(text)
    }
    override suspend fun cacheFreeSpeakingTranslation(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: ChatDataService$cacheFreeSpeakingTranslation$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: ChatDataService$cacheFreeSpeakingTranslation$1 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L37
        if (r2 != r3) goto L2f
        val r4: Any = r0.L$0
        r5 = r4
        val r5: String = (java.lang.String) r5
        kotlin.ResultKt.throwOnFailure(r6)
        goto L4c
        L2f:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L37:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: ChatPracticeNetworkingInput = r4.chatPracticeNetworking
        val r6: FreeSpeakingTranslateRequest = com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
        r6.<init>(r5)
        r0.L$0 = r5
        r0.label = r3
        val r6: Any = r4.freeSpeakingTranslate(r6, r0)
        if (r6 != r1) goto L4c
        return r1
        L4c:
        val r6: StringResponse = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r6
        if (r6 == 0) goto L65
        val r4: String = r6.getResult()
        val r4: CharSequence = (java.lang.CharSequence) r4
        val r4: Int = r4.length()
        if (r4 <= 0) goto L65
        java.util.Map<java.lang.String, java.lang.String> r4 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.freeSpeakingTranslations
        val r6: String = r6.getResult()
        r4.put(r5, r6)
        L65:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.cacheFreeSpeakingTranslation(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getTtsAudioFile(str: String): Any {
        return textToSpeechService.getAudioFile(str, freeSpeakingPartnerVoice, continuation)
    }
}
