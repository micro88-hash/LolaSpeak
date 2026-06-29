package com.lolaspeak.lolaspeak.modules.familyplanlist.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aitsuki.swipe.SwipeMenuRecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.familyplanlist.FamilyPlanListConfigurator;
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountIconAdapter;
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter;
import com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractorInput;
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon;
import com.lolaspeak.lolaspeak.modules.familyplanlist.router.FamilyPlanListRouterInput;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanListActivity.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0014J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0016\u0010\u001c\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J\u0016\u0010 \u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001eH\u0016J\u0018\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/activity/FamilyPlanListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/activity/FamilyPlanListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/interactor/FamilyPlanListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/router/FamilyPlanListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFamilyPlanListBinding;", "familyPlanAccountIconAdapter", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountIconAdapter;", "familyPlanAccountItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "configure", "configureView", "close", "displayAddButtonState", "enabled", "", "displayLoaderState", "visible", "displayAccountIcons", "accountIcons", "", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/model/FamilyPlanAccountIcon;", "displayAccountItems", "accounts", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "displayUsageText", "usedAmount", "", "totalAmount", "displayAddAccount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanListActivity extends LocalizedActivity implements FamilyPlanListActivityInput {
    private ActivityFamilyPlanListBinding binding;
    private FamilyPlanAccountIconAdapter familyPlanAccountIconAdapter;
    private FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter;
    private FamilyPlanListInteractorInput interactor;
    private FamilyPlanListRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFamilyPlanListBinding inflate = ActivityFamilyPlanListBinding.inflate(getLayoutInflater());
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
        FamilyPlanListConfigurator.INSTANCE.configure(this);
        configureView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FamilyPlanListInteractorInput familyPlanListInteractorInput = this.interactor;
        if (familyPlanListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanListInteractorInput = null;
        }
        familyPlanListInteractorInput.initialize();
    }

    public final void configure(FamilyPlanListInteractorInput interactor, FamilyPlanListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityFamilyPlanListBinding activityFamilyPlanListBinding = this.binding;
        FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter = null;
        if (activityFamilyPlanListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanListBinding = null;
        }
        activityFamilyPlanListBinding.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FamilyPlanListActivity.configureView$lambda$0$0(FamilyPlanListActivity.this, view);
            }
        });
        FamilyPlanListActivity familyPlanListActivity = this;
        activityFamilyPlanListBinding.accountsIconRecyclerView.setLayoutManager(new LinearLayoutManager(familyPlanListActivity, 0, false));
        activityFamilyPlanListBinding.accountsIconRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(familyPlanListActivity, 12.0f), false, 5, null));
        this.familyPlanAccountIconAdapter = new FamilyPlanAccountIconAdapter();
        RecyclerView recyclerView = activityFamilyPlanListBinding.accountsIconRecyclerView;
        FamilyPlanAccountIconAdapter familyPlanAccountIconAdapter = this.familyPlanAccountIconAdapter;
        if (familyPlanAccountIconAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountIconAdapter");
            familyPlanAccountIconAdapter = null;
        }
        recyclerView.setAdapter(familyPlanAccountIconAdapter);
        this.familyPlanAccountItemAdapter = new FamilyPlanAccountItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = FamilyPlanListActivity.configureView$lambda$0$1(ActivityFamilyPlanListBinding.this, this, (FamilyPlanAccount) obj);
                return configureView$lambda$0$1;
            }
        });
        activityFamilyPlanListBinding.accountsDataRecyclerView.setLayoutManager(new LinearLayoutManager(familyPlanListActivity));
        SwipeMenuRecyclerView swipeMenuRecyclerView = activityFamilyPlanListBinding.accountsDataRecyclerView;
        FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter2 = this.familyPlanAccountItemAdapter;
        if (familyPlanAccountItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountItemAdapter");
        } else {
            familyPlanAccountItemAdapter = familyPlanAccountItemAdapter2;
        }
        swipeMenuRecyclerView.setAdapter(familyPlanAccountItemAdapter);
        activityFamilyPlanListBinding.addButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, familyPlanListActivity, 0.0f, 0.0f, 6, null));
        activityFamilyPlanListBinding.addButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FamilyPlanListActivity.configureView$lambda$0$2(FamilyPlanListActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(FamilyPlanListActivity familyPlanListActivity, View view) {
        FamilyPlanListInteractorInput familyPlanListInteractorInput = familyPlanListActivity.interactor;
        if (familyPlanListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanListInteractorInput = null;
        }
        familyPlanListInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(ActivityFamilyPlanListBinding activityFamilyPlanListBinding, FamilyPlanListActivity familyPlanListActivity, FamilyPlanAccount it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SwipeMenuRecyclerView accountsDataRecyclerView = activityFamilyPlanListBinding.accountsDataRecyclerView;
        Intrinsics.checkNotNullExpressionValue(accountsDataRecyclerView, "accountsDataRecyclerView");
        ViewExtKt.performHapticFeedback(accountsDataRecyclerView);
        FamilyPlanListInteractorInput familyPlanListInteractorInput = familyPlanListActivity.interactor;
        if (familyPlanListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanListInteractorInput = null;
        }
        familyPlanListInteractorInput.requestDeleteAccount(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(FamilyPlanListActivity familyPlanListActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        FamilyPlanListInteractorInput familyPlanListInteractorInput = familyPlanListActivity.interactor;
        if (familyPlanListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanListInteractorInput = null;
        }
        familyPlanListInteractorInput.requestAddAccount();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void close() {
        FamilyPlanListRouterInput familyPlanListRouterInput = this.router;
        if (familyPlanListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            familyPlanListRouterInput = null;
        }
        familyPlanListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayAddButtonState(boolean enabled) {
        ActivityFamilyPlanListBinding activityFamilyPlanListBinding = this.binding;
        if (activityFamilyPlanListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanListBinding = null;
        }
        activityFamilyPlanListBinding.addButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityFamilyPlanListBinding activityFamilyPlanListBinding = this.binding;
        if (activityFamilyPlanListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanListBinding = null;
        }
        FrameLayout loader = activityFamilyPlanListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayAccountIcons(List<FamilyPlanAccountIcon> accountIcons) {
        Intrinsics.checkNotNullParameter(accountIcons, "accountIcons");
        FamilyPlanAccountIconAdapter familyPlanAccountIconAdapter = this.familyPlanAccountIconAdapter;
        if (familyPlanAccountIconAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountIconAdapter");
            familyPlanAccountIconAdapter = null;
        }
        familyPlanAccountIconAdapter.submitList(accountIcons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayAccountItems(List<FamilyPlanAccount> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter = this.familyPlanAccountItemAdapter;
        if (familyPlanAccountItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("familyPlanAccountItemAdapter");
            familyPlanAccountItemAdapter = null;
        }
        familyPlanAccountItemAdapter.submitList(accounts);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayUsageText(int usedAmount, int totalAmount) {
        String str;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            str = totalAmount + DomExceptionUtils.SEPARATOR + usedAmount;
        } else {
            str = usedAmount + DomExceptionUtils.SEPARATOR + totalAmount;
        }
        ActivityFamilyPlanListBinding activityFamilyPlanListBinding = this.binding;
        if (activityFamilyPlanListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanListBinding = null;
        }
        activityFamilyPlanListBinding.accountsUsageText.setText(getString(R.string.settings_family_members_main_description, new Object[]{str}));
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
    public void displayAddAccount() {
        FamilyPlanListRouterInput familyPlanListRouterInput = this.router;
        if (familyPlanListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            familyPlanListRouterInput = null;
        }
        familyPlanListRouterInput.openAddAccount();
    }
}
