package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.App;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JZ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;", "", "chatId", "", "text", "", "rate", "englishLevel", "appVersion", "appName", "platform", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChatId", "()I", "getText", "()Ljava/lang/String;", "getRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEnglishLevel", "getAppVersion", "getAppName", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatFeedbackRequestData {

    @SerializedName("app_name")
    private final String appName;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;

    @SerializedName("chat")
    private final int chatId;

    @SerializedName("english_level")
    private final String englishLevel;
    private final String platform;
    private final Integer rate;
    private final String text;

    public static /* synthetic */ ChatFeedbackRequestData copy$default(ChatFeedbackRequestData chatFeedbackRequestData, int i, String str, Integer num, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatFeedbackRequestData.chatId;
        }
        if ((i2 & 2) != 0) {
            str = chatFeedbackRequestData.text;
        }
        if ((i2 & 4) != 0) {
            num = chatFeedbackRequestData.rate;
        }
        if ((i2 & 8) != 0) {
            str2 = chatFeedbackRequestData.englishLevel;
        }
        if ((i2 & 16) != 0) {
            str3 = chatFeedbackRequestData.appVersion;
        }
        if ((i2 & 32) != 0) {
            str4 = chatFeedbackRequestData.appName;
        }
        if ((i2 & 64) != 0) {
            str5 = chatFeedbackRequestData.platform;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        Integer num2 = num;
        return chatFeedbackRequestData.copy(i, str, num2, str2, str8, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final int getChatId() {
        return this.chatId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getRate() {
        return this.rate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    public final ChatFeedbackRequestData copy(int chatId, String text, Integer rate, String englishLevel, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new ChatFeedbackRequestData(chatId, text, rate, englishLevel, appVersion, appName, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatFeedbackRequestData)) {
            return false;
        }
        ChatFeedbackRequestData chatFeedbackRequestData = (ChatFeedbackRequestData) other;
        return this.chatId == chatFeedbackRequestData.chatId && Intrinsics.areEqual(this.text, chatFeedbackRequestData.text) && Intrinsics.areEqual(this.rate, chatFeedbackRequestData.rate) && Intrinsics.areEqual(this.englishLevel, chatFeedbackRequestData.englishLevel) && Intrinsics.areEqual(this.appVersion, chatFeedbackRequestData.appVersion) && Intrinsics.areEqual(this.appName, chatFeedbackRequestData.appName) && Intrinsics.areEqual(this.platform, chatFeedbackRequestData.platform);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.chatId) * 31;
        String str = this.text;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.rate;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.englishLevel;
        return ((((((hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.appVersion.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "ChatFeedbackRequestData(chatId=" + this.chatId + ", text=" + this.text + ", rate=" + this.rate + ", englishLevel=" + this.englishLevel + ", appVersion=" + this.appVersion + ", appName=" + this.appName + ", platform=" + this.platform + ")";
    }

    public ChatFeedbackRequestData(int i, String str, Integer num, String str2, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.chatId = i;
        this.text = str;
        this.rate = num;
        this.englishLevel = str2;
        this.appVersion = appVersion;
        this.appName = appName;
        this.platform = platform;
    }

    public final int getChatId() {
        return this.chatId;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final String getEnglishLevel() {
        return this.englishLevel;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppName() {
        return this.appName;
    }

    public /* synthetic */ ChatFeedbackRequestData(int i, String str, Integer num, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, num, str2, str3, str4, (i2 & 64) != 0 ? "ANDROID" : str5);
    }

    public final String getPlatform() {
        return this.platform;
    }
}
