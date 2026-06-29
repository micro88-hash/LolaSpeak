package com.lolaspeak.lolaspeak.modules.sortkindselector.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.SortKindItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortKindItemAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/adapters/SortKindItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onSortKindSelected", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "Lkotlin/ParameterName;", "name", "sortKind", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "SortKindItemViewHolder", "SortKindItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SortKindItemAdapter extends ListAdapter<SortKindItem, RecyclerView.ViewHolder> {
    private final Function1<SortKind, Unit> onSortKindSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SortKindItemAdapter(Function1<? super SortKind, Unit> onSortKindSelected) {
        super(new SortKindItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onSortKindSelected, "onSortKindSelected");
        this.onSortKindSelected = onSortKindSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SortKindItemBinding inflate = SortKindItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SortKindItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SortKindItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((SortKindItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SortKindItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/adapters/SortKindItemAdapter$SortKindItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SortKindItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/sortkindselector/adapters/SortKindItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SortKindItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SortKindItemViewHolder extends RecyclerView.ViewHolder {
        private final SortKindItemBinding binding;
        final /* synthetic */ SortKindItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortKindItemViewHolder(SortKindItemAdapter sortKindItemAdapter, SortKindItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = sortKindItemAdapter;
            this.binding = binding;
        }

        public final void bind(final SortKindItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final SortKindItemAdapter sortKindItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter$SortKindItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SortKindItemAdapter.SortKindItemViewHolder.bind$lambda$0(SortKindItemAdapter.SortKindItemViewHolder.this, sortKindItemAdapter, item, view2);
                }
            });
            this.binding.bottomLineView.setVisibility(getBindingAdapterPosition() == this.this$0.getItemCount() + (-1) ? 8 : 0);
            this.binding.sortIcon.setImageResource(item.getKind().getIconRes());
            this.binding.sortTitle.setText(item.getKind().getTitleRes());
            this.binding.isSelectedTick.setVisibility(item.isSelected() ? 0 : 4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SortKindItemViewHolder sortKindItemViewHolder, SortKindItemAdapter sortKindItemAdapter, SortKindItem sortKindItem, View view) {
            View itemView = sortKindItemViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtKt.performHapticFeedback(itemView);
            sortKindItemAdapter.onSortKindSelected.invoke(sortKindItem.getKind());
        }
    }

    /* compiled from: SortKindItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/sortkindselector/adapters/SortKindItemAdapter$SortKindItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SortKindItemDiffCallBack extends DiffUtil.ItemCallback<SortKindItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SortKindItem oldItem, SortKindItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getKind().getValue(), newItem.getKind().getValue());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SortKindItem oldItem, SortKindItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
