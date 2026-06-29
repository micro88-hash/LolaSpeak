package com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.GrammarSpeakingTaskItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingTaskItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/adapters/GrammarSpeakingTaskItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onFavoritesClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "GrammarSpeakingTaskItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingTaskItemAdapter extends ListAdapter<GrammarSpeakingTaskItem, RecyclerView.ViewHolder> {
    private final Function1<GrammarSpeakingTaskItem, Unit> onFavoritesClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrammarSpeakingTaskItemAdapter(Function1<? super GrammarSpeakingTaskItem, Unit> onFavoritesClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onFavoritesClicked, "onFavoritesClicked");
        this.onFavoritesClicked = onFavoritesClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarSpeakingTaskItemBinding inflate = GrammarSpeakingTaskItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarSpeakingTaskItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarSpeakingTaskItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((GrammarSpeakingTaskItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarSpeakingTaskItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/adapters/GrammarSpeakingTaskItemAdapter$GrammarSpeakingTaskItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarSpeakingTaskItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/adapters/GrammarSpeakingTaskItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarSpeakingTaskItemBinding;)V", "taskBackground", "Landroid/graphics/drawable/Drawable;", "correctBackground", "incorrectBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class GrammarSpeakingTaskItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarSpeakingTaskItemBinding binding;
        private final Drawable correctBackground;
        private final Drawable incorrectBackground;
        private final Drawable taskBackground;
        final /* synthetic */ GrammarSpeakingTaskItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarSpeakingTaskItemViewHolder(GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter, GrammarSpeakingTaskItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarSpeakingTaskItemAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.taskBackground = BackgroundFactory.grammarSpeakingChatTask$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.correctBackground = BackgroundFactory.grammarSpeakingChatCorrect$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory3 = BackgroundFactory.INSTANCE;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.incorrectBackground = BackgroundFactory.grammarSpeakingChatIncorrect$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null);
        }

        public final void bind(final GrammarSpeakingTaskItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            GrammarSpeakingTaskItemBinding grammarSpeakingTaskItemBinding = this.binding;
            final GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter = this.this$0;
            grammarSpeakingTaskItemBinding.taskContainer.setBackground(this.taskBackground);
            grammarSpeakingTaskItemBinding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter$GrammarSpeakingTaskItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrammarSpeakingTaskItemAdapter.GrammarSpeakingTaskItemViewHolder.bind$lambda$0$0(GrammarSpeakingTaskItemAdapter.this, item, view);
                }
            });
            grammarSpeakingTaskItemBinding.taskTextView.setText(item.getTextLocalized());
            grammarSpeakingTaskItemBinding.taskPhraseTextView.setText(item.getTextToShow());
            ImageView favoritesButton = grammarSpeakingTaskItemBinding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
            favoritesButton.setVisibility(0);
            TextView answerTextView = grammarSpeakingTaskItemBinding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            answerTextView.setVisibility(0);
            grammarSpeakingTaskItemBinding.answerTextView.setText(item.getRecognizedText());
            grammarSpeakingTaskItemBinding.answerTextView.setBackground(item.getCorrect() ? this.correctBackground : this.incorrectBackground);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter, GrammarSpeakingTaskItem grammarSpeakingTaskItem, View view) {
            grammarSpeakingTaskItemAdapter.onFavoritesClicked.invoke(grammarSpeakingTaskItem);
        }
    }

    /* compiled from: GrammarSpeakingTaskItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/adapters/GrammarSpeakingTaskItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarSpeakingTaskItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarSpeakingTaskItem oldItem, GrammarSpeakingTaskItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarSpeakingTaskItem oldItem, GrammarSpeakingTaskItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
