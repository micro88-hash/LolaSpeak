package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryTopicItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryTopicItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryTopicItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryTopicItemAdapter extends ListAdapter<FreeSpeakingCategoryTopicItem, RecyclerView.ViewHolder> {
    private final Function1<FreeSpeakingCategoryTopicItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FreeSpeakingCategoryTopicItemAdapter(Function1<? super FreeSpeakingCategoryTopicItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FreeSpeakingCategoryTopicItemBinding inflate = FreeSpeakingCategoryTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FreeSpeakingCategoryTopicItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingCategoryTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryTopicItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingCategoryTopicItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryTopicItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingCategoryTopicItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingCategoryTopicItemBinding binding;
        final /* synthetic */ FreeSpeakingCategoryTopicItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter, FreeSpeakingCategoryTopicItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingCategoryTopicItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter, FreeSpeakingCategoryTopicItem freeSpeakingCategoryTopicItem, View view) {
            freeSpeakingCategoryTopicItemAdapter.onItemClicked.invoke(freeSpeakingCategoryTopicItem);
        }

        public final void bind(final FreeSpeakingCategoryTopicItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final FreeSpeakingCategoryTopicItemAdapter freeSpeakingCategoryTopicItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FreeSpeakingCategoryTopicItemAdapter.ViewHolder.bind$lambda$0(FreeSpeakingCategoryTopicItemAdapter.this, item, view2);
                }
            });
            FreeSpeakingCategoryTopicItemBinding freeSpeakingCategoryTopicItemBinding = this.binding;
            ShapeableImageView topicImage = freeSpeakingCategoryTopicItemBinding.topicImage;
            Intrinsics.checkNotNullExpressionValue(topicImage, "topicImage");
            DownloadImageTask.execute$default(new DownloadImageTask(topicImage), item.getImage(), null, 2, null);
            freeSpeakingCategoryTopicItemBinding.topicDescription.setText(item.getDescription());
            if (item.getAvailable()) {
                freeSpeakingCategoryTopicItemBinding.lockIcon.setVisibility(8);
                freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setVisibility(0);
                freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setVisibility(0);
                freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setDashCount(item.getTotalTopics());
                freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setProgress(item.getCompletedTopics());
                freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setImageResource(item.getCompletedTopics() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02);
                return;
            }
            freeSpeakingCategoryTopicItemBinding.lockIcon.setVisibility(0);
            freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setVisibility(8);
            freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setVisibility(8);
        }
    }

    /* compiled from: FreeSpeakingCategoryTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/adapters/FreeSpeakingCategoryTopicItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/model/FreeSpeakingCategoryTopicItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FreeSpeakingCategoryTopicItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FreeSpeakingCategoryTopicItem oldItem, FreeSpeakingCategoryTopicItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FreeSpeakingCategoryTopicItem oldItem, FreeSpeakingCategoryTopicItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
