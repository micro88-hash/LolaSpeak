package com.lolaspeak.lolaspeak.networking.model.feedbacks;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.App;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackRequestData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JV\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "", "pack", "", "words", "", "rate", "appVersion", "", "appName", "platform", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPack", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWords", "()Ljava/util/List;", "getRate", "getAppVersion", "()Ljava/lang/String;", "getAppName", "getPlatform", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UnspeakableItemFeedbackRequestData {

    @SerializedName("app_name")
    private final String appName;

    @SerializedName(App.JsonKeys.APP_VERSION)
    private final String appVersion;
    private final Integer pack;
    private final String platform;
    private final Integer rate;
    private final List<Integer> words;

    public static /* synthetic */ UnspeakableItemFeedbackRequestData copy$default(UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData, Integer num, List list, Integer num2, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = unspeakableItemFeedbackRequestData.pack;
        }
        if ((i & 2) != 0) {
            list = unspeakableItemFeedbackRequestData.words;
        }
        if ((i & 4) != 0) {
            num2 = unspeakableItemFeedbackRequestData.rate;
        }
        if ((i & 8) != 0) {
            str = unspeakableItemFeedbackRequestData.appVersion;
        }
        if ((i & 16) != 0) {
            str2 = unspeakableItemFeedbackRequestData.appName;
        }
        if ((i & 32) != 0) {
            str3 = unspeakableItemFeedbackRequestData.platform;
        }
        String str4 = str2;
        String str5 = str3;
        return unspeakableItemFeedbackRequestData.copy(num, list, num2, str, str4, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getPack() {
        return this.pack;
    }

    public final List<Integer> component2() {
        return this.words;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getRate() {
        return this.rate;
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
    public final String getPlatform() {
        return this.platform;
    }

    public final UnspeakableItemFeedbackRequestData copy(Integer pack, List<Integer> words, Integer rate, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new UnspeakableItemFeedbackRequestData(pack, words, rate, appVersion, appName, platform);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnspeakableItemFeedbackRequestData)) {
            return false;
        }
        UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData = (UnspeakableItemFeedbackRequestData) other;
        return Intrinsics.areEqual(this.pack, unspeakableItemFeedbackRequestData.pack) && Intrinsics.areEqual(this.words, unspeakableItemFeedbackRequestData.words) && Intrinsics.areEqual(this.rate, unspeakableItemFeedbackRequestData.rate) && Intrinsics.areEqual(this.appVersion, unspeakableItemFeedbackRequestData.appVersion) && Intrinsics.areEqual(this.appName, unspeakableItemFeedbackRequestData.appName) && Intrinsics.areEqual(this.platform, unspeakableItemFeedbackRequestData.platform);
    }

    public int hashCode() {
        Integer num = this.pack;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.words;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.rate;
        return ((((((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.appVersion.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.platform.hashCode();
    }

    public String toString() {
        return "UnspeakableItemFeedbackRequestData(pack=" + this.pack + ", words=" + this.words + ", rate=" + this.rate + ", appVersion=" + this.appVersion + ", appName=" + this.appName + ", platform=" + this.platform + ")";
    }

    public UnspeakableItemFeedbackRequestData(Integer num, List<Integer> list, Integer num2, String appVersion, String appName, String platform) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.pack = num;
        this.words = list;
        this.rate = num2;
        this.appVersion = appVersion;
        this.appName = appName;
        this.platform = platform;
    }

    public final Integer getPack() {
        return this.pack;
    }

    public final List<Integer> getWords() {
        return this.words;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppName() {
        return this.appName;
    }

    public /* synthetic */ UnspeakableItemFeedbackRequestData(Integer num, List list, Integer num2, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, list, num2, str, str2, (i & 32) != 0 ? "ANDROID" : str3);
    }

    public final String getPlatform() {
        return this.platform;
    }
}
