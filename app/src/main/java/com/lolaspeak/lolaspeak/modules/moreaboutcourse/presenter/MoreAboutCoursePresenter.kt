package com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivityInput;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem;
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreAboutCoursePresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0016\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J(\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/presenter/MoreAboutCoursePresenter;", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/presenter/MoreAboutCoursePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/activity/MoreAboutCourseActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTitleImage", "courseTitleImageUrl", "", "presentCourseDescription", "description", "presentBenefitsList", "benefits", "", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/Benefit;", "presentEnglishLevel", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "presentStatistics", "courseStatsPhrasalVerbs", "", "courseStatsAdvancedVocabulary", "courseStatsSlang", "courseStatsIdioms", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MoreAboutCoursePresenter implements MoreAboutCoursePresenterInput {
    private final WeakReference<MoreAboutCourseActivityInput> activity;

    public MoreAboutCoursePresenter(WeakReference<MoreAboutCourseActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void close() {
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void presentTitleImage(String courseTitleImageUrl) {
        Intrinsics.checkNotNullParameter(courseTitleImageUrl, "courseTitleImageUrl");
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.setTitleImage(courseTitleImageUrl);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void presentCourseDescription(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.setCourseDescription(description);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void presentBenefitsList(List<Benefit> benefits) {
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.setBenefitsData(benefits);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void presentEnglishLevel(EnglishLevel englishLevel) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.setEnglishLevel(englishLevel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput
    public void presentStatistics(int courseStatsPhrasalVerbs, int courseStatsAdvancedVocabulary, int courseStatsSlang, int courseStatsIdioms) {
        float intValue = ((Number) ArraysKt.maxOrThrow(new Integer[]{Integer.valueOf(courseStatsPhrasalVerbs), Integer.valueOf(courseStatsAdvancedVocabulary), Integer.valueOf(courseStatsSlang), Integer.valueOf(courseStatsIdioms)})).intValue();
        float f = 100;
        List<StatsItem> listOf = CollectionsKt.listOf((Object[]) new StatsItem[]{new StatsItem(R.string.screen_course_about_phrasal_verbs, R.drawable.background_progress_gradient_orange, courseStatsPhrasalVerbs, (int) ((courseStatsPhrasalVerbs / intValue) * f)), new StatsItem(R.string.screen_course_about_advanced_vocabulary, R.drawable.background_progress_gradient_blue, courseStatsAdvancedVocabulary, (int) ((courseStatsAdvancedVocabulary / intValue) * f)), new StatsItem(R.string.screen_course_about_slang, R.drawable.background_progress_gradient_green, courseStatsSlang, (int) ((courseStatsSlang / intValue) * f)), new StatsItem(R.string.screen_course_about_idioms, R.drawable.background_progress_gradient_pink, courseStatsIdioms, (int) ((courseStatsIdioms / intValue) * f))});
        MoreAboutCourseActivityInput moreAboutCourseActivityInput = this.activity.get();
        if (moreAboutCourseActivityInput != null) {
            moreAboutCourseActivityInput.showCourseStats(listOf);
        }
    }
}
