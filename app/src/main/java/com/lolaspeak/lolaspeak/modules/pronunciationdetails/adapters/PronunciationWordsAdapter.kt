package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.PronunciationWordCardBinding;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationWordsAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0016B?\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\b2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter$ViewHolder;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "onPlayClicked", "Lkotlin/Function0;", "", "onStopClicked", "onAddClicked", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationWordsAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final List<PronunciationDetailsItem> items;
    private final Function0<Unit> onAddClicked;
    private final Function0<Unit> onPlayClicked;
    private final Function0<Unit> onStopClicked;

    public PronunciationWordsAdapter(List<PronunciationDetailsItem> items, Function0<Unit> onPlayClicked, Function0<Unit> onStopClicked, Function0<Unit> onAddClicked) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onPlayClicked, "onPlayClicked");
        Intrinsics.checkNotNullParameter(onStopClicked, "onStopClicked");
        Intrinsics.checkNotNullParameter(onAddClicked, "onAddClicked");
        this.items = items;
        this.onPlayClicked = onPlayClicked;
        this.onStopClicked = onStopClicked;
        this.onAddClicked = onAddClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PronunciationWordCardBinding inflate = PronunciationWordCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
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

    /* compiled from: PronunciationWordsAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PronunciationWordCardBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter;Lcom/lolaspeak/lolaspeak/databinding/PronunciationWordCardBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "applyRecognitionResults", "showPlayButton", "showStopButton", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final PronunciationWordCardBinding binding;
        final /* synthetic */ PronunciationWordsAdapter this$0;

        /* compiled from: PronunciationWordsAdapter.kt */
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
        public ViewHolder(PronunciationWordsAdapter pronunciationWordsAdapter, PronunciationWordCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = pronunciationWordsAdapter;
            this.binding = binding;
        }

        public final void bind(PronunciationDetailsItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            PronunciationWordCardBinding pronunciationWordCardBinding = this.binding;
            final PronunciationWordsAdapter pronunciationWordsAdapter = this.this$0;
            pronunciationWordCardBinding.wordTextView.setText(item.getWord());
            pronunciationWordCardBinding.transcriptionTextView.setText(item.getTranscription());
            applyRecognitionResults(item);
            pronunciationWordCardBinding.wordButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PronunciationWordsAdapter.ViewHolder.bind$lambda$0$0(PronunciationWordsAdapter.this, view);
                }
            });
            pronunciationWordCardBinding.wordButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PronunciationWordsAdapter.ViewHolder.bind$lambda$0$1(PronunciationWordsAdapter.this, view);
                }
            });
            pronunciationWordCardBinding.favoritesButton.setVisibility(item.getAvailableInFavorites() ? 0 : 4);
            pronunciationWordCardBinding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter$ViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PronunciationWordsAdapter.ViewHolder.bind$lambda$0$2(PronunciationWordsAdapter.this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(PronunciationWordsAdapter pronunciationWordsAdapter, View view) {
            pronunciationWordsAdapter.onPlayClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(PronunciationWordsAdapter pronunciationWordsAdapter, View view) {
            pronunciationWordsAdapter.onStopClicked.invoke();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$2(PronunciationWordsAdapter pronunciationWordsAdapter, View view) {
            pronunciationWordsAdapter.onAddClicked.invoke();
        }

        private final void applyRecognitionResults(PronunciationDetailsItem item) {
            int i;
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            int color = ContextCompat.getColor(context, R.color.warnings_green);
            int color2 = ContextCompat.getColor(context, R.color.warnings_yellow);
            int color3 = ContextCompat.getColor(context, R.color.warnings_red);
            int color4 = ContextCompat.getColor(context, R.color.text_label04);
            SpannableString spannableString = new SpannableString(item.getTranscription());
            for (TranscriptionElementItem transcriptionElementItem : item.getTranscriptionElements()) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[transcriptionElementItem.getRecognitionState().ordinal()];
                if (i2 == 1) {
                    i = color;
                } else if (i2 == 2) {
                    i = color2;
                } else if (i2 == 3) {
                    i = color3;
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = color4;
                }
                try {
                    spannableString.setSpan(new ForegroundColorSpan(i), transcriptionElementItem.getStartIndex() - item.getTranscriptionStartIndex(), transcriptionElementItem.getEndIndex() - item.getTranscriptionStartIndex(), 33);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.binding.transcriptionTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }

        public final void showPlayButton() {
            this.binding.wordButtonPlay.setVisibility(0);
            this.binding.wordButtonStop.setVisibility(8);
        }

        public final void showStopButton() {
            this.binding.wordButtonStop.setVisibility(0);
            this.binding.wordButtonPlay.setVisibility(8);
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
