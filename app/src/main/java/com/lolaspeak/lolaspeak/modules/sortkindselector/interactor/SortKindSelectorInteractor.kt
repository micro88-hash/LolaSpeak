package com.lolaspeak.lolaspeak.modules.sortkindselector.interactor;

import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindSelectorInteractor.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/interactor/SortKindSelectorInteractor;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/interactor/SortKindSelectorInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/presenter/SortKindSelectorPresenterInput;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/sortkindselector/presenter/SortKindSelectorPresenterInput;Ljava/util/List;)V", "initialize", "", "selectSortKind", "kind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKindSelectorInteractor implements SortKindSelectorInteractorInput {
    private final List<SortKindItem> items;
    private final SortKindSelectorPresenterInput presenter;

    public SortKindSelectorInteractor(SortKindSelectorPresenterInput presenter, List<SortKindItem> items) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(items, "items");
        this.presenter = presenter;
        this.items = items;
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractorInput
    public void initialize() {
        if (!this.items.isEmpty()) {
            this.presenter.presentSortKinds(this.items);
        } else {
            this.presenter.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractorInput
    public void selectSortKind(SortKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.presenter.presentSortKindResult(kind);
        this.presenter.close();
    }
}
