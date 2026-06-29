package com.lolaspeak.lolaspeak.modules.faqlist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.FaqListItemBinding;
import com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqListItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/adapters/FaqListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "FaqItemViewHolder", "FaqItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqListItemAdapter extends ListAdapter<FaqItem, RecyclerView.ViewHolder> {
    private final Function1<FaqItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaqListItemAdapter(Function1<? super FaqItem, Unit> onItemClicked) {
        super(new FaqItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FaqListItemBinding inflate = FaqListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new FaqItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FaqItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((FaqItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FaqListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/adapters/FaqListItemAdapter$FaqItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FaqListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/faqlist/adapters/FaqListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FaqListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FaqItemViewHolder extends RecyclerView.ViewHolder {
        private final FaqListItemBinding binding;
        final /* synthetic */ FaqListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FaqItemViewHolder(FaqListItemAdapter faqListItemAdapter, FaqListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = faqListItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(FaqListItemAdapter faqListItemAdapter, FaqItem faqItem, View view) {
            faqListItemAdapter.onItemClicked.invoke(faqItem);
        }

        public final void bind(final FaqItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            LinearLayout root = this.binding.getRoot();
            final FaqListItemAdapter faqListItemAdapter = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter$FaqItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FaqListItemAdapter.FaqItemViewHolder.bind$lambda$0(FaqListItemAdapter.this, item, view);
                }
            });
            ImageView topLine = this.binding.topLine;
            Intrinsics.checkNotNullExpressionValue(topLine, "topLine");
            topLine.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8);
            this.binding.buttonLabel.setText(item.getName());
        }
    }

    /* compiled from: FaqListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/adapters/FaqListItemAdapter$FaqItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class FaqItemDiffCallBack extends DiffUtil.ItemCallback<FaqItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FaqItem oldItem, FaqItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FaqItem oldItem, FaqItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
