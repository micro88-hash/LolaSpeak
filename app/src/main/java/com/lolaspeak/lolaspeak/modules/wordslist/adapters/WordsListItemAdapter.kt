package com.lolaspeak.lolaspeak.modules.wordslist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsListRecyclerItemBinding;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListItemAdapter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001dB~\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J&\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onPlayClicked", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "onStopClicked", "Lkotlin/Function0;", "onDeleteClicked", "onItemClicked", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "payloads", "", "", "WordListItemViewHolder", "WordsItemDiffCallBack", "IsPlayingPayload", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListItemAdapter extends ListAdapter<WordListItem, RecyclerView.ViewHolder> {
    private final Function1<Integer, Unit> onDeleteClicked;
    private final Function1<WordListItem, Unit> onItemClicked;
    private final Function1<Integer, Unit> onPlayClicked;
    private final Function0<Unit> onStopClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsListItemAdapter(Function1<? super Integer, Unit> onPlayClicked, Function0<Unit> onStopClicked, Function1<? super Integer, Unit> onDeleteClicked, Function1<? super WordListItem, Unit> onItemClicked) {
        super(new WordsItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onPlayClicked, "onPlayClicked");
        Intrinsics.checkNotNullParameter(onStopClicked, "onStopClicked");
        Intrinsics.checkNotNullParameter(onDeleteClicked, "onDeleteClicked");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onPlayClicked = onPlayClicked;
        this.onStopClicked = onStopClicked;
        this.onDeleteClicked = onDeleteClicked;
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsListRecyclerItemBinding inflate = WordsListRecyclerItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new WordListItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) payloads);
        if (lastOrNull instanceof IsPlayingPayload) {
            ((WordListItemViewHolder) holder).bindIsPlaying(((IsPlayingPayload) lastOrNull).isPLaying());
        } else {
            onBindViewHolder(holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordListItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordListItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WordsListItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter$WordListItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsListRecyclerItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsListRecyclerItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "bindIsPlaying", "isPlaying", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class WordListItemViewHolder extends RecyclerView.ViewHolder {
        private final WordsListRecyclerItemBinding binding;
        final /* synthetic */ WordsListItemAdapter this$0;

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$4(View view) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$5(View view) {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordListItemViewHolder(WordsListItemAdapter wordsListItemAdapter, WordsListRecyclerItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsListItemAdapter;
            this.binding = binding;
        }

        public final void bind(final WordListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            WordsListRecyclerItemBinding wordsListRecyclerItemBinding = this.binding;
            final WordsListItemAdapter wordsListItemAdapter = this.this$0;
            wordsListRecyclerItemBinding.itemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$0(WordsListItemAdapter.this, item, view);
                }
            });
            wordsListRecyclerItemBinding.buttonDelete.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$1(WordsListItemAdapter.this, this, view);
                }
            });
            if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES || item.getWordsCollectionKind() == WordsCollectionKind.USER_PACKS) {
                wordsListRecyclerItemBinding.buttonDelete.setVisibility(0);
            } else {
                wordsListRecyclerItemBinding.buttonDelete.setVisibility(8);
            }
            wordsListRecyclerItemBinding.topLineView.setVisibility(item.getShowTopLine() ? 0 : 8);
            wordsListRecyclerItemBinding.textView.setText(item.getText());
            ImageView progressIcon = wordsListRecyclerItemBinding.progressIcon;
            Intrinsics.checkNotNullExpressionValue(progressIcon, "progressIcon");
            progressIcon.setVisibility(0);
            ImageView newIcon = wordsListRecyclerItemBinding.newIcon;
            Intrinsics.checkNotNullExpressionValue(newIcon, "newIcon");
            newIcon.setVisibility(8);
            if (item.isAvailableForPractice()) {
                wordsListRecyclerItemBinding.textView.setTextColor(context.getColor(R.color.text_label01));
                this.itemView.setBackgroundResource(R.color.transparent);
                wordsListRecyclerItemBinding.buttonPlay.setImageResource(R.drawable.ic_sound_glassy);
                wordsListRecyclerItemBinding.buttonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$2(WordsListItemAdapter.this, this, view);
                    }
                });
                wordsListRecyclerItemBinding.buttonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$3(WordsListItemAdapter.this, view);
                    }
                });
                wordsListRecyclerItemBinding.translationView.setText(item.getTranslationsEnabled() ? item.getTranslation() : item.getDescription());
                int trainTotal = item.getTrainTotal() - item.getMistakeTotal();
                if (item.getCompleted()) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.list_icon_selected_32);
                } else if (item.getTrainTotal() == 0) {
                    ImageView progressIcon2 = wordsListRecyclerItemBinding.progressIcon;
                    Intrinsics.checkNotNullExpressionValue(progressIcon2, "progressIcon");
                    progressIcon2.setVisibility(4);
                    ImageView newIcon2 = wordsListRecyclerItemBinding.newIcon;
                    Intrinsics.checkNotNullExpressionValue(newIcon2, "newIcon");
                    newIcon2.setVisibility(0);
                } else if (trainTotal >= 8) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_8_glassy);
                } else if (trainTotal == 7) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_7_glassy);
                } else if (trainTotal == 6) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_6_glassy);
                } else if (trainTotal == 5) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_5_glassy);
                } else if (trainTotal == 4) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_4_glassy);
                } else if (trainTotal == 3) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_3_glassy);
                } else if (trainTotal == 2) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_2_glassy);
                } else if (trainTotal == 1) {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_in_progress_1_glassy);
                } else {
                    wordsListRecyclerItemBinding.progressIcon.setImageResource(R.color.transparent);
                }
            } else {
                wordsListRecyclerItemBinding.textView.setTextColor(context.getColor(R.color.text_label03));
                this.itemView.setBackgroundResource(R.drawable.words_list_disabled_bg);
                wordsListRecyclerItemBinding.buttonPlay.setImageResource(R.drawable.ic_sound_disabled_glassy);
                wordsListRecyclerItemBinding.buttonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$4(view);
                    }
                });
                wordsListRecyclerItemBinding.buttonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter$WordListItemViewHolder$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WordsListItemAdapter.WordListItemViewHolder.bind$lambda$0$5(view);
                    }
                });
                wordsListRecyclerItemBinding.translationView.setText(". . .");
                wordsListRecyclerItemBinding.progressIcon.setImageResource(R.drawable.ic_question_glassy);
            }
            bindIsPlaying(item.isPlaying());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(WordsListItemAdapter wordsListItemAdapter, WordListItem wordListItem, View view) {
            wordsListItemAdapter.onItemClicked.invoke(wordListItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(WordsListItemAdapter wordsListItemAdapter, WordListItemViewHolder wordListItemViewHolder, View view) {
            wordsListItemAdapter.onDeleteClicked.invoke(Integer.valueOf(wordListItemViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(WordsListItemAdapter wordsListItemAdapter, WordListItemViewHolder wordListItemViewHolder, View view) {
            wordsListItemAdapter.onPlayClicked.invoke(Integer.valueOf(wordListItemViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$3(WordsListItemAdapter wordsListItemAdapter, View view) {
            wordsListItemAdapter.onStopClicked.invoke();
        }

        public final void bindIsPlaying(boolean isPlaying) {
            if (isPlaying) {
                this.binding.buttonPlay.setVisibility(8);
                this.binding.buttonStop.setVisibility(0);
            } else {
                this.binding.buttonPlay.setVisibility(0);
                this.binding.buttonStop.setVisibility(8);
            }
        }
    }

    /* compiled from: WordsListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter$WordsItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "getChangePayload", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsItemDiffCallBack extends DiffUtil.ItemCallback<WordListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordListItem oldItem, WordListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordListItem oldItem, WordListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public Object getChangePayload(WordListItem oldItem, WordListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (oldItem.isPlaying() != newItem.isPlaying()) {
                return new IsPlayingPayload(newItem.isPlaying());
            }
            return super.getChangePayload(oldItem, newItem);
        }
    }

    /* compiled from: WordsListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter$IsPlayingPayload;", "", "isPLaying", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class IsPlayingPayload {
        private final boolean isPLaying;

        public static /* synthetic */ IsPlayingPayload copy$default(IsPlayingPayload isPlayingPayload, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = isPlayingPayload.isPLaying;
            }
            return isPlayingPayload.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPLaying() {
            return this.isPLaying;
        }

        public final IsPlayingPayload copy(boolean isPLaying) {
            return new IsPlayingPayload(isPLaying);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsPlayingPayload) && this.isPLaying == ((IsPlayingPayload) other).isPLaying;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isPLaying);
        }

        public String toString() {
            return "IsPlayingPayload(isPLaying=" + this.isPLaying + ")";
        }

        public IsPlayingPayload(boolean z) {
            this.isPLaying = z;
        }

        public final boolean isPLaying() {
            return this.isPLaying;
        }
    }
}
