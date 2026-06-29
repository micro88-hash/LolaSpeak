package com.lolaspeak.lolaspeak.modules.appiconselector.fragment;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.FragmentAppIconSelectorBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.appiconselector.AppIconSelectorConfigurator;
import com.lolaspeak.lolaspeak.modules.appiconselector.adapters.AppIconItemAdapter;
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIcon;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem;
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouterInput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppIconSelectorFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0016\u0010$\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragment;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragmentInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/interactor/AppIconSelectorInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/router/AppIconSelectorRouterInput;", "appIconsAdapter", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/adapters/AppIconItemAdapter;", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentAppIconSelectorBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/FragmentAppIconSelectorBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "onDestroyView", "configure", "configureView", "close", "displayIconChange", "selectedIconId", "", "displayIcons", "models", "", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/model/AppIconItem;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppIconSelectorFragment extends EdgeToEdgeBottomSheetDialogFragment implements AppIconSelectorFragmentInput {
    public static final String APP_ICON_SELECTOR_REQUEST_KEY = "APP_ICON_SELECTOR_REQUEST_KEY";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String LAST_AVAILABLE_ICON_NUMBER_PARAM = "LAST_AVAILABLE_ICON_NUMBER_PARAM";
    public static final String TAG = "AppIconSelectorFragment";
    private FragmentAppIconSelectorBinding _binding;
    private AppIconItemAdapter appIconsAdapter;
    private AppIconSelectorInteractorInput interactor;
    private AppIconSelectorRouterInput router;

    private final FragmentAppIconSelectorBinding getBinding() {
        FragmentAppIconSelectorBinding fragmentAppIconSelectorBinding = this._binding;
        Intrinsics.checkNotNull(fragmentAppIconSelectorBinding);
        return fragmentAppIconSelectorBinding;
    }

    @Override // com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme);
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentAppIconSelectorBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        AppIconSelectorConfigurator.INSTANCE.configure(this);
        configureView();
        AppIconSelectorInteractorInput appIconSelectorInteractorInput = this.interactor;
        if (appIconSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            appIconSelectorInteractorInput = null;
        }
        appIconSelectorInteractorInput.initialize();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void configure(AppIconSelectorInteractorInput interactor, AppIconSelectorRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        if (getContext() != null) {
            Button button = getBinding().applyIconButton;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f));
        }
        getBinding().applyIconButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppIconSelectorFragment.configureView$lambda$0(AppIconSelectorFragment.this, view);
            }
        });
        this.appIconsAdapter = new AppIconItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = AppIconSelectorFragment.configureView$lambda$1(AppIconSelectorFragment.this, ((Integer) obj).intValue());
                return configureView$lambda$1;
            }
        });
        RecyclerView recyclerView = getBinding().iconsRecyclerView;
        AppIconItemAdapter appIconItemAdapter = this.appIconsAdapter;
        if (appIconItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appIconsAdapter");
            appIconItemAdapter = null;
        }
        recyclerView.setAdapter(appIconItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(AppIconSelectorFragment appIconSelectorFragment, View view) {
        AppIconSelectorInteractorInput appIconSelectorInteractorInput = appIconSelectorFragment.interactor;
        if (appIconSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            appIconSelectorInteractorInput = null;
        }
        appIconSelectorInteractorInput.applySelectedIcon();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(AppIconSelectorFragment appIconSelectorFragment, int i) {
        AppIconSelectorInteractorInput appIconSelectorInteractorInput = appIconSelectorFragment.interactor;
        if (appIconSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            appIconSelectorInteractorInput = null;
        }
        appIconSelectorInteractorInput.setSelectedIconId(i);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput
    public void close() {
        AppIconSelectorRouterInput appIconSelectorRouterInput = this.router;
        if (appIconSelectorRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            appIconSelectorRouterInput = null;
        }
        appIconSelectorRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput
    public void displayIconChange(int selectedIconId) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        PackageManager packageManager = activity.getPackageManager();
        String component = AppIconSelectorHelper.INSTANCE.getIconData(selectedIconId).getComponent();
        FragmentActivity fragmentActivity = activity;
        packageManager.setComponentEnabledSetting(new ComponentName(fragmentActivity, component), 1, 1);
        List<AppIcon> appIcons = AppIconSelectorHelper.INSTANCE.getAppIcons();
        ArrayList arrayList = new ArrayList();
        for (Object obj : appIcons) {
            if (!Intrinsics.areEqual(((AppIcon) obj).getComponent(), component)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            packageManager.setComponentEnabledSetting(new ComponentName(fragmentActivity, ((AppIcon) it.next()).getComponent()), 2, 1);
        }
        FragmentKt.setFragmentResult(this, APP_ICON_SELECTOR_REQUEST_KEY, BundleKt.bundleOf());
        AppIconSelectorInteractorInput appIconSelectorInteractorInput = this.interactor;
        if (appIconSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            appIconSelectorInteractorInput = null;
        }
        appIconSelectorInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput
    public void displayIcons(final List<AppIconItem> models) {
        Intrinsics.checkNotNullParameter(models, "models");
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (getBinding().iconsRecyclerView.getLayoutManager() == null) {
            if (models.size() == 2) {
                getBinding().iconsRecyclerView.setLayoutManager(new GridLayoutManager(context, 2, 1, false));
            } else {
                getBinding().iconsRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
                getBinding().iconsRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 32.0f), false, 5, null));
            }
        }
        AppIconItemAdapter appIconItemAdapter = this.appIconsAdapter;
        if (appIconItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appIconsAdapter");
            appIconItemAdapter = null;
        }
        appIconItemAdapter.submitList(models);
        getBinding().iconsRecyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AppIconSelectorFragment.displayIcons$lambda$0(models, this);
            }
        });
    }

    /* compiled from: AppIconSelectorFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragment$Companion;", "", "<init>", "()V", "TAG", "", "LAST_AVAILABLE_ICON_NUMBER_PARAM", "APP_ICON_SELECTOR_REQUEST_KEY", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/appiconselector/fragment/AppIconSelectorFragment;", "lastAvailableIconNumber", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppIconSelectorFragment newInstance(int lastAvailableIconNumber) {
            AppIconSelectorFragment appIconSelectorFragment = new AppIconSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM, lastAvailableIconNumber);
            appIconSelectorFragment.setArguments(bundle);
            return appIconSelectorFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayIcons$lambda$0(List list, AppIconSelectorFragment appIconSelectorFragment) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((AppIconItem) it.next()).isSelected()) {
                break;
            } else {
                i++;
            }
        }
        appIconSelectorFragment.getBinding().iconsRecyclerView.smoothScrollToPosition(i);
    }
}
