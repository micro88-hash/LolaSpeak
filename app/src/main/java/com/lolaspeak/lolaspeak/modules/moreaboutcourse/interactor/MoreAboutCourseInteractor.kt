package com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.presenter.MoreAboutCoursePresenterInput;
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoreAboutCourseInteractor.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/interactor/MoreAboutCourseInteractor;", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/interactor/MoreAboutCourseInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/presenter/MoreAboutCoursePresenterInput;", "courseData", "Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/moreaboutcourse/presenter/MoreAboutCoursePresenterInput;Lcom/lolaspeak/lolaspeak/networking/model/episodes/CourseData;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;)V", "initialize", "", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MoreAboutCourseInteractor implements MoreAboutCourseInteractorInput {
    private final CourseData courseData;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final MoreAboutCoursePresenterInput presenter;

    public MoreAboutCourseInteractor(MoreAboutCoursePresenterInput presenter, CourseData courseData, MixpanelAnalyticsInput mixpanelAnalytics) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.courseData = courseData;
        this.mixpanelAnalytics = mixpanelAnalytics;
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractorInput
    public void initialize() {
        if (this.courseData != null) {
            EnglishLevel parse = EnglishLevel.INSTANCE.parse(this.courseData.getEnglishLevel());
            this.mixpanelAnalytics.SPEAK_EXPERIENCES_COURSE_DETAILS(this.courseData.getId());
            MoreAboutCoursePresenterInput moreAboutCoursePresenterInput = this.presenter;
            String courseTitleImage_190_80 = this.courseData.getCourseTitleImage_190_80();
            if (courseTitleImage_190_80 == null) {
                courseTitleImage_190_80 = "";
            }
            moreAboutCoursePresenterInput.presentTitleImage(courseTitleImage_190_80);
            this.presenter.presentCourseDescription(this.courseData.getDescription());
            this.presenter.presentBenefitsList(this.courseData.getBenefits());
            this.presenter.presentEnglishLevel(parse);
            this.presenter.presentStatistics(this.courseData.getCourseStatsPhrasalVerbs(), this.courseData.getCourseStatsAdvancedVocabulary(), this.courseData.getCourseStatsSlang(), this.courseData.getCourseStatsIdioms());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractorInput
    public void close() {
        this.presenter.close();
    }
}
