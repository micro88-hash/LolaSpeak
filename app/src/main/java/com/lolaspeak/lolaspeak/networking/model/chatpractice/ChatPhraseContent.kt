package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ChatPhraseContent.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BÑ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u001d\u0010:\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\fHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\tHÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jø\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0013HÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R*\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001bR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\t8F¢\u0006\u0006\u001a\u0004\b2\u0010!¨\u0006J"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;", "", "fileSource", "", "coverSource", "textSource", "textLocalized", "audioSource", "listenAndSpeakWords", "", "hiddenWords", "recognitionWords", "", "transcription", "linkingType", "soundsToEvaluate", "alignedText", "Lcom/lolaspeak/lolaspeak/networking/model/common/AlignedTextItem;", "id", "", "preview", "duration", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)V", "getFileSource", "()Ljava/lang/String;", "getCoverSource", "getTextSource", "getTextLocalized", "getAudioSource", "getListenAndSpeakWords", "()Ljava/util/List;", "getHiddenWords", "getRecognitionWords", "()Ljava/util/Map;", "getTranscription", "getLinkingType", "getSoundsToEvaluate", "getAlignedText", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPreview", "getDuration", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getName", "targetSymbols", "getTargetSymbols", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatPhraseContent {

    @SerializedName("aligned_text")
    private final List<AlignedTextItem> alignedText;

    @SerializedName("audio_source")
    private final String audioSource;

    @SerializedName("cover_source")
    private final String coverSource;
    private final Float duration;

    @SerializedName("file_source")
    private final String fileSource;

    @SerializedName("hidden_words")
    private final List<String> hiddenWords;
    private final Integer id;

    @SerializedName("linking_type")
    private final String linkingType;

    @SerializedName("listen_and_speak_words")
    private final List<String> listenAndSpeakWords;
    private final String name;
    private final String preview;

    @SerializedName("recognition_words")
    private final Map<String, List<String>> recognitionWords;

    @SerializedName("sounds_to_evaluate")
    private final List<String> soundsToEvaluate;

    @SerializedName("text_localized")
    private final String textLocalized;

    @SerializedName("text_source")
    private final String textSource;
    private final String transcription;

    public static /* synthetic */ ChatPhraseContent copy$default(ChatPhraseContent chatPhraseContent, String str, String str2, String str3, String str4, String str5, List list, List list2, Map map, String str6, String str7, List list3, List list4, Integer num, String str8, Float f, String str9, int i, Object obj) {
        String str10 = (i & 1) != 0 ? chatPhraseContent.fileSource : str;
        return chatPhraseContent.copy(str10, (i & 2) != 0 ? chatPhraseContent.coverSource : str2, (i & 4) != 0 ? chatPhraseContent.textSource : str3, (i & 8) != 0 ? chatPhraseContent.textLocalized : str4, (i & 16) != 0 ? chatPhraseContent.audioSource : str5, (i & 32) != 0 ? chatPhraseContent.listenAndSpeakWords : list, (i & 64) != 0 ? chatPhraseContent.hiddenWords : list2, (i & 128) != 0 ? chatPhraseContent.recognitionWords : map, (i & 256) != 0 ? chatPhraseContent.transcription : str6, (i & 512) != 0 ? chatPhraseContent.linkingType : str7, (i & 1024) != 0 ? chatPhraseContent.soundsToEvaluate : list3, (i & 2048) != 0 ? chatPhraseContent.alignedText : list4, (i & 4096) != 0 ? chatPhraseContent.id : num, (i & 8192) != 0 ? chatPhraseContent.preview : str8, (i & 16384) != 0 ? chatPhraseContent.duration : f, (i & 32768) != 0 ? chatPhraseContent.name : str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFileSource() {
        return this.fileSource;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLinkingType() {
        return this.linkingType;
    }

    public final List<String> component11() {
        return this.soundsToEvaluate;
    }

    public final List<AlignedTextItem> component12() {
        return this.alignedText;
    }

    /* renamed from: component13, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* renamed from: component14, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component15, reason: from getter */
    public final Float getDuration() {
        return this.duration;
    }

    /* renamed from: component16, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCoverSource() {
        return this.coverSource;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTextSource() {
        return this.textSource;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTextLocalized() {
        return this.textLocalized;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAudioSource() {
        return this.audioSource;
    }

    public final List<String> component6() {
        return this.listenAndSpeakWords;
    }

    public final List<String> component7() {
        return this.hiddenWords;
    }

    public final Map<String, List<String>> component8() {
        return this.recognitionWords;
    }

    /* renamed from: component9, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    public final ChatPhraseContent copy(String fileSource, String coverSource, String textSource, String textLocalized, String audioSource, List<String> listenAndSpeakWords, List<String> hiddenWords, Map<String, ? extends List<String>> recognitionWords, String transcription, String linkingType, List<String> soundsToEvaluate, List<AlignedTextItem> alignedText, Integer id, String preview, Float duration, String name) {
        return new ChatPhraseContent(fileSource, coverSource, textSource, textLocalized, audioSource, listenAndSpeakWords, hiddenWords, recognitionWords, transcription, linkingType, soundsToEvaluate, alignedText, id, preview, duration, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPhraseContent)) {
            return false;
        }
        ChatPhraseContent chatPhraseContent = (ChatPhraseContent) other;
        return Intrinsics.areEqual(this.fileSource, chatPhraseContent.fileSource) && Intrinsics.areEqual(this.coverSource, chatPhraseContent.coverSource) && Intrinsics.areEqual(this.textSource, chatPhraseContent.textSource) && Intrinsics.areEqual(this.textLocalized, chatPhraseContent.textLocalized) && Intrinsics.areEqual(this.audioSource, chatPhraseContent.audioSource) && Intrinsics.areEqual(this.listenAndSpeakWords, chatPhraseContent.listenAndSpeakWords) && Intrinsics.areEqual(this.hiddenWords, chatPhraseContent.hiddenWords) && Intrinsics.areEqual(this.recognitionWords, chatPhraseContent.recognitionWords) && Intrinsics.areEqual(this.transcription, chatPhraseContent.transcription) && Intrinsics.areEqual(this.linkingType, chatPhraseContent.linkingType) && Intrinsics.areEqual(this.soundsToEvaluate, chatPhraseContent.soundsToEvaluate) && Intrinsics.areEqual(this.alignedText, chatPhraseContent.alignedText) && Intrinsics.areEqual(this.id, chatPhraseContent.id) && Intrinsics.areEqual(this.preview, chatPhraseContent.preview) && Intrinsics.areEqual((Object) this.duration, (Object) chatPhraseContent.duration) && Intrinsics.areEqual(this.name, chatPhraseContent.name);
    }

    public int hashCode() {
        String str = this.fileSource;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coverSource;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textSource;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.textLocalized;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.audioSource;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.listenAndSpeakWords;
        int hashCode6 = (hashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.hiddenWords;
        int hashCode7 = (hashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, List<String>> map = this.recognitionWords;
        int hashCode8 = (hashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.transcription;
        int hashCode9 = (hashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.linkingType;
        int hashCode10 = (hashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list3 = this.soundsToEvaluate;
        int hashCode11 = (hashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AlignedTextItem> list4 = this.alignedText;
        int hashCode12 = (hashCode11 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.id;
        int hashCode13 = (hashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.preview;
        int hashCode14 = (hashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f = this.duration;
        int hashCode15 = (hashCode14 + (f == null ? 0 : f.hashCode())) * 31;
        String str9 = this.name;
        return hashCode15 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ChatPhraseContent(fileSource=" + this.fileSource + ", coverSource=" + this.coverSource + ", textSource=" + this.textSource + ", textLocalized=" + this.textLocalized + ", audioSource=" + this.audioSource + ", listenAndSpeakWords=" + this.listenAndSpeakWords + ", hiddenWords=" + this.hiddenWords + ", recognitionWords=" + this.recognitionWords + ", transcription=" + this.transcription + ", linkingType=" + this.linkingType + ", soundsToEvaluate=" + this.soundsToEvaluate + ", alignedText=" + this.alignedText + ", id=" + this.id + ", preview=" + this.preview + ", duration=" + this.duration + ", name=" + this.name + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatPhraseContent(String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2, Map<String, ? extends List<String>> map, String str6, String str7, List<String> list3, List<AlignedTextItem> list4, Integer num, String str8, Float f, String str9) {
        this.fileSource = str;
        this.coverSource = str2;
        this.textSource = str3;
        this.textLocalized = str4;
        this.audioSource = str5;
        this.listenAndSpeakWords = list;
        this.hiddenWords = list2;
        this.recognitionWords = map;
        this.transcription = str6;
        this.linkingType = str7;
        this.soundsToEvaluate = list3;
        this.alignedText = list4;
        this.id = num;
        this.preview = str8;
        this.duration = f;
        this.name = str9;
    }

    public final String getFileSource() {
        return this.fileSource;
    }

    public final String getCoverSource() {
        return this.coverSource;
    }

    public final String getTextSource() {
        return this.textSource;
    }

    public final String getTextLocalized() {
        return this.textLocalized;
    }

    public final String getAudioSource() {
        return this.audioSource;
    }

    public final List<String> getListenAndSpeakWords() {
        return this.listenAndSpeakWords;
    }

    public final List<String> getHiddenWords() {
        return this.hiddenWords;
    }

    public final Map<String, List<String>> getRecognitionWords() {
        return this.recognitionWords;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final String getLinkingType() {
        return this.linkingType;
    }

    public final List<String> getSoundsToEvaluate() {
        return this.soundsToEvaluate;
    }

    public final List<AlignedTextItem> getAlignedText() {
        return this.alignedText;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final Float getDuration() {
        return this.duration;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getTargetSymbols() {
        List<String> list = this.soundsToEvaluate;
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        return arrayList;
    }
}
