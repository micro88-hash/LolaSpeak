package com.lolaspeak.lolaspeak.modules.unitcompleted.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RtlViewPager;
import com.lolaspeak.lolaspeak.components.ViewPagerAdapter;
import com.lolaspeak.lolaspeak.databinding.ActivityUnitCompletedBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.components.AchievementComponent;
import com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent;
import com.lolaspeak.lolaspeak.modules.unitcompleted.UnitCompletedConfigurator;
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.AwardProgressComponent;
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.SectionCompletedComponent;
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.UnitCompletedComponent;
import com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput;
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage;
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPageType;
import com.lolaspeak.lolaspeak.modules.unitcompleted.router.UnitCompletedRouterInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UnitCompletedActivity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u0015\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/activity/UnitCompletedActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/activity/UnitCompletedActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/interactor/UnitCompletedInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/router/UnitCompletedRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityUnitCompletedBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "shareAchievement", "shareImageUrl", "", "displayViewPager", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitCompletedPage;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UnitCompletedActivity extends LocalizedActivity implements UnitCompletedActivityInput {
    public static final String SECTION_IMAGE_EXTRA = "SECTION_IMAGE_EXTRA";
    public static final String SECTION_LESSONS_EXTRA = "SECTION_LESSONS_EXTRA";
    public static final String SECTION_NAME_EXTRA = "SECTION_NAME_EXTRA";
    public static final String SECTION_NUMBER_EXTRA = "SECTION_NUMBER_EXTRA";
    public static final String SHOW_SECTION_COMPLETED_EXTRA = "SHOW_SECTION_COMPLETED_EXTRA";
    public static final String UNIT_NUMBER_EXTRA = "UNIT_NUMBER_EXTRA";
    private ActivityUnitCompletedBinding binding;
    private UnitCompletedInteractorInput interactor;
    private UnitCompletedRouterInput router;

    /* compiled from: UnitCompletedActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UnitCompletedPageType.values().length];
            try {
                iArr[UnitCompletedPageType.UNIT_COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UnitCompletedPageType.SECTION_COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UnitCompletedPageType.EARNED_AWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UnitCompletedPageType.AWARDS_IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UnitCompletedPageType.LEADERBOARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityUnitCompletedBinding inflate = ActivityUnitCompletedBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UnitCompletedInteractorInput unitCompletedInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        UnitCompletedConfigurator.INSTANCE.configure(this);
        configureView();
        UnitCompletedInteractorInput unitCompletedInteractorInput2 = this.interactor;
        if (unitCompletedInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            unitCompletedInteractorInput = unitCompletedInteractorInput2;
        }
        unitCompletedInteractorInput.initialize();
    }

    public final void configure(UnitCompletedInteractorInput interactor, UnitCompletedRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityUnitCompletedBinding activityUnitCompletedBinding = this.binding;
        if (activityUnitCompletedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUnitCompletedBinding = null;
        }
        activityUnitCompletedBinding.viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$configureView$1$1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                int i;
                UnitCompletedInteractorInput unitCompletedInteractorInput;
                super.onPageSelected(position);
                PagerAdapter adapter = ActivityUnitCompletedBinding.this.viewPager.getAdapter();
                int i2 = adapter != null ? adapter.get$childrenCount() : 0;
                Resources resources = this.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                TabLayout.Tab tabAt = ActivityUnitCompletedBinding.this.tabLayout.getTabAt(ResourcesExtKt.isRtl(resources) ? (i2 - 1) - position : position);
                if (tabAt != null) {
                    tabAt.select();
                }
                Button button = ActivityUnitCompletedBinding.this.continueButton;
                if (position < i2 - 1) {
                    i = R.string.screen_practice_guide_control_next;
                } else {
                    i = R.string.screen_practice_modal_exit_button_close;
                }
                button.setText(i);
                unitCompletedInteractorInput = this.interactor;
                if (unitCompletedInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    unitCompletedInteractorInput = null;
                }
                unitCompletedInteractorInput.onPageSelected(position);
            }
        });
        activityUnitCompletedBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        activityUnitCompletedBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitCompletedActivity.configureView$lambda$0$0(ActivityUnitCompletedBinding.this, this, view);
            }
        });
        activityUnitCompletedBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UnitCompletedActivity.configureView$lambda$0$1(UnitCompletedActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ActivityUnitCompletedBinding activityUnitCompletedBinding, UnitCompletedActivity unitCompletedActivity, View view) {
        PagerAdapter adapter = activityUnitCompletedBinding.viewPager.getAdapter();
        int i = adapter != null ? adapter.get$childrenCount() : 0;
        Resources resources = unitCompletedActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if ((ResourcesExtKt.isRtl(resources) ? (i - 1) - activityUnitCompletedBinding.viewPager.getCurrentItem() : activityUnitCompletedBinding.viewPager.getCurrentItem()) < i - 1) {
            RtlViewPager rtlViewPager = activityUnitCompletedBinding.viewPager;
            rtlViewPager.setCurrentItem(rtlViewPager.getCurrentItem() + 1);
            return;
        }
        UnitCompletedInteractorInput unitCompletedInteractorInput = unitCompletedActivity.interactor;
        if (unitCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            unitCompletedInteractorInput = null;
        }
        unitCompletedInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(UnitCompletedActivity unitCompletedActivity, View view) {
        UnitCompletedInteractorInput unitCompletedInteractorInput = unitCompletedActivity.interactor;
        if (unitCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            unitCompletedInteractorInput = null;
        }
        unitCompletedInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivityInput
    public void close() {
        UnitCompletedRouterInput unitCompletedRouterInput = this.router;
        if (unitCompletedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            unitCompletedRouterInput = null;
        }
        unitCompletedRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivityInput
    public void shareAchievement(String shareImageUrl) {
        Intrinsics.checkNotNullParameter(shareImageUrl, "shareImageUrl");
        UnitCompletedRouterInput unitCompletedRouterInput = this.router;
        if (unitCompletedRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            unitCompletedRouterInput = null;
        }
        unitCompletedRouterInput.openShareAchievement(shareImageUrl);
    }

    @Override // com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivityInput
    public void displayViewPager(List<UnitCompletedPage> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        ArrayList arrayList = new ArrayList();
        for (final UnitCompletedPage unitCompletedPage : pages) {
            int i = WhenMappings.$EnumSwitchMapping$0[unitCompletedPage.getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (!unitCompletedPage.getAwardsInProgress().isEmpty()) {
                                UnitCompletedActivity unitCompletedActivity = this;
                                AwardProgressComponent awardProgressComponent = new AwardProgressComponent(unitCompletedActivity, null, 0, 6, null);
                                AwardProgressComponent awardProgressComponent2 = awardProgressComponent;
                                awardProgressComponent2.setPadding(awardProgressComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity).top, awardProgressComponent2.getPaddingRight(), awardProgressComponent2.getPaddingBottom());
                                awardProgressComponent.setData(unitCompletedPage.getAwardsInProgress());
                                arrayList.add(awardProgressComponent);
                            }
                        } else {
                            if (i != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (unitCompletedPage.getLeaderboardData() != null) {
                                UnitCompletedActivity unitCompletedActivity2 = this;
                                LeaderboardComponent leaderboardComponent = new LeaderboardComponent(unitCompletedActivity2, null, 0, 6, null);
                                leaderboardComponent.setTopPadding(ContextExtKt.getSystemInsets(unitCompletedActivity2).top);
                                leaderboardComponent.initCollapsableHeader();
                                leaderboardComponent.setData(unitCompletedPage.getLeaderboardData().getLeaderboardEndTimestamp(), unitCompletedPage.getLeaderboardData().getLeaderboardLeagues(), unitCompletedPage.getLeaderboardData().getLeaderboardUsers());
                                arrayList.add(leaderboardComponent);
                            }
                        }
                    } else if (unitCompletedPage.getEarnedAward() != null) {
                        UnitCompletedActivity unitCompletedActivity3 = this;
                        AchievementComponent achievementComponent = new AchievementComponent(unitCompletedActivity3, null, 0, 6, null);
                        AchievementComponent achievementComponent2 = achievementComponent;
                        achievementComponent2.setPadding(achievementComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity3).top, achievementComponent2.getPaddingRight(), achievementComponent2.getPaddingBottom());
                        achievementComponent.showShareButton(true);
                        achievementComponent.setOnShareClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit displayViewPager$lambda$0$2$0;
                                displayViewPager$lambda$0$2$0 = UnitCompletedActivity.displayViewPager$lambda$0$2$0(UnitCompletedActivity.this, unitCompletedPage);
                                return displayViewPager$lambda$0$2$0;
                            }
                        });
                        achievementComponent.showTitle(false);
                        achievementComponent.setLogo(unitCompletedPage.getEarnedAward().getBigImage());
                        achievementComponent.setKind(unitCompletedPage.getEarnedAward().getKind());
                        achievementComponent.setLevel(unitCompletedPage.getEarnedAward().getLevel());
                        achievementComponent.setResult(unitCompletedPage.getEarnedAward().getKind(), unitCompletedPage.getEarnedAward().getTotalAmount());
                        arrayList.add(achievementComponent);
                    }
                } else if (unitCompletedPage.getSectionData() != null) {
                    UnitCompletedActivity unitCompletedActivity4 = this;
                    SectionCompletedComponent sectionCompletedComponent = new SectionCompletedComponent(unitCompletedActivity4, null, 0, 6, null);
                    SectionCompletedComponent sectionCompletedComponent2 = sectionCompletedComponent;
                    sectionCompletedComponent2.setPadding(sectionCompletedComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity4).top, sectionCompletedComponent2.getPaddingRight(), sectionCompletedComponent2.getPaddingBottom());
                    sectionCompletedComponent.setData(unitCompletedPage.getSectionData());
                    arrayList.add(sectionCompletedComponent);
                }
            } else if (unitCompletedPage.getUnitData() != null) {
                UnitCompletedActivity unitCompletedActivity5 = this;
                UnitCompletedComponent unitCompletedComponent = new UnitCompletedComponent(unitCompletedActivity5, null, 0, 6, null);
                UnitCompletedComponent unitCompletedComponent2 = unitCompletedComponent;
                unitCompletedComponent2.setPadding(unitCompletedComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity5).top, unitCompletedComponent2.getPaddingRight(), unitCompletedComponent2.getPaddingBottom());
                unitCompletedComponent.setCountText(unitCompletedPage.getUnitData().getUnitNumber());
                unitCompletedComponent.setOnShareClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit displayViewPager$lambda$0$0$0;
                        displayViewPager$lambda$0$0$0 = UnitCompletedActivity.displayViewPager$lambda$0$0$0(UnitCompletedActivity.this, unitCompletedPage);
                        return displayViewPager$lambda$0$0$0;
                    }
                });
                arrayList.add(unitCompletedComponent);
            }
        }
        final ActivityUnitCompletedBinding activityUnitCompletedBinding = this.binding;
        if (activityUnitCompletedBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUnitCompletedBinding = null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            UnitCompletedActivity unitCompletedActivity6 = this;
            int dip2px = UIHelper.dip2px(unitCompletedActivity6, 8.0f);
            ImageView imageView = new ImageView(unitCompletedActivity6);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(dip2px, dip2px));
            imageView.setImageResource(R.drawable.tab_selector);
            TabLayout.Tab newTab = activityUnitCompletedBinding.tabLayout.newTab();
            Intrinsics.checkNotNullExpressionValue(newTab, "newTab(...)");
            newTab.setCustomView(imageView);
            activityUnitCompletedBinding.tabLayout.addTab(newTab);
        }
        ArrayList touchables = activityUnitCompletedBinding.tabLayout.getTouchables();
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)");
        Iterator it = touchables.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setClickable(false);
        }
        activityUnitCompletedBinding.viewPager.setOffscreenPageLimit(arrayList.size() - 1);
        RtlViewPager rtlViewPager = activityUnitCompletedBinding.viewPager;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        rtlViewPager.setAdapter(new ViewPagerAdapter(arrayList, ResourcesExtKt.isRtl(resources)));
        activityUnitCompletedBinding.viewPager.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                UnitCompletedActivity.displayViewPager$lambda$1$2(ActivityUnitCompletedBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayViewPager$lambda$0$0$0(UnitCompletedActivity unitCompletedActivity, UnitCompletedPage unitCompletedPage) {
        UnitCompletedInteractorInput unitCompletedInteractorInput = unitCompletedActivity.interactor;
        if (unitCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            unitCompletedInteractorInput = null;
        }
        unitCompletedInteractorInput.shareUnitCompleted(unitCompletedPage.getUnitData().getShareImageUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayViewPager$lambda$0$2$0(UnitCompletedActivity unitCompletedActivity, UnitCompletedPage unitCompletedPage) {
        UnitCompletedInteractorInput unitCompletedInteractorInput = unitCompletedActivity.interactor;
        if (unitCompletedInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            unitCompletedInteractorInput = null;
        }
        unitCompletedInteractorInput.shareAchievement(unitCompletedPage.getEarnedAward());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayViewPager$lambda$1$2(ActivityUnitCompletedBinding activityUnitCompletedBinding) {
        activityUnitCompletedBinding.viewPager.setCurrentItem(0, false);
        activityUnitCompletedBinding.loader.setVisibility(8);
    }
}
