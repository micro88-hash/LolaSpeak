package com.lolaspeak.lolaspeak.modules.halloffame.activity;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.ActivityHallOfFameBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter;
import com.lolaspeak.lolaspeak.modules.halloffame.HallOfFameConfigurator;
import com.lolaspeak.lolaspeak.modules.halloffame.components.HallOfFameAchievementsContainer;
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput;
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HallOfFameActivity.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\b\u0010\u001b\u001a\u00020\u0012H\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0018\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020!H\u0002J\u0016\u0010&\u001a\u00020\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0010\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020!H\u0016J\u0016\u0010,\u001a\u00020\u00122\f\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0016\u0010.\u001a\u00020\u00122\f\u0010/\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0016\u00100\u001a\u00020\u00122\f\u00101\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0016\u00102\u001a\u00020\u00122\f\u00103\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0016\u00104\u001a\u00020\u00122\f\u00105\u001a\b\u0012\u0004\u0012\u0002060(H\u0016J\u0018\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u0012H\u0014J\b\u0010<\u001a\u00020\u0012H\u0016J\u0010\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020:H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/activity/HallOfFameActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/halloffame/activity/HallOfFameActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/halloffame/interactor/HallOfFameInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/halloffame/router/HallOfFameRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityHallOfFameBinding;", "loscarAwardsAdapter", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter;", "lordOfTimeAdapter", "pronunciationGuruAdapter", "speakingMasterAdapter", "streakPowerAdapter", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "configure", "configureLoscarAwards", "configureLordOfTime", "configurePronunciationGuru", "configureSpeakingMaster", "configureStreakPower", "getLinearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getItemDecoration", "Lcom/lolaspeak/lolaspeak/components/RecyclerViewSpacerItemDecoration;", "horizontalSpacing", "", "smoothScrollToPosition", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "position", "displayLoscarAwards", "loscarAwardsItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayCourse", "courseId", "displayLordOfTime", "lordOfTimeItems", "displayPronunciationGuru", "pronunciationGuruItems", "displaySpeakingMaster", "speakingMasterItems", "displayStreakPower", "streakPowerItems", "displayAchievementsList", "achievements", "Landroid/os/Parcelable;", "displayAchievement", "item", "isNew", "", "onResume", "close", "displayLoaderState", "visible", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameActivity extends LocalizedActivity implements HallOfFameActivityInput {
    private ActivityHallOfFameBinding binding;
    private HallOfFameInteractorInput interactor;
    private AchievementListAdapter lordOfTimeAdapter;
    private AchievementListAdapter loscarAwardsAdapter;
    private AchievementListAdapter pronunciationGuruAdapter;
    private HallOfFameRouterInput router;
    private AchievementListAdapter speakingMasterAdapter;
    private AchievementListAdapter streakPowerAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityHallOfFameBinding inflate = ActivityHallOfFameBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        HallOfFameConfigurator.INSTANCE.configure(this);
        configureView();
    }

    private final void configureView() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HallOfFameActivity.configureView$lambda$0(HallOfFameActivity.this, view);
            }
        });
        configureLoscarAwards();
        configureLordOfTime();
        configurePronunciationGuru();
        configureSpeakingMaster();
        configureStreakPower();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(HallOfFameActivity hallOfFameActivity, View view) {
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.close();
    }

    public final void configure(HallOfFameInteractorInput interactor, HallOfFameRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureLoscarAwards() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        AchievementListAdapter achievementListAdapter = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.loscarAwardsContainer.setOnHeaderClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureLoscarAwards$lambda$0;
                configureLoscarAwards$lambda$0 = HallOfFameActivity.configureLoscarAwards$lambda$0(HallOfFameActivity.this);
                return configureLoscarAwards$lambda$0;
            }
        });
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        activityHallOfFameBinding2.loscarAwardsRecyclerView.addItemDecoration(getItemDecoration(44));
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        activityHallOfFameBinding3.loscarAwardsRecyclerView.setLayoutManager(getLinearLayoutManager());
        this.loscarAwardsAdapter = new AchievementListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureLoscarAwards$lambda$1;
                configureLoscarAwards$lambda$1 = HallOfFameActivity.configureLoscarAwards$lambda$1(HallOfFameActivity.this, (AchievementKind) obj);
                return configureLoscarAwards$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureLoscarAwards$lambda$2;
                configureLoscarAwards$lambda$2 = HallOfFameActivity.configureLoscarAwards$lambda$2(HallOfFameActivity.this, (AchievementItem) obj);
                return configureLoscarAwards$lambda$2;
            }
        }, false, 4, null);
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView recyclerView = activityHallOfFameBinding4.loscarAwardsRecyclerView;
        AchievementListAdapter achievementListAdapter2 = this.loscarAwardsAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter");
        } else {
            achievementListAdapter = achievementListAdapter2;
        }
        recyclerView.setAdapter(achievementListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLoscarAwards$lambda$0(HallOfFameActivity hallOfFameActivity) {
        ActivityHallOfFameBinding activityHallOfFameBinding = hallOfFameActivity.binding;
        HallOfFameInteractorInput hallOfFameInteractorInput = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        HallOfFameAchievementsContainer loscarAwardsContainer = activityHallOfFameBinding.loscarAwardsContainer;
        Intrinsics.checkNotNullExpressionValue(loscarAwardsContainer, "loscarAwardsContainer");
        ViewExtKt.performHapticFeedback(loscarAwardsContainer);
        HallOfFameInteractorInput hallOfFameInteractorInput2 = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            hallOfFameInteractorInput = hallOfFameInteractorInput2;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.LOSCAR_AWARDS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLoscarAwards$lambda$1(HallOfFameActivity hallOfFameActivity, AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.LOSCAR_AWARDS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLoscarAwards$lambda$2(HallOfFameActivity hallOfFameActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    private final void configureLordOfTime() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        AchievementListAdapter achievementListAdapter = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.lordOfTimeContainer.setOnHeaderClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureLordOfTime$lambda$0;
                configureLordOfTime$lambda$0 = HallOfFameActivity.configureLordOfTime$lambda$0(HallOfFameActivity.this);
                return configureLordOfTime$lambda$0;
            }
        });
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        activityHallOfFameBinding2.lordOfTimeRecyclerView.addItemDecoration(getItemDecoration(8));
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        activityHallOfFameBinding3.lordOfTimeRecyclerView.setLayoutManager(getLinearLayoutManager());
        this.lordOfTimeAdapter = new AchievementListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureLordOfTime$lambda$1;
                configureLordOfTime$lambda$1 = HallOfFameActivity.configureLordOfTime$lambda$1(HallOfFameActivity.this, (AchievementKind) obj);
                return configureLordOfTime$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureLordOfTime$lambda$2;
                configureLordOfTime$lambda$2 = HallOfFameActivity.configureLordOfTime$lambda$2(HallOfFameActivity.this, (AchievementItem) obj);
                return configureLordOfTime$lambda$2;
            }
        }, false, 4, null);
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView recyclerView = activityHallOfFameBinding4.lordOfTimeRecyclerView;
        AchievementListAdapter achievementListAdapter2 = this.lordOfTimeAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter");
        } else {
            achievementListAdapter = achievementListAdapter2;
        }
        recyclerView.setAdapter(achievementListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLordOfTime$lambda$0(HallOfFameActivity hallOfFameActivity) {
        ActivityHallOfFameBinding activityHallOfFameBinding = hallOfFameActivity.binding;
        HallOfFameInteractorInput hallOfFameInteractorInput = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        HallOfFameAchievementsContainer lordOfTimeContainer = activityHallOfFameBinding.lordOfTimeContainer;
        Intrinsics.checkNotNullExpressionValue(lordOfTimeContainer, "lordOfTimeContainer");
        ViewExtKt.performHapticFeedback(lordOfTimeContainer);
        HallOfFameInteractorInput hallOfFameInteractorInput2 = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            hallOfFameInteractorInput = hallOfFameInteractorInput2;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.LORD_OF_TIME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLordOfTime$lambda$1(HallOfFameActivity hallOfFameActivity, AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.LORD_OF_TIME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureLordOfTime$lambda$2(HallOfFameActivity hallOfFameActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    private final void configurePronunciationGuru() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        AchievementListAdapter achievementListAdapter = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.pronunciationGuruContainer.setOnHeaderClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configurePronunciationGuru$lambda$0;
                configurePronunciationGuru$lambda$0 = HallOfFameActivity.configurePronunciationGuru$lambda$0(HallOfFameActivity.this);
                return configurePronunciationGuru$lambda$0;
            }
        });
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        activityHallOfFameBinding2.pronunciationGuruRecyclerView.addItemDecoration(getItemDecoration(8));
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        activityHallOfFameBinding3.pronunciationGuruRecyclerView.setLayoutManager(getLinearLayoutManager());
        this.pronunciationGuruAdapter = new AchievementListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configurePronunciationGuru$lambda$1;
                configurePronunciationGuru$lambda$1 = HallOfFameActivity.configurePronunciationGuru$lambda$1(HallOfFameActivity.this, (AchievementKind) obj);
                return configurePronunciationGuru$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configurePronunciationGuru$lambda$2;
                configurePronunciationGuru$lambda$2 = HallOfFameActivity.configurePronunciationGuru$lambda$2(HallOfFameActivity.this, (AchievementItem) obj);
                return configurePronunciationGuru$lambda$2;
            }
        }, false, 4, null);
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView recyclerView = activityHallOfFameBinding4.pronunciationGuruRecyclerView;
        AchievementListAdapter achievementListAdapter2 = this.pronunciationGuruAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter");
        } else {
            achievementListAdapter = achievementListAdapter2;
        }
        recyclerView.setAdapter(achievementListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configurePronunciationGuru$lambda$0(HallOfFameActivity hallOfFameActivity) {
        ActivityHallOfFameBinding activityHallOfFameBinding = hallOfFameActivity.binding;
        HallOfFameInteractorInput hallOfFameInteractorInput = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        HallOfFameAchievementsContainer pronunciationGuruContainer = activityHallOfFameBinding.pronunciationGuruContainer;
        Intrinsics.checkNotNullExpressionValue(pronunciationGuruContainer, "pronunciationGuruContainer");
        ViewExtKt.performHapticFeedback(pronunciationGuruContainer);
        HallOfFameInteractorInput hallOfFameInteractorInput2 = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            hallOfFameInteractorInput = hallOfFameInteractorInput2;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.PRONUNCIATION_GURU);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configurePronunciationGuru$lambda$1(HallOfFameActivity hallOfFameActivity, AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.PRONUNCIATION_GURU);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configurePronunciationGuru$lambda$2(HallOfFameActivity hallOfFameActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    private final void configureSpeakingMaster() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        AchievementListAdapter achievementListAdapter = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.speakingMasterContainer.setOnHeaderClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureSpeakingMaster$lambda$0;
                configureSpeakingMaster$lambda$0 = HallOfFameActivity.configureSpeakingMaster$lambda$0(HallOfFameActivity.this);
                return configureSpeakingMaster$lambda$0;
            }
        });
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        activityHallOfFameBinding2.speakingMasterRecyclerView.addItemDecoration(getItemDecoration(8));
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        activityHallOfFameBinding3.speakingMasterRecyclerView.setLayoutManager(getLinearLayoutManager());
        this.speakingMasterAdapter = new AchievementListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureSpeakingMaster$lambda$1;
                configureSpeakingMaster$lambda$1 = HallOfFameActivity.configureSpeakingMaster$lambda$1(HallOfFameActivity.this, (AchievementKind) obj);
                return configureSpeakingMaster$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureSpeakingMaster$lambda$2;
                configureSpeakingMaster$lambda$2 = HallOfFameActivity.configureSpeakingMaster$lambda$2(HallOfFameActivity.this, (AchievementItem) obj);
                return configureSpeakingMaster$lambda$2;
            }
        }, false, 4, null);
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView recyclerView = activityHallOfFameBinding4.speakingMasterRecyclerView;
        AchievementListAdapter achievementListAdapter2 = this.speakingMasterAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter");
        } else {
            achievementListAdapter = achievementListAdapter2;
        }
        recyclerView.setAdapter(achievementListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureSpeakingMaster$lambda$0(HallOfFameActivity hallOfFameActivity) {
        ActivityHallOfFameBinding activityHallOfFameBinding = hallOfFameActivity.binding;
        HallOfFameInteractorInput hallOfFameInteractorInput = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        HallOfFameAchievementsContainer speakingMasterContainer = activityHallOfFameBinding.speakingMasterContainer;
        Intrinsics.checkNotNullExpressionValue(speakingMasterContainer, "speakingMasterContainer");
        ViewExtKt.performHapticFeedback(speakingMasterContainer);
        HallOfFameInteractorInput hallOfFameInteractorInput2 = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            hallOfFameInteractorInput = hallOfFameInteractorInput2;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.SPEAKING_MASTER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureSpeakingMaster$lambda$1(HallOfFameActivity hallOfFameActivity, AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.SPEAKING_MASTER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureSpeakingMaster$lambda$2(HallOfFameActivity hallOfFameActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    private final void configureStreakPower() {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        AchievementListAdapter achievementListAdapter = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        activityHallOfFameBinding.streakPowerContainer.setOnHeaderClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureStreakPower$lambda$0;
                configureStreakPower$lambda$0 = HallOfFameActivity.configureStreakPower$lambda$0(HallOfFameActivity.this);
                return configureStreakPower$lambda$0;
            }
        });
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        activityHallOfFameBinding2.streakPowerRecyclerView.addItemDecoration(getItemDecoration(8));
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        activityHallOfFameBinding3.streakPowerRecyclerView.setLayoutManager(getLinearLayoutManager());
        this.streakPowerAdapter = new AchievementListAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureStreakPower$lambda$1;
                configureStreakPower$lambda$1 = HallOfFameActivity.configureStreakPower$lambda$1(HallOfFameActivity.this, (AchievementKind) obj);
                return configureStreakPower$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureStreakPower$lambda$2;
                configureStreakPower$lambda$2 = HallOfFameActivity.configureStreakPower$lambda$2(HallOfFameActivity.this, (AchievementItem) obj);
                return configureStreakPower$lambda$2;
            }
        }, false, 4, null);
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView recyclerView = activityHallOfFameBinding4.streakPowerRecyclerView;
        AchievementListAdapter achievementListAdapter2 = this.streakPowerAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter");
        } else {
            achievementListAdapter = achievementListAdapter2;
        }
        recyclerView.setAdapter(achievementListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureStreakPower$lambda$0(HallOfFameActivity hallOfFameActivity) {
        ActivityHallOfFameBinding activityHallOfFameBinding = hallOfFameActivity.binding;
        HallOfFameInteractorInput hallOfFameInteractorInput = null;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        HallOfFameAchievementsContainer streakPowerContainer = activityHallOfFameBinding.streakPowerContainer;
        Intrinsics.checkNotNullExpressionValue(streakPowerContainer, "streakPowerContainer");
        ViewExtKt.performHapticFeedback(streakPowerContainer);
        HallOfFameInteractorInput hallOfFameInteractorInput2 = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            hallOfFameInteractorInput = hallOfFameInteractorInput2;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.STREAKS_POWER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureStreakPower$lambda$1(HallOfFameActivity hallOfFameActivity, AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievementList(AchievementKind.STREAKS_POWER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureStreakPower$lambda$2(HallOfFameActivity hallOfFameActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HallOfFameInteractorInput hallOfFameInteractorInput = hallOfFameActivity.interactor;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    private final LinearLayoutManager getLinearLayoutManager() {
        return new LinearLayoutManager(this, 0, false);
    }

    private final RecyclerViewSpacerItemDecoration getItemDecoration(int horizontalSpacing) {
        return new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(this, horizontalSpacing), false, 5, null);
    }

    private final void smoothScrollToPosition(final RecyclerView recyclerView, final int position) {
        final LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(this) { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$smoothScrollToPosition$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int getHorizontalSnapPreference() {
                return -1;
            }

            {
                super(this);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }
        };
        recyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                HallOfFameActivity.smoothScrollToPosition$lambda$0(RecyclerView.SmoothScroller.this, position, recyclerView);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToPosition$lambda$0(RecyclerView.SmoothScroller smoothScroller, int i, RecyclerView recyclerView) {
        smoothScroller.setTargetPosition(i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.startSmoothScroll(smoothScroller);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayLoscarAwards(List<AchievementItem> loscarAwardsItems) {
        Intrinsics.checkNotNullParameter(loscarAwardsItems, "loscarAwardsItems");
        AchievementListAdapter achievementListAdapter = this.loscarAwardsAdapter;
        AchievementListAdapter achievementListAdapter2 = null;
        if (achievementListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter");
            achievementListAdapter = null;
        }
        achievementListAdapter.submitList(loscarAwardsItems);
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView loscarAwardsRecyclerView = activityHallOfFameBinding.loscarAwardsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(loscarAwardsRecyclerView, "loscarAwardsRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.loscarAwardsAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter");
        } else {
            achievementListAdapter2 = achievementListAdapter3;
        }
        smoothScrollToPosition(loscarAwardsRecyclerView, achievementListAdapter2.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayCourse(int courseId) {
        HallOfFameRouterInput hallOfFameRouterInput = this.router;
        if (hallOfFameRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            hallOfFameRouterInput = null;
        }
        hallOfFameRouterInput.openCourse(courseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayLordOfTime(List<AchievementItem> lordOfTimeItems) {
        Intrinsics.checkNotNullParameter(lordOfTimeItems, "lordOfTimeItems");
        AchievementListAdapter achievementListAdapter = this.lordOfTimeAdapter;
        AchievementListAdapter achievementListAdapter2 = null;
        if (achievementListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter");
            achievementListAdapter = null;
        }
        achievementListAdapter.submitList(lordOfTimeItems);
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView lordOfTimeRecyclerView = activityHallOfFameBinding.lordOfTimeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(lordOfTimeRecyclerView, "lordOfTimeRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.lordOfTimeAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter");
        } else {
            achievementListAdapter2 = achievementListAdapter3;
        }
        smoothScrollToPosition(lordOfTimeRecyclerView, achievementListAdapter2.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayPronunciationGuru(List<AchievementItem> pronunciationGuruItems) {
        Intrinsics.checkNotNullParameter(pronunciationGuruItems, "pronunciationGuruItems");
        AchievementListAdapter achievementListAdapter = this.pronunciationGuruAdapter;
        AchievementListAdapter achievementListAdapter2 = null;
        if (achievementListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter");
            achievementListAdapter = null;
        }
        achievementListAdapter.submitList(pronunciationGuruItems);
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView pronunciationGuruRecyclerView = activityHallOfFameBinding.pronunciationGuruRecyclerView;
        Intrinsics.checkNotNullExpressionValue(pronunciationGuruRecyclerView, "pronunciationGuruRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.pronunciationGuruAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter");
        } else {
            achievementListAdapter2 = achievementListAdapter3;
        }
        smoothScrollToPosition(pronunciationGuruRecyclerView, achievementListAdapter2.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displaySpeakingMaster(List<AchievementItem> speakingMasterItems) {
        Intrinsics.checkNotNullParameter(speakingMasterItems, "speakingMasterItems");
        AchievementListAdapter achievementListAdapter = this.speakingMasterAdapter;
        AchievementListAdapter achievementListAdapter2 = null;
        if (achievementListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter");
            achievementListAdapter = null;
        }
        achievementListAdapter.submitList(speakingMasterItems);
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView speakingMasterRecyclerView = activityHallOfFameBinding.speakingMasterRecyclerView;
        Intrinsics.checkNotNullExpressionValue(speakingMasterRecyclerView, "speakingMasterRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.speakingMasterAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter");
        } else {
            achievementListAdapter2 = achievementListAdapter3;
        }
        smoothScrollToPosition(speakingMasterRecyclerView, achievementListAdapter2.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayStreakPower(List<AchievementItem> streakPowerItems) {
        Intrinsics.checkNotNullParameter(streakPowerItems, "streakPowerItems");
        AchievementListAdapter achievementListAdapter = this.streakPowerAdapter;
        AchievementListAdapter achievementListAdapter2 = null;
        if (achievementListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter");
            achievementListAdapter = null;
        }
        achievementListAdapter.submitList(streakPowerItems);
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView streakPowerRecyclerView = activityHallOfFameBinding.streakPowerRecyclerView;
        Intrinsics.checkNotNullExpressionValue(streakPowerRecyclerView, "streakPowerRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.streakPowerAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter");
        } else {
            achievementListAdapter2 = achievementListAdapter3;
        }
        smoothScrollToPosition(streakPowerRecyclerView, achievementListAdapter2.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayAchievementsList(List<? extends Parcelable> achievements) {
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        HallOfFameRouterInput hallOfFameRouterInput = this.router;
        if (hallOfFameRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            hallOfFameRouterInput = null;
        }
        hallOfFameRouterInput.openAchievementsList(achievements);
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayAchievement(AchievementItem item, boolean isNew) {
        Intrinsics.checkNotNullParameter(item, "item");
        HallOfFameRouterInput hallOfFameRouterInput = this.router;
        if (hallOfFameRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            hallOfFameRouterInput = null;
        }
        hallOfFameRouterInput.openAchievement(item, isNew);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        HallOfFameInteractorInput hallOfFameInteractorInput = this.interactor;
        AchievementListAdapter achievementListAdapter = null;
        if (hallOfFameInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            hallOfFameInteractorInput = null;
        }
        hallOfFameInteractorInput.onResume();
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        RecyclerView loscarAwardsRecyclerView = activityHallOfFameBinding.loscarAwardsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(loscarAwardsRecyclerView, "loscarAwardsRecyclerView");
        AchievementListAdapter achievementListAdapter2 = this.loscarAwardsAdapter;
        if (achievementListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter");
            achievementListAdapter2 = null;
        }
        smoothScrollToPosition(loscarAwardsRecyclerView, achievementListAdapter2.getInProgressItemPosition());
        ActivityHallOfFameBinding activityHallOfFameBinding2 = this.binding;
        if (activityHallOfFameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding2 = null;
        }
        RecyclerView lordOfTimeRecyclerView = activityHallOfFameBinding2.lordOfTimeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(lordOfTimeRecyclerView, "lordOfTimeRecyclerView");
        AchievementListAdapter achievementListAdapter3 = this.lordOfTimeAdapter;
        if (achievementListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter");
            achievementListAdapter3 = null;
        }
        smoothScrollToPosition(lordOfTimeRecyclerView, achievementListAdapter3.getInProgressItemPosition());
        ActivityHallOfFameBinding activityHallOfFameBinding3 = this.binding;
        if (activityHallOfFameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding3 = null;
        }
        RecyclerView pronunciationGuruRecyclerView = activityHallOfFameBinding3.pronunciationGuruRecyclerView;
        Intrinsics.checkNotNullExpressionValue(pronunciationGuruRecyclerView, "pronunciationGuruRecyclerView");
        AchievementListAdapter achievementListAdapter4 = this.pronunciationGuruAdapter;
        if (achievementListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter");
            achievementListAdapter4 = null;
        }
        smoothScrollToPosition(pronunciationGuruRecyclerView, achievementListAdapter4.getInProgressItemPosition());
        ActivityHallOfFameBinding activityHallOfFameBinding4 = this.binding;
        if (activityHallOfFameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding4 = null;
        }
        RecyclerView speakingMasterRecyclerView = activityHallOfFameBinding4.speakingMasterRecyclerView;
        Intrinsics.checkNotNullExpressionValue(speakingMasterRecyclerView, "speakingMasterRecyclerView");
        AchievementListAdapter achievementListAdapter5 = this.speakingMasterAdapter;
        if (achievementListAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter");
            achievementListAdapter5 = null;
        }
        smoothScrollToPosition(speakingMasterRecyclerView, achievementListAdapter5.getInProgressItemPosition());
        ActivityHallOfFameBinding activityHallOfFameBinding5 = this.binding;
        if (activityHallOfFameBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding5 = null;
        }
        RecyclerView streakPowerRecyclerView = activityHallOfFameBinding5.streakPowerRecyclerView;
        Intrinsics.checkNotNullExpressionValue(streakPowerRecyclerView, "streakPowerRecyclerView");
        AchievementListAdapter achievementListAdapter6 = this.streakPowerAdapter;
        if (achievementListAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter");
        } else {
            achievementListAdapter = achievementListAdapter6;
        }
        smoothScrollToPosition(streakPowerRecyclerView, achievementListAdapter.getInProgressItemPosition());
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void close() {
        HallOfFameRouterInput hallOfFameRouterInput = this.router;
        if (hallOfFameRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            hallOfFameRouterInput = null;
        }
        hallOfFameRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityHallOfFameBinding activityHallOfFameBinding = this.binding;
        if (activityHallOfFameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHallOfFameBinding = null;
        }
        FrameLayout loader = activityHallOfFameBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }
}
