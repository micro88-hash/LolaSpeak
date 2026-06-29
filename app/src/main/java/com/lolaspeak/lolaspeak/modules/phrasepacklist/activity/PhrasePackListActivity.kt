package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter;
import com.lolaspeak.lolaspeak.databinding.ActivityPhrasePackListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterResultContract;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.PhrasePackListConfigurator;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListActivity.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0016\u0010\u001e\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0014H\u0016J\b\u0010)\u001a\u00020\u0014H\u0016J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0011H\u0016J\u0010\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020.H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/activity/PhrasePackListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/interactor/PhrasePackListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/router/PhrasePackListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityPhrasePackListBinding;", "phrasePackListHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/SpeakListHeaderAdapter;", "phrasePackListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/adapters/PhrasePackListItemAdapter;", "contentFilterPickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "onResume", "close", "displayPhrasePack", "packId", "", "displayPhrasePacks", "packs", "", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayPaywall", "displayWinbackOffer", "displayContentFilterPicker", "contentFilterRequest", "displayContentFilter", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListActivity extends LocalizedActivity implements PhrasePackListActivityInput {
    private ActivityPhrasePackListBinding binding;
    private final ActivityResultLauncher<ContentFilterRequest> contentFilterPickerLauncher;
    private PhrasePackListInteractorInput interactor;
    private SpeakListHeaderAdapter phrasePackListHeaderAdapter;
    private PhrasePackListItemAdapter phrasePackListItemAdapter;
    private PhrasePackListRouterInput router;

    public PhrasePackListActivity() {
        ActivityResultLauncher<ContentFilterRequest> registerForActivityResult = registerForActivityResult(new ContentFilterResultContract(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PhrasePackListActivity.contentFilterPickerLauncher$lambda$0(PhrasePackListActivity.this, (ContentFilter) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.contentFilterPickerLauncher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void contentFilterPickerLauncher$lambda$0(PhrasePackListActivity phrasePackListActivity, ContentFilter contentFilter) {
        if (contentFilter != null) {
            PhrasePackListInteractorInput phrasePackListInteractorInput = phrasePackListActivity.interactor;
            if (phrasePackListInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                phrasePackListInteractorInput = null;
            }
            phrasePackListInteractorInput.updateContentFilter(contentFilter);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPhrasePackListBinding inflate = ActivityPhrasePackListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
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
        PhrasePackListConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(PhrasePackListInteractorInput interactor, PhrasePackListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityPhrasePackListBinding activityPhrasePackListBinding = this.binding;
        PhrasePackListItemAdapter phrasePackListItemAdapter = null;
        if (activityPhrasePackListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPhrasePackListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityPhrasePackListBinding.phrasePackListRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = PhrasePackListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, 2, 1, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$configureView$2
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                return position == 0 ? 2 : 1;
            }
        });
        ActivityPhrasePackListBinding activityPhrasePackListBinding2 = this.binding;
        if (activityPhrasePackListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPhrasePackListBinding2 = null;
        }
        activityPhrasePackListBinding2.phrasePackListRecyclerView.setLayoutManager(gridLayoutManager);
        ActivityPhrasePackListBinding activityPhrasePackListBinding3 = this.binding;
        if (activityPhrasePackListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPhrasePackListBinding3 = null;
        }
        activityPhrasePackListBinding3.phrasePackListRecyclerView.setItemAnimator(null);
        SpeakListHeaderAdapter speakListHeaderAdapter = new SpeakListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1;
                configureView$lambda$1 = PhrasePackListActivity.configureView$lambda$1(PhrasePackListActivity.this);
                return configureView$lambda$1;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = PhrasePackListActivity.configureView$lambda$2(PhrasePackListActivity.this);
                return configureView$lambda$2;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$3;
                configureView$lambda$3 = PhrasePackListActivity.configureView$lambda$3(PhrasePackListActivity.this, (ContentFilterKind) obj);
                return configureView$lambda$3;
            }
        });
        this.phrasePackListHeaderAdapter = speakListHeaderAdapter;
        speakListHeaderAdapter.setData(SpeakPracticeType.PRONUNCIATION, true);
        this.phrasePackListItemAdapter = new PhrasePackListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$4;
                configureView$lambda$4 = PhrasePackListActivity.configureView$lambda$4(PhrasePackListActivity.this, (PhrasePackListItem) obj);
                return configureView$lambda$4;
            }
        });
        ActivityPhrasePackListBinding activityPhrasePackListBinding4 = this.binding;
        if (activityPhrasePackListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPhrasePackListBinding4 = null;
        }
        RecyclerView recyclerView = activityPhrasePackListBinding4.phrasePackListRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        SpeakListHeaderAdapter speakListHeaderAdapter2 = this.phrasePackListHeaderAdapter;
        if (speakListHeaderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phrasePackListHeaderAdapter");
            speakListHeaderAdapter2 = null;
        }
        adapterArr[0] = speakListHeaderAdapter2;
        PhrasePackListItemAdapter phrasePackListItemAdapter2 = this.phrasePackListItemAdapter;
        if (phrasePackListItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phrasePackListItemAdapter");
        } else {
            phrasePackListItemAdapter = phrasePackListItemAdapter2;
        }
        adapterArr[1] = phrasePackListItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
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
    public static final Unit configureView$lambda$1(PhrasePackListActivity phrasePackListActivity) {
        PhrasePackListInteractorInput phrasePackListInteractorInput = phrasePackListActivity.interactor;
        if (phrasePackListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            phrasePackListInteractorInput = null;
        }
        phrasePackListInteractorInput.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(PhrasePackListActivity phrasePackListActivity) {
        PhrasePackListInteractorInput phrasePackListInteractorInput = phrasePackListActivity.interactor;
        if (phrasePackListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            phrasePackListInteractorInput = null;
        }
        phrasePackListInteractorInput.removeContentFilters();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$3(PhrasePackListActivity phrasePackListActivity, ContentFilterKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PhrasePackListInteractorInput phrasePackListInteractorInput = phrasePackListActivity.interactor;
        if (phrasePackListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            phrasePackListInteractorInput = null;
        }
        phrasePackListInteractorInput.requestContentFilterPicker(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$4(PhrasePackListActivity phrasePackListActivity, PhrasePackListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityPhrasePackListBinding activityPhrasePackListBinding = phrasePackListActivity.binding;
        PhrasePackListInteractorInput phrasePackListInteractorInput = null;
        if (activityPhrasePackListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPhrasePackListBinding = null;
        }
        RecyclerView phrasePackListRecyclerView = activityPhrasePackListBinding.phrasePackListRecyclerView;
        Intrinsics.checkNotNullExpressionValue(phrasePackListRecyclerView, "phrasePackListRecyclerView");
        ViewExtKt.performHapticFeedback(phrasePackListRecyclerView);
        PhrasePackListInteractorInput phrasePackListInteractorInput2 = phrasePackListActivity.interactor;
        if (phrasePackListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            phrasePackListInteractorInput = phrasePackListInteractorInput2;
        }
        phrasePackListInteractorInput.requestPhrasePack(it);
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        PhrasePackListInteractorInput phrasePackListInteractorInput = this.interactor;
        if (phrasePackListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            phrasePackListInteractorInput = null;
        }
        phrasePackListInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void close() {
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayPhrasePack(int packId) {
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openPhrasePack(packId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayPhrasePacks(List<PhrasePackListItem> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        PhrasePackListItemAdapter phrasePackListItemAdapter = this.phrasePackListItemAdapter;
        ActivityPhrasePackListBinding activityPhrasePackListBinding = null;
        if (phrasePackListItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phrasePackListItemAdapter");
            phrasePackListItemAdapter = null;
        }
        phrasePackListItemAdapter.submitList(packs);
        ActivityPhrasePackListBinding activityPhrasePackListBinding2 = this.binding;
        if (activityPhrasePackListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPhrasePackListBinding = activityPhrasePackListBinding2;
        }
        activityPhrasePackListBinding.loader.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openAchievement(achievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayPaywall() {
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayWinbackOffer() {
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayContentFilterPicker(ContentFilterRequest contentFilterRequest) {
        Intrinsics.checkNotNullParameter(contentFilterRequest, "contentFilterRequest");
        PhrasePackListRouterInput phrasePackListRouterInput = this.router;
        if (phrasePackListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            phrasePackListRouterInput = null;
        }
        phrasePackListRouterInput.openContentFilterPicker(this.contentFilterPickerLauncher, contentFilterRequest);
    }

    @Override // com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
    public void displayContentFilter(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        SpeakListHeaderAdapter speakListHeaderAdapter = this.phrasePackListHeaderAdapter;
        if (speakListHeaderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("phrasePackListHeaderAdapter");
            speakListHeaderAdapter = null;
        }
        speakListHeaderAdapter.setFilter(contentFilter);
    }
}
