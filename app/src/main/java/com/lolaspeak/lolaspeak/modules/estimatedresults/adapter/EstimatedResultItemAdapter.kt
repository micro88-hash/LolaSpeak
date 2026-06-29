package com.lolaspeak.lolaspeak.modules.estimatedresults.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.EstimatedResultItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter;
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultItemAdapter.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/model/EstimatedResultItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "EstimatedResultItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultItemAdapter extends ListAdapter<EstimatedResultItem, RecyclerView.ViewHolder> {
    public EstimatedResultItemAdapter() {
        super(new ItemDiffCallBack());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        EstimatedResultItemBinding inflate = EstimatedResultItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new EstimatedResultItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        EstimatedResultItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((EstimatedResultItemViewHolder) holder).bind(item);
    }

    /* compiled from: EstimatedResultItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter$EstimatedResultItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/EstimatedResultItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/EstimatedResultItemBinding;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/model/EstimatedResultItem;", "animationPlayed", "", "bind", "", "playAnimation", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class EstimatedResultItemViewHolder extends RecyclerView.ViewHolder {
        private boolean animationPlayed;
        private final EstimatedResultItemBinding binding;
        private EstimatedResultItem item;
        final /* synthetic */ EstimatedResultItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EstimatedResultItemViewHolder(EstimatedResultItemAdapter estimatedResultItemAdapter, EstimatedResultItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = estimatedResultItemAdapter;
            this.binding = binding;
            ConstraintLayout root = binding.getRoot();
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        }

        public final void bind(EstimatedResultItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            Context context = this.binding.getRoot().getContext();
            if (context == null) {
                return;
            }
            EstimatedResultItemBinding estimatedResultItemBinding = this.binding;
            estimatedResultItemBinding.periodText.setText(context.getString(item.getPeriodRes(), Integer.valueOf(item.getPeriodValue())));
            if (item.getResultValue() != 0) {
                estimatedResultItemBinding.resultDescriptionLastText.setVisibility(8);
                estimatedResultItemBinding.resultValueText.setVisibility(0);
                estimatedResultItemBinding.resultDescriptionText.setVisibility(0);
                estimatedResultItemBinding.resultValueText.setText(String.valueOf(item.getResultValue()));
                estimatedResultItemBinding.resultDescriptionText.setText(context.getResources().getQuantityString(item.getResultDescription(), item.getResultValue()));
            } else {
                estimatedResultItemBinding.resultDescriptionLastText.setVisibility(0);
                estimatedResultItemBinding.resultValueText.setVisibility(8);
                estimatedResultItemBinding.resultDescriptionText.setVisibility(8);
            }
            estimatedResultItemBinding.coverImage.setImageResource(item.getCoverImage());
            estimatedResultItemBinding.learnToText.setText(item.getLearnToText());
        }

        public final void playAnimation() {
            if (this.animationPlayed) {
                return;
            }
            this.animationPlayed = true;
            final EstimatedResultItemBinding estimatedResultItemBinding = this.binding;
            estimatedResultItemBinding.resultDescriptionText.animate().alpha(1.0f).setDuration(200L).withLayer().start();
            estimatedResultItemBinding.resultValueText.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter$EstimatedResultItemViewHolder$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$0(EstimatedResultItemAdapter.EstimatedResultItemViewHolder.this, estimatedResultItemBinding);
                }
            }).start();
            estimatedResultItemBinding.resultDescriptionLastText.animate().alpha(1.0f).setDuration(200L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter$EstimatedResultItemViewHolder$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$1(EstimatedResultItemBinding.this, this);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAnimation$lambda$0$0(EstimatedResultItemViewHolder estimatedResultItemViewHolder, EstimatedResultItemBinding estimatedResultItemBinding) {
            if (estimatedResultItemViewHolder.item != null) {
                TextView textView = estimatedResultItemBinding.resultValueText;
                EstimatedResultItem estimatedResultItem = estimatedResultItemViewHolder.item;
                textView.setTextColor(Color.parseColor(estimatedResultItem != null ? estimatedResultItem.getResultColor() : null));
                estimatedResultItemBinding.resultValueText.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).withLayer().start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAnimation$lambda$0$1(final EstimatedResultItemBinding estimatedResultItemBinding, final EstimatedResultItemViewHolder estimatedResultItemViewHolder) {
            estimatedResultItemBinding.resultDescriptionLastText.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter$EstimatedResultItemViewHolder$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$1$0(EstimatedResultItemAdapter.EstimatedResultItemViewHolder.this, estimatedResultItemBinding);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void playAnimation$lambda$0$1$0(EstimatedResultItemViewHolder estimatedResultItemViewHolder, EstimatedResultItemBinding estimatedResultItemBinding) {
            if (estimatedResultItemViewHolder.item != null) {
                TextView textView = estimatedResultItemBinding.resultDescriptionLastText;
                EstimatedResultItem estimatedResultItem = estimatedResultItemViewHolder.item;
                textView.setTextColor(Color.parseColor(estimatedResultItem != null ? estimatedResultItem.getResultColor() : null));
                estimatedResultItemBinding.resultDescriptionLastText.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).withLayer().start();
            }
        }
    }

    /* compiled from: EstimatedResultItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/adapter/EstimatedResultItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/model/EstimatedResultItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<EstimatedResultItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(EstimatedResultItem oldItem, EstimatedResultItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getPosition() == newItem.getPosition();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(EstimatedResultItem oldItem, EstimatedResultItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
