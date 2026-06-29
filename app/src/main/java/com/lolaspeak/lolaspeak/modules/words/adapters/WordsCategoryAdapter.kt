package com.lolaspeak.lolaspeak.modules.words.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.WordsCategoryViewBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCategoryAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCategoryAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onPackClicked", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "WordsCategoryViewHolder", "WordsCategoryDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCategoryAdapter extends ListAdapter<WordsCategory, RecyclerView.ViewHolder> {
    private final Function1<WordsPack, Unit> onPackClicked;
    private final RecyclerView.RecycledViewPool viewPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsCategoryAdapter(Function1<? super WordsPack, Unit> onPackClicked) {
        super(new WordsCategoryDiffCallBack());
        Intrinsics.checkNotNullParameter(onPackClicked, "onPackClicked");
        this.onPackClicked = onPackClicked;
        this.viewPool = new RecyclerView.RecycledViewPool();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsCategoryViewBinding inflate = WordsCategoryViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordsCategoryViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsCategory item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordsCategoryViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WordsCategoryAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCategoryAdapter$WordsCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsCategoryViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCategoryAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsCategoryViewBinding;)V", "wordsPackAdapter", "Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WordsCategoryViewHolder extends RecyclerView.ViewHolder {
        private final WordsCategoryViewBinding binding;
        final /* synthetic */ WordsCategoryAdapter this$0;
        private final WordsPackAdapter wordsPackAdapter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsCategoryViewHolder(final WordsCategoryAdapter wordsCategoryAdapter, WordsCategoryViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsCategoryAdapter;
            this.binding = binding;
            binding.packsRecyclerView.setRecycledViewPool(wordsCategoryAdapter.viewPool);
            binding.packsRecyclerView.setItemAnimator(null);
            binding.packsRecyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            RecyclerView recyclerView = binding.packsRecyclerView;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12.0f), false, 5, null));
            WordsPackAdapter wordsPackAdapter = new WordsPackAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter$WordsCategoryViewHolder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WordsCategoryAdapter.WordsCategoryViewHolder.lambda$0$0(WordsCategoryAdapter.this, (WordsPack) obj);
                }
            });
            this.wordsPackAdapter = wordsPackAdapter;
            binding.packsRecyclerView.setAdapter(wordsPackAdapter);
        }

        static final Unit lambda$0$0(WordsCategoryAdapter wordsCategoryAdapter, WordsPack it) {
            Intrinsics.checkNotNullParameter(it, "it");
            wordsCategoryAdapter.onPackClicked.invoke(it);
            return Unit.INSTANCE;
        }

        public final void bind(WordsCategory item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.titleLabel.setText(item.getTitle());
            this.wordsPackAdapter.submitList(item.getPacks());
        }
    }

    /* compiled from: WordsCategoryAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCategoryAdapter$WordsCategoryDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsCategoryDiffCallBack extends DiffUtil.ItemCallback<WordsCategory> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsCategory oldItem, WordsCategory newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsCategory oldItem, WordsCategory newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
