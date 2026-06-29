package com.lolaspeak.lolaspeak.modules.wordstolearn.adapters;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordToLearnItemCardBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WordsToLearnItemAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00060\u000bR\u00020\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onPlayClicked", "Lkotlin/Function0;", "", "onStopClicked", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter$WordsToLearnItemViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "WordsToLearnItemViewHolder", "WordsToLearnDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnItemAdapter extends ListAdapter<WordsToLearnItem, RecyclerView.ViewHolder> {
    private final Function0<Unit> onPlayClicked;
    private final Function0<Unit> onStopClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordsToLearnItemAdapter(Function0<Unit> onPlayClicked, Function0<Unit> onStopClicked) {
        super(new WordsToLearnDiffCallBack());
        Intrinsics.checkNotNullParameter(onPlayClicked, "onPlayClicked");
        Intrinsics.checkNotNullParameter(onStopClicked, "onStopClicked");
        this.onPlayClicked = onPlayClicked;
        this.onStopClicked = onStopClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public WordsToLearnItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordToLearnItemCardBinding inflate = WordToLearnItemCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordsToLearnItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsToLearnItem item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        ((WordsToLearnItemViewHolder) holder).bind(item);
    }

    /* compiled from: WordsToLearnItemAdapter.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter$WordsToLearnItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordToLearnItemCardBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordToLearnItemCardBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "countTextLines", "", "text", "", "paint", "Landroid/graphics/Paint;", "lineWidth", "", "showPlayButton", "showStopButton", "getTranslationImageView", "Landroid/widget/ImageView;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class WordsToLearnItemViewHolder extends RecyclerView.ViewHolder {
        private final WordToLearnItemCardBinding binding;
        final /* synthetic */ WordsToLearnItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsToLearnItemViewHolder(WordsToLearnItemAdapter wordsToLearnItemAdapter, WordToLearnItemCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsToLearnItemAdapter;
            this.binding = binding;
            ConstraintLayout root = binding.getRoot();
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
        }

        public final void bind(WordsToLearnItem item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            final WordToLearnItemCardBinding wordToLearnItemCardBinding = this.binding;
            final WordsToLearnItemAdapter wordsToLearnItemAdapter = this.this$0;
            wordToLearnItemCardBinding.wordTextView.setText(item.getWord());
            wordToLearnItemCardBinding.translationTextView.setText(item.getTranslation());
            wordToLearnItemCardBinding.translationImageView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter$WordsToLearnItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$0(WordToLearnItemCardBinding.this, view);
                }
            });
            wordToLearnItemCardBinding.translationTextView.setVisibility(8);
            wordToLearnItemCardBinding.translationImageView.setVisibility(0);
            if (this.itemView.getContext() != null) {
                int length = item.getTranslation().length();
                if (length <= 3) {
                    wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_3);
                } else if (length <= 5) {
                    wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_5);
                } else if (length <= 7) {
                    wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_7);
                } else if (length <= 9) {
                    wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_9);
                } else if (length <= 12) {
                    wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_12);
                } else {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float dip2px = UIHelper.dip2px(context, 295.0f);
                    String translation = item.getTranslation();
                    TextPaint paint = wordToLearnItemCardBinding.translationTextView.getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    int countTextLines = countTextLines(translation, paint, dip2px);
                    ImageView imageView = wordToLearnItemCardBinding.translationImageView;
                    if (countTextLines == 1) {
                        i = R.drawable.words_mask_full_1;
                    } else if (countTextLines == 2) {
                        i = R.drawable.words_mask_full_2;
                    } else if (countTextLines == 3) {
                        i = R.drawable.words_mask_full_3;
                    } else if (countTextLines == 4) {
                        i = R.drawable.words_mask_full_4;
                    } else {
                        i = R.drawable.words_mask_full_5;
                    }
                    imageView.setImageResource(i);
                }
            }
            wordToLearnItemCardBinding.wordButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter$WordsToLearnItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$1(WordsToLearnItemAdapter.this, view);
                }
            });
            wordToLearnItemCardBinding.wordButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter$WordsToLearnItemViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$2(WordsToLearnItemAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WordToLearnItemCardBinding wordToLearnItemCardBinding, View view) {
            ImageView translationImageView = wordToLearnItemCardBinding.translationImageView;
            Intrinsics.checkNotNullExpressionValue(translationImageView, "translationImageView");
            ViewExtKt.performHapticFeedback(translationImageView);
            wordToLearnItemCardBinding.translationImageView.setVisibility(4);
            wordToLearnItemCardBinding.translationTextView.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(WordsToLearnItemAdapter wordsToLearnItemAdapter, View view) {
            wordsToLearnItemAdapter.onPlayClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(WordsToLearnItemAdapter wordsToLearnItemAdapter, View view) {
            wordsToLearnItemAdapter.onStopClicked.invoke();
        }

        private final int countTextLines(String text, Paint paint, float lineWidth) {
            String str = text;
            if (str.length() == 0) {
                return 0;
            }
            int i = 1;
            Iterator it = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null).iterator();
            float f = 0.0f;
            while (it.hasNext()) {
                float measureText = paint.measureText((String) it.next());
                if (f + measureText > lineWidth) {
                    i++;
                    f = paint.measureText(" ") + measureText;
                } else {
                    f += measureText + paint.measureText(" ");
                }
            }
            return i;
        }

        public final void showPlayButton() {
            this.binding.wordButtonPlay.setVisibility(0);
            this.binding.wordButtonStop.setVisibility(8);
        }

        public final void showStopButton() {
            this.binding.wordButtonStop.setVisibility(0);
            this.binding.wordButtonPlay.setVisibility(8);
        }

        public final ImageView getTranslationImageView() {
            ImageView translationImageView = this.binding.translationImageView;
            Intrinsics.checkNotNullExpressionValue(translationImageView, "translationImageView");
            return translationImageView;
        }
    }

    /* compiled from: WordsToLearnItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter$WordsToLearnDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsToLearnDiffCallBack extends DiffUtil.ItemCallback<WordsToLearnItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsToLearnItem oldItem, WordsToLearnItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsToLearnItem oldItem, WordsToLearnItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
