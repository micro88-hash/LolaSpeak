package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LexicalTestItemOption.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0007\u0010\u0011R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItemOption;", "", "id", "", "word", "", "image", "isCorrect", "", "correctPosition", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getId", "()I", "getWord", "()Ljava/lang/String;", "getImage", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCorrectPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItemOption;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LexicalTestItemOption {

    @SerializedName("correct_position")
    private final Integer correctPosition;
    private final int id;
    private final String image;

    @SerializedName("is_correct")
    private final Boolean isCorrect;
    private final String word;

    public static /* synthetic */ LexicalTestItemOption copy$default(LexicalTestItemOption lexicalTestItemOption, int i, String str, String str2, Boolean bool, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lexicalTestItemOption.id;
        }
        if ((i2 & 2) != 0) {
            str = lexicalTestItemOption.word;
        }
        if ((i2 & 4) != 0) {
            str2 = lexicalTestItemOption.image;
        }
        if ((i2 & 8) != 0) {
            bool = lexicalTestItemOption.isCorrect;
        }
        if ((i2 & 16) != 0) {
            num = lexicalTestItemOption.correctPosition;
        }
        Integer num2 = num;
        String str3 = str2;
        return lexicalTestItemOption.copy(i, str, str3, bool, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsCorrect() {
        return this.isCorrect;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getCorrectPosition() {
        return this.correctPosition;
    }

    public final LexicalTestItemOption copy(int id, String word, String image, Boolean isCorrect, Integer correctPosition) {
        return new LexicalTestItemOption(id, word, image, isCorrect, correctPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexicalTestItemOption)) {
            return false;
        }
        LexicalTestItemOption lexicalTestItemOption = (LexicalTestItemOption) other;
        return this.id == lexicalTestItemOption.id && Intrinsics.areEqual(this.word, lexicalTestItemOption.word) && Intrinsics.areEqual(this.image, lexicalTestItemOption.image) && Intrinsics.areEqual(this.isCorrect, lexicalTestItemOption.isCorrect) && Intrinsics.areEqual(this.correctPosition, lexicalTestItemOption.correctPosition);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.id) * 31;
        String str = this.word;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.image;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isCorrect;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.correctPosition;
        return hashCode4 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "LexicalTestItemOption(id=" + this.id + ", word=" + this.word + ", image=" + this.image + ", isCorrect=" + this.isCorrect + ", correctPosition=" + this.correctPosition + ")";
    }

    public LexicalTestItemOption(int i, String str, String str2, Boolean bool, Integer num) {
        this.id = i;
        this.word = str;
        this.image = str2;
        this.isCorrect = bool;
        this.correctPosition = num;
    }

    public final int getId() {
        return this.id;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getImage() {
        return this.image;
    }

    public final Boolean isCorrect() {
        return this.isCorrect;
    }

    public final Integer getCorrectPosition() {
        return this.correctPosition;
    }
}
