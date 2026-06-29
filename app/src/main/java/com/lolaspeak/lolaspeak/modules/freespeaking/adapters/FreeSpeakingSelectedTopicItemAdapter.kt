package com.lolaspeak.lolaspeak.modules.freespeaking.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSelectedTopicItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingSelectedTopicItemAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingSelectedTopicItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "FreeSpeakingSelectedTopicViewHolder", "FreeSpeakingTopicDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingSelectedTopicItemAdapter extends ListAdapter<FreeSpeakingSelectedTopicItem, RecyclerView.ViewHolder> {
    private final Function1<Integer, Unit> onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FreeSpeakingSelectedTopicItemAdapter(Function1<? super Integer, Unit> onClick) {
        super(new FreeSpeakingTopicDiffCallBack());
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.onClick = onClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FreeSpeakingSelectedTopicItemBinding inflate = FreeSpeakingSelectedTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new FreeSpeakingSelectedTopicViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FreeSpeakingSelectedTopicItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((FreeSpeakingSelectedTopicViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingSelectedTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingSelectedTopicItemAdapter$FreeSpeakingSelectedTopicViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingSelectedTopicItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingSelectedTopicItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingSelectedTopicItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FreeSpeakingSelectedTopicViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingSelectedTopicItemBinding binding;
        final /* synthetic */ FreeSpeakingSelectedTopicItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeSpeakingSelectedTopicViewHolder(FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter, FreeSpeakingSelectedTopicItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingSelectedTopicItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter, FreeSpeakingSelectedTopicViewHolder freeSpeakingSelectedTopicViewHolder, View view) {
            freeSpeakingSelectedTopicItemAdapter.onClick.invoke(Integer.valueOf(freeSpeakingSelectedTopicViewHolder.getBindingAdapterPosition()));
        }

        public final void bind(FreeSpeakingSelectedTopicItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final FreeSpeakingSelectedTopicItemAdapter freeSpeakingSelectedTopicItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter$FreeSpeakingSelectedTopicViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FreeSpeakingSelectedTopicItemAdapter.FreeSpeakingSelectedTopicViewHolder.bind$lambda$0(FreeSpeakingSelectedTopicItemAdapter.this, this, view2);
                }
            });
            FreeSpeakingSelectedTopicItemBinding freeSpeakingSelectedTopicItemBinding = this.binding;
            ImageView freeSpeakingTopicImage = freeSpeakingSelectedTopicItemBinding.freeSpeakingTopicImage;
            Intrinsics.checkNotNullExpressionValue(freeSpeakingTopicImage, "freeSpeakingTopicImage");
            DownloadImageTask.execute$default(new DownloadImageTask(freeSpeakingTopicImage), item.getImage(), null, 2, null);
            ImageView freeSpeakingCategoryImage = freeSpeakingSelectedTopicItemBinding.freeSpeakingCategoryImage;
            Intrinsics.checkNotNullExpressionValue(freeSpeakingCategoryImage, "freeSpeakingCategoryImage");
            DownloadImageTask.execute$default(new DownloadImageTask(freeSpeakingCategoryImage), item.getCategorySmallImage(), null, 2, null);
            freeSpeakingSelectedTopicItemBinding.freeSpeakingTopicDescription.setText(item.getDescription());
            freeSpeakingSelectedTopicItemBinding.freeSpeakingCategoryName.setText(item.getCategoryName());
            if (item.getAvailable()) {
                freeSpeakingSelectedTopicItemBinding.lockIcon.setVisibility(8);
                freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setVisibility(0);
                freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setVisibility(0);
                freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setDashCount(item.getGoalsCount());
                freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setProgress(item.getGoalsPassed());
                freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setImageResource(item.getGoalsPassed() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02);
                return;
            }
            freeSpeakingSelectedTopicItemBinding.lockIcon.setVisibility(0);
            freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setVisibility(8);
            freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setVisibility(8);
        }
    }

    /* compiled from: FreeSpeakingSelectedTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingSelectedTopicItemAdapter$FreeSpeakingTopicDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingSelectedTopicItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class FreeSpeakingTopicDiffCallBack extends DiffUtil.ItemCallback<FreeSpeakingSelectedTopicItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FreeSpeakingSelectedTopicItem oldItem, FreeSpeakingSelectedTopicItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FreeSpeakingSelectedTopicItem oldItem, FreeSpeakingSelectedTopicItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
