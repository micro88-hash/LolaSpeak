package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter;
import com.lolaspeak.lolaspeak.components.ScalingHeaderView;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchGenericListViewHolder.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchGenericListViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGenericListViewBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGenericListViewBinding;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "scalingHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/ScalingHeaderAdapter;", "currentOffset", "", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchGenericListViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private int currentOffset;
    private final FirstLaunchPageAdapter parentAdapter;
    private final RecyclerView recyclerView;
    private ScalingHeaderAdapter scalingHeaderAdapter;
    private FirstLaunchListItemAdapter viewAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchGenericListViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding r3, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter r4) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.parentAdapter = r4
            androidx.recyclerview.widget.RecyclerView r3 = r3.firstLaunchStepRecycler
            java.lang.String r4 = "firstLaunchStepRecycler"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            r2.recyclerView = r3
            com.google.android.flexbox.FlexboxLayoutManager r4 = new com.google.android.flexbox.FlexboxLayoutManager
            android.view.View r0 = r2.itemView
            android.content.Context r0 = r0.getContext()
            r4.<init>(r0)
            r0 = 0
            r4.setFlexDirection(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r4
            r3.setLayoutManager(r4)
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder$1 r4 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder$1
            r4.<init>()
            androidx.recyclerview.widget.RecyclerView$OnScrollListener r4 = (androidx.recyclerview.widget.RecyclerView.OnScrollListener) r4
            r3.addOnScrollListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(final FirstLaunchPageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        this.currentOffset = 0;
        ScalingHeaderAdapter scalingHeaderAdapter = new ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL);
        this.scalingHeaderAdapter = scalingHeaderAdapter;
        scalingHeaderAdapter.setTitleText(item.getType().getHeader(context));
        this.viewAdapter = new FirstLaunchListItemAdapter(item.getItemsMatchParentWidth(), item.getMultiselect(), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit bind$lambda$0;
                bind$lambda$0 = FirstLaunchGenericListViewHolder.bind$lambda$0(FirstLaunchPageItem.this, this, (FirstLaunchListItem) obj);
                return bind$lambda$0;
            }
        });
        this.recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.scalingHeaderAdapter, this.viewAdapter}));
        FirstLaunchListItemAdapter firstLaunchListItemAdapter = this.viewAdapter;
        if (firstLaunchListItemAdapter != null) {
            firstLaunchListItemAdapter.submitList(item.getItems());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0(FirstLaunchPageItem firstLaunchPageItem, FirstLaunchGenericListViewHolder firstLaunchGenericListViewHolder, FirstLaunchListItem listItem) {
        ArrayList arrayList;
        FirstLaunchListItem copy$default;
        FirstLaunchListItem copy$default2;
        Intrinsics.checkNotNullParameter(listItem, "listItem");
        if (firstLaunchPageItem.getMultiselect()) {
            List<FirstLaunchListItem> items = firstLaunchPageItem.getItems();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            for (FirstLaunchListItem firstLaunchListItem : items) {
                if (Intrinsics.areEqual(firstLaunchListItem, listItem)) {
                    copy$default2 = FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, !firstLaunchListItem.getSelected(), null, 0, false, false, false, 1007, null);
                } else {
                    copy$default2 = FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, false, null, 0, false, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
                }
                arrayList2.add(copy$default2);
            }
            arrayList = arrayList2;
        } else {
            List<FirstLaunchListItem> items2 = firstLaunchPageItem.getItems();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
            for (FirstLaunchListItem firstLaunchListItem2 : items2) {
                if (Intrinsics.areEqual(firstLaunchListItem2, listItem)) {
                    copy$default = FirstLaunchListItem.copy$default(firstLaunchListItem2, 0, null, null, 0, true, null, 0, false, false, false, 1007, null);
                } else {
                    copy$default = FirstLaunchListItem.copy$default(firstLaunchListItem2, 0, null, null, 0, false, null, 0, false, false, false, 1007, null);
                }
                arrayList3.add(copy$default);
            }
            arrayList = arrayList3;
        }
        firstLaunchPageItem.setItems(arrayList);
        FirstLaunchListItemAdapter firstLaunchListItemAdapter = firstLaunchGenericListViewHolder.viewAdapter;
        if (firstLaunchListItemAdapter != null) {
            firstLaunchListItemAdapter.submitList(firstLaunchPageItem.getItems());
        }
        Function2<FirstLaunchPageType, List<FirstLaunchListItem>, Unit> onItemsSelected = firstLaunchGenericListViewHolder.parentAdapter.getOnItemsSelected();
        FirstLaunchPageType type = firstLaunchPageItem.getType();
        List<FirstLaunchListItem> items3 = firstLaunchPageItem.getItems();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : items3) {
            if (((FirstLaunchListItem) obj).getSelected()) {
                arrayList4.add(obj);
            }
        }
        onItemsSelected.invoke(type, arrayList4);
        return Unit.INSTANCE;
    }
}
