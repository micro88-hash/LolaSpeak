package com.lolaspeak.lolaspeak.modules.recent.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.ResentActivityItemViewBinding;
import com.lolaspeak.lolaspeak.databinding.ResentGroupItemViewBinding;
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem;
import com.lolaspeak.lolaspeak.modules.recent.model.RecentPeriodKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "RecentGroupItemViewHolder", "RecentActivityItemViewHolder", "RecentActivityItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RecentItemAdapter extends ListAdapter<RecentActivityItem, RecyclerView.ViewHolder> {
    private static final int TYPE_ACTIVITY_ITEM = 0;
    private static final int TYPE_GROUP_ITEM = 1;
    private final Function1<RecentActivityItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RecentItemAdapter(Function1<? super RecentActivityItem, Unit> onItemClicked) {
        super(new RecentActivityItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            ResentActivityItemViewBinding inflate = ResentActivityItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new RecentActivityItemViewHolder(this, inflate);
        }
        ResentGroupItemViewBinding inflate2 = ResentGroupItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new RecentGroupItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecentActivityItem item = getItem(position);
        if (holder instanceof RecentActivityItemViewHolder) {
            Intrinsics.checkNotNull(item);
            ((RecentActivityItemViewHolder) holder).bind(item);
        } else if (holder instanceof RecentGroupItemViewHolder) {
            ((RecentGroupItemViewHolder) holder).bind(item.getDateGroup());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).isDateItem() ? 1 : 0;
    }

    /* compiled from: RecentItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter$RecentGroupItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ResentGroupItemViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/ResentGroupItemViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentPeriodKind;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class RecentGroupItemViewHolder extends RecyclerView.ViewHolder {
        private final ResentGroupItemViewBinding binding;
        final /* synthetic */ RecentItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecentGroupItemViewHolder(RecentItemAdapter recentItemAdapter, ResentGroupItemViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = recentItemAdapter;
            this.binding = binding;
        }

        public final void bind(RecentPeriodKind item) {
            if (item != null && item.getLabelResId() != 0) {
                this.binding.nameTextView.setText(item.getLabelResId());
            } else {
                this.binding.nameTextView.setText("");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RecentItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter$RecentActivityItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ResentActivityItemViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/ResentActivityItemViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class RecentActivityItemViewHolder extends RecyclerView.ViewHolder {
        private final ResentActivityItemViewBinding binding;
        final /* synthetic */ RecentItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecentActivityItemViewHolder(RecentItemAdapter recentItemAdapter, ResentActivityItemViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = recentItemAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(RecentItemAdapter recentItemAdapter, RecentActivityItem recentActivityItem, View view) {
            recentItemAdapter.onItemClicked.invoke(recentActivityItem);
        }

        public final void bind(final RecentActivityItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final RecentItemAdapter recentItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.recent.adapters.RecentItemAdapter$RecentActivityItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecentItemAdapter.RecentActivityItemViewHolder.bind$lambda$0(RecentItemAdapter.this, item, view2);
                }
            });
            ResentActivityItemViewBinding resentActivityItemViewBinding = this.binding;
            ImageView itemImageView = resentActivityItemViewBinding.itemImageView;
            Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
            DownloadImageTask.execute$default(new DownloadImageTask(itemImageView), item.getImageUrl(), null, 2, null);
            View itemLock = resentActivityItemViewBinding.itemLock;
            Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock");
            itemLock.setVisibility(!item.getAvailable() ? 0 : 8);
            if (item.getKind() != null && item.getKind().getLabelResId() != 0) {
                resentActivityItemViewBinding.contentTypeView.setText(item.getKind().getLabelResId());
            }
            if (item.getName().length() > 0) {
                resentActivityItemViewBinding.nameTextView.setText(item.getName());
            } else if (item.getNameResId() != 0) {
                resentActivityItemViewBinding.nameTextView.setText(item.getNameResId());
            } else {
                resentActivityItemViewBinding.nameTextView.setText("");
            }
            if (item.getHeader().length() > 0) {
                resentActivityItemViewBinding.headerTextView.setText(item.getHeader());
            } else if (item.getHeaderResId() != 0) {
                resentActivityItemViewBinding.headerTextView.setText(item.getHeaderResId());
            } else {
                resentActivityItemViewBinding.headerTextView.setText("");
            }
        }
    }

    /* compiled from: RecentItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/recent/adapters/RecentItemAdapter$RecentActivityItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/recent/model/RecentActivityItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class RecentActivityItemDiffCallBack extends DiffUtil.ItemCallback<RecentActivityItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(RecentActivityItem oldItem, RecentActivityItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId() && Intrinsics.areEqual(oldItem.getName(), newItem.getName());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(RecentActivityItem oldItem, RecentActivityItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
