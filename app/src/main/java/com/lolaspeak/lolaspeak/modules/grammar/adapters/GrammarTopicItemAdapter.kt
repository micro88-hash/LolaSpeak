package com.lolaspeak.lolaspeak.modules.grammar.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.RecyclerViewGridSpacingDecoration;
import com.lolaspeak.lolaspeak.databinding.GrammarTopicItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTopicItemAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aBb\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarTopicItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onTopicSelected", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "topicIndex", "", "onExerciseSelected", "Lkotlin/Function2;", "topic", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExercise;", "exercise", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "GrammarTopicItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTopicItemAdapter extends ListAdapter<GrammarTopic, RecyclerView.ViewHolder> {
    private final Function2<GrammarTopic, GrammarExercise, Unit> onExerciseSelected;
    private final Function1<Integer, Unit> onTopicSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GrammarTopicItemAdapter(Function1<? super Integer, Unit> onTopicSelected, Function2<? super GrammarTopic, ? super GrammarExercise, Unit> onExerciseSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onTopicSelected, "onTopicSelected");
        Intrinsics.checkNotNullParameter(onExerciseSelected, "onExerciseSelected");
        this.onTopicSelected = onTopicSelected;
        this.onExerciseSelected = onExerciseSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GrammarTopicItemBinding inflate = GrammarTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GrammarTopicItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GrammarTopic item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((GrammarTopicItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GrammarTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarTopicItemAdapter$GrammarTopicItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GrammarTopicItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarTopicItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GrammarTopicItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class GrammarTopicItemViewHolder extends RecyclerView.ViewHolder {
        private final GrammarTopicItemBinding binding;
        final /* synthetic */ GrammarTopicItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GrammarTopicItemViewHolder(GrammarTopicItemAdapter grammarTopicItemAdapter, GrammarTopicItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = grammarTopicItemAdapter;
            this.binding = binding;
            Context context = this.itemView.getContext();
            if (context != null) {
                int dip2px = UIHelper.dip2px(context, 16.0f);
                binding.exercisesRecyclerView.setLayoutManager(new GridLayoutManager(context, 2, 1, false));
                binding.exercisesRecyclerView.addItemDecoration(new RecyclerViewGridSpacingDecoration(2, 0, dip2px));
                this.itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
            }
        }

        public final void bind(final GrammarTopic item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final GrammarTopicItemAdapter grammarTopicItemAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter$GrammarTopicItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GrammarTopicItemAdapter.GrammarTopicItemViewHolder.bind$lambda$0(GrammarTopicItemAdapter.this, this, view2);
                }
            });
            Iterator<GrammarExercise> it = item.getExercises().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().getState() == GrammarExerciseState.CURRENT) {
                    break;
                } else {
                    i++;
                }
            }
            final GrammarTopicItemAdapter grammarTopicItemAdapter2 = this.this$0;
            GrammarExerciseItemAdapter grammarExerciseItemAdapter = new GrammarExerciseItemAdapter(i, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammar.adapters.GrammarTopicItemAdapter$GrammarTopicItemViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$2;
                    bind$lambda$2 = GrammarTopicItemAdapter.GrammarTopicItemViewHolder.bind$lambda$2(GrammarTopicItemAdapter.this, item, (GrammarExercise) obj);
                    return bind$lambda$2;
                }
            });
            GrammarTopicItemBinding grammarTopicItemBinding = this.binding;
            grammarTopicItemBinding.topicDescriptionCollapsed.setText(item.getName());
            grammarTopicItemBinding.topicDescriptionExpanded.setText(item.getName());
            if (item.getAvailable()) {
                grammarTopicItemBinding.lockIcon.setVisibility(8);
                grammarTopicItemBinding.topicDescriptionCollapsed.setAlpha(1.0f);
                grammarTopicItemBinding.topicProgress.setVisibility(0);
                grammarTopicItemBinding.topicTick.setVisibility(0);
                grammarTopicItemBinding.topicProgress.setDashCount(item.getTotal());
                grammarTopicItemBinding.topicProgress.setProgress(item.getCompleted());
                grammarTopicItemBinding.topicTick.setImageResource(item.getCompleted() >= item.getTotal() ? R.drawable.grammar_tick_yellow : R.drawable.grammar_tick_grey);
            } else {
                grammarTopicItemBinding.lockIcon.setVisibility(0);
                grammarTopicItemBinding.topicDescriptionCollapsed.setAlpha(0.3f);
                grammarTopicItemBinding.topicProgress.setVisibility(8);
                grammarTopicItemBinding.topicTick.setVisibility(8);
            }
            grammarTopicItemBinding.exercisesRecyclerView.setAdapter(grammarExerciseItemAdapter);
            RecyclerView exercisesRecyclerView = grammarTopicItemBinding.exercisesRecyclerView;
            Intrinsics.checkNotNullExpressionValue(exercisesRecyclerView, "exercisesRecyclerView");
            exercisesRecyclerView.setVisibility(item.isExpanded() ? 0 : 8);
            if (item.isExpanded()) {
                TextView topicDescriptionCollapsed = grammarTopicItemBinding.topicDescriptionCollapsed;
                Intrinsics.checkNotNullExpressionValue(topicDescriptionCollapsed, "topicDescriptionCollapsed");
                topicDescriptionCollapsed.setVisibility(8);
                TextView topicDescriptionExpanded = grammarTopicItemBinding.topicDescriptionExpanded;
                Intrinsics.checkNotNullExpressionValue(topicDescriptionExpanded, "topicDescriptionExpanded");
                topicDescriptionExpanded.setVisibility(0);
                grammarExerciseItemAdapter.submitList(item.getExercises());
                return;
            }
            TextView topicDescriptionCollapsed2 = grammarTopicItemBinding.topicDescriptionCollapsed;
            Intrinsics.checkNotNullExpressionValue(topicDescriptionCollapsed2, "topicDescriptionCollapsed");
            topicDescriptionCollapsed2.setVisibility(0);
            TextView topicDescriptionExpanded2 = grammarTopicItemBinding.topicDescriptionExpanded;
            Intrinsics.checkNotNullExpressionValue(topicDescriptionExpanded2, "topicDescriptionExpanded");
            topicDescriptionExpanded2.setVisibility(8);
            grammarExerciseItemAdapter.submitList(CollectionsKt.emptyList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(GrammarTopicItemAdapter grammarTopicItemAdapter, GrammarTopicItemViewHolder grammarTopicItemViewHolder, View view) {
            grammarTopicItemAdapter.onTopicSelected.invoke(Integer.valueOf(grammarTopicItemViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$2(GrammarTopicItemAdapter grammarTopicItemAdapter, GrammarTopic grammarTopic, GrammarExercise it) {
            Intrinsics.checkNotNullParameter(it, "it");
            grammarTopicItemAdapter.onExerciseSelected.invoke(grammarTopic, it);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GrammarTopicItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammar/adapters/GrammarTopicItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/grammar/model/GrammarTopic;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GrammarTopic> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GrammarTopic oldItem, GrammarTopic newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GrammarTopic oldItem, GrammarTopic newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
