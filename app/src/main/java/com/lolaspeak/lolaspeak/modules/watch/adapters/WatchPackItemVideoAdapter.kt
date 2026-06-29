package com.lolaspeak.lolaspeak.modules.watch.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerVideoItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPackItemVideoAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B5\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemVideoAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onSeeMoreClicked", "Lkotlin/Function2;", "", "", "", "onItemClicked", "Lkotlin/Function1;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "WatchPackItemVideoViewHolder", "WatchPackItemVideoDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchPackItemVideoAdapter extends ListAdapter<WatchPackItemVideo, RecyclerView.ViewHolder> {
    private final Function1<WatchPackItemVideo, Unit> onItemClicked;
    private final Function2<Integer, String, Unit> onSeeMoreClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WatchPackItemVideoAdapter(Function2<? super Integer, ? super String, Unit> onSeeMoreClicked, Function1<? super WatchPackItemVideo, Unit> onItemClicked) {
        super(new WatchPackItemVideoDiffCallBack());
        Intrinsics.checkNotNullParameter(onSeeMoreClicked, "onSeeMoreClicked");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onSeeMoreClicked = onSeeMoreClicked;
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WatchRecyclerVideoItemBinding inflate = WatchRecyclerVideoItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WatchPackItemVideoViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WatchPackItemVideo item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WatchPackItemVideoViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchPackItemVideoAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemVideoAdapter$WatchPackItemVideoViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerVideoItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemVideoAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerVideoItemBinding;)V", "isViewedBackground", "Landroid/graphics/drawable/Drawable;", "newItemBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WatchPackItemVideoViewHolder extends RecyclerView.ViewHolder {
        private final WatchRecyclerVideoItemBinding binding;
        private final Drawable isViewedBackground;
        private final Drawable newItemBackground;
        final /* synthetic */ WatchPackItemVideoAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WatchPackItemVideoViewHolder(WatchPackItemVideoAdapter watchPackItemVideoAdapter, WatchRecyclerVideoItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = watchPackItemVideoAdapter;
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
            String name;
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            WatchRecyclerVideoItemBinding watchRecyclerVideoItemBinding = this.binding;
            final WatchPackItemVideoAdapter watchPackItemVideoAdapter = this.this$0;
            if (item.isSeeMoreItem()) {
                watchRecyclerVideoItemBinding.itemImageView.setImageResource(R.color.transparent);
                watchRecyclerVideoItemBinding.itemImageView.setVisibility(8);
                watchRecyclerVideoItemBinding.arrowView.setVisibility(0);
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter$WatchPackItemVideoViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackItemVideoAdapter.WatchPackItemVideoViewHolder.bind$lambda$0$0(WatchPackItemVideoAdapter.this, item, view);
                    }
                });
                name = this.itemView.getResources().getString(R.string.screen_watch_lists_see_more_button);
            } else {
                ShapeableImageView itemImageView = watchRecyclerVideoItemBinding.itemImageView;
                Intrinsics.checkNotNullExpressionValue(itemImageView, "itemImageView");
                DownloadImageTask.execute$default(new DownloadImageTask(itemImageView), item.getCoverImage(), null, 2, null);
                watchRecyclerVideoItemBinding.itemImageView.setVisibility(0);
                watchRecyclerVideoItemBinding.arrowView.setVisibility(8);
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter$WatchPackItemVideoViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackItemVideoAdapter.WatchPackItemVideoViewHolder.bind$lambda$0$1(WatchPackItemVideoAdapter.this, item, view);
                    }
                });
                name = item.getName();
            }
            Intrinsics.checkNotNull(name);
            watchRecyclerVideoItemBinding.itemTitleView.setText(name);
            TextView itemTitleView = watchRecyclerVideoItemBinding.itemTitleView;
            Intrinsics.checkNotNullExpressionValue(itemTitleView, "itemTitleView");
            itemTitleView.setVisibility(item.getCoverShape() == WatchPackItemCoverShape.ROUND ? 0 : 8);
            if (item.isViewed() || item.isSeeMoreItem()) {
                watchRecyclerVideoItemBinding.logoBorder.setBackground(this.isViewedBackground);
            } else {
                watchRecyclerVideoItemBinding.logoBorder.setBackground(this.newItemBackground);
            }
            View itemCompletedTick = watchRecyclerVideoItemBinding.itemCompletedTick;
            Intrinsics.checkNotNullExpressionValue(itemCompletedTick, "itemCompletedTick");
            itemCompletedTick.setVisibility(item.isCompleted() ? 0 : 8);
            View itemLock = watchRecyclerVideoItemBinding.itemLock;
            Intrinsics.checkNotNullExpressionValue(itemLock, "itemLock");
            itemLock.setVisibility(item.isAvailable() ? 8 : 0);
            View view = watchRecyclerVideoItemBinding.itemLock;
            if (item.getType() == WatchPackItemType.GIFTS) {
                i = R.drawable.list_item_gift_glassy;
            } else {
                i = R.drawable.list_item_lock_glassy;
            }
            view.setBackgroundResource(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WatchPackItemVideoAdapter watchPackItemVideoAdapter, WatchPackItemVideo watchPackItemVideo, View view) {
            watchPackItemVideoAdapter.onSeeMoreClicked.invoke(Integer.valueOf(watchPackItemVideo.getPackId()), watchPackItemVideo.getName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(WatchPackItemVideoAdapter watchPackItemVideoAdapter, WatchPackItemVideo watchPackItemVideo, View view) {
            watchPackItemVideoAdapter.onItemClicked.invoke(watchPackItemVideo);
        }
    }

    /* compiled from: WatchPackItemVideoAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemVideoAdapter$WatchPackItemVideoDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
