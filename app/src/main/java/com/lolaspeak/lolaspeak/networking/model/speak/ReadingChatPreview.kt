package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatPreview.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreview;", "", "id", "", "title", "", "cover", "preview", "previewFirstFrame", "progress", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/ReadingChatPreviewProgress;", "available", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getCover", "getPreview", "getPreviewFirstFrame", "getProgress", "()Ljava/util/List;", "getAvailable", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ReadingChatPreview {
    private final boolean available;
    private final String cover;
    private final int id;
    private final String preview;

    @SerializedName("preview_first_frame")
    private final String previewFirstFrame;
    private final List<ReadingChatPreviewProgress> progress;
    private final String title;

    public static /* synthetic */ ReadingChatPreview copy$default(ReadingChatPreview readingChatPreview, int i, String str, String str2, String str3, String str4, List list, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = readingChatPreview.id;
        }
        if ((i2 & 2) != 0) {
            str = readingChatPreview.title;
        }
        if ((i2 & 4) != 0) {
            str2 = readingChatPreview.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = readingChatPreview.preview;
        }
        if ((i2 & 16) != 0) {
            str4 = readingChatPreview.previewFirstFrame;
        }
        if ((i2 & 32) != 0) {
            list = readingChatPreview.progress;
        }
        if ((i2 & 64) != 0) {
            z = readingChatPreview.available;
        }
        List list2 = list;
        boolean z2 = z;
        String str5 = str4;
        String str6 = str2;
        return readingChatPreview.copy(i, str, str6, str3, str5, list2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPreviewFirstFrame() {
        return this.previewFirstFrame;
    }

    public final List<ReadingChatPreviewProgress> component6() {
        return this.progress;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final ReadingChatPreview copy(int id, String title, String cover, String preview, String previewFirstFrame, List<ReadingChatPreviewProgress> progress, boolean available) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new ReadingChatPreview(id, title, cover, preview, previewFirstFrame, progress, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadingChatPreview)) {
            return false;
        }
        ReadingChatPreview readingChatPreview = (ReadingChatPreview) other;
        return this.id == readingChatPreview.id && Intrinsics.areEqual(this.title, readingChatPreview.title) && Intrinsics.areEqual(this.cover, readingChatPreview.cover) && Intrinsics.areEqual(this.preview, readingChatPreview.preview) && Intrinsics.areEqual(this.previewFirstFrame, readingChatPreview.previewFirstFrame) && Intrinsics.areEqual(this.progress, readingChatPreview.progress) && this.available == readingChatPreview.available;
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.title.hashCode()) * 31;
        String str = this.cover;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.preview;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.previewFirstFrame;
        return ((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.progress.hashCode()) * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "ReadingChatPreview(id=" + this.id + ", title=" + this.title + ", cover=" + this.cover + ", preview=" + this.preview + ", previewFirstFrame=" + this.previewFirstFrame + ", progress=" + this.progress + ", available=" + this.available + ")";
    }

    public ReadingChatPreview(int i, String title, String str, String str2, String str3, List<ReadingChatPreviewProgress> progress, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.id = i;
        this.title = title;
        this.cover = str;
        this.preview = str2;
        this.previewFirstFrame = str3;
        this.progress = progress;
        this.available = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getPreviewFirstFrame() {
        return this.previewFirstFrame;
    }

    public final List<ReadingChatPreviewProgress> getProgress() {
        return this.progress;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
