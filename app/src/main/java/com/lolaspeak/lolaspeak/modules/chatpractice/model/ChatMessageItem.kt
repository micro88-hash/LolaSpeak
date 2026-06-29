package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* compiled from: ChatMessageItem.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\be\b\u0086\b\u0018\u0000 \u0089\u00012\u00020\u0001:\u0002\u0089\u0001B\u0091\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0015\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u001e\u0012\b\b\u0002\u0010#\u001a\u00020\u0006\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\r\u0012\b\b\u0002\u0010(\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*J\t\u0010j\u001a\u00020\u0003HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0006HÆ\u0003J\t\u0010m\u001a\u00020\bHÆ\u0003J\t\u0010n\u001a\u00020\u0006HÆ\u0003J\t\u0010o\u001a\u00020\u000bHÆ\u0003J\t\u0010p\u001a\u00020\rHÆ\u0003J\t\u0010q\u001a\u00020\rHÆ\u0003J\t\u0010r\u001a\u00020\rHÆ\u0003J\t\u0010s\u001a\u00020\rHÆ\u0003J\t\u0010t\u001a\u00020\rHÆ\u0003J\t\u0010u\u001a\u00020\rHÆ\u0003J\t\u0010v\u001a\u00020\u0006HÆ\u0003J\u000f\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\t\u0010z\u001a\u00020\u001cHÆ\u0003J\t\u0010{\u001a\u00020\u001eHÆ\u0003J\u000f\u0010|\u001a\b\u0012\u0004\u0012\u00020 0\u0015HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u001eHÆ\u0003J\t\u0010\u007f\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0006HÆ\u0003J\u009e\u0002\u0010\u0084\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00152\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u001e2\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020\u0006HÆ\u0001J\u0015\u0010\u0085\u0001\u001a\u00020\u00062\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0003HÖ\u0001J\n\u0010\u0088\u0001\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010.R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010.\"\u0004\b2\u00103R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\u001a\u0010\u0010\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00109\"\u0004\bA\u0010;R\u001a\u0010\u0011\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00109\"\u0004\bC\u0010;R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00109\"\u0004\bE\u0010;R\u001a\u0010\u0013\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010.\"\u0004\bG\u00103R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010I\"\u0004\bY\u0010KR\u001a\u0010!\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010,\"\u0004\b[\u0010\\R\u001a\u0010\"\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010W\"\u0004\b^\u0010_R\u0011\u0010#\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b`\u0010.R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u001a\u0010&\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010,\"\u0004\bd\u0010\\R\u0011\u0010'\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\be\u00109R\u001a\u0010(\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010.\"\u0004\bg\u00103R\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\r0\u00158F¢\u0006\u0006\u001a\u0004\bi\u0010I¨\u0006\u008a\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "", "id", "", "phraseId", "isUserPhrase", "", "chatDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "autoplay", "currentState", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "videoSource", "", "audioSource", "coverImage", "text", "guidedSpeakingHintText", "translation", "translationsEnabled", "recognizedIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "pronunciationResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "grammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "contentType", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "quality", "", "alignedTextItems", "Lcom/lolaspeak/lolaspeak/networking/model/common/AlignedTextItem;", "watchVideoId", "watchVideoDuration", "showFavorites", "partnerMessageTheme", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;", "freeSpeakingCompletedTasksCount", "freeSpeakingPartnerImage", "showAudioOnly", "<init>", "(IIZLcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;ZLcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;FLjava/util/List;IFZLcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;ILjava/lang/String;Z)V", "getId", "()I", "getPhraseId", "()Z", "getChatDifficulty", "()Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "getAutoplay", "setAutoplay", "(Z)V", "getCurrentState", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "setCurrentState", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;)V", "getVideoSource", "()Ljava/lang/String;", "setVideoSource", "(Ljava/lang/String;)V", "getAudioSource", "setAudioSource", "getCoverImage", "setCoverImage", "getText", "setText", "getGuidedSpeakingHintText", "setGuidedSpeakingHintText", "getTranslation", "setTranslation", "getTranslationsEnabled", "setTranslationsEnabled", "getRecognizedIndices", "()Ljava/util/List;", "setRecognizedIndices", "(Ljava/util/List;)V", "getPronunciationResult", "()Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "setPronunciationResult", "(Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;)V", "getGrammarResult", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "setGrammarResult", "(Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;)V", "getContentType", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "getQuality", "()F", "getAlignedTextItems", "setAlignedTextItems", "getWatchVideoId", "setWatchVideoId", "(I)V", "getWatchVideoDuration", "setWatchVideoDuration", "(F)V", "getShowFavorites", "getPartnerMessageTheme", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/PartnerMessageTheme;", "getFreeSpeakingCompletedTasksCount", "setFreeSpeakingCompletedTasksCount", "getFreeSpeakingPartnerImage", "getShowAudioOnly", "setShowAudioOnly", "messageWords", "getMessageWords", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatMessageItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<AlignedTextItem> alignedTextItems;
    private String audioSource;
    private boolean autoplay;
    private final ChatDifficulty chatDifficulty;
    private final ChatPhraseContentType contentType;
    private String coverImage;
    private MessageViewState currentState;
    private int freeSpeakingCompletedTasksCount;
    private final String freeSpeakingPartnerImage;
    private GrammarResult grammarResult;
    private String guidedSpeakingHintText;
    private final int id;
    private final boolean isUserPhrase;
    private final PartnerMessageTheme partnerMessageTheme;
    private final int phraseId;
    private ProcessedPronunciationResult pronunciationResult;
    private final float quality;
    private List<WordIndex> recognizedIndices;
    private boolean showAudioOnly;
    private final boolean showFavorites;
    private String text;
    private String translation;
    private boolean translationsEnabled;
    private String videoSource;
    private float watchVideoDuration;
    private int watchVideoId;

    public static /* synthetic */ ChatMessageItem copy$default(ChatMessageItem chatMessageItem, int i, int i2, boolean z, ChatDifficulty chatDifficulty, boolean z2, MessageViewState messageViewState, String str, String str2, String str3, String str4, String str5, String str6, boolean z3, List list, ProcessedPronunciationResult processedPronunciationResult, GrammarResult grammarResult, ChatPhraseContentType chatPhraseContentType, float f, List list2, int i3, float f2, boolean z4, PartnerMessageTheme partnerMessageTheme, int i4, String str7, boolean z5, int i5, Object obj) {
        boolean z6;
        String str8;
        int i6 = (i5 & 1) != 0 ? chatMessageItem.id : i;
        int i7 = (i5 & 2) != 0 ? chatMessageItem.phraseId : i2;
        boolean z7 = (i5 & 4) != 0 ? chatMessageItem.isUserPhrase : z;
        ChatDifficulty chatDifficulty2 = (i5 & 8) != 0 ? chatMessageItem.chatDifficulty : chatDifficulty;
        boolean z8 = (i5 & 16) != 0 ? chatMessageItem.autoplay : z2;
        MessageViewState messageViewState2 = (i5 & 32) != 0 ? chatMessageItem.currentState : messageViewState;
        String str9 = (i5 & 64) != 0 ? chatMessageItem.videoSource : str;
        String str10 = (i5 & 128) != 0 ? chatMessageItem.audioSource : str2;
        String str11 = (i5 & 256) != 0 ? chatMessageItem.coverImage : str3;
        String str12 = (i5 & 512) != 0 ? chatMessageItem.text : str4;
        String str13 = (i5 & 1024) != 0 ? chatMessageItem.guidedSpeakingHintText : str5;
        String str14 = (i5 & 2048) != 0 ? chatMessageItem.translation : str6;
        boolean z9 = (i5 & 4096) != 0 ? chatMessageItem.translationsEnabled : z3;
        List list3 = (i5 & 8192) != 0 ? chatMessageItem.recognizedIndices : list;
        int i8 = i6;
        ProcessedPronunciationResult processedPronunciationResult2 = (i5 & 16384) != 0 ? chatMessageItem.pronunciationResult : processedPronunciationResult;
        GrammarResult grammarResult2 = (i5 & 32768) != 0 ? chatMessageItem.grammarResult : grammarResult;
        ChatPhraseContentType chatPhraseContentType2 = (i5 & 65536) != 0 ? chatMessageItem.contentType : chatPhraseContentType;
        float f3 = (i5 & 131072) != 0 ? chatMessageItem.quality : f;
        List list4 = (i5 & 262144) != 0 ? chatMessageItem.alignedTextItems : list2;
        int i9 = (i5 & 524288) != 0 ? chatMessageItem.watchVideoId : i3;
        float f4 = (i5 & 1048576) != 0 ? chatMessageItem.watchVideoDuration : f2;
        boolean z10 = (i5 & 2097152) != 0 ? chatMessageItem.showFavorites : z4;
        PartnerMessageTheme partnerMessageTheme2 = (i5 & 4194304) != 0 ? chatMessageItem.partnerMessageTheme : partnerMessageTheme;
        int i10 = (i5 & 8388608) != 0 ? chatMessageItem.freeSpeakingCompletedTasksCount : i4;
        String str15 = (i5 & 16777216) != 0 ? chatMessageItem.freeSpeakingPartnerImage : str7;
        if ((i5 & 33554432) != 0) {
            str8 = str15;
            z6 = chatMessageItem.showAudioOnly;
        } else {
            z6 = z5;
            str8 = str15;
        }
        return chatMessageItem.copy(i8, i7, z7, chatDifficulty2, z8, messageViewState2, str9, str10, str11, str12, str13, str14, z9, list3, processedPronunciationResult2, grammarResult2, chatPhraseContentType2, f3, list4, i9, f4, z10, partnerMessageTheme2, i10, str8, z6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component11, reason: from getter */
    public final String getGuidedSpeakingHintText() {
        return this.guidedSpeakingHintText;
    }

    /* renamed from: component12, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    public final List<WordIndex> component14() {
        return this.recognizedIndices;
    }

    /* renamed from: component15, reason: from getter */
    public final ProcessedPronunciationResult getPronunciationResult() {
        return this.pronunciationResult;
    }

    /* renamed from: component16, reason: from getter */
    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }

    /* renamed from: component17, reason: from getter */
    public final ChatPhraseContentType getContentType() {
        return this.contentType;
    }

    /* renamed from: component18, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    public final List<AlignedTextItem> component19() {
        return this.alignedTextItems;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component20, reason: from getter */
    public final int getWatchVideoId() {
        return this.watchVideoId;
    }

    /* renamed from: component21, reason: from getter */
    public final float getWatchVideoDuration() {
        return this.watchVideoDuration;
    }

    /* renamed from: component22, reason: from getter */
    public final boolean getShowFavorites() {
        return this.showFavorites;
    }

    /* renamed from: component23, reason: from getter */
    public final PartnerMessageTheme getPartnerMessageTheme() {
        return this.partnerMessageTheme;
    }

    /* renamed from: component24, reason: from getter */
    public final int getFreeSpeakingCompletedTasksCount() {
        return this.freeSpeakingCompletedTasksCount;
    }

    /* renamed from: component25, reason: from getter */
    public final String getFreeSpeakingPartnerImage() {
        return this.freeSpeakingPartnerImage;
    }

    /* renamed from: component26, reason: from getter */
    public final boolean getShowAudioOnly() {
        return this.showAudioOnly;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsUserPhrase() {
        return this.isUserPhrase;
    }

    /* renamed from: component4, reason: from getter */
    public final ChatDifficulty getChatDifficulty() {
        return this.chatDifficulty;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAutoplay() {
        return this.autoplay;
    }

    /* renamed from: component6, reason: from getter */
    public final MessageViewState getCurrentState() {
        return this.currentState;
    }

    /* renamed from: component7, reason: from getter */
    public final String getVideoSource() {
        return this.videoSource;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAudioSource() {
        return this.audioSource;
    }

    /* renamed from: component9, reason: from getter */
    public final String getCoverImage() {
        return this.coverImage;
    }

    public final ChatMessageItem copy(int id, int phraseId, boolean isUserPhrase, ChatDifficulty chatDifficulty, boolean autoplay, MessageViewState currentState, String videoSource, String audioSource, String coverImage, String text, String guidedSpeakingHintText, String translation, boolean translationsEnabled, List<WordIndex> recognizedIndices, ProcessedPronunciationResult pronunciationResult, GrammarResult grammarResult, ChatPhraseContentType contentType, float quality, List<AlignedTextItem> alignedTextItems, int watchVideoId, float watchVideoDuration, boolean showFavorites, PartnerMessageTheme partnerMessageTheme, int freeSpeakingCompletedTasksCount, String freeSpeakingPartnerImage, boolean showAudioOnly) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(guidedSpeakingHintText, "guidedSpeakingHintText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(recognizedIndices, "recognizedIndices");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(alignedTextItems, "alignedTextItems");
        Intrinsics.checkNotNullParameter(partnerMessageTheme, "partnerMessageTheme");
        Intrinsics.checkNotNullParameter(freeSpeakingPartnerImage, "freeSpeakingPartnerImage");
        return new ChatMessageItem(id, phraseId, isUserPhrase, chatDifficulty, autoplay, currentState, videoSource, audioSource, coverImage, text, guidedSpeakingHintText, translation, translationsEnabled, recognizedIndices, pronunciationResult, grammarResult, contentType, quality, alignedTextItems, watchVideoId, watchVideoDuration, showFavorites, partnerMessageTheme, freeSpeakingCompletedTasksCount, freeSpeakingPartnerImage, showAudioOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessageItem)) {
            return false;
        }
        ChatMessageItem chatMessageItem = (ChatMessageItem) other;
        return this.id == chatMessageItem.id && this.phraseId == chatMessageItem.phraseId && this.isUserPhrase == chatMessageItem.isUserPhrase && this.chatDifficulty == chatMessageItem.chatDifficulty && this.autoplay == chatMessageItem.autoplay && this.currentState == chatMessageItem.currentState && Intrinsics.areEqual(this.videoSource, chatMessageItem.videoSource) && Intrinsics.areEqual(this.audioSource, chatMessageItem.audioSource) && Intrinsics.areEqual(this.coverImage, chatMessageItem.coverImage) && Intrinsics.areEqual(this.text, chatMessageItem.text) && Intrinsics.areEqual(this.guidedSpeakingHintText, chatMessageItem.guidedSpeakingHintText) && Intrinsics.areEqual(this.translation, chatMessageItem.translation) && this.translationsEnabled == chatMessageItem.translationsEnabled && Intrinsics.areEqual(this.recognizedIndices, chatMessageItem.recognizedIndices) && Intrinsics.areEqual(this.pronunciationResult, chatMessageItem.pronunciationResult) && Intrinsics.areEqual(this.grammarResult, chatMessageItem.grammarResult) && this.contentType == chatMessageItem.contentType && Float.compare(this.quality, chatMessageItem.quality) == 0 && Intrinsics.areEqual(this.alignedTextItems, chatMessageItem.alignedTextItems) && this.watchVideoId == chatMessageItem.watchVideoId && Float.compare(this.watchVideoDuration, chatMessageItem.watchVideoDuration) == 0 && this.showFavorites == chatMessageItem.showFavorites && this.partnerMessageTheme == chatMessageItem.partnerMessageTheme && this.freeSpeakingCompletedTasksCount == chatMessageItem.freeSpeakingCompletedTasksCount && Intrinsics.areEqual(this.freeSpeakingPartnerImage, chatMessageItem.freeSpeakingPartnerImage) && this.showAudioOnly == chatMessageItem.showAudioOnly;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.phraseId)) * 31) + Boolean.hashCode(this.isUserPhrase)) * 31) + this.chatDifficulty.hashCode()) * 31) + Boolean.hashCode(this.autoplay)) * 31) + this.currentState.hashCode()) * 31) + this.videoSource.hashCode()) * 31) + this.audioSource.hashCode()) * 31) + this.coverImage.hashCode()) * 31) + this.text.hashCode()) * 31) + this.guidedSpeakingHintText.hashCode()) * 31) + this.translation.hashCode()) * 31) + Boolean.hashCode(this.translationsEnabled)) * 31) + this.recognizedIndices.hashCode()) * 31;
        ProcessedPronunciationResult processedPronunciationResult = this.pronunciationResult;
        int hashCode2 = (hashCode + (processedPronunciationResult == null ? 0 : processedPronunciationResult.hashCode())) * 31;
        GrammarResult grammarResult = this.grammarResult;
        return ((((((((((((((((((((hashCode2 + (grammarResult != null ? grammarResult.hashCode() : 0)) * 31) + this.contentType.hashCode()) * 31) + Float.hashCode(this.quality)) * 31) + this.alignedTextItems.hashCode()) * 31) + Integer.hashCode(this.watchVideoId)) * 31) + Float.hashCode(this.watchVideoDuration)) * 31) + Boolean.hashCode(this.showFavorites)) * 31) + this.partnerMessageTheme.hashCode()) * 31) + Integer.hashCode(this.freeSpeakingCompletedTasksCount)) * 31) + this.freeSpeakingPartnerImage.hashCode()) * 31) + Boolean.hashCode(this.showAudioOnly);
    }

    public String toString() {
        return "ChatMessageItem(id=" + this.id + ", phraseId=" + this.phraseId + ", isUserPhrase=" + this.isUserPhrase + ", chatDifficulty=" + this.chatDifficulty + ", autoplay=" + this.autoplay + ", currentState=" + this.currentState + ", videoSource=" + this.videoSource + ", audioSource=" + this.audioSource + ", coverImage=" + this.coverImage + ", text=" + this.text + ", guidedSpeakingHintText=" + this.guidedSpeakingHintText + ", translation=" + this.translation + ", translationsEnabled=" + this.translationsEnabled + ", recognizedIndices=" + this.recognizedIndices + ", pronunciationResult=" + this.pronunciationResult + ", grammarResult=" + this.grammarResult + ", contentType=" + this.contentType + ", quality=" + this.quality + ", alignedTextItems=" + this.alignedTextItems + ", watchVideoId=" + this.watchVideoId + ", watchVideoDuration=" + this.watchVideoDuration + ", showFavorites=" + this.showFavorites + ", partnerMessageTheme=" + this.partnerMessageTheme + ", freeSpeakingCompletedTasksCount=" + this.freeSpeakingCompletedTasksCount + ", freeSpeakingPartnerImage=" + this.freeSpeakingPartnerImage + ", showAudioOnly=" + this.showAudioOnly + ")";
    }

    public ChatMessageItem(int i, int i2, boolean z, ChatDifficulty chatDifficulty, boolean z2, MessageViewState currentState, String videoSource, String audioSource, String coverImage, String text, String guidedSpeakingHintText, String translation, boolean z3, List<WordIndex> recognizedIndices, ProcessedPronunciationResult processedPronunciationResult, GrammarResult grammarResult, ChatPhraseContentType contentType, float f, List<AlignedTextItem> alignedTextItems, int i3, float f2, boolean z4, PartnerMessageTheme partnerMessageTheme, int i4, String freeSpeakingPartnerImage, boolean z5) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(guidedSpeakingHintText, "guidedSpeakingHintText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(recognizedIndices, "recognizedIndices");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(alignedTextItems, "alignedTextItems");
        Intrinsics.checkNotNullParameter(partnerMessageTheme, "partnerMessageTheme");
        Intrinsics.checkNotNullParameter(freeSpeakingPartnerImage, "freeSpeakingPartnerImage");
        this.id = i;
        this.phraseId = i2;
        this.isUserPhrase = z;
        this.chatDifficulty = chatDifficulty;
        this.autoplay = z2;
        this.currentState = currentState;
        this.videoSource = videoSource;
        this.audioSource = audioSource;
        this.coverImage = coverImage;
        this.text = text;
        this.guidedSpeakingHintText = guidedSpeakingHintText;
        this.translation = translation;
        this.translationsEnabled = z3;
        this.recognizedIndices = recognizedIndices;
        this.pronunciationResult = processedPronunciationResult;
        this.grammarResult = grammarResult;
        this.contentType = contentType;
        this.quality = f;
        this.alignedTextItems = alignedTextItems;
        this.watchVideoId = i3;
        this.watchVideoDuration = f2;
        this.showFavorites = z4;
        this.partnerMessageTheme = partnerMessageTheme;
        this.freeSpeakingCompletedTasksCount = i4;
        this.freeSpeakingPartnerImage = freeSpeakingPartnerImage;
        this.showAudioOnly = z5;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final boolean isUserPhrase() {
        return this.isUserPhrase;
    }

    public final ChatDifficulty getChatDifficulty() {
        return this.chatDifficulty;
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final void setAutoplay(boolean z) {
        this.autoplay = z;
    }

    public /* synthetic */ ChatMessageItem(int i, int i2, boolean z, ChatDifficulty chatDifficulty, boolean z2, MessageViewState messageViewState, String str, String str2, String str3, String str4, String str5, String str6, boolean z3, List list, ProcessedPronunciationResult processedPronunciationResult, GrammarResult grammarResult, ChatPhraseContentType chatPhraseContentType, float f, List list2, int i3, float f2, boolean z4, PartnerMessageTheme partnerMessageTheme, int i4, String str7, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, z, chatDifficulty, (i5 & 16) != 0 ? false : z2, (i5 & 32) != 0 ? MessageViewState.MINIMIZED_VIDEO_PLAYER : messageViewState, (i5 & 64) != 0 ? "" : str, (i5 & 128) != 0 ? "" : str2, (i5 & 256) != 0 ? "" : str3, (i5 & 512) != 0 ? "" : str4, (i5 & 1024) != 0 ? "" : str5, (i5 & 2048) != 0 ? "" : str6, (i5 & 4096) != 0 ? true : z3, (i5 & 8192) != 0 ? CollectionsKt.emptyList() : list, (i5 & 16384) != 0 ? null : processedPronunciationResult, (32768 & i5) != 0 ? null : grammarResult, chatPhraseContentType, (131072 & i5) != 0 ? 0.0f : f, (262144 & i5) != 0 ? CollectionsKt.emptyList() : list2, (524288 & i5) != 0 ? 0 : i3, (1048576 & i5) != 0 ? 0.0f : f2, (2097152 & i5) != 0 ? false : z4, (4194304 & i5) != 0 ? PartnerMessageTheme.DEFAULT : partnerMessageTheme, (8388608 & i5) != 0 ? 0 : i4, (16777216 & i5) != 0 ? "" : str7, (i5 & 33554432) != 0 ? false : z5);
    }

    public final MessageViewState getCurrentState() {
        return this.currentState;
    }

    public final void setCurrentState(MessageViewState messageViewState) {
        Intrinsics.checkNotNullParameter(messageViewState, "<set-?>");
        this.currentState = messageViewState;
    }

    public final String getVideoSource() {
        return this.videoSource;
    }

    public final void setVideoSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoSource = str;
    }

    public final String getAudioSource() {
        return this.audioSource;
    }

    public final void setAudioSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioSource = str;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final void setCoverImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverImage = str;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final String getGuidedSpeakingHintText() {
        return this.guidedSpeakingHintText;
    }

    public final void setGuidedSpeakingHintText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guidedSpeakingHintText = str;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final void setTranslation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.translation = str;
    }

    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    public final void setTranslationsEnabled(boolean z) {
        this.translationsEnabled = z;
    }

    public final List<WordIndex> getRecognizedIndices() {
        return this.recognizedIndices;
    }

    public final void setRecognizedIndices(List<WordIndex> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recognizedIndices = list;
    }

    public final ProcessedPronunciationResult getPronunciationResult() {
        return this.pronunciationResult;
    }

    public final void setPronunciationResult(ProcessedPronunciationResult processedPronunciationResult) {
        this.pronunciationResult = processedPronunciationResult;
    }

    public final GrammarResult getGrammarResult() {
        return this.grammarResult;
    }

    public final void setGrammarResult(GrammarResult grammarResult) {
        this.grammarResult = grammarResult;
    }

    public final ChatPhraseContentType getContentType() {
        return this.contentType;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final List<AlignedTextItem> getAlignedTextItems() {
        return this.alignedTextItems;
    }

    public final void setAlignedTextItems(List<AlignedTextItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.alignedTextItems = list;
    }

    public final int getWatchVideoId() {
        return this.watchVideoId;
    }

    public final void setWatchVideoId(int i) {
        this.watchVideoId = i;
    }

    public final float getWatchVideoDuration() {
        return this.watchVideoDuration;
    }

    public final void setWatchVideoDuration(float f) {
        this.watchVideoDuration = f;
    }

    public final boolean getShowFavorites() {
        return this.showFavorites;
    }

    public final PartnerMessageTheme getPartnerMessageTheme() {
        return this.partnerMessageTheme;
    }

    public final int getFreeSpeakingCompletedTasksCount() {
        return this.freeSpeakingCompletedTasksCount;
    }

    public final void setFreeSpeakingCompletedTasksCount(int i) {
        this.freeSpeakingCompletedTasksCount = i;
    }

    public final String getFreeSpeakingPartnerImage() {
        return this.freeSpeakingPartnerImage;
    }

    public final boolean getShowAudioOnly() {
        return this.showAudioOnly;
    }

    public final void setShowAudioOnly(boolean z) {
        this.showAudioOnly = z;
    }

    public final List<String> getMessageWords() {
        return StringsKt.split$default((CharSequence) this.text, new String[]{" "}, false, 0, 6, (Object) null);
    }

    /* compiled from: ChatMessageItem.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem$Companion;", "", "<init>", "()V", "createNewMessage", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "contentType", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "chatDifficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "translationsEnabled", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ChatMessageItem createNewMessage(ChatPhraseContentType contentType, ChatDifficulty chatDifficulty, boolean translationsEnabled) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
            return new ChatMessageItem(Random.INSTANCE.nextInt(Integer.MIN_VALUE, 0), 0, false, chatDifficulty, false, null, null, null, null, null, null, null, translationsEnabled, null, null, null, contentType, 0.0f, null, 0, 0.0f, false, null, 0, null, false, 67039216, null);
        }
    }
}
