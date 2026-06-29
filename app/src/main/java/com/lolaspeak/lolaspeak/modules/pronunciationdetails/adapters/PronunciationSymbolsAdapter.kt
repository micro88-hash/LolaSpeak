package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PronunciationSymbolItemBinding;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationSymbolsAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationSymbolsAdapter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B*\u0012!\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u0010\u001a\u00060\u0011R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0018\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0016J \u0010\u0018\u001a\u00020\t2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fH\u0007R)\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationSymbolsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "position", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "data", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "Lkotlin/collections/ArrayList;", "onCreateViewHolder", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationSymbolsAdapter$SymbolViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "holder", "setData", "SymbolViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationSymbolsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final ArrayList<TranscriptionElementItem> data;
    private final Function1<Integer, Unit> onItemClicked;

    /* JADX WARN: Multi-variable type inference failed */
    public PronunciationSymbolsAdapter(Function1<? super Integer, Unit> onItemClicked) {
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
        this.data = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PronunciationSymbolItemBinding inflate = PronunciationSymbolItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SymbolViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TranscriptionElementItem transcriptionElementItem = this.data.get(position);
        Intrinsics.checkNotNullExpressionValue(transcriptionElementItem, "get(...)");
        ((SymbolViewHolder) holder).bind(transcriptionElementItem);
    }

    public final void setData(ArrayList<TranscriptionElementItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        notifyDataSetChanged();
    }

    /* compiled from: PronunciationSymbolsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationSymbolsAdapter$SymbolViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PronunciationSymbolItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationSymbolsAdapter;Lcom/lolaspeak/lolaspeak/databinding/PronunciationSymbolItemBinding;)V", "bind", "", "transcriptionElementItem", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SymbolViewHolder extends RecyclerView.ViewHolder {
        private final PronunciationSymbolItemBinding binding;
        final /* synthetic */ PronunciationSymbolsAdapter this$0;

        /* compiled from: PronunciationSymbolsAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TranscriptionElementItem.RecognitionState.values().length];
                try {
                    iArr[TranscriptionElementItem.RecognitionState.CORRECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TranscriptionElementItem.RecognitionState.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TranscriptionElementItem.RecognitionState.INCORRECT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TranscriptionElementItem.RecognitionState.NONE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SymbolViewHolder(PronunciationSymbolsAdapter pronunciationSymbolsAdapter, PronunciationSymbolItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = pronunciationSymbolsAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(PronunciationSymbolsAdapter pronunciationSymbolsAdapter, SymbolViewHolder symbolViewHolder, View view) {
            pronunciationSymbolsAdapter.onItemClicked.invoke(Integer.valueOf(symbolViewHolder.getBindingAdapterPosition()));
        }

        public final void bind(TranscriptionElementItem transcriptionElementItem) {
            int i;
            Intrinsics.checkNotNullParameter(transcriptionElementItem, "transcriptionElementItem");
            View view = this.itemView;
            final PronunciationSymbolsAdapter pronunciationSymbolsAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationSymbolsAdapter$SymbolViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PronunciationSymbolsAdapter.SymbolViewHolder.bind$lambda$0(PronunciationSymbolsAdapter.this, this, view2);
                }
            });
            this.binding.symbolTextView.setText(transcriptionElementItem.getSymb());
            TextView textView = this.binding.symbolTextView;
            Context context = this.itemView.getContext();
            int i2 = WhenMappings.$EnumSwitchMapping$0[transcriptionElementItem.getRecognitionState().ordinal()];
            if (i2 == 1) {
                i = R.color.warnings_green;
            } else if (i2 == 2) {
                i = R.color.warnings_yellow;
            } else if (i2 == 3) {
                i = R.color.warnings_red;
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.color.text_label04;
            }
            textView.setTextColor(ContextCompat.getColor(context, i));
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[TranscriptionElementItem.RecognitionState.values().length];
        try {
            iArr[TranscriptionElementItem.RecognitionState.CORRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.INCORRECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[TranscriptionElementItem.RecognitionState.values().length];
        try {
            iArr[TranscriptionElementItem.RecognitionState.CORRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.INCORRECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TranscriptionElementItem.RecognitionState.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
