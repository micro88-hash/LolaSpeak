package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeneratedAiContent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;", "", "title", "", "data", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getTitle", "()Ljava/lang/String;", "getData", "()Lcom/google/gson/JsonObject;", "aiChatItem", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;", "getAiChatItem", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatItem;", "aiPronunciationItem", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItem;", "getAiPronunciationItem", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentItem;", "aiGrammarExerciseItem", "getAiGrammarExerciseItem", "aiGrammarSpeakingItem", "getAiGrammarSpeakingItem", "aiWordsItem", "getAiWordsItem", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeneratedAiContent {
    private final JsonObject data;
    private final String title;

    public static /* synthetic */ GeneratedAiContent copy$default(GeneratedAiContent generatedAiContent, String str, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            str = generatedAiContent.title;
        }
        if ((i & 2) != 0) {
            jsonObject = generatedAiContent.data;
        }
        return generatedAiContent.copy(str, jsonObject);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final JsonObject getData() {
        return this.data;
    }

    public final GeneratedAiContent copy(String title, JsonObject data) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(data, "data");
        return new GeneratedAiContent(title, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAiContent)) {
            return false;
        }
        GeneratedAiContent generatedAiContent = (GeneratedAiContent) other;
        return Intrinsics.areEqual(this.title, generatedAiContent.title) && Intrinsics.areEqual(this.data, generatedAiContent.data);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.data.hashCode();
    }

    public String toString() {
        return "GeneratedAiContent(title=" + this.title + ", data=" + this.data + ")";
    }

    public GeneratedAiContent(String title, JsonObject data) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(data, "data");
        this.title = title;
        this.data = data;
    }

    public final String getTitle() {
        return this.title;
    }

    public final JsonObject getData() {
        return this.data;
    }

    public final GeneratedAiChatItem getAiChatItem() {
        try {
            return (GeneratedAiChatItem) new Gson().fromJson((JsonElement) this.data, GeneratedAiChatItem.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final GeneratedAiContentItem getAiPronunciationItem() {
        try {
            return (GeneratedAiContentItem) new Gson().fromJson((JsonElement) this.data, GeneratedAiContentItem.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final GeneratedAiContentItem getAiGrammarExerciseItem() {
        try {
            return (GeneratedAiContentItem) new Gson().fromJson((JsonElement) this.data, GeneratedAiContentItem.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final GeneratedAiContentItem getAiGrammarSpeakingItem() {
        try {
            return (GeneratedAiContentItem) new Gson().fromJson((JsonElement) this.data, GeneratedAiContentItem.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final GeneratedAiContentItem getAiWordsItem() {
        try {
            return (GeneratedAiContentItem) new Gson().fromJson((JsonElement) this.data, GeneratedAiContentItem.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
