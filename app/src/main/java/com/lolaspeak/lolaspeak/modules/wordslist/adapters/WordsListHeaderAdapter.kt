package com.lolaspeak.lolaspeak.modules.wordslist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerHeaderBinding;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListHeaderAdapter.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B1\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ.\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0019H\u0016J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\u0019H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCloseClicked", "Lkotlin/Function0;", "", "onMenuClicked", "onSortClicked", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "packIcon", "Landroid/widget/ImageView;", "packEmoji", "Landroid/widget/TextView;", "titleTextView", "itemsCountTextView", "sortButton", "menuButton", "Landroid/widget/ImageButton;", "updateData", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packTitle", "", "count", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "HeaderViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListHeaderAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private TextView itemsCountTextView;
    private ImageButton menuButton;
    private final Function0<Unit> onCloseClicked;
    private final Function0<Unit> onMenuClicked;
    private final Function0<Unit> onSortClicked;
    private TextView packEmoji;
    private ImageView packIcon;
    private TextView sortButton;
    private TextView titleTextView;

    /* compiled from: WordsListHeaderAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsCollectionKind.values().length];
            try {
                iArr[WordsCollectionKind.PACKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsCollectionKind.FAVORITES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsCollectionKind.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordsCollectionKind.IN_PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public WordsListHeaderAdapter(Function0<Unit> onCloseClicked, Function0<Unit> onMenuClicked, Function0<Unit> onSortClicked) {
        Intrinsics.checkNotNullParameter(onCloseClicked, "onCloseClicked");
        Intrinsics.checkNotNullParameter(onMenuClicked, "onMenuClicked");
        Intrinsics.checkNotNullParameter(onSortClicked, "onSortClicked");
        this.onCloseClicked = onCloseClicked;
        this.onMenuClicked = onMenuClicked;
        this.onSortClicked = onSortClicked;
    }

    public final void updateData(WordsCollectionKind wordsCollectionKind, String packTitle, String packIcon, String packEmoji, int count) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packIcon, "packIcon");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        TextView textView = this.itemsCountTextView;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            TextView textView2 = this.itemsCountTextView;
            Intrinsics.checkNotNull(textView2);
            textView.setText(textView2.getResources().getQuantityString(R.plurals.common_plural_words, count, Integer.valueOf(count)));
        }
        TextView textView3 = this.sortButton;
        if (textView3 != null) {
            textView3.setVisibility(count > 0 ? 0 : 4);
        }
        ImageButton imageButton = this.menuButton;
        if (imageButton != null) {
            imageButton.setVisibility(wordsCollectionKind == WordsCollectionKind.USER_PACKS ? 0 : 4);
        }
        if (wordsCollectionKind == WordsCollectionKind.USER_PACKS) {
            TextView textView4 = this.packEmoji;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.packEmoji;
            if (textView5 != null) {
                textView5.setText(packEmoji);
            }
        } else {
            TextView textView6 = this.packEmoji;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            TextView textView7 = this.packEmoji;
            if (textView7 != null) {
                textView7.setText("");
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[wordsCollectionKind.ordinal()];
        if (i == 1) {
            ImageView imageView = this.packIcon;
            if (imageView != null) {
                if (packIcon.length() > 0) {
                    imageView.setVisibility(0);
                    DownloadImageTask.execute$default(new DownloadImageTask(imageView), packIcon, null, 2, null);
                } else {
                    imageView.setVisibility(8);
                }
            }
        } else if (i == 2) {
            ImageView imageView2 = this.packIcon;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.packIcon;
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.ic_favorites_glassy);
            }
        } else {
            ImageView imageView4 = this.packIcon;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[wordsCollectionKind.ordinal()];
        if (i2 == 2) {
            TextView textView8 = this.titleTextView;
            if (textView8 != null) {
                textView8.setText(R.string.screen_favorites_title);
                return;
            }
            return;
        }
        if (i2 == 3) {
            TextView textView9 = this.titleTextView;
            if (textView9 != null) {
                textView9.setText(R.string.screen_unspeakable_list_learned_header_title);
                return;
            }
            return;
        }
        if (i2 == 4) {
            TextView textView10 = this.titleTextView;
            if (textView10 != null) {
                textView10.setText(R.string.screen_unspeakable_list_inProgress_header_title);
                return;
            }
            return;
        }
        TextView textView11 = this.titleTextView;
        if (textView11 != null) {
            textView11.setText(packTitle);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsListRecyclerHeaderBinding inflate = WordsListRecyclerHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new HeaderViewHolder(this, inflate);
    }

    /* compiled from: WordsListHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListHeaderAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsListRecyclerHeaderBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListHeaderAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsListRecyclerHeaderBinding;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ WordsListHeaderAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(final WordsListHeaderAdapter wordsListHeaderAdapter, WordsListRecyclerHeaderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsListHeaderAdapter;
            wordsListHeaderAdapter.itemsCountTextView = binding.itemsCountTextView;
            wordsListHeaderAdapter.titleTextView = binding.titleTextView;
            wordsListHeaderAdapter.packIcon = binding.packIcon;
            wordsListHeaderAdapter.packEmoji = binding.packEmoji;
            wordsListHeaderAdapter.sortButton = binding.sortButton;
            wordsListHeaderAdapter.menuButton = binding.menuButton;
            binding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter$HeaderViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$0(WordsListHeaderAdapter.this, view);
                }
            });
            binding.menuButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter$HeaderViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$1(WordsListHeaderAdapter.this, view);
                }
            });
            binding.sortButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter$HeaderViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsListHeaderAdapter.HeaderViewHolder._init_$lambda$2(WordsListHeaderAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(WordsListHeaderAdapter wordsListHeaderAdapter, View view) {
            wordsListHeaderAdapter.onCloseClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(WordsListHeaderAdapter wordsListHeaderAdapter, View view) {
            wordsListHeaderAdapter.onMenuClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$2(WordsListHeaderAdapter wordsListHeaderAdapter, View view) {
            wordsListHeaderAdapter.onSortClicked.invoke();
        }
    }
}
