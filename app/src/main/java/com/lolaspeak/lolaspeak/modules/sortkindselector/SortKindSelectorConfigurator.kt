package com.lolaspeak.lolaspeak.modules.sortkindselector;

import android.os.Bundle;
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment;
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractor;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.sortkindselector.presenter.SortKindSelectorPresenter;
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouter;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindSelectorConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\n0\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/SortKindSelectorConfigurator;", "", "<init>", "()V", "configure", "", "fragment", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/fragment/SortKindSelectorFragment;", "getSortKindItems", "", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "kotlin.jvm.PlatformType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKindSelectorConfigurator {
    public static final SortKindSelectorConfigurator INSTANCE = new SortKindSelectorConfigurator();

    private SortKindSelectorConfigurator() {
    }

    public final void configure(SortKindSelectorFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.configure(new SortKindSelectorInteractor(new SortKindSelectorPresenter(new WeakReference(fragment)), getSortKindItems(fragment)), new SortKindSelectorRouter(new WeakReference(fragment)));
    }

    private final List<SortKindItem> getSortKindItems(SortKindSelectorFragment fragment) {
        ArrayList parcelableArrayList;
        Bundle arguments = fragment.getArguments();
        return (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM)) == null) ? CollectionsKt.emptyList() : parcelableArrayList;
    }
}
