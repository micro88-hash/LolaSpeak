package com.lolaspeak.lolaspeak.modules.chatpractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: NextPhraseItem.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u001b\b\u0086\b\u0018\u0000 J2\u00020\u0001:\u0001JB}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017B)\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u001aJ\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0003J\u000e\u00102\u001a\u0002002\u0006\u00103\u001a\u000200J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\nHÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\t\u0010?\u001a\u00020\u000eHÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0012HÆ\u0003J\t\u0010C\u001a\u00020\u0012HÆ\u0003J\t\u0010D\u001a\u00020\u0015HÂ\u0003J\u009b\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u0010F\u001a\u00020\u00122\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0003HÖ\u0001J\t\u0010I\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010\u001fR\u0011\u00104\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b4\u0010+R\u0011\u00105\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b5\u0010+R\u0011\u00106\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b6\u0010+¨\u0006K"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "", "id", "", "phraseId", "text", "", "translation", "transcription", "targetSymbols", "", "audioSource", "imageSource", "contentType", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "linkingType", "maxMicrophoneDurationMillis", "showFavorites", "", "translationsEnabled", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;Ljava/lang/String;IZZLcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;)V", "chatPhrase", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;ZZLcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;)V", "getId", "()I", "getPhraseId", "getText", "()Ljava/lang/String;", "getTranslation", "getTranscription", "getTargetSymbols", "()Ljava/util/List;", "getAudioSource", "getImageSource", "getContentType", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatPhraseContentType;", "getLinkingType", "getMaxMicrophoneDurationMillis", "getShowFavorites", "()Z", "getTranslationsEnabled", "serviceTargetText", "getServiceTargetText", "calculatePhraseTimeout", "", "phonemesPerSecond", "calculateEndOfSpeechTimeout", "endOfSpeechTimeout", "isSpeechRecognition", "isGuidedSpeaking", "isFreeSpeaking", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NextPhraseItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final NextPhraseItem EMPTY = new NextPhraseItem(0, 0, "", "", "", CollectionsKt.emptyList(), "", "", ChatPhraseContentType.UNDEFINED, "", 0, true, false, ChatDifficulty.BEGINNER);
    private final String audioSource;
    private final ChatPhraseContentType contentType;
    private final ChatDifficulty difficulty;
    private final int id;
    private final String imageSource;
    private final String linkingType;
    private final int maxMicrophoneDurationMillis;
    private final int phraseId;
    private final boolean showFavorites;
    private final List<String> targetSymbols;
    private final String text;
    private final String transcription;
    private final String translation;
    private final boolean translationsEnabled;

    /* compiled from: NextPhraseItem.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatPhraseContentType.values().length];
            try {
                iArr[ChatPhraseContentType.PRONUNCIATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: component14, reason: from getter */
    private final ChatDifficulty getDifficulty() {
        return this.difficulty;
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLinkingType() {
        return this.linkingType;
    }

    /* renamed from: component11, reason: from getter */
    public final int getMaxMicrophoneDurationMillis() {
        return this.maxMicrophoneDurationMillis;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getShowFavorites() {
        return this.showFavorites;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    public final List<String> component6() {
        return this.targetSymbols;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAudioSource() {
        return this.audioSource;
    }

    /* renamed from: component8, reason: from getter */
    public final String getImageSource() {
        return this.imageSource;
    }

    /* renamed from: component9, reason: from getter */
    public final ChatPhraseContentType getContentType() {
        return this.contentType;
    }

    public final NextPhraseItem copy(int id, int phraseId, String text, String translation, String transcription, List<String> targetSymbols, String audioSource, String imageSource, ChatPhraseContentType contentType, String linkingType, int maxMicrophoneDurationMillis, boolean showFavorites, boolean translationsEnabled, ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(linkingType, "linkingType");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        return new NextPhraseItem(id, phraseId, text, translation, transcription, targetSymbols, audioSource, imageSource, contentType, linkingType, maxMicrophoneDurationMillis, showFavorites, translationsEnabled, difficulty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NextPhraseItem)) {
            return false;
        }
        NextPhraseItem nextPhraseItem = (NextPhraseItem) other;
        return this.id == nextPhraseItem.id && this.phraseId == nextPhraseItem.phraseId && Intrinsics.areEqual(this.text, nextPhraseItem.text) && Intrinsics.areEqual(this.translation, nextPhraseItem.translation) && Intrinsics.areEqual(this.transcription, nextPhraseItem.transcription) && Intrinsics.areEqual(this.targetSymbols, nextPhraseItem.targetSymbols) && Intrinsics.areEqual(this.audioSource, nextPhraseItem.audioSource) && Intrinsics.areEqual(this.imageSource, nextPhraseItem.imageSource) && this.contentType == nextPhraseItem.contentType && Intrinsics.areEqual(this.linkingType, nextPhraseItem.linkingType) && this.maxMicrophoneDurationMillis == nextPhraseItem.maxMicrophoneDurationMillis && this.showFavorites == nextPhraseItem.showFavorites && this.translationsEnabled == nextPhraseItem.translationsEnabled && this.difficulty == nextPhraseItem.difficulty;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.phraseId)) * 31) + this.text.hashCode()) * 31) + this.translation.hashCode()) * 31) + this.transcription.hashCode()) * 31) + this.targetSymbols.hashCode()) * 31) + this.audioSource.hashCode()) * 31) + this.imageSource.hashCode()) * 31) + this.contentType.hashCode()) * 31) + this.linkingType.hashCode()) * 31) + Integer.hashCode(this.maxMicrophoneDurationMillis)) * 31) + Boolean.hashCode(this.showFavorites)) * 31) + Boolean.hashCode(this.translationsEnabled)) * 31) + this.difficulty.hashCode();
    }

    public String toString() {
        return "NextPhraseItem(id=" + this.id + ", phraseId=" + this.phraseId + ", text=" + this.text + ", translation=" + this.translation + ", transcription=" + this.transcription + ", targetSymbols=" + this.targetSymbols + ", audioSource=" + this.audioSource + ", imageSource=" + this.imageSource + ", contentType=" + this.contentType + ", linkingType=" + this.linkingType + ", maxMicrophoneDurationMillis=" + this.maxMicrophoneDurationMillis + ", showFavorites=" + this.showFavorites + ", translationsEnabled=" + this.translationsEnabled + ", difficulty=" + this.difficulty + ")";
    }

    public NextPhraseItem(int i, int i2, String text, String translation, String transcription, List<String> targetSymbols, String audioSource, String imageSource, ChatPhraseContentType contentType, String linkingType, int i3, boolean z, boolean z2, ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(linkingType, "linkingType");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        this.id = i;
        this.phraseId = i2;
        this.text = text;
        this.translation = translation;
        this.transcription = transcription;
        this.targetSymbols = targetSymbols;
        this.audioSource = audioSource;
        this.imageSource = imageSource;
        this.contentType = contentType;
        this.linkingType = linkingType;
        this.maxMicrophoneDurationMillis = i3;
        this.showFavorites = z;
        this.translationsEnabled = z2;
        this.difficulty = difficulty;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTranslation() {
        return this.translation;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final List<String> getTargetSymbols() {
        return this.targetSymbols;
    }

    public final String getAudioSource() {
        return this.audioSource;
    }

    public final String getImageSource() {
        return this.imageSource;
    }

    public final ChatPhraseContentType getContentType() {
        return this.contentType;
    }

    public final String getLinkingType() {
        return this.linkingType;
    }

    public final int getMaxMicrophoneDurationMillis() {
        return this.maxMicrophoneDurationMillis;
    }

    public final boolean getShowFavorites() {
        return this.showFavorites;
    }

    public final boolean getTranslationsEnabled() {
        return this.translationsEnabled;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NextPhraseItem(com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase r17, boolean r18, boolean r19, com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty r20) {
        /*
            r16 = this;
            java.lang.String r0 = "chatPhrase"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "difficulty"
            r15 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            int r2 = r1.getId()
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase$Pronunciation r0 = r1.getPronunciation()
            int r3 = r0.getId()
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r0 = r1.getContent()
            java.lang.String r0 = r0.getTextSource()
            java.lang.String r4 = ""
            if (r0 != 0) goto L27
            r0 = r4
        L27:
            if (r18 == 0) goto L33
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r5 = r1.getContent()
            java.lang.String r5 = r5.getTextLocalized()
            if (r5 != 0) goto L34
        L33:
            r5 = r4
        L34:
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r6 = r1.getContent()
            java.lang.String r6 = r6.getTranscription()
            if (r6 == 0) goto L44
            java.lang.String r6 = com.lolaspeak.lolaspeak.extensions.StringExtKt.getCleaned(r6)
            if (r6 != 0) goto L45
        L44:
            r6 = r4
        L45:
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r7 = r1.getContent()
            java.util.List r7 = r7.getTargetSymbols()
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r8 = r1.getContent()
            java.lang.String r8 = r8.getAudioSource()
            if (r8 != 0) goto L58
            r8 = r4
        L58:
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r9 = r1.getContent()
            java.lang.String r9 = r9.getCoverSource()
            if (r9 != 0) goto L63
            r9 = r4
        L63:
            com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType$Companion r10 = com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType.INSTANCE
            java.lang.String r11 = r1.getContentType()
            com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType r10 = r10.parse(r11)
            com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseContent r11 = r1.getContent()
            java.lang.String r11 = r11.getLinkingType()
            if (r11 != 0) goto L78
            r11 = r4
        L78:
            java.lang.Integer r1 = r1.getMaxMicrophoneDurationMillis()
            if (r1 == 0) goto L83
            int r1 = r1.intValue()
            goto L84
        L83:
            r1 = 0
        L84:
            r14 = r18
            r13 = r19
            r4 = r0
            r12 = r1
            r1 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem.<init>(com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhrase, boolean, boolean, com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty):void");
    }

    public final String getServiceTargetText() {
        if (WhenMappings.$EnumSwitchMapping$0[this.contentType.ordinal()] == 1) {
            return this.transcription;
        }
        return this.text;
    }

    public final long calculatePhraseTimeout(int phonemesPerSecond) {
        int i = this.maxMicrophoneDurationMillis;
        return i != 0 ? i : (((long) Math.ceil(getServiceTargetText().length() / phonemesPerSecond)) * 1000) + 2000;
    }

    public final long calculateEndOfSpeechTimeout(long endOfSpeechTimeout) {
        if (isFreeSpeaking() || isGuidedSpeaking()) {
            return 0L;
        }
        return endOfSpeechTimeout;
    }

    public final boolean isSpeechRecognition() {
        return this.contentType == ChatPhraseContentType.SPEECH_RECOGNITION && this.difficulty != ChatDifficulty.GUIDED_SPEAKING;
    }

    public final boolean isGuidedSpeaking() {
        return this.difficulty == ChatDifficulty.GUIDED_SPEAKING;
    }

    public final boolean isFreeSpeaking() {
        return this.contentType == ChatPhraseContentType.FREE_SPEAKING;
    }

    /* compiled from: NextPhraseItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem$Companion;", "", "<init>", "()V", "EMPTY", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "getEMPTY", "()Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "createFreeSpeakingNextPhrase", "maxRecordingDurationMs", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NextPhraseItem getEMPTY() {
            return NextPhraseItem.EMPTY;
        }

        public final NextPhraseItem createFreeSpeakingNextPhrase(int maxRecordingDurationMs) {
            return new NextPhraseItem(Random.INSTANCE.nextInt(Integer.MIN_VALUE, 0), 0, "", "", "", CollectionsKt.emptyList(), "", "", ChatPhraseContentType.FREE_SPEAKING, "", maxRecordingDurationMs, true, false, ChatDifficulty.BEGINNER);
        }
    }
}
