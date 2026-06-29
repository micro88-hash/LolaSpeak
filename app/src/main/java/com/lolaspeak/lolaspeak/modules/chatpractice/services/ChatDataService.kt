package com.lolaspeak.lolaspeak.modules.chatpractice.services;

import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.PartnerMessageTheme;
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput;
import io.sentry.SentryReplayEvent;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatDataService.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 W2\u00020\u0001:\u0001WB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\rJ\u000e\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\rJ\u0010\u0010&\u001a\u0004\u0018\u00010'H\u0086@¢\u0006\u0002\u0010(J\u001c\u0010)\u001a\u00020!2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0+H\u0082@¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002J\u0010\u00102\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u0010(JV\u00104\u001a\u00020/2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u001a2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0+2\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020BJ\u000e\u0010C\u001a\u00020!H\u0086@¢\u0006\u0002\u0010(J\u0018\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020GH\u0086@¢\u0006\u0002\u0010HJ\u0018\u0010I\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020JH\u0086@¢\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u0004\u0018\u00010\u001a2\u0006\u0010M\u001a\u00020NJ\u0016\u0010O\u001a\u00020!2\u0006\u0010M\u001a\u00020NH\u0086@¢\u0006\u0002\u0010PJ\u0010\u0010Q\u001a\u0004\u0018\u00010\u001a2\u0006\u0010R\u001a\u00020\u001aJ\u0016\u0010S\u001a\u00020!2\u0006\u0010R\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010TJ\u0018\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010R\u001a\u00020\u001aH\u0086@¢\u0006\u0002\u0010TR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006X"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/services/ChatDataService;", "", "chatPracticeNetworking", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/networking/ChatPracticeNetworkingInput;", "textToSpeechService", "Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "freeSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/FreeSpeakingConfig;", "isLolaSpeakApp", "", "chatDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "isFreeSpeaking", "isUserGenerated", "chatId", "", "showAudioOnly", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/networking/ChatPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;Lcom/danikula/videocache/HttpProxyCacheServer;Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/FreeSpeakingConfig;ZLcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;ZZIZ)V", "partnerMessageTheme", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;", "freeSpeakingPartnerImage", "", "freeSpeakingPartnerVoice", "translationsEnabled", "showFavorites", "getShowFavorites", "()Z", "setTranslationsEnabled", "", "enabled", "setChatDifficulty", "difficulty", "setShowAudioOnly", "getRegularChatStartData", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatStartData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "precacheUsersMediaData", "urls", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPartnerMessageFields", "message", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "phrase", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "getFreeSpeakingChatStartData", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatStartData;", "createUserAnswerMessage", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "recordedAudioPath", "recordedVideoPath", "recordedImagePath", "recognizedText", "recognizedIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "processedRecognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "grammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "quality", "", "deleteChat", "sendRegularChatProgress", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatProgressResponse;", "progressParams", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendFreeSpeakingProgress", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatProgressRequestParams;", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatProgressRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedFreeSpeakingHint", "request", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "cacheFreeSpeakingHint", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedFreeSpeakingTranslation", "text", "cacheFreeSpeakingTranslation", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTtsAudioFile", "Ljava/io/File;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatDataService {
    private static final String FREE_SPEAKING_PARTNER_NAME = "Free Speaking";
    private ChatDifficulty chatDifficulty;
    private final int chatId;
    private final ChatPracticeNetworkingInput chatPracticeNetworking;
    private final FreeSpeakingConfig freeSpeakingConfig;
    private String freeSpeakingPartnerImage;
    private String freeSpeakingPartnerVoice;
    private final boolean isFreeSpeaking;
    private final boolean isLolaSpeakApp;
    private final boolean isUserGenerated;
    private PartnerMessageTheme partnerMessageTheme;
    private final PronunciationSettings pronunciationSettings;
    private final HttpProxyCacheServer proxy;
    private boolean showAudioOnly;
    private final TextToSpeechServiceInput textToSpeechService;
    private boolean translationsEnabled;
    private static final Map<FreeSpeakingHintRequest, String> freeSpeakingHints = new LinkedHashMap();
    private static final Map<String, String> freeSpeakingTranslations = new LinkedHashMap();

    /* compiled from: ChatDataService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatPhraseContentType.values().length];
            try {
                iArr[ChatPhraseContentType.WATCH_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatPhraseContentType.PICTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatPhraseContentType.VIDEO_LOOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ChatDataService(ChatPracticeNetworkingInput chatPracticeNetworking, TextToSpeechServiceInput textToSpeechService, HttpProxyCacheServer proxy, PronunciationSettings pronunciationSettings, FreeSpeakingConfig freeSpeakingConfig, boolean z, ChatDifficulty chatDifficulty, boolean z2, boolean z3, int i, boolean z4) {
        Intrinsics.checkNotNullParameter(chatPracticeNetworking, "chatPracticeNetworking");
        Intrinsics.checkNotNullParameter(textToSpeechService, "textToSpeechService");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(pronunciationSettings, "pronunciationSettings");
        Intrinsics.checkNotNullParameter(freeSpeakingConfig, "freeSpeakingConfig");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        this.chatPracticeNetworking = chatPracticeNetworking;
        this.textToSpeechService = textToSpeechService;
        this.proxy = proxy;
        this.pronunciationSettings = pronunciationSettings;
        this.freeSpeakingConfig = freeSpeakingConfig;
        this.isLolaSpeakApp = z;
        this.chatDifficulty = chatDifficulty;
        this.isFreeSpeaking = z2;
        this.isUserGenerated = z3;
        this.chatId = i;
        this.showAudioOnly = z4;
        this.partnerMessageTheme = PartnerMessageTheme.DEFAULT;
        this.freeSpeakingPartnerImage = "";
        this.freeSpeakingPartnerVoice = "";
        this.translationsEnabled = true;
    }

    /* renamed from: getShowFavorites, reason: from getter */
    private final boolean getIsLolaSpeakApp() {
        return this.isLolaSpeakApp;
    }

    public final void setTranslationsEnabled(boolean enabled) {
        this.translationsEnabled = enabled;
    }

    public final void setChatDifficulty(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        this.chatDifficulty = difficulty;
    }

    public final void setShowAudioOnly(boolean showAudioOnly) {
        this.showAudioOnly = showAudioOnly;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x005e, code lost:
    
        if (r1 == r3) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0278, code lost:
    
        if (r5 == null) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getRegularChatStartData(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatStartData> r39) {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.getRegularChatStartData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a2 -> B:10:0x00a4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object precacheUsersMediaData(java.util.List<java.lang.String> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1
            if (r0 == 0) goto L14
            r0 = r12
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1 r0 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$1
            r0.<init>(r10, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 != r4) goto L41
            int r11 = r0.I$1
            int r11 = r0.I$0
            java.lang.Object r2 = r0.L$4
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r0.L$3
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$1
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r12)
            goto La4
        L41:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L49:
            kotlin.ResultKt.throwOnFailure(r12)
            r12 = r11
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r2 = r12.iterator()
            r5 = r12
            r12 = r3
        L55:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto La7
            java.lang.Object r6 = r2.next()
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            r8 = r7
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            int r8 = r8.length()
            if (r8 <= 0) goto L55
            com.danikula.videocache.HttpProxyCacheServer r8 = r10.proxy
            boolean r8 = r8.isCached(r7)
            if (r8 != 0) goto L55
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$2$1 r8 = new com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$precacheUsersMediaData$2$1
            r9 = 0
            r8.<init>(r10, r7, r9)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r9
            r0.L$2 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$3 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$4 = r6
            r0.I$0 = r12
            r0.I$1 = r3
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r8, r0)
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
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.precacheUsersMediaData(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setPartnerMessageFields(ChatMessageItem message, ChatPhrase phrase) {
        String str;
        String str2;
        String str3;
        String str4;
        int i = WhenMappings.$EnumSwitchMapping$0[message.getContentType().ordinal()];
        str = "";
        if (i == 1) {
            Integer id = phrase.getContent().getId();
            message.setWatchVideoId(id != null ? id.intValue() : 0);
            Float duration = phrase.getContent().getDuration();
            message.setWatchVideoDuration(duration != null ? duration.floatValue() : 0.0f);
            String name = phrase.getContent().getName();
            if (name == null) {
                name = "";
            }
            message.setText(name);
            String preview = phrase.getContent().getPreview();
            message.setCoverImage(preview != null ? preview : "");
            return;
        }
        if (i == 2) {
            String fileSource = phrase.getContent().getFileSource();
            message.setCoverImage(fileSource != null ? fileSource : "");
            return;
        }
        if (i == 3) {
            String coverSource = phrase.getContent().getCoverSource();
            if (coverSource == null) {
                coverSource = "";
            }
            message.setCoverImage(coverSource);
            String fileSource2 = phrase.getContent().getFileSource();
            if (fileSource2 != null && fileSource2.length() != 0) {
                str = this.proxy.getProxyUrl(phrase.getContent().getFileSource());
                Intrinsics.checkNotNullExpressionValue(str, "getProxyUrl(...)");
            }
            message.setVideoSource(str);
            return;
        }
        String textSource = phrase.getContent().getTextSource();
        if (textSource == null) {
            textSource = "";
        }
        message.setText(textSource);
        if (!this.translationsEnabled || (str2 = phrase.getContent().getTextLocalized()) == null) {
            str2 = "";
        }
        message.setTranslation(str2);
        String audioSource = phrase.getContent().getAudioSource();
        if (audioSource == null || audioSource.length() == 0) {
            str3 = "";
        } else {
            str3 = this.proxy.getProxyUrl(phrase.getContent().getAudioSource());
            Intrinsics.checkNotNullExpressionValue(str3, "getProxyUrl(...)");
        }
        message.setAudioSource(str3);
        String fileSource3 = phrase.getContent().getFileSource();
        if (fileSource3 == null || fileSource3.length() == 0) {
            str4 = "";
        } else {
            str4 = this.proxy.getProxyUrl(phrase.getContent().getFileSource());
            Intrinsics.checkNotNullExpressionValue(str4, "getProxyUrl(...)");
        }
        message.setVideoSource(str4);
        List<AlignedTextItem> alignedText = phrase.getContent().getAlignedText();
        if (alignedText == null) {
            alignedText = CollectionsKt.emptyList();
        }
        message.setAlignedTextItems(alignedText);
        String coverSource2 = phrase.getContent().getCoverSource();
        message.setCoverImage(coverSource2 != null ? coverSource2 : "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0076, code lost:
    
        if (r1 == r3) goto L115;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0348 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r43v0, types: [com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFreeSpeakingChatStartData(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatStartData> r44) {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.getFreeSpeakingChatStartData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ChatMessageItem createUserAnswerMessage(NextPhraseItem nextPhrase, String recordedAudioPath, String recordedVideoPath, String recordedImagePath, String recognizedText, List<WordIndex> recognizedIndices, ProcessedPronunciationResult processedRecognitionResult, GrammarResult grammarResult, float quality) {
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        Intrinsics.checkNotNullParameter(recordedAudioPath, "recordedAudioPath");
        Intrinsics.checkNotNullParameter(recordedVideoPath, "recordedVideoPath");
        Intrinsics.checkNotNullParameter(recordedImagePath, "recordedImagePath");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(recognizedIndices, "recognizedIndices");
        Intrinsics.checkNotNullParameter(processedRecognitionResult, "processedRecognitionResult");
        return new ChatMessageItem(nextPhrase.getId(), nextPhrase.getPhraseId(), true, this.chatDifficulty, false, null, recordedVideoPath, recordedAudioPath, recordedImagePath, (this.isFreeSpeaking || this.chatDifficulty == ChatDifficulty.GUIDED_SPEAKING) ? recognizedText : nextPhrase.getText(), nextPhrase.getText(), nextPhrase.getTranslation(), this.translationsEnabled, recognizedIndices, processedRecognitionResult, grammarResult, nextPhrase.getContentType(), quality, null, 0, 0.0f, nextPhrase.getShowFavorites(), this.partnerMessageTheme, 0, null, this.showAudioOnly, 27000864, null);
    }

    public final Object deleteChat(Continuation<? super Unit> continuation) {
        if (this.isFreeSpeaking) {
            Object deleteFreeSpeakingChat = this.chatPracticeNetworking.deleteFreeSpeakingChat(this.chatId, this.isUserGenerated, continuation);
            return deleteFreeSpeakingChat == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteFreeSpeakingChat : Unit.INSTANCE;
        }
        Object deleteChat = this.chatPracticeNetworking.deleteChat(this.chatId, this.chatDifficulty.toString(), continuation);
        return deleteChat == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteChat : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendRegularChatProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams r36, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatProgressResponse> r37) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.sendRegularChatProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x006a, code lost:
    
        if (r1 == r3) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r41v0, types: [com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sendFreeSpeakingProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams r42, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatProgressResponse> r43) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.sendFreeSpeakingProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getCachedFreeSpeakingHint(FreeSpeakingHintRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return freeSpeakingHints.get(request);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cacheFreeSpeakingHint(com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1 r0 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingHint$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest r5 = (com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L49
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput r6 = r4.chatPracticeNetworking
            boolean r4 = r4.isUserGenerated
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.freeSpeakingHint(r5, r4, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            com.lolaspeak.lolaspeak.networking.model.common.StringResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r6
            if (r6 == 0) goto L62
            java.lang.String r4 = r6.getResult()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L62
            java.util.Map<com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest, java.lang.String> r4 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.freeSpeakingHints
            java.lang.String r6 = r6.getResult()
            r4.put(r5, r6)
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.cacheFreeSpeakingHint(com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getCachedFreeSpeakingTranslation(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return freeSpeakingTranslations.get(text);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object cacheFreeSpeakingTranslation(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1 r0 = (com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService$cacheFreeSpeakingTranslation$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput r4 = r4.chatPracticeNetworking
            com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest r6 = new com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest
            r6.<init>(r5)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.freeSpeakingTranslate(r6, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            com.lolaspeak.lolaspeak.networking.model.common.StringResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r6
            if (r6 == 0) goto L65
            java.lang.String r4 = r6.getResult()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L65
            java.util.Map<java.lang.String, java.lang.String> r4 = com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.freeSpeakingTranslations
            java.lang.String r6 = r6.getResult()
            r4.put(r5, r6)
        L65:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService.cacheFreeSpeakingTranslation(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getTtsAudioFile(String str, Continuation<? super File> continuation) {
        return this.textToSpeechService.getAudioFile(str, this.freeSpeakingPartnerVoice, continuation);
    }
}
