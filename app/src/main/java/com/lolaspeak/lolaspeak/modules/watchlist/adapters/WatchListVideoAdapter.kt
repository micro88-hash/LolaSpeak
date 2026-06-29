package com.lolaspeak.lolaspeak.modules.watchlist.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemRoundBinding;
import com.lolaspeak.lolaspeak.databinding.WatchListRecyclerVideoItemSquareBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchListVideoAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0012\u0013\u0014\u0015B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "WatchListVideoSquareViewHolder", "WatchListVideoRoundViewHolder", "WatchPackItemVideoDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchListVideoAdapter extends ListAdapter<WatchPackItemVideo, RecyclerView.ViewHolder> {
    private static final int TYPE_ITEM_ROUND = 1;
    private static final int TYPE_ITEM_SQUARE = 0;
    private final Function1<WatchPackItemVideo, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WatchListVideoAdapter(Function1<? super WatchPackItemVideo, Unit> onItemClicked) {
        super(new WatchPackItemVideoDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            WatchListRecyclerVideoItemRoundBinding inflate = WatchListRecyclerVideoItemRoundBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new WatchListVideoRoundViewHolder(this, inflate);
        }
        WatchListRecyclerVideoItemSquareBinding inflate2 = WatchListRecyclerVideoItemSquareBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new WatchListVideoSquareViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WatchPackItemVideo item = getItem(position);
        if (holder instanceof WatchListVideoRoundViewHolder) {
            Intrinsics.checkNotNull(item);
            ((WatchListVideoRoundViewHolder) holder).bind(item);
        } else if (holder instanceof WatchListVideoSquareViewHolder) {
            Intrinsics.checkNotNull(item);
            ((WatchListVideoSquareViewHolder) holder).bind(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).getCoverShape() == WatchPackItemCoverShape.ROUND ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchListVideoAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter$WatchListVideoSquareViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchListRecyclerVideoItemSquareBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchListRecyclerVideoItemSquareBinding;)V", "isViewedBackground", "Landroid/graphics/drawable/Drawable;", "newItemBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WatchListVideoSquareViewHolder extends RecyclerView.ViewHolder {
        private final WatchListRecyclerVideoItemSquareBinding binding;
        private final Drawable isViewedBackground;
        private final Drawable newItemBackground;
        final /* synthetic */ WatchListVideoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchListVideoSquareViewHolder(WatchListVideoAdapter watchListVideoAdapter, WatchListRecyclerVideoItemSquareBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = watchListVideoAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.isViewedBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.newItemBackground = BackgroundFactory.listItemGradientBorder$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
        }

        public final void bind(final WatchPackItemVideo item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 24.0f);
            WatchListRecyclerVideoItemSquareBinding watchListRecyclerVideoItemSquareBinding = this.binding;
            final WatchListVideoAdapter watchListVideoAdapter = this.this$0;
            watchListRecyclerVideoItemSquareBinding.itemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter$WatchListVideoSquareViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatchListVideoAdapter.WatchListVideoSquareViewHolder.bind$lambda$0$0(WatchListVideoAdapter.this, item, view);
                }
            });
            int bindingAdapterPosition = getBindingAdapterPosition() % 3;
            if (bindingAdapterPosition == 0) {
                watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(GravityCompat.START);
                RelativeLayout root = watchListRecyclerVideoItemSquareBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                root.setPaddingRelative(dip2px, 0, 0, 0);
            } else if (bindingAdapterPosition == 1) {
                watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(17);
                RelativeLayout root2 = watchListRecyclerVideoItemSquareBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                root2.setPaddingRelative(0, 0, 0, 0);
            } else if (bindingAdapterPosition == 2) {
                watchListRecyclerVideoItemSquareBinding.getRoot().setGravity(GravityCompat.END);
                RelativeLayout root3 = watchListRecyclerVideoItemSquareBinding.getRoot();
                Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
                root3.setPaddingRelative(0, 0, dip2px, 0);
            }
            ShapeableImageView itemImageView = watchListRecyclerVideoItemSquareBinding.itemImageView;
            Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
            DownloadImageTask.execute$default(new DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null);
            if (item.isViewed()) {
                watchListRecyclerVideoItemSquareBinding.logoBorder.setBackground(this.isViewedBackground);
            } else {
                watchListRecyclerVideoItemSquareBinding.logoBorder.setBackground(this.newItemBackground);
            }
            View itemCompletedTick = watchListRecyclerVideoItemSquareBinding.itemCompletedTick;
            Intrinsics.checkNotNullExpressionValue(itemCompletedTick, "itemCompletedTick");
            itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8);
            View itemLock = watchListRecyclerVideoItemSquareBinding.itemLock;
            Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock");
            itemLock.setVisibility(item.isAvailable() ? 8 : 0);
            View view = watchListRecyclerVideoItemSquareBinding.itemLock;
            if (item.getType() == WatchPackItemType.GIFTS) {
                i = R.drawable.list_item_gift_glassy;
            } else {
                i = R.drawable.list_item_lock_glassy;
            }
            view.setBackgroundResource(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WatchListVideoAdapter watchListVideoAdapter, WatchPackItemVideo watchPackItemVideo, View view) {
            watchListVideoAdapter.onItemClicked.invoke(watchPackItemVideo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchListVideoAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter$WatchListVideoRoundViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchListRecyclerVideoItemRoundBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchListRecyclerVideoItemRoundBinding;)V", "isViewedBackground", "Landroid/graphics/drawable/Drawable;", "newItemBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WatchListVideoRoundViewHolder extends RecyclerView.ViewHolder {
        private final WatchListRecyclerVideoItemRoundBinding binding;
        private final Drawable isViewedBackground;
        private final Drawable newItemBackground;
        final /* synthetic */ WatchListVideoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchListVideoRoundViewHolder(WatchListVideoAdapter watchListVideoAdapter, WatchListRecyclerVideoItemRoundBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = watchListVideoAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.isViewedBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.newItemBackground = BackgroundFactory.listItemGradientBorder$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
        }

        public final void bind(final WatchPackItemVideo item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            WatchListRecyclerVideoItemRoundBinding watchListRecyclerVideoItemRoundBinding = this.binding;
            final WatchListVideoAdapter watchListVideoAdapter = this.this$0;
            ImageView topLineView = watchListRecyclerVideoItemRoundBinding.topLineView;
            Intrinsics.checkNotNullExpressionValue(topLineView, "topLineView");
            topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8);
            ShapeableImageView itemImageView = watchListRecyclerVideoItemRoundBinding.itemImageView;
            Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
            DownloadImageTask.execute$default(new DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watchlist.adapters.WatchListVideoAdapter$WatchListVideoRoundViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatchListVideoAdapter.WatchListVideoRoundViewHolder.bind$lambda$0$0(WatchListVideoAdapter.this, item, view);
                }
            });
            watchListRecyclerVideoItemRoundBinding.itemTitleView.setText(item.getName());
            watchListRecyclerVideoItemRoundBinding.itemDurationView.setText(item.getDuration());
            if (item.isViewed()) {
                watchListRecyclerVideoItemRoundBinding.logoBorder.setBackground(this.isViewedBackground);
            } else {
                watchListRecyclerVideoItemRoundBinding.logoBorder.setBackground(this.newItemBackground);
            }
            watchListRecyclerVideoItemRoundBinding.itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8);
            watchListRecyclerVideoItemRoundBinding.itemLock.setVisibility(item.isAvailable() ? 8 : 0);
            View view = watchListRecyclerVideoItemRoundBinding.itemLock;
            if (item.getType() == WatchPackItemType.GIFTS) {
                i = R.drawable.list_item_gift_glassy;
            } else {
                i = R.drawable.list_item_lock_glassy;
            }
            view.setBackgroundResource(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WatchListVideoAdapter watchListVideoAdapter, WatchPackItemVideo watchPackItemVideo, View view) {
            watchListVideoAdapter.onItemClicked.invoke(watchPackItemVideo);
        }
    }

    /* compiled from: WatchListVideoAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watchlist/adapters/WatchListVideoAdapter$WatchPackItemVideoDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WatchPackItemVideoDiffCallBack extends DiffUtil.ItemCallback<WatchPackItemVideo> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WatchPackItemVideo oldItem, WatchPackItemVideo newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getTipId() == newItem.getTipId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WatchPackItemVideo oldItem, WatchPackItemVideo newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
