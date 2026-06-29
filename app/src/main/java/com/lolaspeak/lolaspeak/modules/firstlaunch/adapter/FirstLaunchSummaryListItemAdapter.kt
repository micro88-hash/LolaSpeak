package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemMatchParentBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListItemWrapContentBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchSummaryListItemAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemsMatchParentWidth", "", "<init>", "(Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemViewType", "SummaryItemMatchParentViewHolder", "SummaryItemWrapContentViewHolder", "ItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchSummaryListItemAdapter extends ListAdapter<FirstLaunchSummaryListItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_MATCH_PARENT = 0;
    private static final int ITEM_TYPE_WRAP_CONTENT = 1;
    private final boolean itemsMatchParentWidth;

    public FirstLaunchSummaryListItemAdapter(boolean z) {
        super(new ItemDiffCallBack());
        this.itemsMatchParentWidth = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            FirstLaunchSummaryListItemMatchParentBinding inflate = FirstLaunchSummaryListItemMatchParentBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new SummaryItemMatchParentViewHolder(this, inflate);
        }
        FirstLaunchSummaryListItemWrapContentBinding inflate2 = FirstLaunchSummaryListItemWrapContentBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new SummaryItemWrapContentViewHolder(inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FirstLaunchSummaryListItem item = getItem(position);
        if (holder instanceof SummaryItemMatchParentViewHolder) {
            Intrinsics.checkNotNull(item);
            ((SummaryItemMatchParentViewHolder) holder).bind(item);
        } else if (holder instanceof SummaryItemWrapContentViewHolder) {
            Intrinsics.checkNotNull(item);
            ((SummaryItemWrapContentViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.itemsMatchParentWidth ? 1 : 0;
    }

    /* compiled from: FirstLaunchSummaryListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter$SummaryItemMatchParentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryListItemMatchParentBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryListItemMatchParentBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class SummaryItemMatchParentViewHolder extends RecyclerView.ViewHolder {
        private final FirstLaunchSummaryListItemMatchParentBinding binding;
        final /* synthetic */ FirstLaunchSummaryListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryItemMatchParentViewHolder(FirstLaunchSummaryListItemAdapter firstLaunchSummaryListItemAdapter, FirstLaunchSummaryListItemMatchParentBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = firstLaunchSummaryListItemAdapter;
            this.binding = binding;
        }

        public final void bind(FirstLaunchSummaryListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ImageView itemIcon = this.binding.itemIcon;
            Intrinsics.checkNotNullExpressionValue(itemIcon, "itemIcon");
            DownloadImageTask.execute$default(new DownloadImageTask(itemIcon), item.getIcon(), false, null, 4, null);
            this.binding.itemTitle.setText(item.getTitle());
            View bottomLine = this.binding.bottomLine;
            Intrinsics.checkNotNullExpressionValue(bottomLine, "bottomLine");
            bottomLine.setVisibility(getBindingAdapterPosition() != this.this$0.getItemCount() - 1 ? 0 : 8);
        }
    }

    /* compiled from: FirstLaunchSummaryListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter$SummaryItemWrapContentViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryListItemWrapContentBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchSummaryListItemWrapContentBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SummaryItemWrapContentViewHolder extends RecyclerView.ViewHolder {
        private final FirstLaunchSummaryListItemWrapContentBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SummaryItemWrapContentViewHolder(FirstLaunchSummaryListItemWrapContentBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(FirstLaunchSummaryListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ImageView itemIcon = this.binding.itemIcon;
            Intrinsics.checkNotNullExpressionValue(itemIcon, "itemIcon");
            DownloadImageTask.execute$default(new DownloadImageTask(itemIcon), item.getIcon(), false, null, 4, null);
            this.binding.itemTitle.setText(item.getTitle());
        }
    }

    /* compiled from: FirstLaunchSummaryListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchSummaryListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FirstLaunchSummaryListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FirstLaunchSummaryListItem oldItem, FirstLaunchSummaryListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getTitle(), newItem.getTitle()) && Intrinsics.areEqual(oldItem.getIcon(), newItem.getIcon());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FirstLaunchSummaryListItem oldItem, FirstLaunchSummaryListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
