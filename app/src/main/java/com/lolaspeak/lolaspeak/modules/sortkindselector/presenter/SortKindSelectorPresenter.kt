package com.lolaspeak.lolaspeak.modules.sortkindselector.presenter;

import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragmentInput;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindSelectorPresenter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/presenter/SortKindSelectorPresenter;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/presenter/SortKindSelectorPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentSortKinds", "items", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "presentSortKindResult", "kind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKindSelectorPresenter implements SortKindSelectorPresenterInput {
    private final WeakReference<SortKindSelectorFragmentInput> fragment;

    public SortKindSelectorPresenter(WeakReference<SortKindSelectorFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput
    public void close() {
        SortKindSelectorFragmentInput sortKindSelectorFragmentInput = this.fragment.get();
        if (sortKindSelectorFragmentInput != null) {
            sortKindSelectorFragmentInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput
    public void presentSortKinds(List<SortKindItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SortKindSelectorFragmentInput sortKindSelectorFragmentInput = this.fragment.get();
        if (sortKindSelectorFragmentInput != null) {
            sortKindSelectorFragmentInput.displaySortKinds(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput
    public void presentSortKindResult(SortKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        SortKindSelectorFragmentInput sortKindSelectorFragmentInput = this.fragment.get();
        if (sortKindSelectorFragmentInput != null) {
            sortKindSelectorFragmentInput.displaySortKindResult(kind);
        }
    }
}
