package com.lolaspeak.lolaspeak.modules.freespeaking.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramSectionItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramSection;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgramSectionAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0019\u001aBb\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramSectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onSectionSelected", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "onItemSelected", "Lkotlin/Function2;", "section", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "FreeSpeakingProgramSectionViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingProgramSectionAdapter extends ListAdapter<FreeSpeakingProgramSection, RecyclerView.ViewHolder> {
    private final Function2<FreeSpeakingProgramSection, FreeSpeakingProgramItem, Unit> onItemSelected;
    private final Function1<Integer, Unit> onSectionSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FreeSpeakingProgramSectionAdapter(Function1<? super Integer, Unit> onSectionSelected, Function2<? super FreeSpeakingProgramSection, ? super FreeSpeakingProgramItem, Unit> onItemSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onSectionSelected, "onSectionSelected");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        this.onSectionSelected = onSectionSelected;
        this.onItemSelected = onItemSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FreeSpeakingProgramSectionItemBinding inflate = FreeSpeakingProgramSectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new FreeSpeakingProgramSectionViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FreeSpeakingProgramSection item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((FreeSpeakingProgramSectionViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingProgramSectionAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramSectionAdapter$FreeSpeakingProgramSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingProgramSectionItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramSectionAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingProgramSectionItemBinding;)V", "itemBackground", "Landroid/graphics/drawable/Drawable;", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class FreeSpeakingProgramSectionViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingProgramSectionItemBinding binding;
        private final Drawable itemBackground;
        final /* synthetic */ FreeSpeakingProgramSectionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FreeSpeakingProgramSectionViewHolder(FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter, FreeSpeakingProgramSectionItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingProgramSectionAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.itemBackground = backgroundFactory.secondaryButton(context, 24.0f, 2.0f);
            Context context2 = this.itemView.getContext();
            if (context2 != null) {
                binding.topicItemsRecyclerView.setLayoutManager(new LinearLayoutManager(context2));
            }
        }

        public final void bind(final FreeSpeakingProgramSection item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            FreeSpeakingProgramSectionItemBinding freeSpeakingProgramSectionItemBinding = this.binding;
            final FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter = this.this$0;
            freeSpeakingProgramSectionItemBinding.sectionNameView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter$FreeSpeakingProgramSectionViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreeSpeakingProgramSectionAdapter.FreeSpeakingProgramSectionViewHolder.bind$lambda$0$0(FreeSpeakingProgramSectionAdapter.this, this, view);
                }
            });
            freeSpeakingProgramSectionItemBinding.sectionNameView.setText(item.getName());
            FreeSpeakingProgramItemAdapter freeSpeakingProgramItemAdapter = new FreeSpeakingProgramItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramSectionAdapter$FreeSpeakingProgramSectionViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bind$lambda$0$1;
                    bind$lambda$0$1 = FreeSpeakingProgramSectionAdapter.FreeSpeakingProgramSectionViewHolder.bind$lambda$0$1(FreeSpeakingProgramSectionAdapter.this, item, (FreeSpeakingProgramItem) obj);
                    return bind$lambda$0$1;
                }
            });
            freeSpeakingProgramSectionItemBinding.topicItemsRecyclerView.setAdapter(freeSpeakingProgramItemAdapter);
            RecyclerView topicItemsRecyclerView = freeSpeakingProgramSectionItemBinding.topicItemsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(topicItemsRecyclerView, "topicItemsRecyclerView");
            topicItemsRecyclerView.setVisibility(item.getExpanded() ? 0 : 8);
            if (item.getExpanded()) {
                freeSpeakingProgramItemAdapter.submitList(item.getItems());
            } else {
                freeSpeakingProgramItemAdapter.submitList(CollectionsKt.emptyList());
            }
            int bindingAdapterPosition = getBindingAdapterPosition() + 1;
            if (item.getAvailable() && !item.getLocked()) {
                freeSpeakingProgramSectionItemBinding.getRoot().setEnabled(true);
                Drawable drawable = AppCompatResources.getDrawable(context, JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(bindingAdapterPosition));
                GradientBorderView sectionBorderView = freeSpeakingProgramSectionItemBinding.sectionBorderView;
                Intrinsics.checkNotNullExpressionValue(sectionBorderView, "sectionBorderView");
                sectionBorderView.setVisibility(0);
                freeSpeakingProgramSectionItemBinding.sectionBorderView.setBorderDrawable(drawable);
                if (item.getExpanded()) {
                    freeSpeakingProgramSectionItemBinding.getRoot().setBackground(null);
                    freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(bindingAdapterPosition));
                } else {
                    freeSpeakingProgramSectionItemBinding.getRoot().setBackground(this.itemBackground);
                    freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent);
                }
                if (item.getCompleted()) {
                    freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(0);
                    freeSpeakingProgramSectionItemBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(context, JourneySectionResourcesHelper.INSTANCE.getColorResource(bindingAdapterPosition)));
                } else {
                    freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(8);
                }
                freeSpeakingProgramSectionItemBinding.sectionNameView.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
                return;
            }
            freeSpeakingProgramSectionItemBinding.getRoot().setEnabled(false);
            freeSpeakingProgramSectionItemBinding.getRoot().setBackground(this.itemBackground);
            GradientBorderView sectionBorderView2 = freeSpeakingProgramSectionItemBinding.sectionBorderView;
            Intrinsics.checkNotNullExpressionValue(sectionBorderView2, "sectionBorderView");
            sectionBorderView2.setVisibility(8);
            freeSpeakingProgramSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent);
            freeSpeakingProgramSectionItemBinding.sectionCompletedView.setVisibility(8);
            freeSpeakingProgramSectionItemBinding.sectionNameView.setTextColor(ContextCompat.getColor(context, R.color.text_label03));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter, FreeSpeakingProgramSectionViewHolder freeSpeakingProgramSectionViewHolder, View view) {
            freeSpeakingProgramSectionAdapter.onSectionSelected.invoke(Integer.valueOf(freeSpeakingProgramSectionViewHolder.getBindingAdapterPosition()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$1(FreeSpeakingProgramSectionAdapter freeSpeakingProgramSectionAdapter, FreeSpeakingProgramSection freeSpeakingProgramSection, FreeSpeakingProgramItem it) {
            Intrinsics.checkNotNullParameter(it, "it");
            freeSpeakingProgramSectionAdapter.onItemSelected.invoke(freeSpeakingProgramSection, it);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: FreeSpeakingProgramSectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramSectionAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramSection;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FreeSpeakingProgramSection> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FreeSpeakingProgramSection oldItem, FreeSpeakingProgramSection newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FreeSpeakingProgramSection oldItem, FreeSpeakingProgramSection newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
