package com.lolaspeak.lolaspeak.networking.model.practice;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import com.mixpanel.android.util.MPConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: EpisodeData.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0001MB\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0015\u0010\u0019J\u0016\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u000e2\u0006\u00104\u001a\u000205J\u0018\u00106\u001a\u0002072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u0003H\u0016J\b\u00109\u001a\u00020\u0003H\u0016J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eHÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000eHÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000eHÆ\u0003J©\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000eHÆ\u0001J\u0013\u0010H\u001a\u00020\u00072\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020\u0003HÖ\u0001J\t\u0010L\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0018\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0016\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010&\"\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b/\u0010\"R\u0011\u00100\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b1\u0010\"¨\u0006N"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "Landroid/os/Parcelable;", "id", "", "startTime", "end_time", "recognition", "", "position", "subtitlesSource", "", "subtitlesAudio", "wizardID", "hiddenWords", "", "listenAndSpeak", "subtitlesTarget", "pronunciation", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentPronunciationData;", "alignedText", "Lcom/lolaspeak/lolaspeak/networking/model/common/AlignedTextItem;", "<init>", "(IIIZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentPronunciationData;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getId", "()I", "getStartTime", "getEndTime", "getRecognition", "()Z", "getPosition", "getSubtitlesSource", "()Ljava/lang/String;", "getSubtitlesAudio", "getWizardID", "getHiddenWords", "()Ljava/util/List;", "getListenAndSpeak", "getSubtitlesTarget", "getPronunciation", "()Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentPronunciationData;", "getAlignedText", "setAlignedText", "(Ljava/util/List;)V", "listenAndSpeakString", "getListenAndSpeakString", "hiddenWordsString", "getHiddenWordsString", "getHiddenWordsIndexes", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "mode", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeMode;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SegmentData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("aligned_text")
    private List<AlignedTextItem> alignedText;

    @SerializedName("end_time")
    private final int endTime;

    @SerializedName("hidden_words")
    private final List<String> hiddenWords;
    private final int id;

    @SerializedName("listen_and_speak")
    private final List<String> listenAndSpeak;
    private final int position;
    private final SegmentPronunciationData pronunciation;
    private final boolean recognition;

    @SerializedName("start_time")
    private final int startTime;

    @SerializedName("subtitles_audio")
    private final String subtitlesAudio;

    @SerializedName("subtitles_source")
    private final String subtitlesSource;

    @SerializedName("subtitles_target")
    private final String subtitlesTarget;

    @SerializedName("wizard_id")
    private final String wizardID;

    public static /* synthetic */ SegmentData copy$default(SegmentData segmentData, int i, int i2, int i3, boolean z, int i4, String str, String str2, String str3, List list, List list2, String str4, SegmentPronunciationData segmentPronunciationData, List list3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = segmentData.id;
        }
        return segmentData.copy(i, (i5 & 2) != 0 ? segmentData.startTime : i2, (i5 & 4) != 0 ? segmentData.endTime : i3, (i5 & 8) != 0 ? segmentData.recognition : z, (i5 & 16) != 0 ? segmentData.position : i4, (i5 & 32) != 0 ? segmentData.subtitlesSource : str, (i5 & 64) != 0 ? segmentData.subtitlesAudio : str2, (i5 & 128) != 0 ? segmentData.wizardID : str3, (i5 & 256) != 0 ? segmentData.hiddenWords : list, (i5 & 512) != 0 ? segmentData.listenAndSpeak : list2, (i5 & 1024) != 0 ? segmentData.subtitlesTarget : str4, (i5 & 2048) != 0 ? segmentData.pronunciation : segmentPronunciationData, (i5 & 4096) != 0 ? segmentData.alignedText : list3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final List<String> component10() {
        return this.listenAndSpeak;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSubtitlesTarget() {
        return this.subtitlesTarget;
    }

    /* renamed from: component12, reason: from getter */
    public final SegmentPronunciationData getPronunciation() {
        return this.pronunciation;
    }

    public final List<AlignedTextItem> component13() {
        return this.alignedText;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStartTime() {
        return this.startTime;
    }

    /* renamed from: component3, reason: from getter */
    public final int getEndTime() {
        return this.endTime;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getRecognition() {
        return this.recognition;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSubtitlesSource() {
        return this.subtitlesSource;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSubtitlesAudio() {
        return this.subtitlesAudio;
    }

    /* renamed from: component8, reason: from getter */
    public final String getWizardID() {
        return this.wizardID;
    }

    public final List<String> component9() {
        return this.hiddenWords;
    }

    public final SegmentData copy(int id, int startTime, int endTime, boolean recognition, int position, String subtitlesSource, String subtitlesAudio, String wizardID, List<String> hiddenWords, List<String> listenAndSpeak, String subtitlesTarget, SegmentPronunciationData pronunciation, List<AlignedTextItem> alignedText) {
        Intrinsics.checkNotNullParameter(subtitlesSource, "subtitlesSource");
        Intrinsics.checkNotNullParameter(subtitlesTarget, "subtitlesTarget");
        return new SegmentData(id, startTime, endTime, recognition, position, subtitlesSource, subtitlesAudio, wizardID, hiddenWords, listenAndSpeak, subtitlesTarget, pronunciation, alignedText);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentData)) {
            return false;
        }
        SegmentData segmentData = (SegmentData) other;
        return this.id == segmentData.id && this.startTime == segmentData.startTime && this.endTime == segmentData.endTime && this.recognition == segmentData.recognition && this.position == segmentData.position && Intrinsics.areEqual(this.subtitlesSource, segmentData.subtitlesSource) && Intrinsics.areEqual(this.subtitlesAudio, segmentData.subtitlesAudio) && Intrinsics.areEqual(this.wizardID, segmentData.wizardID) && Intrinsics.areEqual(this.hiddenWords, segmentData.hiddenWords) && Intrinsics.areEqual(this.listenAndSpeak, segmentData.listenAndSpeak) && Intrinsics.areEqual(this.subtitlesTarget, segmentData.subtitlesTarget) && Intrinsics.areEqual(this.pronunciation, segmentData.pronunciation) && Intrinsics.areEqual(this.alignedText, segmentData.alignedText);
    }

    public int hashCode() {
        int hashCode = ((((((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.startTime)) * 31) + Integer.hashCode(this.endTime)) * 31) + Boolean.hashCode(this.recognition)) * 31) + Integer.hashCode(this.position)) * 31) + this.subtitlesSource.hashCode()) * 31;
        String str = this.subtitlesAudio;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.wizardID;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.hiddenWords;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.listenAndSpeak;
        int hashCode5 = (((hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.subtitlesTarget.hashCode()) * 31;
        SegmentPronunciationData segmentPronunciationData = this.pronunciation;
        int hashCode6 = (hashCode5 + (segmentPronunciationData == null ? 0 : segmentPronunciationData.hashCode())) * 31;
        List<AlignedTextItem> list3 = this.alignedText;
        return hashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "SegmentData(id=" + this.id + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", recognition=" + this.recognition + ", position=" + this.position + ", subtitlesSource=" + this.subtitlesSource + ", subtitlesAudio=" + this.subtitlesAudio + ", wizardID=" + this.wizardID + ", hiddenWords=" + this.hiddenWords + ", listenAndSpeak=" + this.listenAndSpeak + ", subtitlesTarget=" + this.subtitlesTarget + ", pronunciation=" + this.pronunciation + ", alignedText=" + this.alignedText + ")";
    }

    public SegmentData(int i, int i2, int i3, boolean z, int i4, String subtitlesSource, String str, String str2, List<String> list, List<String> list2, String subtitlesTarget, SegmentPronunciationData segmentPronunciationData, List<AlignedTextItem> list3) {
        Intrinsics.checkNotNullParameter(subtitlesSource, "subtitlesSource");
        Intrinsics.checkNotNullParameter(subtitlesTarget, "subtitlesTarget");
        this.id = i;
        this.startTime = i2;
        this.endTime = i3;
        this.recognition = z;
        this.position = i4;
        this.subtitlesSource = subtitlesSource;
        this.subtitlesAudio = str;
        this.wizardID = str2;
        this.hiddenWords = list;
        this.listenAndSpeak = list2;
        this.subtitlesTarget = subtitlesTarget;
        this.pronunciation = segmentPronunciationData;
        this.alignedText = list3;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final boolean getRecognition() {
        return this.recognition;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getSubtitlesSource() {
        return this.subtitlesSource;
    }

    public final String getSubtitlesAudio() {
        return this.subtitlesAudio;
    }

    public final String getWizardID() {
        return this.wizardID;
    }

    public final List<String> getHiddenWords() {
        return this.hiddenWords;
    }

    public final List<String> getListenAndSpeak() {
        return this.listenAndSpeak;
    }

    public final String getSubtitlesTarget() {
        return this.subtitlesTarget;
    }

    public final SegmentPronunciationData getPronunciation() {
        return this.pronunciation;
    }

    public /* synthetic */ SegmentData(int i, int i2, int i3, boolean z, int i4, String str, String str2, String str3, List list, List list2, String str4, SegmentPronunciationData segmentPronunciationData, List list3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, z, i4, str, str2, str3, list, list2, str4, segmentPronunciationData, (i5 & 4096) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<AlignedTextItem> getAlignedText() {
        return this.alignedText;
    }

    public final void setAlignedText(List<AlignedTextItem> list) {
        this.alignedText = list;
    }

    public final String getListenAndSpeakString() {
        String joinToString$default;
        List<String> list = this.listenAndSpeak;
        return (list == null || (joinToString$default = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)) == null) ? "" : joinToString$default;
    }

    public final String getHiddenWordsString() {
        String joinToString$default;
        List<String> list = this.hiddenWords;
        return (list == null || (joinToString$default = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null)) == null) ? "" : joinToString$default;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SegmentData(android.os.Parcel r19) {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            int r3 = r0.readInt()
            int r4 = r0.readInt()
            int r5 = r0.readInt()
            byte r1 = r0.readByte()
            if (r1 == 0) goto L1b
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            r6 = r1
            int r7 = r0.readInt()
            java.lang.String r1 = r0.readString()
            java.lang.String r2 = ""
            if (r1 != 0) goto L2b
            r8 = r2
            goto L2c
        L2b:
            r8 = r1
        L2c:
            java.lang.String r9 = r0.readString()
            java.lang.String r10 = r0.readString()
            java.util.ArrayList r1 = r0.createStringArrayList()
            r11 = r1
            java.util.List r11 = (java.util.List) r11
            java.util.ArrayList r1 = r0.createStringArrayList()
            r12 = r1
            java.util.List r12 = (java.util.List) r12
            java.lang.String r1 = r0.readString()
            if (r1 != 0) goto L4a
            r13 = r2
            goto L4b
        L4a:
            r13 = r1
        L4b:
            java.lang.Class<com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData> r1 = com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r0.readParcelable(r1)
            r14 = r1
            com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData r14 = (com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData) r14
            r16 = 4096(0x1000, float:5.74E-42)
            r17 = 0
            r15 = 0
            r2 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem$CREATOR r2 = com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem.INSTANCE
            android.os.Parcelable$Creator r2 = (android.os.Parcelable.Creator) r2
            r0.readTypedList(r1, r2)
            r2 = r18
            r2.alignedText = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.practice.SegmentData.<init>(android.os.Parcel):void");
    }

    public final List<WordIndex> getHiddenWordsIndexes(PracticeMode mode) {
        List emptyList;
        int length;
        Intrinsics.checkNotNullParameter(mode, "mode");
        ArrayList arrayList = new ArrayList();
        List<String> list = mode == PracticeMode.LISTEN_SPEAK ? this.listenAndSpeak : this.hiddenWords;
        if (list == null) {
            return null;
        }
        String str = this.subtitlesSource;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> split = new Regex(" ").split(new Regex("’").replace(lowerCase, "'"), 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList = CollectionsKt.emptyList();
        String[] strArr = (String[]) emptyList.toArray(new String[0]);
        for (String str2 : list) {
            int length2 = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length2) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length2), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length2--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            Pattern compile = Pattern.compile("(\\W|^)(" + str2.subSequence(i, length2 + 1).toString() + ")(\\W|$)");
            int length3 = strArr.length;
            int i2 = 0;
            for (int i3 = 0; i3 < length3; i3++) {
                if (compile.matcher(strArr[i3]).matches()) {
                    if (this.subtitlesSource.length() > strArr[i3].length() + i2) {
                        arrayList.add(new WordIndex(i2, strArr[i3].length() + i2 + 1));
                    } else if (this.subtitlesSource.length() == strArr[i3].length() + i2) {
                        arrayList.add(new WordIndex(i2, strArr[i3].length() + i2));
                    }
                }
                if (i3 == 0) {
                    length = strArr[i3].length();
                } else {
                    length = strArr[i3].length() + 1;
                }
                i2 += length;
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.id);
        parcel.writeInt(this.startTime);
        parcel.writeInt(this.endTime);
        parcel.writeByte(this.recognition ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.position);
        parcel.writeString(this.subtitlesSource);
        parcel.writeString(this.subtitlesAudio);
        parcel.writeString(this.wizardID);
        parcel.writeStringList(this.hiddenWords);
        parcel.writeStringList(this.listenAndSpeak);
        parcel.writeString(this.subtitlesTarget);
        parcel.writeParcelable(this.pronunciation, flags);
        parcel.writeTypedList(this.alignedText);
    }

    /* compiled from: EpisodeData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.practice.SegmentData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<SegmentData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SegmentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SegmentData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SegmentData[] newArray(int size) {
            return new SegmentData[size];
        }
    }
}
