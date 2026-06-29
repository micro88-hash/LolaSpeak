package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingPhrase.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "", "content", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContent;", "contentType", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContentKind;", "id", "", "isUsersPhrase", "", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseProgress;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContent;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContentKind;IZLcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseProgress;)V", "getContent", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContent;", "getContentType", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseContentKind;", "getId", "()I", "()Z", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseProgress;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingPhrase {
    private final GrammarSpeakingPhraseContent content;

    @SerializedName("content_type")
    private final GrammarSpeakingPhraseContentKind contentType;
    private final int id;

    @SerializedName("is_users_phrase")
    private final boolean isUsersPhrase;
    private final GrammarSpeakingPhraseProgress progress;

    public static /* synthetic */ GrammarSpeakingPhrase copy$default(GrammarSpeakingPhrase grammarSpeakingPhrase, GrammarSpeakingPhraseContent grammarSpeakingPhraseContent, GrammarSpeakingPhraseContentKind grammarSpeakingPhraseContentKind, int i, boolean z, GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            grammarSpeakingPhraseContent = grammarSpeakingPhrase.content;
        }
        if ((i2 & 2) != 0) {
            grammarSpeakingPhraseContentKind = grammarSpeakingPhrase.contentType;
        }
        if ((i2 & 4) != 0) {
            i = grammarSpeakingPhrase.id;
        }
        if ((i2 & 8) != 0) {
            z = grammarSpeakingPhrase.isUsersPhrase;
        }
        if ((i2 & 16) != 0) {
            grammarSpeakingPhraseProgress = grammarSpeakingPhrase.progress;
        }
        GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress2 = grammarSpeakingPhraseProgress;
        int i3 = i;
        return grammarSpeakingPhrase.copy(grammarSpeakingPhraseContent, grammarSpeakingPhraseContentKind, i3, z, grammarSpeakingPhraseProgress2);
    }

    /* renamed from: component1, reason: from getter */
    public final GrammarSpeakingPhraseContent getContent() {
        return this.content;
    }

    /* renamed from: component2, reason: from getter */
    public final GrammarSpeakingPhraseContentKind getContentType() {
        return this.contentType;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsUsersPhrase() {
        return this.isUsersPhrase;
    }

    /* renamed from: component5, reason: from getter */
    public final GrammarSpeakingPhraseProgress getProgress() {
        return this.progress;
    }

    public final GrammarSpeakingPhrase copy(GrammarSpeakingPhraseContent content, GrammarSpeakingPhraseContentKind contentType, int id, boolean isUsersPhrase, GrammarSpeakingPhraseProgress progress) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new GrammarSpeakingPhrase(content, contentType, id, isUsersPhrase, progress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingPhrase)) {
            return false;
        }
        GrammarSpeakingPhrase grammarSpeakingPhrase = (GrammarSpeakingPhrase) other;
        return Intrinsics.areEqual(this.content, grammarSpeakingPhrase.content) && this.contentType == grammarSpeakingPhrase.contentType && this.id == grammarSpeakingPhrase.id && this.isUsersPhrase == grammarSpeakingPhrase.isUsersPhrase && Intrinsics.areEqual(this.progress, grammarSpeakingPhrase.progress);
    }

    public int hashCode() {
        int hashCode = ((((((this.content.hashCode() * 31) + this.contentType.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + Boolean.hashCode(this.isUsersPhrase)) * 31;
        GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress = this.progress;
        return hashCode + (grammarSpeakingPhraseProgress == null ? 0 : grammarSpeakingPhraseProgress.hashCode());
    }

    public String toString() {
        return "GrammarSpeakingPhrase(content=" + this.content + ", contentType=" + this.contentType + ", id=" + this.id + ", isUsersPhrase=" + this.isUsersPhrase + ", progress=" + this.progress + ")";
    }

    public GrammarSpeakingPhrase(GrammarSpeakingPhraseContent content, GrammarSpeakingPhraseContentKind contentType, int i, boolean z, GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.content = content;
        this.contentType = contentType;
        this.id = i;
        this.isUsersPhrase = z;
        this.progress = grammarSpeakingPhraseProgress;
    }

    public final GrammarSpeakingPhraseContent getContent() {
        return this.content;
    }

    public final GrammarSpeakingPhraseContentKind getContentType() {
        return this.contentType;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean isUsersPhrase() {
        return this.isUsersPhrase;
    }

    public final GrammarSpeakingPhraseProgress getProgress() {
        return this.progress;
    }
}
