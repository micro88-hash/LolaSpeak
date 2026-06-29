package com.lolaspeak.lolaspeak.modules.contentfilter.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mixpanel.android.util.MPConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterRequest.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0013HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "Landroid/os/Parcelable;", "kind", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "categories", "", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentCategory;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;Ljava/util/List;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getKind", "()Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterKind;", "getCategories", "()Ljava/util/List;", "writeToParcel", "", "flags", "", "describeContents", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ContentFilterRequest implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ContentCategory> categories;
    private final ContentFilterKind kind;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentFilterRequest copy$default(ContentFilterRequest contentFilterRequest, ContentFilterKind contentFilterKind, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            contentFilterKind = contentFilterRequest.kind;
        }
        if ((i & 2) != 0) {
            list = contentFilterRequest.categories;
        }
        return contentFilterRequest.copy(contentFilterKind, list);
    }

    /* renamed from: component1, reason: from getter */
    public final ContentFilterKind getKind() {
        return this.kind;
    }

    public final List<ContentCategory> component2() {
        return this.categories;
    }

    public final ContentFilterRequest copy(ContentFilterKind kind, List<ContentCategory> categories) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new ContentFilterRequest(kind, categories);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentFilterRequest)) {
            return false;
        }
        ContentFilterRequest contentFilterRequest = (ContentFilterRequest) other;
        return this.kind == contentFilterRequest.kind && Intrinsics.areEqual(this.categories, contentFilterRequest.categories);
    }

    public int hashCode() {
        int hashCode = this.kind.hashCode() * 31;
        List<ContentCategory> list = this.categories;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ContentFilterRequest(kind=" + this.kind + ", categories=" + this.categories + ")";
    }

    public ContentFilterRequest(ContentFilterKind kind, List<ContentCategory> list) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.categories = list;
    }

    public final ContentFilterKind getKind() {
        return this.kind;
    }

    public final List<ContentCategory> getCategories() {
        return this.categories;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ContentFilterRequest(android.os.Parcel r3) {
        /*
            r2 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = r3.readString()
            if (r0 != 0) goto Ld
            java.lang.String r0 = ""
        Ld:
            com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind r0 = com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind.valueOf(r0)
            com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory$CREATOR r1 = com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory.INSTANCE
            android.os.Parcelable$Creator r1 = (android.os.Parcelable.Creator) r1
            java.util.ArrayList r3 = r3.createTypedArrayList(r1)
            java.util.List r3 = (java.util.List) r3
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.kind.toString());
        parcel.writeTypedList(this.categories);
    }

    /* compiled from: ContentFilterRequest.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<ContentFilterRequest> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentFilterRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ContentFilterRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentFilterRequest[] newArray(int size) {
            return new ContentFilterRequest[size];
        }
    }
}
