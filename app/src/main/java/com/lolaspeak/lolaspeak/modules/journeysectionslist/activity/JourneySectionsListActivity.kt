package com.lolaspeak.lolaspeak.modules.journeysectionslist.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySectionsListBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.JourneySectionsListConfigurator;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsListActivity.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0016\u0010\u001a\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u000eH\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020 H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/activity/JourneySectionsListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/activity/JourneySectionsListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/interactor/JourneySectionsListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/router/JourneySectionsListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityJourneySectionsListBinding;", "journeySectionsListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/adapters/JourneySectionsListItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayEnglishLevel", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "displayJourneySections", "journeySections", "", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "displaySelectedSectionResult", "selectedSectionId", "", "displayFutureContentHint", "displayCurrentSection", "currentSectionIndex", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionsListActivity extends LocalizedActivity implements JourneySectionsListActivityInput {
    public static final String SELECTED_SECTION_ID_EXTRA = "SELECTED_SECTION_ID_EXTRA";
    private ActivityJourneySectionsListBinding binding;
    private JourneySectionsListInteractorInput interactor;
    private JourneySectionsListItemAdapter journeySectionsListItemAdapter;
    private JourneySectionsListRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityJourneySectionsListBinding inflate = ActivityJourneySectionsListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        JourneySectionsListInteractorInput journeySectionsListInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        JourneySectionsListConfigurator.INSTANCE.configure(this);
        configureView();
        JourneySectionsListInteractorInput journeySectionsListInteractorInput2 = this.interactor;
        if (journeySectionsListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            journeySectionsListInteractorInput = journeySectionsListInteractorInput2;
        }
        journeySectionsListInteractorInput.initialize();
    }

    public final void configure(JourneySectionsListInteractorInput interactor, JourneySectionsListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding = this.binding;
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding2 = null;
        if (activityJourneySectionsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityJourneySectionsListBinding.sectionsRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = JourneySectionsListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding3 = this.binding;
        if (activityJourneySectionsListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding3 = null;
        }
        activityJourneySectionsListBinding3.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JourneySectionsListActivity.configureView$lambda$1(JourneySectionsListActivity.this, view);
            }
        });
        this.journeySectionsListItemAdapter = new JourneySectionsListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = JourneySectionsListActivity.configureView$lambda$2(JourneySectionsListActivity.this, (JourneySectionsListItem) obj);
                return configureView$lambda$2;
            }
        });
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding4 = this.binding;
        if (activityJourneySectionsListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding4 = null;
        }
        activityJourneySectionsListBinding4.sectionsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding5 = this.binding;
        if (activityJourneySectionsListBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityJourneySectionsListBinding2 = activityJourneySectionsListBinding5;
        }
        activityJourneySectionsListBinding2.sectionsRecyclerView.setAdapter(this.journeySectionsListItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(JourneySectionsListActivity journeySectionsListActivity, View view) {
        JourneySectionsListInteractorInput journeySectionsListInteractorInput = journeySectionsListActivity.interactor;
        if (journeySectionsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeySectionsListInteractorInput = null;
        }
        journeySectionsListInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(JourneySectionsListActivity journeySectionsListActivity, JourneySectionsListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding = journeySectionsListActivity.binding;
        JourneySectionsListInteractorInput journeySectionsListInteractorInput = null;
        if (activityJourneySectionsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding = null;
        }
        RecyclerView sectionsRecyclerView = activityJourneySectionsListBinding.sectionsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(sectionsRecyclerView, "sectionsRecyclerView");
        ViewExtKt.performHapticFeedback(sectionsRecyclerView);
        JourneySectionsListInteractorInput journeySectionsListInteractorInput2 = journeySectionsListActivity.interactor;
        if (journeySectionsListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            journeySectionsListInteractorInput = journeySectionsListInteractorInput2;
        }
        journeySectionsListInteractorInput.requestJourneySection(item);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void close() {
        JourneySectionsListRouterInput journeySectionsListRouterInput = this.router;
        if (journeySectionsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeySectionsListRouterInput = null;
        }
        journeySectionsListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding = this.binding;
        if (activityJourneySectionsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding = null;
        }
        activityJourneySectionsListBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displayEnglishLevel(EnglishLevel currentEnglishLevel) {
        Intrinsics.checkNotNullParameter(currentEnglishLevel, "currentEnglishLevel");
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding = this.binding;
        if (activityJourneySectionsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding = null;
        }
        activityJourneySectionsListBinding.titleTextView.setText(currentEnglishLevel.getTitleResource());
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displayJourneySections(List<JourneySectionsListItem> journeySections) {
        Intrinsics.checkNotNullParameter(journeySections, "journeySections");
        JourneySectionsListItemAdapter journeySectionsListItemAdapter = this.journeySectionsListItemAdapter;
        if (journeySectionsListItemAdapter != null) {
            journeySectionsListItemAdapter.submitList(journeySections);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displaySelectedSectionResult(int selectedSectionId) {
        Intent intent = new Intent();
        intent.putExtra(SELECTED_SECTION_ID_EXTRA, selectedSectionId);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displayFutureContentHint() {
        JourneySectionsListRouterInput journeySectionsListRouterInput = this.router;
        if (journeySectionsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeySectionsListRouterInput = null;
        }
        journeySectionsListRouterInput.openFutureContentHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivityInput
    public void displayCurrentSection(int currentSectionIndex) {
        ActivityJourneySectionsListBinding activityJourneySectionsListBinding = this.binding;
        if (activityJourneySectionsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySectionsListBinding = null;
        }
        activityJourneySectionsListBinding.sectionsRecyclerView.scrollToPosition(currentSectionIndex);
    }
}
