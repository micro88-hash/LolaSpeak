package com.lolaspeak.lolaspeak.modules.englishlevel.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.ActivityEnglishLevelBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.englishlevel.EnglishLevelConfigurator;
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter;
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelItemAdapter;
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem;
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouterInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelActivity.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0016\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/activity/EnglishLevelActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/activity/EnglishLevelActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/interactor/EnglishLevelInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/router/EnglishLevelRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityEnglishLevelBinding;", "englishLevelItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelItemAdapter;", "englishLevelDetailsItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayEnglishLevelItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelItem;", "displayDetailsScreen", "englishLevelDetails", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetails;", "displayActivityResult", "selectedEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "displayEnglishLevelChangedBroadcast", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelActivity extends LocalizedActivity implements EnglishLevelActivityInput {
    public static final String ACTION_SELECTED_ENGLISH_LEVEL_CHANGED = "ACTION_SELECTED_ENGLISH_LEVEL_CHANGED";
    public static final String CURRENT_ENGLISH_LEVEL_EXTRA = "CURRENT_ENGLISH_LEVEL_EXTRA";
    public static final String SELECTED_ENGLISH_LEVEL_EXTRA = "SELECTED_ENGLISH_LEVEL_EXTRA";
    private ActivityEnglishLevelBinding binding;
    private EnglishLevelDetailsItemAdapter englishLevelDetailsItemAdapter;
    private EnglishLevelItemAdapter englishLevelItemAdapter;
    private EnglishLevelInteractorInput interactor;
    private EnglishLevelRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityEnglishLevelBinding inflate = ActivityEnglishLevelBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        EnglishLevelInteractorInput englishLevelInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        EnglishLevelConfigurator.INSTANCE.configure(this);
        configureView();
        EnglishLevelInteractorInput englishLevelInteractorInput2 = this.interactor;
        if (englishLevelInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            englishLevelInteractorInput = englishLevelInteractorInput2;
        }
        englishLevelInteractorInput.initialize();
    }

    public final void configure(EnglishLevelInteractorInput interactor, EnglishLevelRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityEnglishLevelBinding activityEnglishLevelBinding = this.binding;
        if (activityEnglishLevelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEnglishLevelBinding = null;
        }
        activityEnglishLevelBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnglishLevelActivity.configureView$lambda$0$0(EnglishLevelActivity.this, view);
            }
        });
        EnglishLevelActivity englishLevelActivity = this;
        activityEnglishLevelBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, englishLevelActivity, 0.0f, 0.0f, 6, null));
        activityEnglishLevelBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnglishLevelActivity.configureView$lambda$0$1(ActivityEnglishLevelBinding.this, this, view);
            }
        });
        activityEnglishLevelBinding.finishButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, englishLevelActivity, 0.0f, 0.0f, 6, null));
        activityEnglishLevelBinding.finishButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnglishLevelActivity.configureView$lambda$0$2(ActivityEnglishLevelBinding.this, this, view);
            }
        });
        this.englishLevelItemAdapter = new EnglishLevelItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$3;
                configureView$lambda$0$3 = EnglishLevelActivity.configureView$lambda$0$3(EnglishLevelActivity.this, (EnglishLevelItem) obj);
                return configureView$lambda$0$3;
            }
        });
        activityEnglishLevelBinding.englishLevelRecyclerView.setLayoutManager(new LinearLayoutManager(englishLevelActivity));
        activityEnglishLevelBinding.englishLevelRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(UIHelper.dip2px(englishLevelActivity, 16.0f), 0, false, 6, null));
        activityEnglishLevelBinding.englishLevelRecyclerView.setAdapter(this.englishLevelItemAdapter);
        this.englishLevelDetailsItemAdapter = new EnglishLevelDetailsItemAdapter();
        activityEnglishLevelBinding.detailsRecyclerView.setLayoutManager(new LinearLayoutManager(englishLevelActivity));
        activityEnglishLevelBinding.detailsRecyclerView.setItemAnimator(null);
        activityEnglishLevelBinding.detailsRecyclerView.setAdapter(this.englishLevelDetailsItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(EnglishLevelActivity englishLevelActivity, View view) {
        EnglishLevelInteractorInput englishLevelInteractorInput = englishLevelActivity.interactor;
        if (englishLevelInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            englishLevelInteractorInput = null;
        }
        englishLevelInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(ActivityEnglishLevelBinding activityEnglishLevelBinding, EnglishLevelActivity englishLevelActivity, View view) {
        Button nextButton = activityEnglishLevelBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        ViewExtKt.performHapticFeedback(nextButton);
        EnglishLevelInteractorInput englishLevelInteractorInput = englishLevelActivity.interactor;
        if (englishLevelInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            englishLevelInteractorInput = null;
        }
        englishLevelInteractorInput.applySelectedEnglishLevel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(ActivityEnglishLevelBinding activityEnglishLevelBinding, EnglishLevelActivity englishLevelActivity, View view) {
        Button finishButton = activityEnglishLevelBinding.finishButton;
        Intrinsics.checkNotNullExpressionValue(finishButton, "finishButton");
        ViewExtKt.performHapticFeedback(finishButton);
        EnglishLevelInteractorInput englishLevelInteractorInput = englishLevelActivity.interactor;
        if (englishLevelInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            englishLevelInteractorInput = null;
        }
        englishLevelInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$3(EnglishLevelActivity englishLevelActivity, EnglishLevelItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EnglishLevelInteractorInput englishLevelInteractorInput = englishLevelActivity.interactor;
        if (englishLevelInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            englishLevelInteractorInput = null;
        }
        englishLevelInteractorInput.selectEnglishLevel(it.getEnglishLevel());
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
    public void close() {
        EnglishLevelRouterInput englishLevelRouterInput = this.router;
        if (englishLevelRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            englishLevelRouterInput = null;
        }
        englishLevelRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
    public void displayEnglishLevelItems(List<EnglishLevelItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        EnglishLevelItemAdapter englishLevelItemAdapter = this.englishLevelItemAdapter;
        if (englishLevelItemAdapter != null) {
            englishLevelItemAdapter.submitList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
    public void displayDetailsScreen(EnglishLevelDetails englishLevelDetails) {
        Intrinsics.checkNotNullParameter(englishLevelDetails, "englishLevelDetails");
        final ActivityEnglishLevelBinding activityEnglishLevelBinding = this.binding;
        if (activityEnglishLevelBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityEnglishLevelBinding = null;
        }
        activityEnglishLevelBinding.nextButton.setVisibility(8);
        activityEnglishLevelBinding.mainPager.setCurrentItem(1);
        activityEnglishLevelBinding.detailsTitleView.setText(englishLevelDetails.getTitle(this));
        EnglishLevelDetailsItemAdapter englishLevelDetailsItemAdapter = this.englishLevelDetailsItemAdapter;
        if (englishLevelDetailsItemAdapter != null) {
            englishLevelDetailsItemAdapter.submitList(englishLevelDetails.getItems());
        }
        activityEnglishLevelBinding.finishButton.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                EnglishLevelActivity.displayDetailsScreen$lambda$0$0(ActivityEnglishLevelBinding.this);
            }
        }, 6300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDetailsScreen$lambda$0$0(ActivityEnglishLevelBinding activityEnglishLevelBinding) {
        activityEnglishLevelBinding.finishButton.setEnabled(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
    public void displayActivityResult(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        Intent intent = new Intent();
        intent.putExtra(SELECTED_ENGLISH_LEVEL_EXTRA, selectedEnglishLevel);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput
    public void displayEnglishLevelChangedBroadcast(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        Intent intent = new Intent(ACTION_SELECTED_ENGLISH_LEVEL_CHANGED);
        intent.putExtra(SELECTED_ENGLISH_LEVEL_EXTRA, selectedEnglishLevel);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }
}
