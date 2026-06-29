package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchPracticeGoalViewHolder.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchPracticeGoalViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchPracticeGoalViewBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchPracticeGoalViewBinding;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;)V", "viewAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "onItemSelected", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPracticeGoalViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchPracticeGoalViewBinding binding;
    private final FirstLaunchPageAdapter parentAdapter;
    private FirstLaunchListItemAdapter viewAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchPracticeGoalViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding r3, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter r4) {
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
            r2.binding = r3
            r2.parentAdapter = r4
            com.google.android.flexbox.FlexboxLayoutManager r4 = new com.google.android.flexbox.FlexboxLayoutManager
            android.view.View r2 = r2.itemView
            android.content.Context r2 = r2.getContext()
            r4.<init>(r2)
            r2 = 0
            r4.setFlexDirection(r2)
            androidx.recyclerview.widget.RecyclerView r2 = r3.practiceGoalRecycler
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r4
            r2.setLayoutManager(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(final FirstLaunchPageItem item) {
        Object obj;
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        Iterator<T> it = item.getItems().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((FirstLaunchListItem) obj).getSelected()) {
                    break;
                }
            }
        }
        FirstLaunchListItem firstLaunchListItem = (FirstLaunchListItem) obj;
        if (firstLaunchListItem != null) {
            onItemSelected(firstLaunchListItem);
        }
        this.viewAdapter = new FirstLaunchListItemAdapter(item.getItemsMatchParentWidth(), item.getMultiselect(), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit bind$lambda$2;
                bind$lambda$2 = FirstLaunchPracticeGoalViewHolder.bind$lambda$2(FirstLaunchPageItem.this, this, (FirstLaunchListItem) obj2);
                return bind$lambda$2;
            }
        });
        this.binding.practiceGoalRecycler.setAdapter(this.viewAdapter);
        FirstLaunchListItemAdapter firstLaunchListItemAdapter = this.viewAdapter;
        if (firstLaunchListItemAdapter != null) {
            firstLaunchListItemAdapter.submitList(item.getItems());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$2(FirstLaunchPageItem firstLaunchPageItem, FirstLaunchPracticeGoalViewHolder firstLaunchPracticeGoalViewHolder, FirstLaunchListItem listItem) {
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
        FirstLaunchListItemAdapter firstLaunchListItemAdapter = firstLaunchPracticeGoalViewHolder.viewAdapter;
        if (firstLaunchListItemAdapter != null) {
            firstLaunchListItemAdapter.submitList(firstLaunchPageItem.getItems());
        }
        Function2<FirstLaunchPageType, List<FirstLaunchListItem>, Unit> onItemsSelected = firstLaunchPracticeGoalViewHolder.parentAdapter.getOnItemsSelected();
        FirstLaunchPageType type = firstLaunchPageItem.getType();
        List<FirstLaunchListItem> items3 = firstLaunchPageItem.getItems();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : items3) {
            if (((FirstLaunchListItem) obj).getSelected()) {
                arrayList4.add(obj);
            }
        }
        onItemsSelected.invoke(type, arrayList4);
        firstLaunchPracticeGoalViewHolder.onItemSelected(listItem);
        return Unit.INSTANCE;
    }

    private final void onItemSelected(FirstLaunchListItem item) {
        Object obj;
        Iterator<E> it = PracticeGoal.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((PracticeGoal) obj).name(), item.getValue())) {
                    break;
                }
            }
        }
        final PracticeGoal practiceGoal = (PracticeGoal) obj;
        if (practiceGoal != null) {
            final FirstLaunchPracticeGoalViewBinding firstLaunchPracticeGoalViewBinding = this.binding;
            firstLaunchPracticeGoalViewBinding.descriptionTextView.setText(practiceGoal.getDescriptionResource());
            firstLaunchPracticeGoalViewBinding.graphImageOverlay.setImageResource(practiceGoal.getGraphResource());
            firstLaunchPracticeGoalViewBinding.graphImageOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FirstLaunchPracticeGoalViewHolder.onItemSelected$lambda$1$0(FirstLaunchPracticeGoalViewBinding.this, practiceGoal);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onItemSelected$lambda$1$0(FirstLaunchPracticeGoalViewBinding firstLaunchPracticeGoalViewBinding, PracticeGoal practiceGoal) {
        firstLaunchPracticeGoalViewBinding.graphImageOverlay.setAlpha(0.0f);
        firstLaunchPracticeGoalViewBinding.graphImageBase.setImageResource(practiceGoal.getGraphResource());
    }
}
