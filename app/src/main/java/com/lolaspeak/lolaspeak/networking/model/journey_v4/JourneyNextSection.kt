package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyNextSection.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyNextSection;", "", "id", "", "name", "", "position", "image", "description", "numberOfItems", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getPosition", "getImage", "getDescription", "getNumberOfItems", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyNextSection {
    private final String description;
    private final int id;
    private final String image;
    private final String name;

    @SerializedName("number_of_items")
    private final int numberOfItems;
    private final int position;

    public static /* synthetic */ JourneyNextSection copy$default(JourneyNextSection journeyNextSection, int i, String str, int i2, String str2, String str3, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = journeyNextSection.id;
        }
        if ((i4 & 2) != 0) {
            str = journeyNextSection.name;
        }
        if ((i4 & 4) != 0) {
            i2 = journeyNextSection.position;
        }
        if ((i4 & 8) != 0) {
            str2 = journeyNextSection.image;
        }
        if ((i4 & 16) != 0) {
            str3 = journeyNextSection.description;
        }
        if ((i4 & 32) != 0) {
            i3 = journeyNextSection.numberOfItems;
        }
        String str4 = str3;
        int i5 = i3;
        return journeyNextSection.copy(i, str, i2, str2, str4, i5);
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
    public final int getNumberOfItems() {
        return this.numberOfItems;
    }

    public final JourneyNextSection copy(int id, String name, int position, String image, String description, int numberOfItems) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new JourneyNextSection(id, name, position, image, description, numberOfItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyNextSection)) {
            return false;
        }
        JourneyNextSection journeyNextSection = (JourneyNextSection) other;
        return this.id == journeyNextSection.id && Intrinsics.areEqual(this.name, journeyNextSection.name) && this.position == journeyNextSection.position && Intrinsics.areEqual(this.image, journeyNextSection.image) && Intrinsics.areEqual(this.description, journeyNextSection.description) && this.numberOfItems == journeyNextSection.numberOfItems;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.position)) * 31;
        String str = this.image;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.numberOfItems);
    }

    public String toString() {
        return "JourneyNextSection(id=" + this.id + ", name=" + this.name + ", position=" + this.position + ", image=" + this.image + ", description=" + this.description + ", numberOfItems=" + this.numberOfItems + ")";
    }

    public JourneyNextSection(int i, String name, int i2, String str, String str2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = i;
        this.name = name;
        this.position = i2;
        this.image = str;
        this.description = str2;
        this.numberOfItems = i3;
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

    public final int getNumberOfItems() {
        return this.numberOfItems;
    }
}
