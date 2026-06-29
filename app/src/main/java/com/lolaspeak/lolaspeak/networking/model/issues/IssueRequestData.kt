package com.lolaspeak.lolaspeak.networking.model.issues;

import androidx.media3.exoplayer.offline.DownloadService;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IssueRequestData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u009c\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\nHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b \u0010\u001bR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u00067"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "", "kindOfIssue", "", "message", "osVersion", "appVersion", "appName", "deviceModel", "contentId", "", "englishLevel", "extendedType", "extendedContent", "wordId", "phraseId", "platform", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getKindOfIssue", "()Ljava/lang/String;", "getMessage", "getOsVersion", "getAppVersion", "getAppName", "getDeviceModel", "getContentId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnglishLevel", "getExtendedType", "getExtendedContent", "getWordId", "getPhraseId", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class IssueRequestData {

    @SerializedName("app_name")
    private final String appName;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    @SerializedName(DownloadService.KEY_CONTENT_ID)
    private final Integer contentId;

    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    private final String deviceModel;

    @SerializedName("english_level")
    private final String englishLevel;

    @SerializedName("extended_content")
    private final String extendedContent;

    @SerializedName("extended_type")
    private final String extendedType;

    @SerializedName("kind_of_issue")
    private final String kindOfIssue;
    private final String message;

    @SerializedName("os_version")
    private final String osVersion;

    @SerializedName("phrase_id")
    private final Integer phraseId;
    private final String platform;

    @SerializedName("word_id")
    private final Integer wordId;

    public static /* synthetic */ IssueRequestData copy$default(IssueRequestData issueRequestData, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, Integer num2, Integer num3, String str10, int i, Object obj) {
        if ((i & 1) != 0) {
            str = issueRequestData.kindOfIssue;
        }
        return issueRequestData.copy(str, (i & 2) != 0 ? issueRequestData.message : str2, (i & 4) != 0 ? issueRequestData.osVersion : str3, (i & 8) != 0 ? issueRequestData.appVersion : str4, (i & 16) != 0 ? issueRequestData.appName : str5, (i & 32) != 0 ? issueRequestData.deviceModel : str6, (i & 64) != 0 ? issueRequestData.contentId : num, (i & 128) != 0 ? issueRequestData.englishLevel : str7, (i & 256) != 0 ? issueRequestData.extendedType : str8, (i & 512) != 0 ? issueRequestData.extendedContent : str9, (i & 1024) != 0 ? issueRequestData.wordId : num2, (i & 2048) != 0 ? issueRequestData.phraseId : num3, (i & 4096) != 0 ? issueRequestData.platform : str10);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKindOfIssue() {
        return this.kindOfIssue;
    }

    /* renamed from: component10, reason: from getter */
    public final String getExtendedContent() {
        return this.extendedContent;
    }

    /* renamed from: component11, reason: from getter */
    public final Integer getWordId() {
        return this.wordId;
    }

    /* renamed from: component12, reason: from getter */
    public final Integer getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component13, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getContentId() {
        return this.contentId;
    }

    /* renamed from: component8, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component9, reason: from getter */
    public final String getExtendedType() {
        return this.extendedType;
    }

    public final IssueRequestData copy(String kindOfIssue, String message, String osVersion, String appVersion, String appName, String deviceModel, Integer contentId, String englishLevel, String extendedType, String extendedContent, Integer wordId, Integer phraseId, String platform) {
        Intrinsics.checkNotNullParameter(kindOfIssue, "kindOfIssue");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new IssueRequestData(kindOfIssue, message, osVersion, appVersion, appName, deviceModel, contentId, englishLevel, extendedType, extendedContent, wordId, phraseId, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IssueRequestData)) {
            return false;
        }
        IssueRequestData issueRequestData = (IssueRequestData) other;
        return Intrinsics.areEqual(this.kindOfIssue, issueRequestData.kindOfIssue) && Intrinsics.areEqual(this.message, issueRequestData.message) && Intrinsics.areEqual(this.osVersion, issueRequestData.osVersion) && Intrinsics.areEqual(this.appVersion, issueRequestData.appVersion) && Intrinsics.areEqual(this.appName, issueRequestData.appName) && Intrinsics.areEqual(this.deviceModel, issueRequestData.deviceModel) && Intrinsics.areEqual(this.contentId, issueRequestData.contentId) && Intrinsics.areEqual(this.englishLevel, issueRequestData.englishLevel) && Intrinsics.areEqual(this.extendedType, issueRequestData.extendedType) && Intrinsics.areEqual(this.extendedContent, issueRequestData.extendedContent) && Intrinsics.areEqual(this.wordId, issueRequestData.wordId) && Intrinsics.areEqual(this.phraseId, issueRequestData.phraseId) && Intrinsics.areEqual(this.platform, issueRequestData.platform);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.kindOfIssue.hashCode() * 31) + this.message.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.deviceModel.hashCode()) * 31;
        Integer num = this.contentId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.englishLevel;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.extendedType;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extendedContent;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.wordId;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.phraseId;
        return ((hashCode6 + (num3 != null ? num3.hashCode() : 0)) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "IssueRequestData(kindOfIssue=" + this.kindOfIssue + ", message=" + this.message + ", osVersion=" + this.osVersion + ", appVersion=" + this.appVersion + ", appName=" + this.appName + ", deviceModel=" + this.deviceModel + ", contentId=" + this.contentId + ", englishLevel=" + this.englishLevel + ", extendedType=" + this.extendedType + ", extendedContent=" + this.extendedContent + ", wordId=" + this.wordId + ", phraseId=" + this.phraseId + ", platform=" + this.platform + ")";
    }

    public IssueRequestData(String kindOfIssue, String message, String osVersion, String appVersion, String appName, String deviceModel, Integer num, String str, String str2, String str3, Integer num2, Integer num3, String platform) {
        Intrinsics.checkNotNullParameter(kindOfIssue, "kindOfIssue");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.kindOfIssue = kindOfIssue;
        this.message = message;
        this.osVersion = osVersion;
        this.appVersion = appVersion;
        this.appName = appName;
        this.deviceModel = deviceModel;
        this.contentId = num;
        this.englishLevel = str;
        this.extendedType = str2;
        this.extendedContent = str3;
        this.wordId = num2;
        this.phraseId = num3;
        this.platform = platform;
    }

    public final String getKindOfIssue() {
        return this.kindOfIssue;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getOsVersion() {
        return this.osVersion;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final Integer getContentId() {
        return this.contentId;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final String getExtendedType() {
        return this.extendedType;
    }

    public final String getExtendedContent() {
        return this.extendedContent;
    }

    public final Integer getWordId() {
        return this.wordId;
    }

    public final Integer getPhraseId() {
        return this.phraseId;
    }

    public /* synthetic */ IssueRequestData(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, Integer num2, Integer num3, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : str8, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : num2, (i & 2048) != 0 ? null : num3, (i & 4096) != 0 ? "ANDROID" : str10);
    }

    public final String getPlatform() {
        return this.platform;
    }
}
