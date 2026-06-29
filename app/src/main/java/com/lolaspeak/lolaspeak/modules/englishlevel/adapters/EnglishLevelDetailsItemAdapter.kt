package com.lolaspeak.lolaspeak.modules.englishlevel.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.EnglishLevelDetailsItemBinding;
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetailsItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelDetailsItemAdapter.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelDetailsItemAdapter extends ListAdapter<EnglishLevelDetailsItem, ViewHolder> {
    public EnglishLevelDetailsItemAdapter() {
        super(new ItemDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EnglishLevelDetailsItemBinding inflate = EnglishLevelDetailsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        EnglishLevelDetailsItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: EnglishLevelDetailsItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EnglishLevelDetailsItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/EnglishLevelDetailsItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final EnglishLevelDetailsItemBinding binding;
        final /* synthetic */ EnglishLevelDetailsItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(EnglishLevelDetailsItemAdapter englishLevelDetailsItemAdapter, EnglishLevelDetailsItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = englishLevelDetailsItemAdapter;
            this.binding = binding;
        }

        public final void bind(EnglishLevelDetailsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            final EnglishLevelDetailsItemBinding englishLevelDetailsItemBinding = this.binding;
            englishLevelDetailsItemBinding.itemTextView.setText(item.getTextResId());
            englishLevelDetailsItemBinding.itemAnimation.setAnimation(item.getAnimation().getSource());
            englishLevelDetailsItemBinding.getRoot().postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EnglishLevelDetailsItemAdapter.ViewHolder.bind$lambda$0$0(EnglishLevelDetailsItemBinding.this);
                }
            }, (getBindingAdapterPosition() * 1500) + 200);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(final EnglishLevelDetailsItemBinding englishLevelDetailsItemBinding) {
            englishLevelDetailsItemBinding.getRoot().animate().alpha(1.0f).setDuration(500L).withLayer().start();
            englishLevelDetailsItemBinding.itemAnimation.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EnglishLevelDetailsItemAdapter.ViewHolder.bind$lambda$0$0$0(EnglishLevelDetailsItemBinding.this);
                }
            }, 300L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0$0(EnglishLevelDetailsItemBinding englishLevelDetailsItemBinding) {
            englishLevelDetailsItemBinding.itemAnimation.playAnimation();
        }
    }

    /* compiled from: EnglishLevelDetailsItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/adapters/EnglishLevelDetailsItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetailsItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<EnglishLevelDetailsItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(EnglishLevelDetailsItem oldItem, EnglishLevelDetailsItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getTextResId() == newItem.getTextResId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(EnglishLevelDetailsItem oldItem, EnglishLevelDetailsItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
