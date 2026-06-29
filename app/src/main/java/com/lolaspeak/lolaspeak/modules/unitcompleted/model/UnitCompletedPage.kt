package com.lolaspeak.lolaspeak.modules.unitcompleted.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UnitCompletedPage.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JS\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPage;", "", "type", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPageType;", "unitData", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitData;", "sectionData", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/SectionData;", "earnedAward", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "awardsInProgress", "", "leaderboardData", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/LeaderboardData;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPageType;Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitData;Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/SectionData;Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;Ljava/util/List;Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/LeaderboardData;)V", "getType", "()Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPageType;", "getUnitData", "()Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitData;", "getSectionData", "()Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/SectionData;", "getEarnedAward", "()Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "getAwardsInProgress", "()Ljava/util/List;", "getLeaderboardData", "()Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/LeaderboardData;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UnitCompletedPage {
    private final List<AchievementItem> awardsInProgress;
    private final AchievementItem earnedAward;
    private final LeaderboardData leaderboardData;
    private final SectionData sectionData;
    private final UnitCompletedPageType type;
    private final UnitData unitData;

    public static /* synthetic */ UnitCompletedPage copy$default(UnitCompletedPage unitCompletedPage, UnitCompletedPageType unitCompletedPageType, UnitData unitData, SectionData sectionData, AchievementItem achievementItem, List list, LeaderboardData leaderboardData, int i, Object obj) {
        if ((i & 1) != 0) {
            unitCompletedPageType = unitCompletedPage.type;
        }
        if ((i & 2) != 0) {
            unitData = unitCompletedPage.unitData;
        }
        if ((i & 4) != 0) {
            sectionData = unitCompletedPage.sectionData;
        }
        if ((i & 8) != 0) {
            achievementItem = unitCompletedPage.earnedAward;
        }
        if ((i & 16) != 0) {
            list = unitCompletedPage.awardsInProgress;
        }
        if ((i & 32) != 0) {
            leaderboardData = unitCompletedPage.leaderboardData;
        }
        List list2 = list;
        LeaderboardData leaderboardData2 = leaderboardData;
        return unitCompletedPage.copy(unitCompletedPageType, unitData, sectionData, achievementItem, list2, leaderboardData2);
    }

    /* renamed from: component1, reason: from getter */
    public final UnitCompletedPageType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final UnitData getUnitData() {
        return this.unitData;
    }

    /* renamed from: component3, reason: from getter */
    public final SectionData getSectionData() {
        return this.sectionData;
    }

    /* renamed from: component4, reason: from getter */
    public final AchievementItem getEarnedAward() {
        return this.earnedAward;
    }

    public final List<AchievementItem> component5() {
        return this.awardsInProgress;
    }

    /* renamed from: component6, reason: from getter */
    public final LeaderboardData getLeaderboardData() {
        return this.leaderboardData;
    }

    public final UnitCompletedPage copy(UnitCompletedPageType type, UnitData unitData, SectionData sectionData, AchievementItem earnedAward, List<AchievementItem> awardsInProgress, LeaderboardData leaderboardData) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(awardsInProgress, "awardsInProgress");
        return new UnitCompletedPage(type, unitData, sectionData, earnedAward, awardsInProgress, leaderboardData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitCompletedPage)) {
            return false;
        }
        UnitCompletedPage unitCompletedPage = (UnitCompletedPage) other;
        return this.type == unitCompletedPage.type && Intrinsics.areEqual(this.unitData, unitCompletedPage.unitData) && Intrinsics.areEqual(this.sectionData, unitCompletedPage.sectionData) && Intrinsics.areEqual(this.earnedAward, unitCompletedPage.earnedAward) && Intrinsics.areEqual(this.awardsInProgress, unitCompletedPage.awardsInProgress) && Intrinsics.areEqual(this.leaderboardData, unitCompletedPage.leaderboardData);
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        UnitData unitData = this.unitData;
        int hashCode2 = (hashCode + (unitData == null ? 0 : unitData.hashCode())) * 31;
        SectionData sectionData = this.sectionData;
        int hashCode3 = (hashCode2 + (sectionData == null ? 0 : sectionData.hashCode())) * 31;
        AchievementItem achievementItem = this.earnedAward;
        int hashCode4 = (((hashCode3 + (achievementItem == null ? 0 : achievementItem.hashCode())) * 31) + this.awardsInProgress.hashCode()) * 31;
        LeaderboardData leaderboardData = this.leaderboardData;
        return hashCode4 + (leaderboardData != null ? leaderboardData.hashCode() : 0);
    }

    public String toString() {
        return "UnitCompletedPage(type=" + this.type + ", unitData=" + this.unitData + ", sectionData=" + this.sectionData + ", earnedAward=" + this.earnedAward + ", awardsInProgress=" + this.awardsInProgress + ", leaderboardData=" + this.leaderboardData + ")";
    }

    public UnitCompletedPage(UnitCompletedPageType type, UnitData unitData, SectionData sectionData, AchievementItem achievementItem, List<AchievementItem> awardsInProgress, LeaderboardData leaderboardData) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(awardsInProgress, "awardsInProgress");
        this.type = type;
        this.unitData = unitData;
        this.sectionData = sectionData;
        this.earnedAward = achievementItem;
        this.awardsInProgress = awardsInProgress;
        this.leaderboardData = leaderboardData;
    }

    public final UnitCompletedPageType getType() {
        return this.type;
    }

    public final UnitData getUnitData() {
        return this.unitData;
    }

    public final SectionData getSectionData() {
        return this.sectionData;
    }

    public final AchievementItem getEarnedAward() {
        return this.earnedAward;
    }

    public /* synthetic */ UnitCompletedPage(UnitCompletedPageType unitCompletedPageType, UnitData unitData, SectionData sectionData, AchievementItem achievementItem, List list, LeaderboardData leaderboardData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(unitCompletedPageType, (i & 2) != 0 ? null : unitData, (i & 4) != 0 ? null : sectionData, (i & 8) != 0 ? null : achievementItem, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? null : leaderboardData);
    }

    public final List<AchievementItem> getAwardsInProgress() {
        return this.awardsInProgress;
    }

    public final LeaderboardData getLeaderboardData() {
        return this.leaderboardData;
    }
}
