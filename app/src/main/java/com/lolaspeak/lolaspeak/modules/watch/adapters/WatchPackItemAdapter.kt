package com.lolaspeak.lolaspeak.modules.watch.adapters;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding;
import com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItem;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemCoverShape;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemType;
import com.lolaspeak.lolaspeak.modules.watch.model.WatchPackItemVideo;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatchPackItemAdapter.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u001c\u001d\u001e\u001f BW\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onWatchPackClicked", "Lkotlin/Function2;", "", "", "", "onWatchVideoClicked", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "onYoutubePackClicked", "Lkotlin/Function0;", "onYoutubeVideoClicked", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemViewType", "ItemViewHolder", "WatchPackItemViewHolder", "YoutubeViewHolder", "WatchPackItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WatchPackItemAdapter extends ListAdapter<WatchPackItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_WATCH_PACK = 0;
    private static final int ITEM_TYPE_YOUTUBE_VIDEO = 1;
    private final Function2<Integer, String, Unit> onWatchPackClicked;
    private final Function1<WatchPackItemVideo, Unit> onWatchVideoClicked;
    private final Function0<Unit> onYoutubePackClicked;
    private final Function1<YoutubeVideo, Unit> onYoutubeVideoClicked;
    private final RecyclerView.RecycledViewPool viewPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WatchPackItemAdapter(Function2<? super Integer, ? super String, Unit> onWatchPackClicked, Function1<? super WatchPackItemVideo, Unit> onWatchVideoClicked, Function0<Unit> onYoutubePackClicked, Function1<? super YoutubeVideo, Unit> onYoutubeVideoClicked) {
        super(new WatchPackItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onWatchPackClicked, "onWatchPackClicked");
        Intrinsics.checkNotNullParameter(onWatchVideoClicked, "onWatchVideoClicked");
        Intrinsics.checkNotNullParameter(onYoutubePackClicked, "onYoutubePackClicked");
        Intrinsics.checkNotNullParameter(onYoutubeVideoClicked, "onYoutubeVideoClicked");
        this.onWatchPackClicked = onWatchPackClicked;
        this.onWatchVideoClicked = onWatchVideoClicked;
        this.onYoutubePackClicked = onYoutubePackClicked;
        this.onYoutubeVideoClicked = onYoutubeVideoClicked;
        this.viewPool = new RecyclerView.RecycledViewPool();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 1) {
            WatchYoutubeItemBinding inflate = WatchYoutubeItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new YoutubeViewHolder(this, inflate);
        }
        WatchRecyclerItemBinding inflate2 = WatchRecyclerItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new WatchPackItemViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WatchPackItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ItemViewHolder) holder).bind(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return getCurrentList().get(position).getType() == WatchPackItemType.YOUTUBE ? 1 : 0;
    }

    /* compiled from: WatchPackItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class ItemViewHolder extends RecyclerView.ViewHolder {
        public abstract void bind(WatchPackItem item);

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchPackItemAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$WatchPackItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$ItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchRecyclerItemBinding;)V", "videoAdapter", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemVideoAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "prepareVideoList", "", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItemVideo;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WatchPackItemViewHolder extends ItemViewHolder {
        private final WatchRecyclerItemBinding binding;
        final /* synthetic */ WatchPackItemAdapter this$0;
        private final WatchPackItemVideoAdapter videoAdapter;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public WatchPackItemViewHolder(final com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter r4, com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding r5) {
            /*
                r3 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r3.this$0 = r4
                androidx.constraintlayout.widget.ConstraintLayout r0 = r5.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                r3.<init>(r0)
                r3.binding = r5
                androidx.recyclerview.widget.RecyclerView r0 = r5.videoRecyclerView
                androidx.recyclerview.widget.RecyclerView$RecycledViewPool r1 = com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.access$getViewPool$p(r4)
                r0.setRecycledViewPool(r1)
                androidx.recyclerview.widget.RecyclerView r0 = r5.videoRecyclerView
                r1 = 0
                r0.setItemAnimator(r1)
                com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter r0 = new com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemVideoAdapter
                com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda1 r1 = new com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda1
                r1.<init>()
                com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda2 r2 = new com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda2
                r2.<init>()
                r0.<init>(r1, r2)
                r3.videoAdapter = r0
                androidx.recyclerview.widget.RecyclerView r3 = r5.videoRecyclerView
                androidx.recyclerview.widget.RecyclerView$Adapter r0 = (androidx.recyclerview.widget.RecyclerView.Adapter) r0
                r3.setAdapter(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.WatchPackItemViewHolder.<init>(com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter, com.lolaspeak.lolaspeak.databinding.WatchRecyclerItemBinding):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(WatchPackItemAdapter watchPackItemAdapter, int i, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            watchPackItemAdapter.onWatchPackClicked.invoke(Integer.valueOf(i), name);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(WatchPackItemAdapter watchPackItemAdapter, WatchPackItemVideo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            watchPackItemAdapter.onWatchVideoClicked.invoke(it);
            return Unit.INSTANCE;
        }

        @Override // com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.ItemViewHolder
        public void bind(final WatchPackItem item) {
            String str;
            List<WatchPackItemVideo> prepareVideoList;
            Intrinsics.checkNotNullParameter(item, "item");
            WatchRecyclerItemBinding watchRecyclerItemBinding = this.binding;
            final WatchPackItemAdapter watchPackItemAdapter = this.this$0;
            watchRecyclerItemBinding.titleContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$WatchPackItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatchPackItemAdapter.WatchPackItemViewHolder.bind$lambda$0$0(WatchPackItemAdapter.this, item, view);
                }
            });
            if (item.getType() == WatchPackItemType.GIFTS) {
                watchRecyclerItemBinding.titleLabel.setText(R.string.screen_watch_pack_prizes);
            } else {
                watchRecyclerItemBinding.titleLabel.setText(item.getName());
            }
            TextView textView = watchRecyclerItemBinding.statsLabel;
            Resources resources = this.itemView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            if (ResourcesExtKt.isRtl(resources)) {
                str = item.getTotalCount() + DomExceptionUtils.SEPARATOR + item.getCompletedCount();
            } else {
                str = item.getCompletedCount() + DomExceptionUtils.SEPARATOR + item.getTotalCount();
            }
            textView.setText(str);
            if (item.getCoverShape() == WatchPackItemCoverShape.SQUARE) {
                watchRecyclerItemBinding.videoRecyclerView.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), item.getVideos().size() > 1 ? 2 : 1, 0, false));
                prepareVideoList = prepareVideoList(item);
            } else {
                watchRecyclerItemBinding.videoRecyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
                prepareVideoList = prepareVideoList(item);
            }
            this.videoAdapter.submitList(prepareVideoList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WatchPackItemAdapter watchPackItemAdapter, WatchPackItem watchPackItem, View view) {
            watchPackItemAdapter.onWatchPackClicked.invoke(Integer.valueOf(watchPackItem.getId()), watchPackItem.getName());
        }

        private final List<WatchPackItemVideo> prepareVideoList(WatchPackItem item) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(item.getVideos());
            if (!item.isWholeCollection()) {
                arrayList.add(new WatchPackItemVideo(0, item.getId(), item.getName(), "", item.getCoverShape(), "", false, false, true, true, WatchPackItemType.NORMAL));
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WatchPackItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$YoutubeViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$ItemViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WatchYoutubeItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WatchYoutubeItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class YoutubeViewHolder extends ItemViewHolder {
        private final WatchYoutubeItemBinding binding;
        final /* synthetic */ WatchPackItemAdapter this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public YoutubeViewHolder(com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter r2, com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding r3) {
            /*
                r1 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r1.this$0 = r2
                androidx.constraintlayout.widget.ConstraintLayout r2 = r3.getRoot()
                java.lang.String r0 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                android.view.View r2 = (android.view.View) r2
                r1.<init>(r2)
                r1.binding = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.YoutubeViewHolder.<init>(com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter, com.lolaspeak.lolaspeak.databinding.WatchYoutubeItemBinding):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WatchPackItemAdapter watchPackItemAdapter, View view) {
            watchPackItemAdapter.onYoutubePackClicked.invoke();
        }

        @Override // com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter.ItemViewHolder
        public void bind(final WatchPackItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ConstraintLayout constraintLayout = this.binding.titleContainer;
            final WatchPackItemAdapter watchPackItemAdapter = this.this$0;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$YoutubeViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WatchPackItemAdapter.YoutubeViewHolder.bind$lambda$0(WatchPackItemAdapter.this, view);
                }
            });
            this.binding.statsLabel.setText(String.valueOf(item.getTotalCount()));
            if (item.getYoutubeVideo() != null) {
                ImageView imageView = this.binding.videoCoverImage;
                final WatchPackItemAdapter watchPackItemAdapter2 = this.this$0;
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.watch.adapters.WatchPackItemAdapter$YoutubeViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WatchPackItemAdapter.YoutubeViewHolder.bind$lambda$1(WatchPackItemAdapter.this, item, view);
                    }
                });
                ImageView videoCoverImage = this.binding.videoCoverImage;
                Intrinsics.checkNotNullExpressionValue(videoCoverImage, "videoCoverImage");
                DownloadImageTask.execute$default(new DownloadImageTask(videoCoverImage), item.getYoutubeVideo().getImage(), null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(WatchPackItemAdapter watchPackItemAdapter, WatchPackItem watchPackItem, View view) {
            watchPackItemAdapter.onYoutubeVideoClicked.invoke(watchPackItem.getYoutubeVideo());
        }
    }

    /* compiled from: WatchPackItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/watch/adapters/WatchPackItemAdapter$WatchPackItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/watch/model/WatchPackItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WatchPackItemDiffCallBack extends DiffUtil.ItemCallback<WatchPackItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WatchPackItem oldItem, WatchPackItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WatchPackItem oldItem, WatchPackItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
