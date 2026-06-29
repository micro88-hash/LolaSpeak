package com.lolaspeak.lolaspeak.modules.words.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsCountItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCountItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCountItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onWordsCountSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "wordsCountItem", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "WordsCountItemViewHolder", "WordsCountItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCountItemAdapter extends ListAdapter<WordsCountItem, RecyclerView.ViewHolder> {
    private final Function1<WordsCountItem, Unit> onWordsCountSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsCountItemAdapter(Function1<? super WordsCountItem, Unit> onWordsCountSelected) {
        super(new WordsCountItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onWordsCountSelected, "onWordsCountSelected");
        this.onWordsCountSelected = onWordsCountSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsCountItemBinding inflate = WordsCountItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordsCountItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsCountItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordsCountItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WordsCountItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCountItemAdapter$WordsCountItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsCountItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCountItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsCountItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WordsCountItemViewHolder extends RecyclerView.ViewHolder {
        private final WordsCountItemBinding binding;
        final /* synthetic */ WordsCountItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsCountItemViewHolder(WordsCountItemAdapter wordsCountItemAdapter, WordsCountItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsCountItemAdapter;
            this.binding = binding;
        }

        public final void bind(final WordsCountItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final WordsCountItemAdapter wordsCountItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter$WordsCountItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WordsCountItemAdapter.WordsCountItemViewHolder.bind$lambda$0(WordsCountItemAdapter.this, item, view2);
                }
            });
            int i = 0;
            this.binding.bottomLineView.setVisibility(getBindingAdapterPosition() == this.this$0.getItemCount() + (-1) ? 8 : 0);
            this.binding.wordsCountTextView.setText(this.itemView.getResources().getQuantityString(R.plurals.common_plural_words, item.getCount(), Integer.valueOf(item.getCount())));
            if (item.getAvailable()) {
                if (item.getSelected()) {
                    i = R.drawable.list_icon_selected_24;
                }
            } else {
                i = R.drawable.ic_lock_glassy_24;
            }
            this.binding.wordsCountStateIcon.setImageResource(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WordsCountItemAdapter wordsCountItemAdapter, WordsCountItem wordsCountItem, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            wordsCountItemAdapter.onWordsCountSelected.invoke(wordsCountItem);
        }
    }

    /* compiled from: WordsCountItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCountItemAdapter$WordsCountItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsCountItemDiffCallBack extends DiffUtil.ItemCallback<WordsCountItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsCountItem oldItem, WordsCountItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getCount() == newItem.getCount();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsCountItem oldItem, WordsCountItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
