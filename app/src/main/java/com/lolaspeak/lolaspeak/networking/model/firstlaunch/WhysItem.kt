package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WhysItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysItem;", "", "id", "", "title", "", "position", "image", "published", "", "selected", "<init>", "(ILjava/lang/String;ILjava/lang/String;ZLjava/lang/Boolean;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "getPosition", "getImage", "getPublished", "()Z", "getSelected", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WhysItem {
    private final int id;
    private final String image;
    private final int position;
    private final boolean published;
    private final Boolean selected;
    private final String title;

    public WhysItem(int i, String title, int i2, String str, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i;
        this.title = title;
        this.position = i2;
        this.image = str;
        this.published = z;
        this.selected = bool;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getImage() {
        return this.image;
    }

    public final boolean getPublished() {
        return this.published;
    }

    public final Boolean getSelected() {
        return this.selected;
    }
}
