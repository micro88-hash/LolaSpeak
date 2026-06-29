package com.lolaspeak.lolaspeak.modules.grammar.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.GrammarExerciseItemBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarExerciseItemAdapter;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GrammarExerciseItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B2\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarExerciseItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "currentItemIndex", "", "onItemSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "GrammarExerciseItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarExerciseItemAdapter extends ListAdapter<GrammarExercise, RecyclerView.ViewHolder> {
    private final int currentItemIndex;
    private final Function1<GrammarExercise, Unit> onItemSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrammarExerciseItemAdapter(int i, Function1<? super GrammarExercise, Unit> onItemSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        this.currentItemIndex = i;
        this.onItemSelected = onItemSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarExerciseItemBinding inflate = GrammarExerciseItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarExerciseItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarExercise item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((GrammarExerciseItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarExerciseItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarExerciseItemAdapter$GrammarExerciseItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarExerciseItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarExerciseItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarExerciseItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class GrammarExerciseItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarExerciseItemBinding binding;
        final /* synthetic */ GrammarExerciseItemAdapter this$0;

        /* compiled from: GrammarExerciseItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GrammarExerciseType.values().length];
                try {
                    iArr[GrammarExerciseType.THEORY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GrammarExerciseType.TOPIC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GrammarExerciseType.SPEAKING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarExerciseItemViewHolder(GrammarExerciseItemAdapter grammarExerciseItemAdapter, GrammarExerciseItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarExerciseItemAdapter;
            this.binding = binding;
        }

        public final void bind(final GrammarExercise item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            GrammarExerciseItemBinding grammarExerciseItemBinding = this.binding;
            final GrammarExerciseItemAdapter grammarExerciseItemAdapter = this.this$0;
            grammarExerciseItemBinding.contentContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarExerciseItemAdapter$GrammarExerciseItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GrammarExerciseItemAdapter.GrammarExerciseItemViewHolder.bind$lambda$0$0(GrammarExerciseItemAdapter.this, item, view);
                }
            });
            float f = 0.0f;
            if (getBindingAdapterPosition() % 2 == 0 && getBindingAdapterPosition() != grammarExerciseItemAdapter.getItemCount() - 1) {
                if (getBindingAdapterPosition() != 0) {
                    if (getBindingAdapterPosition() + 1 == grammarExerciseItemAdapter.currentItemIndex) {
                        f = 144.0f;
                    }
                    f = 96.0f;
                } else {
                    if (item.getState() == GrammarExerciseState.CURRENT) {
                        f = 48.0f;
                    }
                    f = 96.0f;
                }
            }
            ConstraintLayout contentContainer = grammarExerciseItemBinding.contentContainer;
            Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
            ConstraintLayout constraintLayout = contentContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = UIHelper.dip2px(context, f);
            constraintLayout.setLayoutParams(marginLayoutParams);
            View firstCurrentLink = grammarExerciseItemBinding.firstCurrentLink;
            Intrinsics.checkNotNullExpressionValue(firstCurrentLink, "firstCurrentLink");
            firstCurrentLink.setVisibility(8);
            View oddBottomLink = grammarExerciseItemBinding.oddBottomLink;
            Intrinsics.checkNotNullExpressionValue(oddBottomLink, "oddBottomLink");
            oddBottomLink.setVisibility(8);
            View evenBottomLink = grammarExerciseItemBinding.evenBottomLink;
            Intrinsics.checkNotNullExpressionValue(evenBottomLink, "evenBottomLink");
            evenBottomLink.setVisibility(8);
            if (grammarExerciseItemAdapter.getItemCount() > 1) {
                if (getBindingAdapterPosition() == 0 && item.getState() == GrammarExerciseState.CURRENT) {
                    float width = (ContextExtKt.getFullScreenSize(context).getWidth() - UIHelper.dip2px(context, 96.0f)) / 2.0f;
                    View firstCurrentLink2 = grammarExerciseItemBinding.firstCurrentLink;
                    Intrinsics.checkNotNullExpressionValue(firstCurrentLink2, "firstCurrentLink");
                    firstCurrentLink2.setVisibility(0);
                    View firstCurrentLink3 = grammarExerciseItemBinding.firstCurrentLink;
                    Intrinsics.checkNotNullExpressionValue(firstCurrentLink3, "firstCurrentLink");
                    ViewGroup.LayoutParams layoutParams2 = firstCurrentLink3.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = -MathKt.roundToInt(width);
                    firstCurrentLink3.setLayoutParams(marginLayoutParams2);
                } else if (getBindingAdapterPosition() % 2 == 0) {
                    View evenBottomLink2 = grammarExerciseItemBinding.evenBottomLink;
                    Intrinsics.checkNotNullExpressionValue(evenBottomLink2, "evenBottomLink");
                    evenBottomLink2.setVisibility(0);
                } else {
                    View oddBottomLink2 = grammarExerciseItemBinding.oddBottomLink;
                    Intrinsics.checkNotNullExpressionValue(oddBottomLink2, "oddBottomLink");
                    oddBottomLink2.setVisibility(0);
                }
            }
            int i = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()];
            if (i == 1) {
                grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_theory);
                grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_theory_cover);
                grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_theory);
                grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_theory));
            } else if (i == 2) {
                grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_exercises);
                grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_exercises_cover);
                grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_exercises);
                grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_exercises));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                grammarExerciseItemBinding.itemTitleText.setText(R.string.grammar_kind_speaking);
                grammarExerciseItemBinding.imageCover.setImageResource(R.drawable.grammar_task_speaking_cover);
                grammarExerciseItemBinding.itemGlowView.setImageResource(R.drawable.grammar_glow_speaking);
                grammarExerciseItemBinding.borderView.setBorderDrawable(AppCompatResources.getDrawable(context, R.drawable.gradient_border_grammar_task_speaking));
            }
            View completedIcon = grammarExerciseItemBinding.completedIcon;
            Intrinsics.checkNotNullExpressionValue(completedIcon, "completedIcon");
            completedIcon.setVisibility(item.getState() == GrammarExerciseState.COMPLETED ? 0 : 8);
            if (item.getState() == GrammarExerciseState.CURRENT) {
                grammarExerciseItemBinding.startText.setBackground(BackgroundFactory.INSTANCE.primaryButton(context, 12.0f, 1.0f));
                TextView startText = grammarExerciseItemBinding.startText;
                Intrinsics.checkNotNullExpressionValue(startText, "startText");
                startText.setVisibility(0);
                return;
            }
            TextView startText2 = grammarExerciseItemBinding.startText;
            Intrinsics.checkNotNullExpressionValue(startText2, "startText");
            startText2.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(GrammarExerciseItemAdapter grammarExerciseItemAdapter, GrammarExercise grammarExercise, View view) {
            grammarExerciseItemAdapter.onItemSelected.invoke(grammarExercise);
        }
    }

    /* compiled from: GrammarExerciseItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarExerciseItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarExercise> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarExercise oldItem, GrammarExercise newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarExercise oldItem, GrammarExercise newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarExerciseType.values().length];
        try {
            iArr[GrammarExerciseType.THEORY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarExerciseType.TOPIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GrammarExerciseType.SPEAKING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[GrammarExerciseType.values().length];
        try {
            iArr[GrammarExerciseType.THEORY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[GrammarExerciseType.TOPIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[GrammarExerciseType.SPEAKING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
