package com.lolaspeak.lolaspeak.networking.model.chatpractice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatPhrase.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\u0001,BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001dJX\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "", "id", "", "isUserPhrase", "", "contentType", "", "content", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;", "progress", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;", "pronunciation", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase$Pronunciation;", "maxMicrophoneDurationMillis", "<init>", "(IZLjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase$Pronunciation;Ljava/lang/Integer;)V", "getId", "()I", "()Z", "getContentType", "()Ljava/lang/String;", "getContent", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;", "getProgress", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;", "getPronunciation", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase$Pronunciation;", "getMaxMicrophoneDurationMillis", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IZLjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseContent;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgress;Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase$Pronunciation;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase;", "equals", "other", "hashCode", "toString", "Pronunciation", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatPhrase {
    private final ChatPhraseContent content;

    @SerializedName("content_type")
    private final String contentType;
    private final int id;

    @SerializedName("is_users_phrase")
    private final boolean isUserPhrase;

    @SerializedName("max_microphone_duration_millis")
    private final Integer maxMicrophoneDurationMillis;
    private final ChatPhraseProgress progress;
    private final Pronunciation pronunciation;

    public static /* synthetic */ ChatPhrase copy$default(ChatPhrase chatPhrase, int i, boolean z, String str, ChatPhraseContent chatPhraseContent, ChatPhraseProgress chatPhraseProgress, Pronunciation pronunciation, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatPhrase.id;
        }
        if ((i2 & 2) != 0) {
            z = chatPhrase.isUserPhrase;
        }
        if ((i2 & 4) != 0) {
            str = chatPhrase.contentType;
        }
        if ((i2 & 8) != 0) {
            chatPhraseContent = chatPhrase.content;
        }
        if ((i2 & 16) != 0) {
            chatPhraseProgress = chatPhrase.progress;
        }
        if ((i2 & 32) != 0) {
            pronunciation = chatPhrase.pronunciation;
        }
        if ((i2 & 64) != 0) {
            num = chatPhrase.maxMicrophoneDurationMillis;
        }
        Pronunciation pronunciation2 = pronunciation;
        Integer num2 = num;
        ChatPhraseProgress chatPhraseProgress2 = chatPhraseProgress;
        String str2 = str;
        return chatPhrase.copy(i, z, str2, chatPhraseContent, chatPhraseProgress2, pronunciation2, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsUserPhrase() {
        return this.isUserPhrase;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* renamed from: component4, reason: from getter */
    public final ChatPhraseContent getContent() {
        return this.content;
    }

    /* renamed from: component5, reason: from getter */
    public final ChatPhraseProgress getProgress() {
        return this.progress;
    }

    /* renamed from: component6, reason: from getter */
    public final Pronunciation getPronunciation() {
        return this.pronunciation;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getMaxMicrophoneDurationMillis() {
        return this.maxMicrophoneDurationMillis;
    }

    public final ChatPhrase copy(int id, boolean isUserPhrase, String contentType, ChatPhraseContent content, ChatPhraseProgress progress, Pronunciation pronunciation, Integer maxMicrophoneDurationMillis) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pronunciation, "pronunciation");
        return new ChatPhrase(id, isUserPhrase, contentType, content, progress, pronunciation, maxMicrophoneDurationMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPhrase)) {
            return false;
        }
        ChatPhrase chatPhrase = (ChatPhrase) other;
        return this.id == chatPhrase.id && this.isUserPhrase == chatPhrase.isUserPhrase && Intrinsics.areEqual(this.contentType, chatPhrase.contentType) && Intrinsics.areEqual(this.content, chatPhrase.content) && Intrinsics.areEqual(this.progress, chatPhrase.progress) && Intrinsics.areEqual(this.pronunciation, chatPhrase.pronunciation) && Intrinsics.areEqual(this.maxMicrophoneDurationMillis, chatPhrase.maxMicrophoneDurationMillis);
    }

    public int hashCode() {
        int hashCode = ((((((Integer.hashCode(this.id) * 31) + Boolean.hashCode(this.isUserPhrase)) * 31) + this.contentType.hashCode()) * 31) + this.content.hashCode()) * 31;
        ChatPhraseProgress chatPhraseProgress = this.progress;
        int hashCode2 = (((hashCode + (chatPhraseProgress == null ? 0 : chatPhraseProgress.hashCode())) * 31) + this.pronunciation.hashCode()) * 31;
        Integer num = this.maxMicrophoneDurationMillis;
        return hashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ChatPhrase(id=" + this.id + ", isUserPhrase=" + this.isUserPhrase + ", contentType=" + this.contentType + ", content=" + this.content + ", progress=" + this.progress + ", pronunciation=" + this.pronunciation + ", maxMicrophoneDurationMillis=" + this.maxMicrophoneDurationMillis + ")";
    }

    public ChatPhrase(int i, boolean z, String contentType, ChatPhraseContent content, ChatPhraseProgress chatPhraseProgress, Pronunciation pronunciation, Integer num) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pronunciation, "pronunciation");
        this.id = i;
        this.isUserPhrase = z;
        this.contentType = contentType;
        this.content = content;
        this.progress = chatPhraseProgress;
        this.pronunciation = pronunciation;
        this.maxMicrophoneDurationMillis = num;
    }

    public final int getId() {
        return this.id;
    }

    public final boolean isUserPhrase() {
        return this.isUserPhrase;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final ChatPhraseContent getContent() {
        return this.content;
    }

    public final ChatPhraseProgress getProgress() {
        return this.progress;
    }

    public final Pronunciation getPronunciation() {
        return this.pronunciation;
    }

    public final Integer getMaxMicrophoneDurationMillis() {
        return this.maxMicrophoneDurationMillis;
    }

    /* compiled from: ChatPhrase.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhrase$Pronunciation;", "", "id", "", "<init>", "(I)V", "getId", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Pronunciation {
        private final int id;

        public static /* synthetic */ Pronunciation copy$default(Pronunciation pronunciation, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pronunciation.id;
            }
            return pronunciation.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        public final Pronunciation copy(int id) {
            return new Pronunciation(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Pronunciation) && this.id == ((Pronunciation) other).id;
        }

        public int hashCode() {
            return Integer.hashCode(this.id);
        }

        public String toString() {
            return "Pronunciation(id=" + this.id + ")";
        }

        public Pronunciation(int i) {
            this.id = i;
        }

    }
}
