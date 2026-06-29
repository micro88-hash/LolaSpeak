package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItem;", "", "id", "", "name", "", "position", "image", "description", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItemProgress;", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItemProgress;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getImage", "getDescription", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsItemProgress;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneySectionsItem {
    private final String description;
    private final int id;
    private final String image;
    private final String name;
    private final int position;
    private final JourneySectionsItemProgress progress;

    public static /* synthetic */ JourneySectionsItem copy$default(JourneySectionsItem journeySectionsItem, int i, String str, int i2, String str2, String str3, JourneySectionsItemProgress journeySectionsItemProgress, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = journeySectionsItem.id;
        }
        if ((i3 & 2) != 0) {
            str = journeySectionsItem.name;
        }
        if ((i3 & 4) != 0) {
            i2 = journeySectionsItem.position;
        }
        if ((i3 & 8) != 0) {
            str2 = journeySectionsItem.image;
        }
        if ((i3 & 16) != 0) {
            str3 = journeySectionsItem.description;
        }
        if ((i3 & 32) != 0) {
            journeySectionsItemProgress = journeySectionsItem.progress;
        }
        String str4 = str3;
        JourneySectionsItemProgress journeySectionsItemProgress2 = journeySectionsItemProgress;
        return journeySectionsItem.copy(i, str, i2, str2, str4, journeySectionsItemProgress2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component6, reason: from getter */
    public final JourneySectionsItemProgress getProgress() {
        return this.progress;
    }

    public final JourneySectionsItem copy(int id, String name, int position, String image, String description, JourneySectionsItemProgress progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(progress, "progress");
        return new JourneySectionsItem(id, name, position, image, description, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneySectionsItem)) {
            return false;
        }
        JourneySectionsItem journeySectionsItem = (JourneySectionsItem) other;
        return this.id == journeySectionsItem.id && Intrinsics.areEqual(this.name, journeySectionsItem.name) && this.position == journeySectionsItem.position && Intrinsics.areEqual(this.image, journeySectionsItem.image) && Intrinsics.areEqual(this.description, journeySectionsItem.description) && Intrinsics.areEqual(this.progress, journeySectionsItem.progress);
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.progress.hashCode();
    }

    public String toString() {
        return "JourneySectionsItem(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", image=" + this.image + ", description=" + this.description + ", progress=" + this.progress + ")";
    }

    public JourneySectionsItem(int i, String name, int i2, String str, String str2, JourneySectionsItemProgress progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(progress, "progress");
        this.id = i;
        this.name = name;
        this.position = i2;
        this.image = str;
        this.description = str2;
        this.progress = progress;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getDescription() {
        return this.description;
    }

    public final JourneySectionsItemProgress getProgress() {
        return this.progress;
    }
}
