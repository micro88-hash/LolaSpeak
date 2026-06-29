package com.lolaspeak.lolaspeak.modules.wordspractice.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.WordsBlanksPracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsPairsPracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsPuzzlePracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoicePracticeItemBinding;
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.BlanksItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PairsItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.PuzzleItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SingleChoiceItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeItemsAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003#$%Bg\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\u0018\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0003H\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onCheck", "Lkotlin/Function0;", "", "onWordAudio", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordAudioItem;", "onRecognitionStart", "onRecognitionStop", "onExtraRecognitionNeeded", "", "onCantSpeak", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getOnCheck", "()Lkotlin/jvm/functions/Function0;", "getOnWordAudio", "()Lkotlin/jvm/functions/Function1;", "getOnRecognitionStart", "getOnRecognitionStop", "getOnExtraRecognitionNeeded", "getOnCantSpeak", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemViewType", "position", "onBindViewHolder", "holder", "onViewRecycled", "WordsPracticeItemsViewHolder", "WordsPracticeItemDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeItemsAdapter extends ListAdapter<WordsPracticeItem, RecyclerView.ViewHolder> {
    private static final int ITEM_TYPE_BLANKS = 3;
    private static final int ITEM_TYPE_PAIRS = 2;
    private static final int ITEM_TYPE_PUZZLE = 1;
    private static final int ITEM_TYPE_SINGLE_CHOICE = 0;
    private static final int ITEM_TYPE_SPEAK = 4;
    private final Function0<Unit> onCantSpeak;
    private final Function0<Unit> onCheck;
    private final Function1<String, Unit> onExtraRecognitionNeeded;
    private final Function0<Unit> onRecognitionStart;
    private final Function0<Unit> onRecognitionStop;
    private final Function1<WordAudioItem, Unit> onWordAudio;

    /* compiled from: WordsPracticeItemsAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsPracticeItemKind.values().length];
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_SINGLE_CHOICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_SINGLE_CHOICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_PUZZLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_PUZZLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_PAIRS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WordsPracticeItemKind.LISTEN_PAIRS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WordsPracticeItemKind.TRANSLATE_SPEAK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WordsPracticeItemKind.READ_SPEAK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WordsPracticeItemKind.FILL_IN_BLANKS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Function0<Unit> getOnCheck() {
        return this.onCheck;
    }

    public final Function1<WordAudioItem, Unit> getOnWordAudio() {
        return this.onWordAudio;
    }

    public final Function0<Unit> getOnRecognitionStart() {
        return this.onRecognitionStart;
    }

    public final Function0<Unit> getOnRecognitionStop() {
        return this.onRecognitionStop;
    }

    public final Function1<String, Unit> getOnExtraRecognitionNeeded() {
        return this.onExtraRecognitionNeeded;
    }

    public final Function0<Unit> getOnCantSpeak() {
        return this.onCantSpeak;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsPracticeItemsAdapter(Function0<Unit> onCheck, Function1<? super WordAudioItem, Unit> onWordAudio, Function0<Unit> onRecognitionStart, Function0<Unit> onRecognitionStop, Function1<? super String, Unit> onExtraRecognitionNeeded, Function0<Unit> onCantSpeak) {
        super(new WordsPracticeItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onCheck, "onCheck");
        Intrinsics.checkNotNullParameter(onWordAudio, "onWordAudio");
        Intrinsics.checkNotNullParameter(onRecognitionStart, "onRecognitionStart");
        Intrinsics.checkNotNullParameter(onRecognitionStop, "onRecognitionStop");
        Intrinsics.checkNotNullParameter(onExtraRecognitionNeeded, "onExtraRecognitionNeeded");
        Intrinsics.checkNotNullParameter(onCantSpeak, "onCantSpeak");
        this.onCheck = onCheck;
        this.onWordAudio = onWordAudio;
        this.onRecognitionStart = onRecognitionStart;
        this.onRecognitionStop = onRecognitionStop;
        this.onExtraRecognitionNeeded = onExtraRecognitionNeeded;
        this.onCantSpeak = onCantSpeak;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (viewType == 1) {
            WordsPuzzlePracticeItemBinding inflate = WordsPuzzlePracticeItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PuzzleItemViewHolder(inflate, this);
        }
        if (viewType == 2) {
            WordsPairsPracticeItemBinding inflate2 = WordsPairsPracticeItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new PairsItemViewHolder(inflate2, this);
        }
        if (viewType == 3) {
            WordsBlanksPracticeItemBinding inflate3 = WordsBlanksPracticeItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
            return new BlanksItemViewHolder(inflate3, this);
        }
        if (viewType == 4) {
            WordsSpeakPracticeItemBinding inflate4 = WordsSpeakPracticeItemBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
            return new SpeakItemViewHolder(inflate4, this);
        }
        WordsSingleChoicePracticeItemBinding inflate5 = WordsSingleChoicePracticeItemBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
        return new SingleChoiceItemViewHolder(inflate5, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentList().get(position).getKind().ordinal()]) {
            case 1:
            case 2:
                return 0;
            case 3:
            case 4:
                return 1;
            case 5:
            case 6:
                return 2;
            case 7:
            case 8:
                return 4;
            case 9:
                return 3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        WordsPracticeItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((WordsPracticeItemsViewHolder) holder).bind(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        ((WordsPracticeItemsViewHolder) holder).releaseResources();
    }

    /* compiled from: WordsPracticeItemsAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H&J\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\b\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "getItem", "()Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "setItem", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;)V", "bind", "", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "releaseResources", "playAudio", "stopAudio", "onWordAudioDone", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class WordsPracticeItemsViewHolder extends RecyclerView.ViewHolder {
        private WordsPracticeItem item;

        public abstract void bind(WordsPracticeItem item);

        public abstract WordsPracticeItemResult check();

        public void onWordAudioDone() {
        }

        public void playAudio() {
        }

        public void releaseResources() {
        }

        public void stopAudio() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WordsPracticeItemsViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        protected final WordsPracticeItem getItem() {
            return this.item;
        }

        protected final void setItem(WordsPracticeItem wordsPracticeItem) {
            this.item = wordsPracticeItem;
        }
    }

    /* compiled from: WordsPracticeItemsAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsPracticeItemDiffCallBack extends DiffUtil.ItemCallback<WordsPracticeItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(WordsPracticeItem oldItem, WordsPracticeItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getData().getCorrectId() == newItem.getData().getCorrectId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(WordsPracticeItem oldItem, WordsPracticeItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
