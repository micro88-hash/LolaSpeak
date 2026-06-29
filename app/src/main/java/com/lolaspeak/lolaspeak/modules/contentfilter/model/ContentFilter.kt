package com.lolaspeak.lolaspeak.modules.contentfilter.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mixpanel.android.util.MPConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003JO\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0003\u0010\u000b\u001a\u00020\tHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006."}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "Landroid/os/Parcelable;", "kind", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "id", "", "categoryId", "titleText", "titleResId", "", "imageUrl", "imageResId", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;I)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "getId", "()Ljava/lang/String;", "getCategoryId", "getTitleText", "getTitleResId", "()I", "getImageUrl", "getImageResId", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ContentFilter implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String categoryId;
    private final String id;
    private final int imageResId;
    private final String imageUrl;
    private final ContentFilterKind kind;
    private final int titleResId;
    private final String titleText;

    public static /* synthetic */ ContentFilter copy$default(ContentFilter contentFilter, ContentFilterKind contentFilterKind, String str, String str2, String str3, int i, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            contentFilterKind = contentFilter.kind;
        }
        if ((i3 & 2) != 0) {
            str = contentFilter.id;
        }
        if ((i3 & 4) != 0) {
            str2 = contentFilter.categoryId;
        }
        if ((i3 & 8) != 0) {
            str3 = contentFilter.titleText;
        }
        if ((i3 & 16) != 0) {
            i = contentFilter.titleResId;
        }
        if ((i3 & 32) != 0) {
            str4 = contentFilter.imageUrl;
        }
        if ((i3 & 64) != 0) {
            i2 = contentFilter.imageResId;
        }
        String str5 = str4;
        int i4 = i2;
        int i5 = i;
        String str6 = str2;
        return contentFilter.copy(contentFilterKind, str, str6, str3, i5, str5, i4);
    }

    /* renamed from: component1, reason: from getter */
    public final ContentFilterKind getKind() {
        return this.kind;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTitleResId() {
        return this.titleResId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getImageResId() {
        return this.imageResId;
    }

    public final ContentFilter copy(ContentFilterKind kind, String id, String categoryId, String titleText, int titleResId, String imageUrl, int imageResId) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new ContentFilter(kind, id, categoryId, titleText, titleResId, imageUrl, imageResId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentFilter)) {
            return false;
        }
        ContentFilter contentFilter = (ContentFilter) other;
        return this.kind == contentFilter.kind && Intrinsics.areEqual(this.id, contentFilter.id) && Intrinsics.areEqual(this.categoryId, contentFilter.categoryId) && Intrinsics.areEqual(this.titleText, contentFilter.titleText) && this.titleResId == contentFilter.titleResId && Intrinsics.areEqual(this.imageUrl, contentFilter.imageUrl) && this.imageResId == contentFilter.imageResId;
    }

    public int hashCode() {
        return (((((((((((this.kind.hashCode() * 31) + this.id.hashCode()) * 31) + this.categoryId.hashCode()) * 31) + this.titleText.hashCode()) * 31) + Integer.hashCode(this.titleResId)) * 31) + this.imageUrl.hashCode()) * 31) + Integer.hashCode(this.imageResId);
    }

    public String toString() {
        return "ContentFilter(kind=" + this.kind + ", id=" + this.id + ", categoryId=" + this.categoryId + ", titleText=" + this.titleText + ", titleResId=" + this.titleResId + ", imageUrl=" + this.imageUrl + ", imageResId=" + this.imageResId + ")";
    }

    public ContentFilter(ContentFilterKind kind, String id, String categoryId, String titleText, int i, String imageUrl, int i2) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.kind = kind;
        this.id = id;
        this.categoryId = categoryId;
        this.titleText = titleText;
        this.titleResId = i;
        this.imageUrl = imageUrl;
        this.imageResId = i2;
    }

    public /* synthetic */ ContentFilter(ContentFilterKind contentFilterKind, String str, String str2, String str3, int i, String str4, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(contentFilterKind, str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? 0 : i, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? 0 : i2);
    }

    public final ContentFilterKind getKind() {
        return this.kind;
    }

    public final String getId() {
        return this.id;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final int getTitleResId() {
        return this.titleResId;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getImageResId() {
        return this.imageResId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ContentFilter(android.os.Parcel r11) {
        /*
            r10 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = r11.readString()
            java.lang.String r1 = ""
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind r3 = com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind.valueOf(r0)
            java.lang.String r0 = r11.readString()
            if (r0 != 0) goto L1a
            r4 = r1
            goto L1b
        L1a:
            r4 = r0
        L1b:
            java.lang.String r0 = r11.readString()
            if (r0 != 0) goto L23
            r5 = r1
            goto L24
        L23:
            r5 = r0
        L24:
            java.lang.String r0 = r11.readString()
            if (r0 != 0) goto L2c
            r6 = r1
            goto L2d
        L2c:
            r6 = r0
        L2d:
            int r7 = r11.readInt()
            java.lang.String r0 = r11.readString()
            if (r0 != 0) goto L39
            r8 = r1
            goto L3a
        L39:
            r8 = r0
        L3a:
            int r9 = r11.readInt()
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.kind.toString());
        parcel.writeString(this.id);
        parcel.writeString(this.categoryId);
        parcel.writeString(this.titleText);
        parcel.writeInt(this.titleResId);
        parcel.writeString(this.imageUrl);
        parcel.writeInt(this.imageResId);
    }

    /* compiled from: ContentFilter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<ContentFilter> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentFilter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContentFilter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentFilter[] newArray(int size) {
            return new ContentFilter[size];
        }
    }
}
