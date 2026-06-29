package com.lolaspeak.lolaspeak.modules.sortkindselector.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment;
import com.lolaspeak.lolaspeak.databinding.FragmentSortKindSelectorBinding;
import com.lolaspeak.lolaspeak.modules.sortkindselector.SortKindSelectorConfigurator;
import com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter;
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractorInput;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouterInput;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindSelectorFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\u0016\u0010 \u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragment;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragmentInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/interactor/SortKindSelectorInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/router/SortKindSelectorRouterInput;", "_binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentSortKindSelectorBinding;", "binding", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/FragmentSortKindSelectorBinding;", "sortKindItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/adapters/SortKindItemAdapter;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "", "view", "configure", "configureView", "close", "displaySortKinds", "items", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "displaySortKindResult", "kind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "onDestroyView", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKindSelectorFragment extends EdgeToEdgeBottomSheetDialogFragment implements SortKindSelectorFragmentInput {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String SELECTED_SORT_KIND_PARAM = "SELECTED_SORT_KIND_PARAM";
    public static final String SORT_KINDS_PARAM = "SORT_KINDS_PARAM";
    public static final String SORT_RESULT_KEY = "SORT_RESULT_KEY";
    public static final String TAG = "SortKindSelectorFragment";
    private FragmentSortKindSelectorBinding _binding;
    private SortKindSelectorInteractorInput interactor;
    private SortKindSelectorRouterInput router;
    private SortKindItemAdapter sortKindItemAdapter;

    private final FragmentSortKindSelectorBinding getBinding() {
        FragmentSortKindSelectorBinding fragmentSortKindSelectorBinding = this._binding;
        Intrinsics.checkNotNull(fragmentSortKindSelectorBinding);
        return fragmentSortKindSelectorBinding;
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
        this._binding = FragmentSortKindSelectorBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SortKindSelectorConfigurator.INSTANCE.configure(this);
        configureView();
        SortKindSelectorInteractorInput sortKindSelectorInteractorInput = this.interactor;
        if (sortKindSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            sortKindSelectorInteractorInput = null;
        }
        sortKindSelectorInteractorInput.initialize();
    }

    public final void configure(SortKindSelectorInteractorInput interactor, SortKindSelectorRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        getBinding().sortKindRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        SortKindItemAdapter sortKindItemAdapter = null;
        getBinding().sortKindRecyclerView.setItemAnimator(null);
        this.sortKindItemAdapter = new SortKindItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0;
                configureView$lambda$0 = SortKindSelectorFragment.configureView$lambda$0(SortKindSelectorFragment.this, (SortKind) obj);
                return configureView$lambda$0;
            }
        });
        RecyclerView recyclerView = getBinding().sortKindRecyclerView;
        SortKindItemAdapter sortKindItemAdapter2 = this.sortKindItemAdapter;
        if (sortKindItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sortKindItemAdapter");
        } else {
            sortKindItemAdapter = sortKindItemAdapter2;
        }
        recyclerView.setAdapter(sortKindItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0(SortKindSelectorFragment sortKindSelectorFragment, SortKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SortKindSelectorInteractorInput sortKindSelectorInteractorInput = sortKindSelectorFragment.interactor;
        if (sortKindSelectorInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            sortKindSelectorInteractorInput = null;
        }
        sortKindSelectorInteractorInput.selectSortKind(it);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput
    public void close() {
        SortKindSelectorRouterInput sortKindSelectorRouterInput = this.router;
        if (sortKindSelectorRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            sortKindSelectorRouterInput = null;
        }
        sortKindSelectorRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput
    public void displaySortKinds(List<SortKindItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SortKindItemAdapter sortKindItemAdapter = this.sortKindItemAdapter;
        if (sortKindItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sortKindItemAdapter");
            sortKindItemAdapter = null;
        }
        sortKindItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput
    public void displaySortKindResult(SortKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        FragmentKt.setFragmentResult(this, SORT_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(SELECTED_SORT_KIND_PARAM, kind)));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    /* compiled from: SortKindSelectorFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragment$Companion;", "", "<init>", "()V", "TAG", "", "SORT_KINDS_PARAM", "SELECTED_SORT_KIND_PARAM", "SORT_RESULT_KEY", "newInstance", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragment;", "sortKinds", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SortKindSelectorFragment newInstance(List<SortKindItem> sortKinds) {
            Intrinsics.checkNotNullParameter(sortKinds, "sortKinds");
            SortKindSelectorFragment sortKindSelectorFragment = new SortKindSelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM, new ArrayList<>(sortKinds));
            sortKindSelectorFragment.setArguments(bundle);
            return sortKindSelectorFragment;
        }
    }
}
