package com.lolaspeak.lolaspeak.modules.words.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPackViewBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: WordsPackAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onPackClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "WordsPackViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPackAdapter extends ListAdapter<WordsPack, RecyclerView.ViewHolder> {
    private final Function1<WordsPack, Unit> onPackClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsPackAdapter(Function1<? super WordsPack, Unit> onPackClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onPackClicked, "onPackClicked");
        this.onPackClicked = onPackClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsPackViewBinding inflate = WordsPackViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordsPackViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsPack item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordsPackViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WordsPackAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter$WordsPackViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPackViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsPackViewBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WordsPackViewHolder extends RecyclerView.ViewHolder {
        private final WordsPackViewBinding binding;
        final /* synthetic */ WordsPackAdapter this$0;

        /* compiled from: WordsPackAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[WordsCollectionKind.values().length];
                try {
                    iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsPackViewHolder(WordsPackAdapter wordsPackAdapter, WordsPackViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsPackAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = this.itemView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
                View view2 = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                view2.setBackground(backgroundFactory2.normalTextInput(context2, 6.0f, 1.0f));
            }
        }

        public final void bind(final WordsPack item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            View view = this.itemView;
            final WordsPackAdapter wordsPackAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter$WordsPackViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WordsPackAdapter.WordsPackViewHolder.bind$lambda$0(WordsPackAdapter.this, item, view2);
                }
            });
            WordsPackViewBinding wordsPackViewBinding = this.binding;
            int i = WhenMappings.$EnumSwitchMapping$0[item.getWordsCollectionKind().ordinal()];
            if (i == 1) {
                wordsPackViewBinding.iconView.setImageResource(R.drawable.ic_favorites_gradient_24);
                wordsPackViewBinding.emojiView.setText("");
            } else if (i == 2) {
                wordsPackViewBinding.iconView.setImageResource(R.color.transparent);
                wordsPackViewBinding.emojiView.setText(item.getEmoji());
            } else {
                ImageView iconView = wordsPackViewBinding.iconView;
                Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
                DownloadImageTask.execute$default(new DownloadImageTask(iconView), item.getCover(), null, 2, null);
                wordsPackViewBinding.emojiView.setText("");
            }
            if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES) {
                wordsPackViewBinding.titleText.setText(R.string.screen_favorites_title);
            } else {
                wordsPackViewBinding.titleText.setText(item.getTitle());
            }
            wordsPackViewBinding.englishLevelText.setText(item.getEnglishLevel());
            if (item.isAvailable()) {
                wordsPackViewBinding.lockIcon.setVisibility(8);
                wordsPackViewBinding.englishLevelText.setVisibility(0);
            } else {
                wordsPackViewBinding.lockIcon.setVisibility(0);
                wordsPackViewBinding.englishLevelText.setVisibility(8);
            }
            int roundToInt = item.getWordsTotal() > 0 ? MathKt.roundToInt((item.getWordsCompleted() / item.getWordsTotal()) * 10000) : 0;
            wordsPackViewBinding.inProgressImage.setImageLevel((item.getWordsTotal() > 0 ? MathKt.roundToInt((item.getWordsInProgress() / item.getWordsTotal()) * 10000) : 0) + roundToInt);
            wordsPackViewBinding.completedImage.setImageLevel(roundToInt);
            if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES || item.getWordsCollectionKind() == WordsCollectionKind.USER_PACKS) {
                int dip2px = UIHelper.dip2px(context, 16.0f);
                View progressBackgroundView = wordsPackViewBinding.progressBackgroundView;
                Intrinsics.checkNotNullExpressionValue(progressBackgroundView, "progressBackgroundView");
                ViewGroup.LayoutParams layoutParams = progressBackgroundView.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMarginStart(dip2px);
                    progressBackgroundView.setLayoutParams(marginLayoutParams);
                    wordsPackViewBinding.slash.setVisibility(0);
                    wordsPackViewBinding.wordsCountCurrent.setVisibility(0);
                    wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsCompleted()));
                    wordsPackViewBinding.wordsCountTotal.setVisibility(0);
                    wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            int dip2px2 = UIHelper.dip2px(context, 52.0f);
            View progressBackgroundView2 = wordsPackViewBinding.progressBackgroundView;
            Intrinsics.checkNotNullExpressionValue(progressBackgroundView2, "progressBackgroundView");
            ViewGroup.LayoutParams layoutParams2 = progressBackgroundView2.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginStart(dip2px2);
                progressBackgroundView2.setLayoutParams(marginLayoutParams2);
                if (item.getWordsCompleted() >= item.getWordsTotal()) {
                    wordsPackViewBinding.slash.setVisibility(8);
                    wordsPackViewBinding.wordsCountTotal.setVisibility(8);
                    wordsPackViewBinding.wordsCountCurrent.setVisibility(0);
                    wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsTotal()));
                    return;
                }
                if (item.isAvailable()) {
                    wordsPackViewBinding.slash.setVisibility(0);
                    wordsPackViewBinding.wordsCountCurrent.setVisibility(0);
                    wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsCompleted()));
                    wordsPackViewBinding.wordsCountTotal.setVisibility(0);
                    wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()));
                    return;
                }
                wordsPackViewBinding.slash.setVisibility(8);
                wordsPackViewBinding.wordsCountCurrent.setVisibility(8);
                wordsPackViewBinding.wordsCountTotal.setVisibility(0);
                wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WordsPackAdapter wordsPackAdapter, WordsPack wordsPack, View view) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            wordsPackAdapter.onPackClicked.invoke(wordsPack);
        }
    }

    /* compiled from: WordsPackAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<WordsPack> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsPack oldItem, WordsPack newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsPack oldItem, WordsPack newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[WordsCollectionKind.values().length];
        try {
            iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[WordsCollectionKind.values().length];
        try {
            iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[WordsCollectionKind.values().length];
        try {
            iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[WordsCollectionKind.values().length];
        try {
            iArr[WordsCollectionKind.FAVORITES.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
