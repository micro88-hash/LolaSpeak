package com.lolaspeak.lolaspeak.modules.languagetest.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.lolaspeak.lolaspeak.databinding.VocabularyTestPageBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VocabularyTestPageAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B'\u0012\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R)\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/VocabularyTestPageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onSelectionChanged", "Lkotlin/Function2;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function2;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class VocabularyTestPageAdapter extends ListAdapter<VocabularyTestPage, RecyclerView.ViewHolder> {
    private final Function2<VocabularyTestWordsLevel, List<FirstLaunchListItem>, Unit> onSelectionChanged;

    public final Function2<VocabularyTestWordsLevel, List<FirstLaunchListItem>, Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VocabularyTestPageAdapter(Function2<? super VocabularyTestWordsLevel, ? super List<FirstLaunchListItem>, Unit> onSelectionChanged) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        this.onSelectionChanged = onSelectionChanged;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VocabularyTestPageBinding inflate = VocabularyTestPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VocabularyTestPage item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VocabularyTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/VocabularyTestPageAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/VocabularyTestPageBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/VocabularyTestPageAdapter;Lcom/lolaspeak/lolaspeak/databinding/VocabularyTestPageBinding;)V", "viewAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchListItemAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final VocabularyTestPageBinding binding;
        final /* synthetic */ VocabularyTestPageAdapter this$0;
        private FirstLaunchListItemAdapter viewAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(VocabularyTestPageAdapter vocabularyTestPageAdapter, VocabularyTestPageBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = vocabularyTestPageAdapter;
            this.binding = binding;
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.itemView.getContext());
            flexboxLayoutManager.setFlexDirection(0);
            binding.wordsPageRecycler.setLayoutManager(flexboxLayoutManager);
        }

        public final void bind(final VocabularyTestPage item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.wordsPageTitle.setText(item.getLevel().getTitleRes());
            final VocabularyTestPageAdapter vocabularyTestPageAdapter = this.this$0;
            this.viewAdapter = new FirstLaunchListItemAdapter(false, true, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter$ItemViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$0;
                    bind$lambda$0 = VocabularyTestPageAdapter.ItemViewHolder.bind$lambda$0(VocabularyTestPage.this, this, vocabularyTestPageAdapter, (FirstLaunchListItem) obj);
                    return bind$lambda$0;
                }
            });
            this.binding.wordsPageRecycler.setAdapter(this.viewAdapter);
            FirstLaunchListItemAdapter firstLaunchListItemAdapter = this.viewAdapter;
            if (firstLaunchListItemAdapter != null) {
                firstLaunchListItemAdapter.submitList(item.getItems());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(VocabularyTestPage vocabularyTestPage, ItemViewHolder itemViewHolder, VocabularyTestPageAdapter vocabularyTestPageAdapter, FirstLaunchListItem listItem) {
            FirstLaunchListItem copy$default;
            Intrinsics.checkNotNullParameter(listItem, "listItem");
            List<FirstLaunchListItem> items = vocabularyTestPage.getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            for (FirstLaunchListItem firstLaunchListItem : items) {
                if (Intrinsics.areEqual(firstLaunchListItem, listItem)) {
                    copy$default = FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, !firstLaunchListItem.getSelected(), null, 0, false, false, false, 1007, null);
                } else {
                    copy$default = FirstLaunchListItem.copy$default(firstLaunchListItem, 0, null, null, 0, false, null, 0, false, false, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
                }
                arrayList.add(copy$default);
            }
            vocabularyTestPage.setItems(arrayList);
            FirstLaunchListItemAdapter firstLaunchListItemAdapter = itemViewHolder.viewAdapter;
            if (firstLaunchListItemAdapter != null) {
                firstLaunchListItemAdapter.submitList(vocabularyTestPage.getItems());
            }
            vocabularyTestPageAdapter.getOnSelectionChanged().invoke(vocabularyTestPage.getLevel(), vocabularyTestPage.getItems());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VocabularyTestPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/VocabularyTestPageAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<VocabularyTestPage> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(VocabularyTestPage oldItem, VocabularyTestPage newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getLevel() == newItem.getLevel();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(VocabularyTestPage oldItem, VocabularyTestPage newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
