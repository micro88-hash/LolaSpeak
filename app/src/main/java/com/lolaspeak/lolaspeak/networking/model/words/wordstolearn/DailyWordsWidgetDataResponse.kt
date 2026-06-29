package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DailyWordsWidgetDataResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/DailyWordsWidgetDataResponse;", "", "word", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;", "streaksCount", "", "todayStreakActivated", "", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;IZ)V", "getWord", "()Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnItem;", "getStreaksCount", "()I", "getTodayStreakActivated", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DailyWordsWidgetDataResponse {

    @SerializedName("streaks_count")
    private final int streaksCount;

    @SerializedName("today_streak_activated")
    private final boolean todayStreakActivated;
    private final WordsToLearnItem word;

    public static /* synthetic */ DailyWordsWidgetDataResponse copy$default(DailyWordsWidgetDataResponse dailyWordsWidgetDataResponse, WordsToLearnItem wordsToLearnItem, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            wordsToLearnItem = dailyWordsWidgetDataResponse.word;
        }
        if ((i2 & 2) != 0) {
            i = dailyWordsWidgetDataResponse.streaksCount;
        }
        if ((i2 & 4) != 0) {
            z = dailyWordsWidgetDataResponse.todayStreakActivated;
        }
        return dailyWordsWidgetDataResponse.copy(wordsToLearnItem, i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final WordsToLearnItem getWord() {
        return this.word;
    }

    /* renamed from: component2, reason: from getter */
    public final int getStreaksCount() {
        return this.streaksCount;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getTodayStreakActivated() {
        return this.todayStreakActivated;
    }

    public final DailyWordsWidgetDataResponse copy(WordsToLearnItem word, int streaksCount, boolean todayStreakActivated) {
        Intrinsics.checkNotNullParameter(word, "word");
        return new DailyWordsWidgetDataResponse(word, streaksCount, todayStreakActivated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyWordsWidgetDataResponse)) {
            return false;
        }
        DailyWordsWidgetDataResponse dailyWordsWidgetDataResponse = (DailyWordsWidgetDataResponse) other;
        return Intrinsics.areEqual(this.word, dailyWordsWidgetDataResponse.word) && this.streaksCount == dailyWordsWidgetDataResponse.streaksCount && this.todayStreakActivated == dailyWordsWidgetDataResponse.todayStreakActivated;
    }

    public int hashCode() {
        return (((this.word.hashCode() * 31) + Integer.hashCode(this.streaksCount)) * 31) + Boolean.hashCode(this.todayStreakActivated);
    }

    public String toString() {
        return "DailyWordsWidgetDataResponse(word=" + this.word + ", streaksCount=" + this.streaksCount + ", todayStreakActivated=" + this.todayStreakActivated + ")";
    }

    public DailyWordsWidgetDataResponse(WordsToLearnItem word, int i, boolean z) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.word = word;
        this.streaksCount = i;
        this.todayStreakActivated = z;
    }

    public final WordsToLearnItem getWord() {
        return this.word;
    }

    public final int getStreaksCount() {
        return this.streaksCount;
    }

    public final boolean getTodayStreakActivated() {
        return this.todayStreakActivated;
    }
}
