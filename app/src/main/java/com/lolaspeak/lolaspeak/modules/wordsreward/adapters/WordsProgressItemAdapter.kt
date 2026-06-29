package com.lolaspeak.lolaspeak.modules.wordsreward.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsRewardProgressItemBinding;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsProgressItemAdapter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0010H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/adapters/WordsProgressItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "showTranslations", "", "getShowTranslations", "()Z", "setShowTranslations", "(Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "WordsProgressItemViewHolder", "WordsProgressItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsProgressItemAdapter extends ListAdapter<WordsProgressPackItem, RecyclerView.ViewHolder> {
    private boolean showTranslations;

    public WordsProgressItemAdapter() {
        super(new WordsProgressItemDiffCallBack());
        this.showTranslations = true;
    }

    public final boolean getShowTranslations() {
        return this.showTranslations;
    }

    public final void setShowTranslations(boolean z) {
        this.showTranslations = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsRewardProgressItemBinding inflate = WordsRewardProgressItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordsProgressItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsProgressPackItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordsProgressItemViewHolder) holder).bind(item);
    }

    /* compiled from: WordsProgressItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/adapters/WordsProgressItemAdapter$WordsProgressItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsRewardProgressItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordsreward/adapters/WordsProgressItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsRewardProgressItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class WordsProgressItemViewHolder extends RecyclerView.ViewHolder {
        private final WordsRewardProgressItemBinding binding;
        final /* synthetic */ WordsProgressItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsProgressItemViewHolder(WordsProgressItemAdapter wordsProgressItemAdapter, WordsRewardProgressItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsProgressItemAdapter;
            this.binding = binding;
        }

        public final void bind(WordsProgressPackItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            WordsRewardProgressItemBinding wordsRewardProgressItemBinding = this.binding;
            WordsProgressItemAdapter wordsProgressItemAdapter = this.this$0;
            wordsRewardProgressItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 4 : 0);
            wordsRewardProgressItemBinding.textView.setText(item.getWord());
            wordsRewardProgressItemBinding.translationView.setText(item.getTranslation());
            wordsRewardProgressItemBinding.translationView.setVisibility(wordsProgressItemAdapter.getShowTranslations() ? 0 : 8);
            int trainTotal = item.getTrainTotal() - item.getMistakeTotal();
            if (item.getCompleted()) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.list_icon_selected_24);
                return;
            }
            if (trainTotal >= 8) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_8_glassy);
                return;
            }
            if (trainTotal == 7) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_7_glassy);
                return;
            }
            if (trainTotal == 6) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_6_glassy);
                return;
            }
            if (trainTotal == 5) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_5_glassy);
                return;
            }
            if (trainTotal == 4) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_4_glassy);
                return;
            }
            if (trainTotal == 3) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_3_glassy);
                return;
            }
            if (trainTotal == 2) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_2_glassy);
            } else if (trainTotal == 1) {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_1_glassy);
            } else {
                wordsRewardProgressItemBinding.progressIcon.setImageResource(R.color.transparent);
            }
        }
    }

    /* compiled from: WordsProgressItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/adapters/WordsProgressItemAdapter$WordsProgressItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsProgressItemDiffCallBack extends DiffUtil.ItemCallback<WordsProgressPackItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsProgressPackItem oldItem, WordsProgressPackItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsProgressPackItem oldItem, WordsProgressPackItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
