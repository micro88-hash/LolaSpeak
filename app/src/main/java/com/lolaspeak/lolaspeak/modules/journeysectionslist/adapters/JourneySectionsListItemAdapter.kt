package com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.JourneySectionsListItemBinding;
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsListItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/adapters/JourneySectionsListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "JourneySectionsListItemViewHolder", "WordsItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionsListItemAdapter extends ListAdapter<JourneySectionsListItem, RecyclerView.ViewHolder> {
    private final Function1<JourneySectionsListItem, Unit> onItemClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JourneySectionsListItemAdapter(Function1<? super JourneySectionsListItem, Unit> onItemClicked) {
        super(new WordsItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JourneySectionsListItemBinding inflate = JourneySectionsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new JourneySectionsListItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        JourneySectionsListItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((JourneySectionsListItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneySectionsListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/adapters/JourneySectionsListItemAdapter$JourneySectionsListItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneySectionsListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/adapters/JourneySectionsListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneySectionsListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class JourneySectionsListItemViewHolder extends RecyclerView.ViewHolder {
        private final JourneySectionsListItemBinding binding;
        final /* synthetic */ JourneySectionsListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneySectionsListItemViewHolder(JourneySectionsListItemAdapter journeySectionsListItemAdapter, JourneySectionsListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeySectionsListItemAdapter;
            this.binding = binding;
        }

        public final void bind(final JourneySectionsListItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            JourneySectionsListItemBinding journeySectionsListItemBinding = this.binding;
            final JourneySectionsListItemAdapter journeySectionsListItemAdapter = this.this$0;
            journeySectionsListItemBinding.sectionDataContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter$JourneySectionsListItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneySectionsListItemAdapter.JourneySectionsListItemViewHolder.bind$lambda$0$0(JourneySectionsListItemAdapter.this, item, view);
                }
            });
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            ImageView sectionImageView = journeySectionsListItemBinding.sectionImageView;
            Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView");
            DownloadImageTask.execute$default(new DownloadImageTask(sectionImageView), item.getImage(), null, 2, null);
            journeySectionsListItemBinding.sectionListLineView.setVisibility(getBindingAdapterPosition() == 0 ? 8 : 0);
            journeySectionsListItemBinding.sectionNameView.setText(item.getName());
            journeySectionsListItemBinding.lessonsCountView.setText(this.itemView.getResources().getQuantityString(R.plurals.common_plural_lessons, item.getTotalLessons(), Integer.valueOf(item.getTotalLessons())));
            journeySectionsListItemBinding.sectionDescriptionView.setText(item.getDescription());
            if (item.getState() == JourneySectionsListItem.State.LOCKED) {
                journeySectionsListItemBinding.sectionListLineView.setImageResource(R.drawable.journey_unit_line_locked);
                journeySectionsListItemBinding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked);
                journeySectionsListItemBinding.sectionGlowView.setImageResource(R.color.transparent);
                ImageView sectionImageView2 = journeySectionsListItemBinding.sectionImageView;
                Intrinsics.checkNotNullExpressionValue(sectionImageView2, "sectionImageView");
                ImageViewExtKt.grayScale(sectionImageView2, true);
                journeySectionsListItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label03));
                journeySectionsListItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03));
            } else {
                journeySectionsListItemBinding.sectionListLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getTopLineResource(item.getPosition()));
                journeySectionsListItemBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(item.getPosition()));
                journeySectionsListItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(item.getPosition()));
                ImageView sectionImageView3 = journeySectionsListItemBinding.sectionImageView;
                Intrinsics.checkNotNullExpressionValue(sectionImageView3, "sectionImageView");
                ImageViewExtKt.grayScale(sectionImageView3, false);
                journeySectionsListItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label01));
                journeySectionsListItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01));
            }
            if (item.getState() == JourneySectionsListItem.State.COMPLETED) {
                journeySectionsListItemBinding.sectionCompletedView.setVisibility(0);
                journeySectionsListItemBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(context, JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getPosition())));
            } else {
                journeySectionsListItemBinding.sectionCompletedView.setVisibility(8);
            }
            if (item.getState() == JourneySectionsListItem.State.CURRENT) {
                journeySectionsListItemBinding.sectionProgressView.setVisibility(0);
                float completedLessons = (item.getCompletedLessons() / item.getTotalLessons()) * 100;
                if (Float.isNaN(completedLessons)) {
                    completedLessons = 0.0f;
                }
                GradientProgress sectionProgressView = journeySectionsListItemBinding.sectionProgressView;
                Intrinsics.checkNotNullExpressionValue(sectionProgressView, "sectionProgressView");
                GradientProgress.setProgress$default(sectionProgressView, completedLessons, 0L, null, 4, null);
                return;
            }
            journeySectionsListItemBinding.sectionProgressView.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(JourneySectionsListItemAdapter journeySectionsListItemAdapter, JourneySectionsListItem journeySectionsListItem, View view) {
            journeySectionsListItemAdapter.onItemClicked.invoke(journeySectionsListItem);
        }
    }

    /* compiled from: JourneySectionsListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/adapters/JourneySectionsListItemAdapter$WordsItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/model/JourneySectionsListItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class WordsItemDiffCallBack extends DiffUtil.ItemCallback<JourneySectionsListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(JourneySectionsListItem oldItem, JourneySectionsListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(JourneySectionsListItem oldItem, JourneySectionsListItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
