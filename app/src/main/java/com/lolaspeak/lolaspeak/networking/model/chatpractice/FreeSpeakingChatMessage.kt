package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import androidx.media3.common.MimeTypes;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatMessage.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b.\b\u0086\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010(J\u0011\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fHÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000fHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fHÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000fHÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010C\u001a\u0004\u0018\u00010\u001bHÆ\u0003Jì\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\t\u0010H\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010+R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010)\u001a\u0004\b1\u0010(R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006I"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;", "", "id", "", "isUserPhrase", "", "audio", "", "video", "preview", "message", "correctedText", "similarity", "", "inserts", "", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Insert;", "deletions", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Deletion;", "replaces", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Replace;", "equals", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Equal;", "recognizedSentenceList", "improvedSentenceList", "quality", "nativeness", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "<init>", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;)V", "getId", "()I", "()Z", "getAudio", "()Ljava/lang/String;", "getVideo", "getPreview", "getMessage", "getCorrectedText", "getSimilarity", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getInserts", "()Ljava/util/List;", "getDeletions", "getReplaces", "getEquals", "getRecognizedSentenceList", "getImprovedSentenceList", "getQuality", "getNativeness", "()Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Float;Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatMessage;", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatMessage {
    private final String audio;

    @SerializedName("corrected_text")
    private final String correctedText;
    private final List<GrammarResult.Deletion> deletions;
    private final List<GrammarResult.Equal> equals;
    private final int id;

    @SerializedName("improved_sentence_list")
    private final List<String> improvedSentenceList;
    private final List<GrammarResult.Insert> inserts;

    @SerializedName("is_user_phrase")
    private final boolean isUserPhrase;
    private final String message;
    private final GrammarResult.Nativeness nativeness;
    private final String preview;
    private final Float quality;

    @SerializedName("recognized_sentence_list")
    private final List<String> recognizedSentenceList;
    private final List<GrammarResult.Replace> replaces;
    private final Float similarity;
    private final String video;

    public static /* synthetic */ FreeSpeakingChatMessage copy$default(FreeSpeakingChatMessage freeSpeakingChatMessage, int i, boolean z, String str, String str2, String str3, String str4, String str5, Float f, List list, List list2, List list3, List list4, List list5, List list6, Float f2, GrammarResult.Nativeness nativeness, int i2, Object obj) {
        int i3 = (i2 & 1) != 0 ? freeSpeakingChatMessage.id : i;
        return freeSpeakingChatMessage.copy(i3, (i2 & 2) != 0 ? freeSpeakingChatMessage.isUserPhrase : z, (i2 & 4) != 0 ? freeSpeakingChatMessage.audio : str, (i2 & 8) != 0 ? freeSpeakingChatMessage.video : str2, (i2 & 16) != 0 ? freeSpeakingChatMessage.preview : str3, (i2 & 32) != 0 ? freeSpeakingChatMessage.message : str4, (i2 & 64) != 0 ? freeSpeakingChatMessage.correctedText : str5, (i2 & 128) != 0 ? freeSpeakingChatMessage.similarity : f, (i2 & 256) != 0 ? freeSpeakingChatMessage.inserts : list, (i2 & 512) != 0 ? freeSpeakingChatMessage.deletions : list2, (i2 & 1024) != 0 ? freeSpeakingChatMessage.replaces : list3, (i2 & 2048) != 0 ? freeSpeakingChatMessage.equals : list4, (i2 & 4096) != 0 ? freeSpeakingChatMessage.recognizedSentenceList : list5, (i2 & 8192) != 0 ? freeSpeakingChatMessage.improvedSentenceList : list6, (i2 & 16384) != 0 ? freeSpeakingChatMessage.quality : f2, (i2 & 32768) != 0 ? freeSpeakingChatMessage.nativeness : nativeness);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final List<GrammarResult.Deletion> component10() {
        return this.deletions;
    }

    public final List<GrammarResult.Replace> component11() {
        return this.replaces;
    }

    public final List<GrammarResult.Equal> component12() {
        return this.equals;
    }

    public final List<String> component13() {
        return this.recognizedSentenceList;
    }

    public final List<String> component14() {
        return this.improvedSentenceList;
    }

    /* renamed from: component15, reason: from getter */
    public final Float getQuality() {
        return this.quality;
    }

    /* renamed from: component16, reason: from getter */
    public final GrammarResult.Nativeness getNativeness() {
        return this.nativeness;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsUserPhrase() {
        return this.isUserPhrase;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAudio() {
        return this.audio;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVideo() {
        return this.video;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCorrectedText() {
        return this.correctedText;
    }

    /* renamed from: component8, reason: from getter */
    public final Float getSimilarity() {
        return this.similarity;
    }

    public final List<GrammarResult.Insert> component9() {
        return this.inserts;
    }

    public final FreeSpeakingChatMessage copy(int id, boolean isUserPhrase, String audio, String video, String preview, String message, String correctedText, Float similarity, List<GrammarResult.Insert> inserts, List<GrammarResult.Deletion> deletions, List<GrammarResult.Replace> replaces, List<GrammarResult.Equal> equals, List<String> recognizedSentenceList, List<String> improvedSentenceList, Float quality, GrammarResult.Nativeness nativeness) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new FreeSpeakingChatMessage(id, isUserPhrase, audio, video, preview, message, correctedText, similarity, inserts, deletions, replaces, equals, recognizedSentenceList, improvedSentenceList, quality, nativeness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatMessage)) {
            return false;
        }
        FreeSpeakingChatMessage freeSpeakingChatMessage = (FreeSpeakingChatMessage) other;
        return this.id == freeSpeakingChatMessage.id && this.isUserPhrase == freeSpeakingChatMessage.isUserPhrase && Intrinsics.areEqual(this.audio, freeSpeakingChatMessage.audio) && Intrinsics.areEqual(this.video, freeSpeakingChatMessage.video) && Intrinsics.areEqual(this.preview, freeSpeakingChatMessage.preview) && Intrinsics.areEqual(this.message, freeSpeakingChatMessage.message) && Intrinsics.areEqual(this.correctedText, freeSpeakingChatMessage.correctedText) && Intrinsics.areEqual((Object) this.similarity, (Object) freeSpeakingChatMessage.similarity) && Intrinsics.areEqual(this.inserts, freeSpeakingChatMessage.inserts) && Intrinsics.areEqual(this.deletions, freeSpeakingChatMessage.deletions) && Intrinsics.areEqual(this.replaces, freeSpeakingChatMessage.replaces) && Intrinsics.areEqual(this.equals, freeSpeakingChatMessage.equals) && Intrinsics.areEqual(this.recognizedSentenceList, freeSpeakingChatMessage.recognizedSentenceList) && Intrinsics.areEqual(this.improvedSentenceList, freeSpeakingChatMessage.improvedSentenceList) && Intrinsics.areEqual((Object) this.quality, (Object) freeSpeakingChatMessage.quality) && Intrinsics.areEqual(this.nativeness, freeSpeakingChatMessage.nativeness);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.isUserPhrase)) * 31;
        String str = this.audio;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.video;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preview;
        int hashCode4 = (((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.message.hashCode()) * 31;
        String str4 = this.correctedText;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.similarity;
        int hashCode6 = (hashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        List<GrammarResult.Insert> list = this.inserts;
        int hashCode7 = (hashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<GrammarResult.Deletion> list2 = this.deletions;
        int hashCode8 = (hashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<GrammarResult.Replace> list3 = this.replaces;
        int hashCode9 = (hashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<GrammarResult.Equal> list4 = this.equals;
        int hashCode10 = (hashCode9 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.recognizedSentenceList;
        int hashCode11 = (hashCode10 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.improvedSentenceList;
        int hashCode12 = (hashCode11 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Float f2 = this.quality;
        int hashCode13 = (hashCode12 + (f2 == null ? 0 : f2.hashCode())) * 31;
        GrammarResult.Nativeness nativeness = this.nativeness;
        return hashCode13 + (nativeness != null ? nativeness.hashCode() : 0);
    }

    public String toString() {
        return "FreeSpeakingChatMessage(id=" + this.id + ", isUserPhrase=" + this.isUserPhrase + ", audio=" + this.audio + ", video=" + this.video + ", preview=" + this.preview + ", message=" + this.message + ", correctedText=" + this.correctedText + ", similarity=" + this.similarity + ", inserts=" + this.inserts + ", deletions=" + this.deletions + ", replaces=" + this.replaces + ", equals=" + this.equals + ", recognizedSentenceList=" + this.recognizedSentenceList + ", improvedSentenceList=" + this.improvedSentenceList + ", quality=" + this.quality + ", nativeness=" + this.nativeness + ")";
    }

    public FreeSpeakingChatMessage(int i, boolean z, String str, String str2, String str3, String message, String str4, Float f, List<GrammarResult.Insert> list, List<GrammarResult.Deletion> list2, List<GrammarResult.Replace> list3, List<GrammarResult.Equal> list4, List<String> list5, List<String> list6, Float f2, GrammarResult.Nativeness nativeness) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.id = i;
        this.isUserPhrase = z;
        this.audio = str;
        this.video = str2;
        this.preview = str3;
        this.message = message;
        this.correctedText = str4;
        this.similarity = f;
        this.inserts = list;
        this.deletions = list2;
        this.replaces = list3;
        this.equals = list4;
        this.recognizedSentenceList = list5;
        this.improvedSentenceList = list6;
        this.quality = f2;
        this.nativeness = nativeness;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean isUserPhrase() {
        return this.isUserPhrase;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getVideo() {
        return this.video;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getCorrectedText() {
        return this.correctedText;
    }

    public final Float getSimilarity() {
        return this.similarity;
    }

    public final List<GrammarResult.Insert> getInserts() {
        return this.inserts;
    }

    public final List<GrammarResult.Deletion> getDeletions() {
        return this.deletions;
    }

    public final List<GrammarResult.Replace> getReplaces() {
        return this.replaces;
    }

    public final List<GrammarResult.Equal> getEquals() {
        return this.equals;
    }

    public final List<String> getRecognizedSentenceList() {
        return this.recognizedSentenceList;
    }

    public final List<String> getImprovedSentenceList() {
        return this.improvedSentenceList;
    }

    public final Float getQuality() {
        return this.quality;
    }

    public final GrammarResult.Nativeness getNativeness() {
        return this.nativeness;
    }
}
