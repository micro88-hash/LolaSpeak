package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPhraseProgressResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JB\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgressResponse;", "", "nextPhrases", "", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "nextAnswer", "completed", "", "chatQuality", "", "<init>", "(Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;ZLjava/lang/Float;)V", "getNextPhrases", "()Ljava/util/List;", "getNextAnswer", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "getCompleted", "()Z", "getChatQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;ZLjava/lang/Float;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgressResponse;", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatPhraseProgressResponse {

    @SerializedName("chat_quality")
    private final Float chatQuality;
    private final boolean completed;

    @SerializedName("next_answer")
    private final ChatPhrase nextAnswer;

    @SerializedName("next_phrases")
    private final List<ChatPhrase> nextPhrases;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatPhraseProgressResponse copy$default(ChatPhraseProgressResponse chatPhraseProgressResponse, List list, ChatPhrase chatPhrase, boolean z, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chatPhraseProgressResponse.nextPhrases;
        }
        if ((i & 2) != 0) {
            chatPhrase = chatPhraseProgressResponse.nextAnswer;
        }
        if ((i & 4) != 0) {
            z = chatPhraseProgressResponse.completed;
        }
        if ((i & 8) != 0) {
            f = chatPhraseProgressResponse.chatQuality;
        }
        return chatPhraseProgressResponse.copy(list, chatPhrase, z, f);
    }

    public final List<ChatPhrase> component1() {
        return this.nextPhrases;
    }

    /* renamed from: component2, reason: from getter */
    public final ChatPhrase getNextAnswer() {
        return this.nextAnswer;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component4, reason: from getter */
    public final Float getChatQuality() {
        return this.chatQuality;
    }

    public final ChatPhraseProgressResponse copy(List<ChatPhrase> nextPhrases, ChatPhrase nextAnswer, boolean completed, Float chatQuality) {
        return new ChatPhraseProgressResponse(nextPhrases, nextAnswer, completed, chatQuality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPhraseProgressResponse)) {
            return false;
        }
        ChatPhraseProgressResponse chatPhraseProgressResponse = (ChatPhraseProgressResponse) other;
        return Intrinsics.areEqual(this.nextPhrases, chatPhraseProgressResponse.nextPhrases) && Intrinsics.areEqual(this.nextAnswer, chatPhraseProgressResponse.nextAnswer) && this.completed == chatPhraseProgressResponse.completed && Intrinsics.areEqual((Object) this.chatQuality, (Object) chatPhraseProgressResponse.chatQuality);
    }

    public int hashCode() {
        List<ChatPhrase> list = this.nextPhrases;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        ChatPhrase chatPhrase = this.nextAnswer;
        int hashCode2 = (((hashCode + (chatPhrase == null ? 0 : chatPhrase.hashCode())) * 31) + Boolean.hashCode(this.completed)) * 31;
        Float f = this.chatQuality;
        return hashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "ChatPhraseProgressResponse(nextPhrases=" + this.nextPhrases + ", nextAnswer=" + this.nextAnswer + ", completed=" + this.completed + ", chatQuality=" + this.chatQuality + ")";
    }

    public ChatPhraseProgressResponse(List<ChatPhrase> list, ChatPhrase chatPhrase, boolean z, Float f) {
        this.nextPhrases = list;
        this.nextAnswer = chatPhrase;
        this.completed = z;
        this.chatQuality = f;
    }

    public final List<ChatPhrase> getNextPhrases() {
        return this.nextPhrases;
    }

    public final ChatPhrase getNextAnswer() {
        return this.nextAnswer;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final Float getChatQuality() {
        return this.chatQuality;
    }
}
