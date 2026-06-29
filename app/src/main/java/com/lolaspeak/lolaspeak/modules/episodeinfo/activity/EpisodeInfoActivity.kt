package com.lolaspeak.lolaspeak.modules.episodeinfo.activity;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityEpisodeInfoBinding;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.EpisodeInfoConfigurator;
import com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter;
import com.lolaspeak.lolaspeak.modules.episodeinfo.interactor.EpisodeInfoInteractorInput;
import com.lolaspeak.lolaspeak.modules.episodeinfo.model.EpisodeInfoItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.router.EpisodeInfoRouterInput;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoActivity.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0014J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\u000fH\u0002J\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\"\u001a\u00020\u000fH\u0016J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0016J \u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001dH\u0016J\b\u0010.\u001a\u00020\u000fH\u0016J\u0010\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u000fH\u0016J\b\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020\u000fH\u0016J\b\u00105\u001a\u00020\u000fH\u0016J\b\u00106\u001a\u00020\u000fH\u0016J\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivityInput;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter$OnItemClickListener;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/interactor/EpisodeInfoInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/router/EpisodeInfoRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityEpisodeInfoBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/adapters/EpisodeInfoViewAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "configure", "configureView", "displayButtons", "title", "", "list", "", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/model/EpisodeInfoItem;", "displayPractice", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayTips", "displayOscar", "displayLoader", "displayReview", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "displayPronunciation", "displayAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "closeActivity", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "onPracticeRequested", "onOscarRequested", "onTipsRequested", "onPronunciationRequested", "onRecordingRequested", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoActivity extends LocalizedActivity implements EpisodeInfoActivityInput, EpisodeInfoViewAdapter.OnItemClickListener {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    private EpisodeInfoViewAdapter adapter;
    private ActivityEpisodeInfoBinding binding;
    private EpisodeInfoInteractorInput interactor;
    private EpisodeInfoRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEpisodeInfoBinding inflate = ActivityEpisodeInfoBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        configureView();
        EpisodeInfoConfigurator.INSTANCE.configure(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onResume();
    }

    public final void configure(EpisodeInfoInteractorInput interactor, EpisodeInfoRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding = this.binding;
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding2 = null;
        if (activityEpisodeInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityEpisodeInfoBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = EpisodeInfoActivity.configureView$lambda$0(EpisodeInfoActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding3 = this.binding;
        if (activityEpisodeInfoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEpisodeInfoBinding2 = activityEpisodeInfoBinding3;
        }
        activityEpisodeInfoBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EpisodeInfoActivity.configureView$lambda$1(EpisodeInfoActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(EpisodeInfoActivity episodeInfoActivity, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding = episodeInfoActivity.binding;
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding2 = null;
        if (activityEpisodeInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding = null;
        }
        ConstraintLayout contentContainer = activityEpisodeInfoBinding.contentContainer;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        ConstraintLayout constraintLayout = contentContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding3 = episodeInfoActivity.binding;
        if (activityEpisodeInfoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityEpisodeInfoBinding2 = activityEpisodeInfoBinding3;
        }
        RecyclerView recyclerView = activityEpisodeInfoBinding2.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        RecyclerView recyclerView2 = recyclerView;
        recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(EpisodeInfoActivity episodeInfoActivity, View view) {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = episodeInfoActivity.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.requestCloseActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayButtons(String title, List<EpisodeInfoItem> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "list");
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding = this.binding;
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding2 = null;
        if (activityEpisodeInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding = null;
        }
        activityEpisodeInfoBinding.titleLabel.setText(title);
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding3 = this.binding;
        if (activityEpisodeInfoBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding3 = null;
        }
        activityEpisodeInfoBinding3.loader.setVisibility(8);
        EpisodeInfoViewAdapter episodeInfoViewAdapter = this.adapter;
        if (episodeInfoViewAdapter == null) {
            this.adapter = new EpisodeInfoViewAdapter(list, this);
            ActivityEpisodeInfoBinding activityEpisodeInfoBinding4 = this.binding;
            if (activityEpisodeInfoBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityEpisodeInfoBinding4 = null;
            }
            activityEpisodeInfoBinding4.recyclerView.setLayoutManager(new LinearLayoutManager(this));
            ActivityEpisodeInfoBinding activityEpisodeInfoBinding5 = this.binding;
            if (activityEpisodeInfoBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityEpisodeInfoBinding2 = activityEpisodeInfoBinding5;
            }
            activityEpisodeInfoBinding2.recyclerView.setAdapter(this.adapter);
            return;
        }
        Intrinsics.checkNotNull(episodeInfoViewAdapter);
        episodeInfoViewAdapter.update(list);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayPractice(int episodeId, Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openPractice(episodeId, source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayTips(int episodeId) {
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openTips(episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayOscar(int episodeId) {
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openOscar(episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayLoader() {
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding = this.binding;
        if (activityEpisodeInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding = null;
        }
        activityEpisodeInfoBinding.loader.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayReview(EpisodeInfoData episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openReview(episode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayPronunciation(int episodeId) {
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openPronunciation(episodeId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openAchievement(item);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
            if (episodeInfoRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                episodeInfoRouterInput = null;
            }
            episodeInfoRouterInput.openFeedbackModal(dialogKind, episodeId, courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void closeActivity() {
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        EpisodeInfoRouterInput episodeInfoRouterInput = this.router;
        if (episodeInfoRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            episodeInfoRouterInput = null;
        }
        episodeInfoRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter.OnItemClickListener
    public void onPracticeRequested() {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onPracticeRequested();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter.OnItemClickListener
    public void onOscarRequested() {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onOscarRequested();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter.OnItemClickListener
    public void onTipsRequested() {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onTipsRequested();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter.OnItemClickListener
    public void onPronunciationRequested() {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onPronunciationRequested();
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.adapters.EpisodeInfoViewAdapter.OnItemClickListener
    public void onRecordingRequested() {
        EpisodeInfoInteractorInput episodeInfoInteractorInput = this.interactor;
        if (episodeInfoInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            episodeInfoInteractorInput = null;
        }
        episodeInfoInteractorInput.onRecordingRequested();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        ActivityEpisodeInfoBinding activityEpisodeInfoBinding = this.binding;
        if (activityEpisodeInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEpisodeInfoBinding = null;
        }
        FrameLayout loader = activityEpisodeInfoBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        if (loader.getVisibility() == 8) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }
}
