package com.lolaspeak.lolaspeak.modules.wordspractice.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding;
import com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleChoiceOptionAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "isPairs", "", "allowTwoLinesText", "onOptionSelected", "Lkotlin/Function1;", "", "", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "SingleChoiceOptionViewHolder", "SingleChoiceOptionDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SingleChoiceOptionAdapter extends ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder> {
    private final boolean allowTwoLinesText;
    private final boolean isPairs;
    private final Function1<Integer, Unit> onOptionSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleChoiceOptionAdapter(boolean z, boolean z2, Function1<? super Integer, Unit> onOptionSelected) {
        super(new SingleChoiceOptionDiffCallBack());
        Intrinsics.checkNotNullParameter(onOptionSelected, "onOptionSelected");
        this.isPairs = z;
        this.allowTwoLinesText = z2;
        this.onOptionSelected = onOptionSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        if (this.isPairs) {
            WordsPairsTextOptionBinding inflate = WordsPairsTextOptionBinding.inflate(from, parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new SingleChoiceOptionViewHolder(this, inflate);
        }
        WordsSingleChoiceOptionBinding inflate2 = WordsSingleChoiceOptionBinding.inflate(from, parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
        return new SingleChoiceOptionViewHolder(this, inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SingleChoiceOption item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((SingleChoiceOptionViewHolder) holder).bind(item);
    }

    /* compiled from: SingleChoiceOptionAdapter.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter$SingleChoiceOptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;Landroid/view/View;)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsSingleChoiceOptionBinding;", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsSingleChoiceOptionBinding;)V", "Lcom/lolaspeak/lolaspeak/databinding/WordsPairsTextOptionBinding;", "(Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsPairsTextOptionBinding;)V", "optionText", "Landroid/widget/TextView;", "resultIcon", "normalBackground", "Landroid/graphics/drawable/Drawable;", "selectedBackground", "correctBackground", "incorrectBackground", "currentState", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption$State;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "onOptionClick", "id", "", "bindOptionState", "state", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SingleChoiceOptionViewHolder extends RecyclerView.ViewHolder {
        private final Drawable correctBackground;
        private SingleChoiceOption.State currentState;
        private final Drawable incorrectBackground;
        private final Drawable normalBackground;
        private TextView optionText;
        private View resultIcon;
        private final Drawable selectedBackground;

        /* compiled from: SingleChoiceOptionAdapter.kt */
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
                    iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 5;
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

        private SingleChoiceOptionViewHolder(View view) {
            super(view);
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory3 = BackgroundFactory.INSTANCE;
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.correctBackground = BackgroundFactory.listItemCorrect$default(backgroundFactory3, context3, 0.0f, 0.0f, 6, null);
            BackgroundFactory backgroundFactory4 = BackgroundFactory.INSTANCE;
            Context context4 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            this.incorrectBackground = BackgroundFactory.listItemIncorrect$default(backgroundFactory4, context4, 0.0f, 0.0f, 6, null);
            this.currentState = SingleChoiceOption.State.NORMAL;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public SingleChoiceOptionViewHolder(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter r3, com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                r2.<init>(r0)
                android.widget.TextView r3 = r4.optionText
                java.lang.String r0 = "optionText"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.optionText = r3
                android.view.View r3 = r4.resultIcon
                java.lang.String r4 = "resultIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.resultIcon = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.<init>(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter, com.lolaspeak.lolaspeak.databinding.WordsSingleChoiceOptionBinding):void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public SingleChoiceOptionViewHolder(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter r3, com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding r4) {
            /*
                r2 = this;
                java.lang.String r0 = "binding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
                java.lang.String r1 = "getRoot(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                android.view.View r0 = (android.view.View) r0
                r2.<init>(r0)
                android.widget.TextView r3 = r4.optionText
                java.lang.String r0 = "optionText"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                r2.optionText = r3
                android.view.View r3 = r4.resultIcon
                java.lang.String r4 = "resultIcon"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                r2.resultIcon = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.<init>(com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter, com.lolaspeak.lolaspeak.databinding.WordsPairsTextOptionBinding):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SingleChoiceOptionViewHolder singleChoiceOptionViewHolder, SingleChoiceOption singleChoiceOption, View view) {
            singleChoiceOptionViewHolder.onOptionClick(singleChoiceOption.getId());
        }

        public final void bind(final SingleChoiceOption item) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.SingleChoiceOptionAdapter$SingleChoiceOptionViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.bind$lambda$0(SingleChoiceOptionAdapter.SingleChoiceOptionViewHolder.this, item, view);
                }
            });
            TextView textView = this.optionText;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionText");
                textView = null;
            }
            String word = item.getWord();
            int i2 = 0;
            while (true) {
                if (i2 >= word.length()) {
                    break;
                }
                if (word.charAt(i2) != ' ') {
                    i2++;
                } else if (SingleChoiceOptionAdapter.this.allowTwoLinesText) {
                    i = 2;
                }
            }
            i = 1;
            textView.setMaxLines(i);
            TextView textView3 = this.optionText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionText");
            } else {
                textView2 = textView3;
            }
            textView2.setText(item.getWord());
            bindOptionState(item.getState());
        }

        private final void onOptionClick(int id) {
            if (this.currentState == SingleChoiceOption.State.NORMAL) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
                SingleChoiceOptionAdapter.this.onOptionSelected.invoke(Integer.valueOf(id));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v13, types: [android.view.View] */
        /* JADX WARN: Type inference failed for: r7v21, types: [android.view.View] */
        public final void bindOptionState(SingleChoiceOption.State state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.currentState = state;
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            TextView textView = this.optionText;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionText");
                textView = null;
            }
            textView.setTextColor(context.getColor(R.color.text_label01));
            View view = this.resultIcon;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resultIcon");
                view = null;
            }
            view.setAlpha(0.0f);
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    this.itemView.setBackground(this.normalBackground);
                    return;
                case 2:
                case 3:
                    this.itemView.setBackground(this.selectedBackground);
                    return;
                case 4:
                case 5:
                    TextView textView3 = this.optionText;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionText");
                    } else {
                        textView2 = textView3;
                    }
                    textView2.setTextColor(context.getColor(R.color.warnings_green));
                    this.itemView.setBackground(this.correctBackground);
                    return;
                case 6:
                    TextView textView4 = this.optionText;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionText");
                        textView4 = null;
                    }
                    textView4.setTextColor(context.getColor(R.color.warnings_red));
                    View view2 = this.resultIcon;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultIcon");
                        view2 = null;
                    }
                    view2.setBackgroundResource(R.drawable.ic_cross_in_red_circle_20);
                    View r7 = this.resultIcon;
                    if (r7 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultIcon");
                    } else {
                        textView2 = r7;
                    }
                    textView2.setAlpha(1.0f);
                    this.itemView.setBackground(this.incorrectBackground);
                    return;
                case 7:
                    TextView textView5 = this.optionText;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("optionText");
                        textView5 = null;
                    }
                    textView5.setTextColor(context.getColor(R.color.warnings_green));
                    View view3 = this.resultIcon;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultIcon");
                        view3 = null;
                    }
                    view3.setBackgroundResource(R.drawable.ic_tick_in_green_circle_20);
                    View r72 = this.resultIcon;
                    if (r72 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("resultIcon");
                    } else {
                        textView2 = r72;
                    }
                    textView2.setAlpha(1.0f);
                    this.itemView.setBackground(this.correctBackground);
                    return;
                case 8:
                case 9:
                    this.itemView.setBackground(this.normalBackground);
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* compiled from: SingleChoiceOptionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/SingleChoiceOptionAdapter$SingleChoiceOptionDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/SingleChoiceOption;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 5;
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
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 5;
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
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 5;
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
            iArr[SingleChoiceOption.State.SELECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_TEXT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[SingleChoiceOption.State.SELECTED_CORRECT_WAVE.ordinal()] = 5;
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
