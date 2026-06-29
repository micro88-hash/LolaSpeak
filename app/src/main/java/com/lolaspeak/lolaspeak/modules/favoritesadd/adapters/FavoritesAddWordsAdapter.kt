package com.lolaspeak.lolaspeak.modules.favoritesadd.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FavoritesAddItemCardBinding;
import com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesAddWordsAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B9\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\n2\n\u0010\u0014\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter$ViewHolder;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "showTranslation", "", "onPlayClicked", "Lkotlin/Function0;", "", "onStopClicked", "<init>", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesAddWordsAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final List<SentenceToWordsItem> items;
    private final Function0<Unit> onPlayClicked;
    private final Function0<Unit> onStopClicked;
    private final boolean showTranslation;

    public FavoritesAddWordsAdapter(List<SentenceToWordsItem> items, boolean z, Function0<Unit> onPlayClicked, Function0<Unit> onStopClicked) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onPlayClicked, "onPlayClicked");
        Intrinsics.checkNotNullParameter(onStopClicked, "onStopClicked");
        this.items = items;
        this.showTranslation = z;
        this.onPlayClicked = onPlayClicked;
        this.onStopClicked = onStopClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FavoritesAddItemCardBinding inflate = FavoritesAddItemCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.items.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size();
    }

    /* compiled from: FavoritesAddWordsAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FavoritesAddItemCardBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter;Lcom/lolaspeak/lolaspeak/databinding/FavoritesAddItemCardBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "showPlayButton", "showStopButton", "setViewState", "isAdded", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final FavoritesAddItemCardBinding binding;
        final /* synthetic */ FavoritesAddWordsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FavoritesAddWordsAdapter favoritesAddWordsAdapter, FavoritesAddItemCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = favoritesAddWordsAdapter;
            this.binding = binding;
            binding.bookmarkAnimation.setAnimation("AnimationBookmark.json");
        }

        public final void bind(SentenceToWordsItem item) {
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            FavoritesAddItemCardBinding favoritesAddItemCardBinding = this.binding;
            final FavoritesAddWordsAdapter favoritesAddWordsAdapter = this.this$0;
            if (item.getLemmaBase().length() > 0) {
                favoritesAddItemCardBinding.wordTextView.setText(item.getLemmaBase());
                favoritesAddItemCardBinding.clarificationTextView.setVisibility(0);
                TextView textView = favoritesAddItemCardBinding.clarificationTextView;
                String word = item.getWord();
                if (item.getLemmaType().length() > 0) {
                    str = " - " + item.getLemmaType();
                } else {
                    str = "";
                }
                textView.setText("(" + word + str + ")");
            } else {
                favoritesAddItemCardBinding.wordTextView.setText(item.getWord());
                favoritesAddItemCardBinding.clarificationTextView.setVisibility(8);
            }
            favoritesAddItemCardBinding.buttonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FavoritesAddWordsAdapter.ViewHolder.bind$lambda$0$0(FavoritesAddWordsAdapter.this, view);
                }
            });
            favoritesAddItemCardBinding.buttonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FavoritesAddWordsAdapter.ViewHolder.bind$lambda$0$1(FavoritesAddWordsAdapter.this, view);
                }
            });
            if (favoritesAddWordsAdapter.showTranslation) {
                favoritesAddItemCardBinding.translationTextView.setText(item.getTranslation());
            } else {
                favoritesAddItemCardBinding.translationTextView.setText(item.getDescription());
            }
            showPlayButton();
            setViewState(item.isAdded());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(FavoritesAddWordsAdapter favoritesAddWordsAdapter, View view) {
            favoritesAddWordsAdapter.onPlayClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(FavoritesAddWordsAdapter favoritesAddWordsAdapter, View view) {
            favoritesAddWordsAdapter.onStopClicked.invoke();
        }

        public final void showPlayButton() {
            this.binding.buttonPlay.setVisibility(0);
            this.binding.buttonStop.setVisibility(8);
        }

        public final void showStopButton() {
            this.binding.buttonStop.setVisibility(0);
            this.binding.buttonPlay.setVisibility(8);
        }

        public final void setViewState(boolean isAdded) {
            FavoritesAddItemCardBinding favoritesAddItemCardBinding = this.binding;
            if (isAdded) {
                this.itemView.setBackgroundResource(R.drawable.bg_card_yellow_border);
                favoritesAddItemCardBinding.bookmarkAnimation.setVisibility(0);
                favoritesAddItemCardBinding.bookmarkAnimation.playAnimation();
            } else {
                this.itemView.setBackgroundResource(R.drawable.bg_pronunciation_card);
                favoritesAddItemCardBinding.bookmarkAnimation.setVisibility(8);
                favoritesAddItemCardBinding.bookmarkAnimation.cancelAnimation();
            }
        }
    }
}
