package com.lolaspeak.lolaspeak.modules.custompractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiContentDisplayData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "", "image", "", "title", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "started", "", "total", "", "completed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;ZII)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;)V", "getImage", "()Ljava/lang/String;", "getTitle", "getType", "()Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "getStarted", "()Z", "getTotal", "()I", "getCompleted", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AiContentDisplayData {
    private final int completed;
    private final String image;
    private final boolean started;
    private final String title;
    private final int total;
    private final AiContentType type;

    public static /* synthetic */ AiContentDisplayData copy$default(AiContentDisplayData aiContentDisplayData, String str, String str2, AiContentType aiContentType, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiContentDisplayData.image;
        }
        if ((i3 & 2) != 0) {
            str2 = aiContentDisplayData.title;
        }
        if ((i3 & 4) != 0) {
            aiContentType = aiContentDisplayData.type;
        }
        if ((i3 & 8) != 0) {
            z = aiContentDisplayData.started;
        }
        if ((i3 & 16) != 0) {
            i = aiContentDisplayData.total;
        }
        if ((i3 & 32) != 0) {
            i2 = aiContentDisplayData.completed;
        }
        int i4 = i;
        int i5 = i2;
        return aiContentDisplayData.copy(str, str2, aiContentType, z, i4, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final AiContentType getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getStarted() {
        return this.started;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component6, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    public final AiContentDisplayData copy(String image, String title, AiContentType type, boolean started, int total, int completed) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        return new AiContentDisplayData(image, title, type, started, total, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiContentDisplayData)) {
            return false;
        }
        AiContentDisplayData aiContentDisplayData = (AiContentDisplayData) other;
        return Intrinsics.areEqual(this.image, aiContentDisplayData.image) && Intrinsics.areEqual(this.title, aiContentDisplayData.title) && this.type == aiContentDisplayData.type && this.started == aiContentDisplayData.started && this.total == aiContentDisplayData.total && this.completed == aiContentDisplayData.completed;
    }

    public int hashCode() {
        return (((((((((this.image.hashCode() * 31) + this.title.hashCode()) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.started)) * 31) + Integer.hashCode(this.total)) * 31) + Integer.hashCode(this.completed);
    }

    public String toString() {
        return "AiContentDisplayData(image=" + this.image + ", title=" + this.title + ", type=" + this.type + ", started=" + this.started + ", total=" + this.total + ", completed=" + this.completed + ")";
    }

    public AiContentDisplayData(String image, String title, AiContentType type, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        this.image = image;
        this.title = title;
        this.type = type;
        this.started = z;
        this.total = i;
        this.completed = i2;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final AiContentType getType() {
        return this.type;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AiContentDisplayData(String image, String title, AiContentType type) {
        this(image, title, type, false, 0, 0);
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
