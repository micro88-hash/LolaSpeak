package com.lolaspeak.lolaspeak.modules.journeysettings.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySettingsBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.journeysettings.JourneySettingsConfigurator;
import com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter;
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput;
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem;
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySettingsActivity.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/activity/JourneySettingsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/activity/JourneySettingsActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/interactor/JourneySettingsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/router/JourneySettingsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityJourneySettingsBinding;", "journeySettingsItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/adapters/JourneySettingsItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayJourneySettingsItemList", "items", "", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "displayMinTypeCountHint", "minAvailableItemTypes", "", "displayMinAvailableItemTypesAlert", "displayActivityResult", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySettingsActivity extends LocalizedActivity implements JourneySettingsActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    private ActivityJourneySettingsBinding binding;
    private JourneySettingsInteractorInput interactor;
    private JourneySettingsItemAdapter journeySettingsItemAdapter;
    private JourneySettingsRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityJourneySettingsBinding inflate = ActivityJourneySettingsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        JourneySettingsInteractorInput journeySettingsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        JourneySettingsConfigurator.INSTANCE.configure(this);
        configureView();
        JourneySettingsInteractorInput journeySettingsInteractorInput2 = this.interactor;
        if (journeySettingsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            journeySettingsInteractorInput = journeySettingsInteractorInput2;
        }
        journeySettingsInteractorInput.initialize();
    }

    public final void configure(JourneySettingsInteractorInput interactor, JourneySettingsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityJourneySettingsBinding activityJourneySettingsBinding = this.binding;
        JourneySettingsItemAdapter journeySettingsItemAdapter = null;
        if (activityJourneySettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySettingsBinding = null;
        }
        activityJourneySettingsBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JourneySettingsActivity.configureView$lambda$0$0(JourneySettingsActivity.this, view);
            }
        });
        JourneySettingsActivity journeySettingsActivity = this;
        activityJourneySettingsBinding.saveButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, journeySettingsActivity, 0.0f, 0.0f, 6, null));
        activityJourneySettingsBinding.saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JourneySettingsActivity.configureView$lambda$0$1(JourneySettingsActivity.this, view);
            }
        });
        this.journeySettingsItemAdapter = new JourneySettingsItemAdapter(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$2;
                configureView$lambda$0$2 = JourneySettingsActivity.configureView$lambda$0$2(ActivityJourneySettingsBinding.this, this, (JourneySettingsItem) obj, ((Boolean) obj2).booleanValue());
                return configureView$lambda$0$2;
            }
        });
        activityJourneySettingsBinding.journeySettingsRecyclerView.setLayoutManager(new LinearLayoutManager(journeySettingsActivity));
        activityJourneySettingsBinding.journeySettingsRecyclerView.setItemAnimator(null);
        RecyclerView recyclerView = activityJourneySettingsBinding.journeySettingsRecyclerView;
        JourneySettingsItemAdapter journeySettingsItemAdapter2 = this.journeySettingsItemAdapter;
        if (journeySettingsItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("journeySettingsItemAdapter");
        } else {
            journeySettingsItemAdapter = journeySettingsItemAdapter2;
        }
        recyclerView.setAdapter(journeySettingsItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(JourneySettingsActivity journeySettingsActivity, View view) {
        JourneySettingsInteractorInput journeySettingsInteractorInput = journeySettingsActivity.interactor;
        if (journeySettingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeySettingsInteractorInput = null;
        }
        journeySettingsInteractorInput.close(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(JourneySettingsActivity journeySettingsActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneySettingsInteractorInput journeySettingsInteractorInput = journeySettingsActivity.interactor;
        if (journeySettingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeySettingsInteractorInput = null;
        }
        journeySettingsInteractorInput.saveJourneyItemTypes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(ActivityJourneySettingsBinding activityJourneySettingsBinding, JourneySettingsActivity journeySettingsActivity, JourneySettingsItem item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView journeySettingsRecyclerView = activityJourneySettingsBinding.journeySettingsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeySettingsRecyclerView, "journeySettingsRecyclerView");
        ViewExtKt.performHapticFeedback(journeySettingsRecyclerView);
        JourneySettingsInteractorInput journeySettingsInteractorInput = journeySettingsActivity.interactor;
        if (journeySettingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeySettingsInteractorInput = null;
        }
        journeySettingsInteractorInput.onItemChanged(item, z);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void close() {
        JourneySettingsRouterInput journeySettingsRouterInput = this.router;
        if (journeySettingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeySettingsRouterInput = null;
        }
        journeySettingsRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityJourneySettingsBinding activityJourneySettingsBinding = this.binding;
        if (activityJourneySettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySettingsBinding = null;
        }
        activityJourneySettingsBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void displayJourneySettingsItemList(List<JourneySettingsItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        JourneySettingsItemAdapter journeySettingsItemAdapter = this.journeySettingsItemAdapter;
        if (journeySettingsItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("journeySettingsItemAdapter");
            journeySettingsItemAdapter = null;
        }
        journeySettingsItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void displayMinTypeCountHint(int minAvailableItemTypes) {
        ActivityJourneySettingsBinding activityJourneySettingsBinding = this.binding;
        if (activityJourneySettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityJourneySettingsBinding = null;
        }
        activityJourneySettingsBinding.hintTextView.setText(getString(R.string.screen_journey_settings_hint, new Object[]{Integer.valueOf(minAvailableItemTypes)}));
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void displayMinAvailableItemTypesAlert(int minAvailableItemTypes) {
        String string = getString(R.string.screen_journey_settings_alert_text, new Object[]{Integer.valueOf(minAvailableItemTypes)});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new AlertDialog.Builder(this, R.style.Dialog).setMessage(string).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                JourneySettingsActivity.displayMinAvailableItemTypesAlert$lambda$0(JourneySettingsActivity.this, dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMinAvailableItemTypesAlert$lambda$0(JourneySettingsActivity journeySettingsActivity, DialogInterface dialogInterface, int i) {
        JourneySettingsInteractorInput journeySettingsInteractorInput = journeySettingsActivity.interactor;
        if (journeySettingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeySettingsInteractorInput = null;
        }
        journeySettingsInteractorInput.onMinAvailableItemTypesAlertClosed();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivityInput
    public void displayActivityResult() {
        setResult(-1);
    }
}
