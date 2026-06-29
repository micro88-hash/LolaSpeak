package com.lolaspeak.lolaspeak.modules.wordspractice.adapters;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPairsAudioOptionBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleChoiceAudioAdapter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B#\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceAudioAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "allowTwoLinesText", "", "onOptionSelected", "Lkotlin/Function1;", "", "", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "SingleChoiceOptionViewHolder", "SingleChoiceOptionDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SingleChoiceAudioAdapter extends ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> {
    private final boolean allowTwoLinesText;
    private final Function1<Integer, Unit> onOptionSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleChoiceAudioAdapter(boolean z, Function1<? super Integer, Unit> onOptionSelected) {
        super(new SingleChoiceOptionDiffCallBack());
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.allowTwoLinesText = z;
        this.onOptionSelected = onOptionSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsPairsAudioOptionBinding inflate = WordsPairsAudioOptionBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new SingleChoiceOptionViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SingleChoiceOption item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((SingleChoiceOptionViewHolder) holder).bind(item);
    }

    /* compiled from: SingleChoiceAudioAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\rH\u0002J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceAudioAdapter$SingleChoiceOptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsPairsAudioOptionBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceAudioAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsPairsAudioOptionBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "correctBackground", "incorrectBackground", "waveImageList", "", "", "currentState", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "onOptionClick", "id", "bindOptionState", "state", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SingleChoiceOptionViewHolder extends RecyclerView.ViewHolder {
        private final WordsPairsAudioOptionBinding binding;
        private final Drawable correctBackground;
        private SingleChoiceOption.State currentState;
        private final Drawable incorrectBackground;
        private final Drawable normalBackground;
        private final Drawable selectedBackground;
        final /* synthetic */ SingleChoiceAudioAdapter this$0;
        private final List<Integer> waveImageList;

        /* compiled from: SingleChoiceAudioAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SingleChoiceOption.State.values().length];
                try {
                    iArr[SingleChoiceOption.State.NORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_INCORRECT.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[SingleChoiceOption.State.CORRECT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[SingleChoiceOption.State.DISABLED_TEXT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[SingleChoiceOption.State.DISABLED_WAVE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SingleChoiceOptionViewHolder(SingleChoiceAudioAdapter singleChoiceAudioAdapter, WordsPairsAudioOptionBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = singleChoiceAudioAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory3 = BackgroundFactory.INSTANCE;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.correctBackground = BackgroundFactory.listItemCorrect$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory4 = BackgroundFactory.INSTANCE;
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.incorrectBackground = BackgroundFactory.listItemIncorrect$default(backgroundFactory4, context4, 0.0f, 0.0f, 6, null);
            this.waveImageList = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.audio_wave_short_1), Integer.valueOf(R.drawable.audio_wave_short_2), Integer.valueOf(R.drawable.audio_wave_short_3), Integer.valueOf(R.drawable.audio_wave_short_4), Integer.valueOf(R.drawable.audio_wave_short_5)});
            this.currentState = SingleChoiceOption.State.NORMAL;
            binding.waveAnimation.setAnimation("audio_wave_medium.json");
            binding.waveAnimation.setRepeatMode(1);
            binding.waveAnimation.setRepeatCount(-1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SingleChoiceOptionViewHolder singleChoiceOptionViewHolder, SingleChoiceOption singleChoiceOption, View view) {
            singleChoiceOptionViewHolder.onOptionClick(singleChoiceOption.getId());
        }

        public final void bind(final SingleChoiceOption item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter$SingleChoiceOptionViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.bind$lambda$0(SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.this, item, view);
                }
            });
            TextView textView = this.binding.optionText;
            String word = item.getWord();
            int i2 = 0;
            while (true) {
                if (i2 >= word.length()) {
                    break;
                }
                if (word.charAt(i2) != ' ') {
                    i2++;
                } else if (this.this$0.allowTwoLinesText) {
                    i = 2;
                }
            }
            i = 1;
            textView.setMaxLines(i);
            this.binding.optionText.setText(item.getWord());
            this.binding.waveImage.setImageResource(this.waveImageList.get(item.getPosition() % this.waveImageList.size()).intValue());
            bindOptionState(item.getState());
        }

        private final void onOptionClick(int id) {
            if (this.currentState == SingleChoiceOption.State.NORMAL || this.currentState == SingleChoiceOption.State.SELECTED) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
                this.this$0.onOptionSelected.invoke(Integer.valueOf(id));
            }
        }

        public final void bindOptionState(SingleChoiceOption.State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.currentState = state;
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            final WordsPairsAudioOptionBinding wordsPairsAudioOptionBinding = this.binding;
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    this.itemView.setBackground(this.normalBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN);
                    return;
                case 2:
                    this.itemView.setBackground(this.selectedBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceAudioAdapter$SingleChoiceOptionViewHolder$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            SingleChoiceAudioAdapter.SingleChoiceOptionViewHolder.bindOptionState$lambda$0$0(WordsPairsAudioOptionBinding.this);
                        }
                    }, 100L);
                    return;
                case 3:
                    this.itemView.setBackground(this.selectedBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN);
                    return;
                case 4:
                    this.itemView.setBackground(this.correctBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.warnings_green), PorterDuff.Mode.SRC_IN);
                    return;
                case 5:
                    this.itemView.setBackground(this.correctBackground);
                    wordsPairsAudioOptionBinding.optionText.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.optionText.setTextColor(context.getColor(R.color.warnings_green));
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f);
                    return;
                case 6:
                    this.itemView.setBackground(this.incorrectBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.warnings_red), PorterDuff.Mode.SRC_IN);
                    return;
                case 7:
                    this.itemView.setBackground(this.correctBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f);
                    return;
                case 8:
                    this.itemView.setBackground(this.normalBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f);
                    return;
                case 9:
                    this.itemView.setBackground(this.normalBackground);
                    wordsPairsAudioOptionBinding.waveAnimation.setAlpha(0.0f);
                    wordsPairsAudioOptionBinding.waveAnimation.pauseAnimation();
                    wordsPairsAudioOptionBinding.waveImage.setAlpha(1.0f);
                    wordsPairsAudioOptionBinding.waveImage.setColorFilter(ContextCompat.getColor(context, R.color.text_label03), PorterDuff.Mode.SRC_IN);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindOptionState$lambda$0$0(WordsPairsAudioOptionBinding wordsPairsAudioOptionBinding) {
            wordsPairsAudioOptionBinding.waveAnimation.setAlpha(1.0f);
            wordsPairsAudioOptionBinding.waveAnimation.setProgress(0.0f);
            wordsPairsAudioOptionBinding.waveAnimation.playAnimation();
            wordsPairsAudioOptionBinding.waveImage.setAlpha(0.0f);
        }
    }

    /* compiled from: SingleChoiceAudioAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceAudioAdapter$SingleChoiceOptionDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SingleChoiceOptionDiffCallBack extends DiffUtil.ItemCallback<SingleChoiceOption> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(SingleChoiceOption oldItem, SingleChoiceOption newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(SingleChoiceOption oldItem, SingleChoiceOption newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[SingleChoiceOption.State.values().length];
        try {
            iArr[SingleChoiceOption.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_INCORRECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SingleChoiceOption.State.CORRECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_TEXT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_WAVE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[SingleChoiceOption.State.values().length];
        try {
            iArr[SingleChoiceOption.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_INCORRECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SingleChoiceOption.State.CORRECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_TEXT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_WAVE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[SingleChoiceOption.State.values().length];
        try {
            iArr[SingleChoiceOption.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_INCORRECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SingleChoiceOption.State.CORRECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_TEXT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_WAVE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[SingleChoiceOption.State.values().length];
        try {
            iArr[SingleChoiceOption.State.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_INCORRECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[SingleChoiceOption.State.CORRECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_TEXT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[SingleChoiceOption.State.DISABLED_WAVE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
