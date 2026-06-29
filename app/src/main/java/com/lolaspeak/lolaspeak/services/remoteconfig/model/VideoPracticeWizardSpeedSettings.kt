package com.lolaspeak.lolaspeak.services.remoteconfig.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: VideoPracticeWizardSpeedSettings.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/VideoPracticeWizardSpeedSettings;", "", "wordsCountInPhraseToCountIt", "", "phrasesCountToShowWizardAfter", "countOfPossibleShows", "<init>", "(III)V", "getWordsCountInPhraseToCountIt", "()I", "getPhrasesCountToShowWizardAfter", "getCountOfPossibleShows", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class VideoPracticeWizardSpeedSettings {
    private final int countOfPossibleShows;
    private final int phrasesCountToShowWizardAfter;
    private final int wordsCountInPhraseToCountIt;

    public VideoPracticeWizardSpeedSettings() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ VideoPracticeWizardSpeedSettings copy$default(VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = videoPracticeWizardSpeedSettings.wordsCountInPhraseToCountIt;
        }
        if ((i4 & 2) != 0) {
            i2 = videoPracticeWizardSpeedSettings.phrasesCountToShowWizardAfter;
        }
        if ((i4 & 4) != 0) {
            i3 = videoPracticeWizardSpeedSettings.countOfPossibleShows;
        }
        return videoPracticeWizardSpeedSettings.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getWordsCountInPhraseToCountIt() {
        return this.wordsCountInPhraseToCountIt;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhrasesCountToShowWizardAfter() {
        return this.phrasesCountToShowWizardAfter;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCountOfPossibleShows() {
        return this.countOfPossibleShows;
    }

    public final VideoPracticeWizardSpeedSettings copy(int wordsCountInPhraseToCountIt, int phrasesCountToShowWizardAfter, int countOfPossibleShows) {
        return new VideoPracticeWizardSpeedSettings(wordsCountInPhraseToCountIt, phrasesCountToShowWizardAfter, countOfPossibleShows);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoPracticeWizardSpeedSettings)) {
            return false;
        }
        VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings = (VideoPracticeWizardSpeedSettings) other;
        return this.wordsCountInPhraseToCountIt == videoPracticeWizardSpeedSettings.wordsCountInPhraseToCountIt && this.phrasesCountToShowWizardAfter == videoPracticeWizardSpeedSettings.phrasesCountToShowWizardAfter && this.countOfPossibleShows == videoPracticeWizardSpeedSettings.countOfPossibleShows;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.wordsCountInPhraseToCountIt) * 31) + Integer.hashCode(this.phrasesCountToShowWizardAfter)) * 31) + Integer.hashCode(this.countOfPossibleShows);
    }

    public String toString() {
        return "VideoPracticeWizardSpeedSettings(wordsCountInPhraseToCountIt=" + this.wordsCountInPhraseToCountIt + ", phrasesCountToShowWizardAfter=" + this.phrasesCountToShowWizardAfter + ", countOfPossibleShows=" + this.countOfPossibleShows + ")";
    }

    public VideoPracticeWizardSpeedSettings(int i, int i2, int i3) {
        this.wordsCountInPhraseToCountIt = i;
        this.phrasesCountToShowWizardAfter = i2;
        this.countOfPossibleShows = i3;
    }

    public /* synthetic */ VideoPracticeWizardSpeedSettings(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 3 : i, (i4 & 2) != 0 ? 3 : i2, (i4 & 4) != 0 ? 1 : i3);
    }

    public final int getWordsCountInPhraseToCountIt() {
        return this.wordsCountInPhraseToCountIt;
    }

    public final int getPhrasesCountToShowWizardAfter() {
        return this.phrasesCountToShowWizardAfter;
    }

    public final int getCountOfPossibleShows() {
        return this.countOfPossibleShows;
    }
}
