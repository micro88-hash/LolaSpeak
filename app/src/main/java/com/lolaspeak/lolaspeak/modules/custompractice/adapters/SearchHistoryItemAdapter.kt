package com.lolaspeak.lolaspeak.modules.custompractice.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.databinding.SearchHistoryItemViewBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchHistoryItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchHistoryItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "SearchHistoryItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SearchHistoryItemAdapter extends ListAdapter<SearchHistoryItem, RecyclerView.ViewHolder> {
    private final Function1<SearchHistoryItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchHistoryItemAdapter(Function1<? super SearchHistoryItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SearchHistoryItemViewBinding inflate = SearchHistoryItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SearchHistoryItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SearchHistoryItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((SearchHistoryItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SearchHistoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchHistoryItemAdapter$SearchHistoryItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SearchHistoryItemViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchHistoryItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SearchHistoryItemViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SearchHistoryItemViewHolder extends RecyclerView.ViewHolder {
        private final SearchHistoryItemViewBinding binding;
        final /* synthetic */ SearchHistoryItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchHistoryItemViewHolder(SearchHistoryItemAdapter searchHistoryItemAdapter, SearchHistoryItemViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = searchHistoryItemAdapter;
            this.binding = binding;
            View view = this.itemView;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        }

        public final void bind(final SearchHistoryItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int dip2px = UIHelper.dip2px(context, 80.0f);
            int dip2px2 = UIHelper.dip2px(context, 120.0f);
            View view = this.itemView;
            final SearchHistoryItemAdapter searchHistoryItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter$SearchHistoryItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SearchHistoryItemAdapter.SearchHistoryItemViewHolder.bind$lambda$0(SearchHistoryItemAdapter.this, item, view2);
                }
            });
            SearchHistoryItemViewBinding searchHistoryItemViewBinding = this.binding;
            if (item.getType() == AiContentType.AI_CHAT) {
                ImageView generatedAiContentLogo = searchHistoryItemViewBinding.generatedAiContentLogo;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo");
                ImageView imageView = generatedAiContentLogo;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = dip2px2;
                    layoutParams.width = dip2px2;
                    imageView.setLayoutParams(layoutParams);
                    ImageView generatedAiContentLogo2 = searchHistoryItemViewBinding.generatedAiContentLogo;
                    Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo");
                    DownloadImageTask.execute$default(new DownloadImageTask(generatedAiContentLogo2), item.getImage(), null, 2, null);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                ImageView generatedAiContentLogo3 = searchHistoryItemViewBinding.generatedAiContentLogo;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo");
                ImageView imageView2 = generatedAiContentLogo3;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dip2px;
                    layoutParams2.width = dip2px;
                    imageView2.setLayoutParams(layoutParams2);
                    searchHistoryItemViewBinding.generatedAiContentLogo.setImageResource(item.getType().getCoverImage());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            searchHistoryItemViewBinding.generatedAiContentTypeIcon.setImageResource(item.getType().getInactiveIcon());
            searchHistoryItemViewBinding.generatedAiContentTypeText.setText(item.getType().getTitleRes());
            searchHistoryItemViewBinding.generatedAiContentTitle.setText(item.getTitle());
            searchHistoryItemViewBinding.generatedAiContentProgress.setDashCount(item.getTotal());
            if (item.getAvailable()) {
                View generatedAiContentLockIcon = searchHistoryItemViewBinding.generatedAiContentLockIcon;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLockIcon, "generatedAiContentLockIcon");
                generatedAiContentLockIcon.setVisibility(8);
                if (item.getStarted()) {
                    DashedCircularProgressView generatedAiContentProgress = searchHistoryItemViewBinding.generatedAiContentProgress;
                    Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress");
                    generatedAiContentProgress.setVisibility(0);
                    ImageView generatedAiContentGoalsStar = searchHistoryItemViewBinding.generatedAiContentGoalsStar;
                    Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar");
                    generatedAiContentGoalsStar.setVisibility(0);
                    searchHistoryItemViewBinding.generatedAiContentProgress.setProgress(item.getCompleted());
                    searchHistoryItemViewBinding.generatedAiContentGoalsStar.setImageResource(item.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70);
                    return;
                }
                DashedCircularProgressView generatedAiContentProgress2 = searchHistoryItemViewBinding.generatedAiContentProgress;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress");
                generatedAiContentProgress2.setVisibility(8);
                ImageView generatedAiContentGoalsStar2 = searchHistoryItemViewBinding.generatedAiContentGoalsStar;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar");
                generatedAiContentGoalsStar2.setVisibility(8);
                return;
            }
            View generatedAiContentLockIcon2 = searchHistoryItemViewBinding.generatedAiContentLockIcon;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentLockIcon2, "generatedAiContentLockIcon");
            generatedAiContentLockIcon2.setVisibility(0);
            DashedCircularProgressView generatedAiContentProgress3 = searchHistoryItemViewBinding.generatedAiContentProgress;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress3, "generatedAiContentProgress");
            generatedAiContentProgress3.setVisibility(8);
            ImageView generatedAiContentGoalsStar3 = searchHistoryItemViewBinding.generatedAiContentGoalsStar;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar3, "generatedAiContentGoalsStar");
            generatedAiContentGoalsStar3.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SearchHistoryItemAdapter searchHistoryItemAdapter, SearchHistoryItem searchHistoryItem, View view) {
            searchHistoryItemAdapter.onItemClicked.invoke(searchHistoryItem);
        }
    }

    /* compiled from: SearchHistoryItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchHistoryItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<SearchHistoryItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SearchHistoryItem oldItem, SearchHistoryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getPosition() == newItem.getPosition();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SearchHistoryItem oldItem, SearchHistoryItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
