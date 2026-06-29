package com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.SpeakPhrasePackListItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhrasePackListItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/adapters/PhrasePackListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PhrasePackListItemAdapter extends ListAdapter<PhrasePackListItem, RecyclerView.ViewHolder> {
    private final Function1<PhrasePackListItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhrasePackListItemAdapter(Function1<? super PhrasePackListItem, Unit> onItemClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SpeakPhrasePackListItemBinding inflate = SpeakPhrasePackListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        PhrasePackListItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PhrasePackListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/adapters/PhrasePackListItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SpeakPhrasePackListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/adapters/PhrasePackListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/SpeakPhrasePackListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final SpeakPhrasePackListItemBinding binding;
        final /* synthetic */ PhrasePackListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PhrasePackListItemAdapter phrasePackListItemAdapter, SpeakPhrasePackListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = phrasePackListItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.normalTextInput(context, 3.0f, 1.0f));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PhrasePackListItemAdapter phrasePackListItemAdapter, PhrasePackListItem phrasePackListItem, View view) {
            phrasePackListItemAdapter.onItemClicked.invoke(phrasePackListItem);
        }

        public final void bind(final PhrasePackListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final PhrasePackListItemAdapter phrasePackListItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PhrasePackListItemAdapter.ViewHolder.bind$lambda$0(PhrasePackListItemAdapter.this, item, view2);
                }
            });
            if (this.itemView.getContext() != null) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int dip2px = UIHelper.dip2px(context, 8.0f);
                if (getBindingAdapterPosition() % 2 == 0) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                    marginLayoutParams2.setMarginStart(dip2px);
                    marginLayoutParams2.setMarginEnd(0);
                    itemView.setLayoutParams(marginLayoutParams);
                } else {
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    ViewGroup.LayoutParams layoutParams2 = itemView2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams3;
                    marginLayoutParams4.setMarginEnd(dip2px);
                    marginLayoutParams4.setMarginStart(0);
                    itemView2.setLayoutParams(marginLayoutParams3);
                }
            }
            SpeakPhrasePackListItemBinding speakPhrasePackListItemBinding = this.binding;
            ShapeableImageView coverImage = speakPhrasePackListItemBinding.coverImage;
            Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage");
            DownloadImageTask.execute$default(new DownloadImageTask(coverImage), item.getCover(), null, 2, null);
            speakPhrasePackListItemBinding.titleLabel.setText(item.getTitle());
            speakPhrasePackListItemBinding.completedIcon.setVisibility(item.getCompleted() ? 0 : 8);
            speakPhrasePackListItemBinding.lockedIcon.setVisibility(item.getAvailable() ? 8 : 0);
            float completedPhrasesCount = (item.getCompletedPhrasesCount() / item.getPhrasesCount()) * 100;
            if (Float.isNaN(completedPhrasesCount)) {
                completedPhrasesCount = 0.0f;
            }
            GradientProgress progressBar = speakPhrasePackListItemBinding.progressBar;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            GradientProgress.setProgress$default(progressBar, completedPhrasesCount, 0L, null, 4, null);
        }
    }

    /* compiled from: PhrasePackListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/adapters/PhrasePackListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/phrasepacklist/model/PhrasePackListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<PhrasePackListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(PhrasePackListItem oldItem, PhrasePackListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(PhrasePackListItem oldItem, PhrasePackListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
