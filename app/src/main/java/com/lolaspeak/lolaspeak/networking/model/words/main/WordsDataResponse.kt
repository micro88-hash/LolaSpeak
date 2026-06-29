package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsDataResponse.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\fHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fHÆ\u0003J\t\u0010<\u001a\u00020\u0018HÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J·\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\fHÆ\u0001J\u0013\u0010?\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\t\u0010B\u001a\u00020CHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0016\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0016\u0010\u0019\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010&¨\u0006D"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsDataResponse;", "", "totalCompleted", "", "totalTodayCompleted", "totalInProgress", "totalTodayInProgress", "unspeakableWordsCount", "successTrainCount", "secondsNextPractice", "", "practiceAvailable", "", "wordsFavCount", "offsets", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsOffset;", "categories", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsCategory;", "achievements", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsAchievement;", "userPacks", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPack;", "favoritesPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsFavoritesPack;", "isVocabularyTestCompleted", "<init>", "(IIIIIIJZILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsFavoritesPack;Z)V", "getTotalCompleted", "()I", "getTotalTodayCompleted", "getTotalInProgress", "getTotalTodayInProgress", "getUnspeakableWordsCount", "getSuccessTrainCount", "getSecondsNextPractice", "()J", "getPracticeAvailable", "()Z", "getWordsFavCount", "getOffsets", "()Ljava/util/List;", "getCategories", "getAchievements", "getUserPacks", "getFavoritesPack", "()Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsFavoritesPack;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsDataResponse {
    private final List<WordsAchievement> achievements;
    private final List<WordsCategory> categories;

    @SerializedName("user_fav_category")
    private final WordsFavoritesPack favoritesPack;

    @SerializedName("is_vocabulary_test_completed_v2")
    private final boolean isVocabularyTestCompleted;
    private final List<WordsOffset> offsets;

    @SerializedName("practice_available")
    private final boolean practiceAvailable;

    @SerializedName("seconds_next_practice")
    private final long secondsNextPractice;

    @SerializedName("success_train_count")
    private final int successTrainCount;

    @SerializedName("total_completed")
    private final int totalCompleted;

    @SerializedName("total_in_progress")
    private final int totalInProgress;

    @SerializedName("total_today_completed")
    private final int totalTodayCompleted;

    @SerializedName("total_today_in_progress")
    private final int totalTodayInProgress;

    @SerializedName("unspeakable_words_count")
    private final int unspeakableWordsCount;

    @SerializedName("user_categories")
    private final List<WordsUserPack> userPacks;

    @SerializedName("words_fav_count")
    private final int wordsFavCount;

    public static /* synthetic */ WordsDataResponse copy$default(WordsDataResponse wordsDataResponse, int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z, int i7, List list, List list2, List list3, List list4, WordsFavoritesPack wordsFavoritesPack, boolean z2, int i8, Object obj) {
        int i9 = (i8 & 1) != 0 ? wordsDataResponse.totalCompleted : i;
        return wordsDataResponse.copy(i9, (i8 & 2) != 0 ? wordsDataResponse.totalTodayCompleted : i2, (i8 & 4) != 0 ? wordsDataResponse.totalInProgress : i3, (i8 & 8) != 0 ? wordsDataResponse.totalTodayInProgress : i4, (i8 & 16) != 0 ? wordsDataResponse.unspeakableWordsCount : i5, (i8 & 32) != 0 ? wordsDataResponse.successTrainCount : i6, (i8 & 64) != 0 ? wordsDataResponse.secondsNextPractice : j, (i8 & 128) != 0 ? wordsDataResponse.practiceAvailable : z, (i8 & 256) != 0 ? wordsDataResponse.wordsFavCount : i7, (i8 & 512) != 0 ? wordsDataResponse.offsets : list, (i8 & 1024) != 0 ? wordsDataResponse.categories : list2, (i8 & 2048) != 0 ? wordsDataResponse.achievements : list3, (i8 & 4096) != 0 ? wordsDataResponse.userPacks : list4, (i8 & 8192) != 0 ? wordsDataResponse.favoritesPack : wordsFavoritesPack, (i8 & 16384) != 0 ? wordsDataResponse.isVocabularyTestCompleted : z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    public final List<WordsOffset> component10() {
        return this.offsets;
    }

    public final List<WordsCategory> component11() {
        return this.categories;
    }

    public final List<WordsAchievement> component12() {
        return this.achievements;
    }

    public final List<WordsUserPack> component13() {
        return this.userPacks;
    }

    /* renamed from: component14, reason: from getter */
    public final WordsFavoritesPack getFavoritesPack() {
        return this.favoritesPack;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getIsVocabularyTestCompleted() {
        return this.isVocabularyTestCompleted;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalTodayCompleted() {
        return this.totalTodayCompleted;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalTodayInProgress() {
        return this.totalTodayInProgress;
    }

    /* renamed from: component5, reason: from getter */
    public final int getUnspeakableWordsCount() {
        return this.unspeakableWordsCount;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    /* renamed from: component7, reason: from getter */
    public final long getSecondsNextPractice() {
        return this.secondsNextPractice;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getPracticeAvailable() {
        return this.practiceAvailable;
    }

    /* renamed from: component9, reason: from getter */
    public final int getWordsFavCount() {
        return this.wordsFavCount;
    }

    public final WordsDataResponse copy(int totalCompleted, int totalTodayCompleted, int totalInProgress, int totalTodayInProgress, int unspeakableWordsCount, int successTrainCount, long secondsNextPractice, boolean practiceAvailable, int wordsFavCount, List<WordsOffset> offsets, List<WordsCategory> categories, List<WordsAchievement> achievements, List<WordsUserPack> userPacks, WordsFavoritesPack favoritesPack, boolean isVocabularyTestCompleted) {
        Intrinsics.checkNotNullParameter(offsets, "offsets");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        Intrinsics.checkNotNullParameter(userPacks, "userPacks");
        Intrinsics.checkNotNullParameter(favoritesPack, "favoritesPack");
        return new WordsDataResponse(totalCompleted, totalTodayCompleted, totalInProgress, totalTodayInProgress, unspeakableWordsCount, successTrainCount, secondsNextPractice, practiceAvailable, wordsFavCount, offsets, categories, achievements, userPacks, favoritesPack, isVocabularyTestCompleted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsDataResponse)) {
            return false;
        }
        WordsDataResponse wordsDataResponse = (WordsDataResponse) other;
        return this.totalCompleted == wordsDataResponse.totalCompleted && this.totalTodayCompleted == wordsDataResponse.totalTodayCompleted && this.totalInProgress == wordsDataResponse.totalInProgress && this.totalTodayInProgress == wordsDataResponse.totalTodayInProgress && this.unspeakableWordsCount == wordsDataResponse.unspeakableWordsCount && this.successTrainCount == wordsDataResponse.successTrainCount && this.secondsNextPractice == wordsDataResponse.secondsNextPractice && this.practiceAvailable == wordsDataResponse.practiceAvailable && this.wordsFavCount == wordsDataResponse.wordsFavCount && Intrinsics.areEqual(this.offsets, wordsDataResponse.offsets) && Intrinsics.areEqual(this.categories, wordsDataResponse.categories) && Intrinsics.areEqual(this.achievements, wordsDataResponse.achievements) && Intrinsics.areEqual(this.userPacks, wordsDataResponse.userPacks) && Intrinsics.areEqual(this.favoritesPack, wordsDataResponse.favoritesPack) && this.isVocabularyTestCompleted == wordsDataResponse.isVocabularyTestCompleted;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Integer.hashCode(this.totalCompleted) * 31) + Integer.hashCode(this.totalTodayCompleted)) * 31) + Integer.hashCode(this.totalInProgress)) * 31) + Integer.hashCode(this.totalTodayInProgress)) * 31) + Integer.hashCode(this.unspeakableWordsCount)) * 31) + Integer.hashCode(this.successTrainCount)) * 31) + Long.hashCode(this.secondsNextPractice)) * 31) + Boolean.hashCode(this.practiceAvailable)) * 31) + Integer.hashCode(this.wordsFavCount)) * 31) + this.offsets.hashCode()) * 31) + this.categories.hashCode()) * 31) + this.achievements.hashCode()) * 31) + this.userPacks.hashCode()) * 31) + this.favoritesPack.hashCode()) * 31) + Boolean.hashCode(this.isVocabularyTestCompleted);
    }

    public String toString() {
        return "WordsDataResponse(totalCompleted=" + this.totalCompleted + ", totalTodayCompleted=" + this.totalTodayCompleted + ", totalInProgress=" + this.totalInProgress + ", totalTodayInProgress=" + this.totalTodayInProgress + ", unspeakableWordsCount=" + this.unspeakableWordsCount + ", successTrainCount=" + this.successTrainCount + ", secondsNextPractice=" + this.secondsNextPractice + ", practiceAvailable=" + this.practiceAvailable + ", wordsFavCount=" + this.wordsFavCount + ", offsets=" + this.offsets + ", categories=" + this.categories + ", achievements=" + this.achievements + ", userPacks=" + this.userPacks + ", favoritesPack=" + this.favoritesPack + ", isVocabularyTestCompleted=" + this.isVocabularyTestCompleted + ")";
    }

    public WordsDataResponse(int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z, int i7, List<WordsOffset> offsets, List<WordsCategory> categories, List<WordsAchievement> achievements, List<WordsUserPack> userPacks, WordsFavoritesPack favoritesPack, boolean z2) {
        Intrinsics.checkNotNullParameter(offsets, "offsets");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        Intrinsics.checkNotNullParameter(userPacks, "userPacks");
        Intrinsics.checkNotNullParameter(favoritesPack, "favoritesPack");
        this.totalCompleted = i;
        this.totalTodayCompleted = i2;
        this.totalInProgress = i3;
        this.totalTodayInProgress = i4;
        this.unspeakableWordsCount = i5;
        this.successTrainCount = i6;
        this.secondsNextPractice = j;
        this.practiceAvailable = z;
        this.wordsFavCount = i7;
        this.offsets = offsets;
        this.categories = categories;
        this.achievements = achievements;
        this.userPacks = userPacks;
        this.favoritesPack = favoritesPack;
        this.isVocabularyTestCompleted = z2;
    }

    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    public final int getTotalTodayCompleted() {
        return this.totalTodayCompleted;
    }

    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    public final int getTotalTodayInProgress() {
        return this.totalTodayInProgress;
    }

    public final int getUnspeakableWordsCount() {
        return this.unspeakableWordsCount;
    }

    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    public final long getSecondsNextPractice() {
        return this.secondsNextPractice;
    }

    public final boolean getPracticeAvailable() {
        return this.practiceAvailable;
    }

    public final int getWordsFavCount() {
        return this.wordsFavCount;
    }

    public final List<WordsOffset> getOffsets() {
        return this.offsets;
    }

    public final List<WordsCategory> getCategories() {
        return this.categories;
    }

    public final List<WordsAchievement> getAchievements() {
        return this.achievements;
    }

    public final List<WordsUserPack> getUserPacks() {
        return this.userPacks;
    }

    public final WordsFavoritesPack getFavoritesPack() {
        return this.favoritesPack;
    }

    public final boolean isVocabularyTestCompleted() {
        return this.isVocabularyTestCompleted;
    }
}
