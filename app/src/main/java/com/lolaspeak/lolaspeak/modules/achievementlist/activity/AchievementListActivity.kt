package com.lolaspeak.lolaspeak.modules.achievementlist.activity;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievementlist.AchievementListConfigurator;
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter;
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput;
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouterInput;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementListActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/activity/AchievementListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/activity/AchievementListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/interactor/AchievementListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/router/AchievementListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityAchievementListBinding;", "achievementsHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/GenericListHeaderAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayAchievements", "items", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayCourse", "courseId", "", "displayAchievement", "item", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementListActivity extends LocalizedActivity implements AchievementListActivityInput {
    public static final String ACHIEVEMENTS_LIST_EXTRA = "ACHIEVEMENTS_LIST_EXTRA";
    private GenericListHeaderAdapter achievementsHeaderAdapter;
    private ActivityAchievementListBinding binding;
    private AchievementListInteractorInput interactor;
    private AchievementListRouterInput router;

    /* compiled from: AchievementListActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AchievementKind.values().length];
            try {
                iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAchievementListBinding inflate = ActivityAchievementListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        AchievementListInteractorInput achievementListInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!ResourcesExtKt.isRtl(resources)) {
            Slidr.attach(this);
        }
        AchievementListConfigurator.INSTANCE.configure(this);
        configureView();
        AchievementListInteractorInput achievementListInteractorInput2 = this.interactor;
        if (achievementListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            achievementListInteractorInput = achievementListInteractorInput2;
        }
        achievementListInteractorInput.initialize();
    }

    public final void configure(AchievementListInteractorInput interactor, AchievementListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityAchievementListBinding activityAchievementListBinding = this.binding;
        ActivityAchievementListBinding activityAchievementListBinding2 = null;
        if (activityAchievementListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityAchievementListBinding.awardsRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = AchievementListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, 3, 1, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity$configureView$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return position == 0 ? 3 : 1;
            }
        });
        ActivityAchievementListBinding activityAchievementListBinding3 = this.binding;
        if (activityAchievementListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAchievementListBinding2 = activityAchievementListBinding3;
        }
        activityAchievementListBinding2.awardsRecyclerView.setLayoutManager(gridLayoutManager);
        this.achievementsHeaderAdapter = new GenericListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1;
                configureView$lambda$1 = AchievementListActivity.configureView$lambda$1(AchievementListActivity.this);
                return configureView$lambda$1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(AchievementListActivity achievementListActivity) {
        AchievementListInteractorInput achievementListInteractorInput = achievementListActivity.interactor;
        if (achievementListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            achievementListInteractorInput = null;
        }
        achievementListInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
    public void close() {
        AchievementListRouterInput achievementListRouterInput = this.router;
        if (achievementListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            achievementListRouterInput = null;
        }
        achievementListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
    public void displayAchievements(List<AchievementItem> items) {
        AchievementKind achievementKind;
        int i;
        Intrinsics.checkNotNullParameter(items, "items");
        AchievementItem achievementItem = (AchievementItem) CollectionsKt.firstOrNull((List) items);
        if (achievementItem == null || (achievementKind = achievementItem.getKind()) == null) {
            achievementKind = AchievementKind.LOSCAR_AWARDS;
        }
        GenericListHeaderAdapter genericListHeaderAdapter = this.achievementsHeaderAdapter;
        GenericListHeaderAdapter genericListHeaderAdapter2 = null;
        if (genericListHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("achievementsHeaderAdapter");
            genericListHeaderAdapter = null;
        }
        Resources resources = getResources();
        switch (WhenMappings.$EnumSwitchMapping$0[achievementKind.ordinal()]) {
            case 1:
                i = R.string.screen_profile_progress_hall_of_fame_loscar_awards;
                break;
            case 2:
                i = R.string.achievements_lord_of_time_title;
                break;
            case 3:
                i = R.string.achievements_pronunciation_guru_title;
                break;
            case 4:
                i = R.string.achievements_speaking_master_title;
                break;
            case 5:
                i = R.string.achievements_streak_power_title;
                break;
            case 6:
                i = R.string.achievements_word_wizard_title;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        genericListHeaderAdapter.setTitleText(string);
        AchievementListAdapter achievementListAdapter = new AchievementListAdapter(null, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayAchievements$lambda$0;
                displayAchievements$lambda$0 = AchievementListActivity.displayAchievements$lambda$0(AchievementListActivity.this, (AchievementItem) obj);
                return displayAchievements$lambda$0;
            }
        }, true, 1, null);
        ActivityAchievementListBinding activityAchievementListBinding = this.binding;
        if (activityAchievementListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAchievementListBinding = null;
        }
        RecyclerView recyclerView = activityAchievementListBinding.awardsRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        GenericListHeaderAdapter genericListHeaderAdapter3 = this.achievementsHeaderAdapter;
        if (genericListHeaderAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("achievementsHeaderAdapter");
        } else {
            genericListHeaderAdapter2 = genericListHeaderAdapter3;
        }
        adapterArr[0] = genericListHeaderAdapter2;
        adapterArr[1] = achievementListAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
        achievementListAdapter.submitList(items);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayAchievements$lambda$0(AchievementListActivity achievementListActivity, AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AchievementListInteractorInput achievementListInteractorInput = achievementListActivity.interactor;
        if (achievementListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            achievementListInteractorInput = null;
        }
        achievementListInteractorInput.openAchievement(it);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
    public void displayCourse(int courseId) {
        AchievementListRouterInput achievementListRouterInput = this.router;
        if (achievementListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            achievementListRouterInput = null;
        }
        achievementListRouterInput.openCourse(courseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput
    public void displayAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        AchievementListRouterInput achievementListRouterInput = this.router;
        if (achievementListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            achievementListRouterInput = null;
        }
        achievementListRouterInput.openAchievement(item);
    }
}
