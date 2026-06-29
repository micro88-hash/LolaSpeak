package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import android.content.Context;
import com.google.android.material.internal.ViewUtils;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.OnboardingReview;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Struggle;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchHelper.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\u000fJ(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u0007J\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0007J\"\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00072\u0006\u0010'\u001a\u00020\u0014J\"\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00072\u0006\u0010'\u001a\u00020\u0014J\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u000204R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020*0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020*0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "levelItems", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "practiceGoals", "getLevelsItems", "selectedLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "getPracticeGoalsItems", "selectedGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "getTopicItems", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "selectedTopics", "", "getStruggleItems", "struggles", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Struggle;", "selectedStruggles", "getHowsItems", "hows", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowsItem;", "selectedHows", "getWhysItems", "whys", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/WhysItem;", "selectedWhys", "getReviewItems", "reviews", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/OnboardingReview;", "getHowDidYouFindItems", "items", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/HowDidYouFindAndAgeResponse$Item;", "selectedId", "getAgeItems", "screensScenario", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "getScreensScenario", "()Ljava/util/List;", "setScreensScenario", "(Ljava/util/List;)V", "screensScenarioBase", "screensScenarioNew", "setScreenScenario", "", "isNew", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchHelper {
    private final List<FirstLaunchListItem> levelItems;
    private final List<FirstLaunchListItem> practiceGoals;
    private List<? extends FirstLaunchPageType> screensScenario;
    private final List<FirstLaunchPageType> screensScenarioBase;
    private final List<FirstLaunchPageType> screensScenarioNew;

    public FirstLaunchHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EnumEntries<EnglishLevel> entries = EnglishLevel.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (EnglishLevel englishLevel : entries) {
            arrayList.add(new FirstLaunchListItem(0, englishLevel.name(), "", englishLevel.getTitleResource(), false, "", englishLevel.getImageResource(), false, false, false, 896, null));
        }
        this.levelItems = arrayList;
        EnumEntries<PracticeGoal> entries2 = PracticeGoal.getEntries();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
        for (PracticeGoal practiceGoal : entries2) {
            arrayList2.add(new FirstLaunchListItem(0, practiceGoal.name(), practiceGoal.getTitle(context), 0, false, "", practiceGoal.getIconResource(), false, false, false, 896, null));
        }
        this.practiceGoals = arrayList2;
        this.screensScenario = CollectionsKt.emptyList();
        this.screensScenarioBase = CollectionsKt.listOf((Object[]) new FirstLaunchPageType[]{FirstLaunchPageType.HOW_DID_YOU_FIND, FirstLaunchPageType.NAME, FirstLaunchPageType.AGE, FirstLaunchPageType.WELCOME_ABOARD, FirstLaunchPageType.ENGLISH_LEVEL, FirstLaunchPageType.HOWS, FirstLaunchPageType.WHYS, FirstLaunchPageType.GOOD_HANDS, FirstLaunchPageType.STRUGGLES, FirstLaunchPageType.LANGUAGE_TEST, FirstLaunchPageType.FAVORITE_TOPIC, FirstLaunchPageType.GOOD_COMPANY, FirstLaunchPageType.PRACTICE_GOAL, FirstLaunchPageType.NOTIFICATION_TIME, FirstLaunchPageType.SUMMARY, FirstLaunchPageType.PERSONALIZATION});
        this.screensScenarioNew = CollectionsKt.listOf((Object[]) new FirstLaunchPageType[]{FirstLaunchPageType.ENGLISH_LEVEL, FirstLaunchPageType.GOOD_HANDS, FirstLaunchPageType.LANGUAGE_TEST, FirstLaunchPageType.FAVORITE_TOPIC, FirstLaunchPageType.GOOD_COMPANY, FirstLaunchPageType.NOTIFICATION_TIME, FirstLaunchPageType.PERSONALIZATION});
    }

    public final List<FirstLaunchListItem> getLevelsItems(EnglishLevel selectedLevel) {
        Intrinsics.checkNotNullParameter(selectedLevel, "selectedLevel");
        List<FirstLaunchListItem> list = this.levelItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FirstLaunchListItem firstLaunchListItem : list) {
            arrayList.add(FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, Intrinsics.areEqual(firstLaunchListItem.getValue(), selectedLevel.name()), null, 0, false, false, false, 1007, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getPracticeGoalsItems(PracticeGoal selectedGoal) {
        Intrinsics.checkNotNullParameter(selectedGoal, "selectedGoal");
        List<FirstLaunchListItem> list = this.practiceGoals;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FirstLaunchListItem firstLaunchListItem : list) {
            arrayList.add(FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, Intrinsics.areEqual(firstLaunchListItem.getValue(), selectedGoal.name()), null, 0, false, false, false, 1007, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getTopicItems(List<Topic> topics, List<Integer> selectedTopics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(selectedTopics, "selectedTopics");
        List<Topic> list = topics;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Topic topic : list) {
            int id = topic.getId();
            String title = topic.getTitle();
            boolean contains = selectedTopics.contains(Integer.valueOf(topic.getId()));
            String icon = topic.getIcon();
            if (icon == null) {
                icon = "";
            }
            arrayList.add(new FirstLaunchListItem(id, "", title, 0, contains, icon, 0, false, false, false, 640, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getStruggleItems(List<Struggle> struggles, List<Integer> selectedStruggles) {
        Intrinsics.checkNotNullParameter(struggles, "struggles");
        Intrinsics.checkNotNullParameter(selectedStruggles, "selectedStruggles");
        List<Struggle> list = struggles;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Struggle struggle : list) {
            int id = struggle.getId();
            String title = struggle.getTitle();
            boolean contains = selectedStruggles.contains(Integer.valueOf(struggle.getId()));
            String image = struggle.getImage();
            if (image == null) {
                image = "";
            }
            arrayList.add(new FirstLaunchListItem(id, "", title, 0, contains, image, 0, false, false, false, 896, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getHowsItems(List<HowsItem> hows, List<Integer> selectedHows) {
        Intrinsics.checkNotNullParameter(hows, "hows");
        Intrinsics.checkNotNullParameter(selectedHows, "selectedHows");
        List<HowsItem> list = hows;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HowsItem howsItem : list) {
            int id = howsItem.getId();
            String title = howsItem.getTitle();
            boolean contains = selectedHows.contains(Integer.valueOf(howsItem.getId()));
            String image = howsItem.getImage();
            if (image == null) {
                image = "";
            }
            arrayList.add(new FirstLaunchListItem(id, "", title, 0, contains, image, 0, false, false, false, 896, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getWhysItems(List<WhysItem> whys, List<Integer> selectedWhys) {
        Intrinsics.checkNotNullParameter(whys, "whys");
        Intrinsics.checkNotNullParameter(selectedWhys, "selectedWhys");
        List<WhysItem> list = whys;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WhysItem whysItem : list) {
            int id = whysItem.getId();
            String title = whysItem.getTitle();
            boolean contains = selectedWhys.contains(Integer.valueOf(whysItem.getId()));
            String image = whysItem.getImage();
            if (image == null) {
                image = "";
            }
            arrayList.add(new FirstLaunchListItem(id, "", title, 0, contains, image, 0, false, false, false, 896, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getReviewItems(List<OnboardingReview> reviews) {
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        List<OnboardingReview> list = reviews;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (OnboardingReview onboardingReview : list) {
            int id = onboardingReview.getId();
            String message = onboardingReview.getMessage();
            String name = onboardingReview.getName();
            String image = onboardingReview.getImage();
            if (image == null) {
                image = "";
            }
            arrayList.add(new FirstLaunchListItem(id, message, name, 0, false, image, 0, false, false, false, 896, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getHowDidYouFindItems(List<HowDidYouFindAndAgeResponse.Item> items, int selectedId) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<HowDidYouFindAndAgeResponse.Item> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HowDidYouFindAndAgeResponse.Item item : list) {
            int id = item.getId();
            String title = item.getTitle();
            boolean z = item.getId() == selectedId;
            String image = item.getImage();
            if (image == null) {
                image = "";
            }
            arrayList.add(new FirstLaunchListItem(id, "", title, 0, z, image, 0, false, false, false, 896, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchListItem> getAgeItems(List<HowDidYouFindAndAgeResponse.Item> items, int selectedId) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<HowDidYouFindAndAgeResponse.Item> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HowDidYouFindAndAgeResponse.Item item : list) {
            arrayList.add(new FirstLaunchListItem(item.getId(), "", item.getTitle(), 0, item.getId() == selectedId, "", 0, true, false, false, ViewUtils.EDGE_TO_EDGE_FLAGS, null));
        }
        return arrayList;
    }

    public final List<FirstLaunchPageType> getScreensScenario() {
        return this.screensScenario;
    }

    public final void setScreensScenario(List<? extends FirstLaunchPageType> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.screensScenario = list;
    }

    public final void setScreenScenario(boolean isNew) {
        this.screensScenario = isNew ? this.screensScenarioNew : this.screensScenarioBase;
    }
}
