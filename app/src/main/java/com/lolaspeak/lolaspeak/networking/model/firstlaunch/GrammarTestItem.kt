package com.lolaspeak.lolaspeak.networking.model.firstlaunch;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTestItem.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "", "id", "", "type", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemType;", "question", "", "options", "", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemOption;", "correctAnswer", "<init>", "(ILcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()I", "getType", "()Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItemType;", "getQuestion", "()Ljava/lang/String;", "getOptions", "()Ljava/util/List;", "getCorrectAnswer", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTestItem {

    @SerializedName("correct_answer")
    private final String correctAnswer;
    private final int id;
    private final List<GrammarTestItemOption> options;
    private final String question;
    private final GrammarTestItemType type;

    public static /* synthetic */ GrammarTestItem copy$default(GrammarTestItem grammarTestItem, int i, GrammarTestItemType grammarTestItemType, String str, List list, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarTestItem.id;
        }
        if ((i2 & 2) != 0) {
            grammarTestItemType = grammarTestItem.type;
        }
        if ((i2 & 4) != 0) {
            str = grammarTestItem.question;
        }
        if ((i2 & 8) != 0) {
            list = grammarTestItem.options;
        }
        if ((i2 & 16) != 0) {
            str2 = grammarTestItem.correctAnswer;
        }
        String str3 = str2;
        String str4 = str;
        return grammarTestItem.copy(i, grammarTestItemType, str4, list, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final GrammarTestItemType getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    public final List<GrammarTestItemOption> component4() {
        return this.options;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCorrectAnswer() {
        return this.correctAnswer;
    }

    public final GrammarTestItem copy(int id, GrammarTestItemType type, String question, List<GrammarTestItemOption> options, String correctAnswer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(correctAnswer, "correctAnswer");
        return new GrammarTestItem(id, type, question, options, correctAnswer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTestItem)) {
            return false;
        }
        GrammarTestItem grammarTestItem = (GrammarTestItem) other;
        return this.id == grammarTestItem.id && this.type == grammarTestItem.type && Intrinsics.areEqual(this.question, grammarTestItem.question) && Intrinsics.areEqual(this.options, grammarTestItem.options) && Intrinsics.areEqual(this.correctAnswer, grammarTestItem.correctAnswer);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + this.question.hashCode()) * 31) + this.options.hashCode()) * 31) + this.correctAnswer.hashCode();
    }

    public String toString() {
        return "GrammarTestItem(id=" + this.id + ", type=" + this.type + ", question=" + this.question + ", options=" + this.options + ", correctAnswer=" + this.correctAnswer + ")";
    }

    public GrammarTestItem(int i, GrammarTestItemType type, String question, List<GrammarTestItemOption> options, String correctAnswer) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(correctAnswer, "correctAnswer");
        this.id = i;
        this.type = type;
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public final int getId() {
        return this.id;
    }

    public final GrammarTestItemType getType() {
        return this.type;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final List<GrammarTestItemOption> getOptions() {
        return this.options;
    }

    public final String getCorrectAnswer() {
        return this.correctAnswer;
    }
}
