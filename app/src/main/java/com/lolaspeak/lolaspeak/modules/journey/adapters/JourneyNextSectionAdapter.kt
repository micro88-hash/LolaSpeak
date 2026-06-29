package com.lolaspeak.lolaspeak.modules.journey.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.JourneyNextSectionItemBinding;
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt;
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyNextSectionAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0014B)\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000fH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyNextSectionAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "onViewAllClicked", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyNextSectionAdapter extends ListAdapter<JourneyNextSectionItem, RecyclerView.ViewHolder> {
    private final Function1<JourneyNextSectionItem, Unit> onItemClicked;
    private final Function0<Unit> onViewAllClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JourneyNextSectionAdapter(Function1<? super JourneyNextSectionItem, Unit> onItemClicked, Function0<Unit> onViewAllClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onViewAllClicked, "onViewAllClicked");
        this.onItemClicked = onItemClicked;
        this.onViewAllClicked = onViewAllClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JourneyNextSectionItemBinding inflate = JourneyNextSectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        JourneyNextSectionItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneyNextSectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyNextSectionAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneyNextSectionItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyNextSectionAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneyNextSectionItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final JourneyNextSectionItemBinding binding;
        final /* synthetic */ JourneyNextSectionAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(JourneyNextSectionAdapter journeyNextSectionAdapter, JourneyNextSectionItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeyNextSectionAdapter;
            this.binding = binding;
        }

        public final void bind(final JourneyNextSectionItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            JourneyNextSectionItemBinding journeyNextSectionItemBinding = this.binding;
            final JourneyNextSectionAdapter journeyNextSectionAdapter = this.this$0;
            journeyNextSectionItemBinding.sectionDataContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyNextSectionAdapter.ViewHolder.bind$lambda$0$0(JourneyNextSectionAdapter.this, item, view);
                }
            });
            journeyNextSectionItemBinding.viewAllButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyNextSectionAdapter.ViewHolder.bind$lambda$0$1(JourneyNextSectionAdapter.this, view);
                }
            });
            ImageView sectionImageView = journeyNextSectionItemBinding.sectionImageView;
            Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView");
            DownloadImageTask.execute$default(new DownloadImageTask(sectionImageView), item.getImage(), null, 2, null);
            journeyNextSectionItemBinding.sectionNameView.setText(item.getName());
            journeyNextSectionItemBinding.lessonsCountView.setText(this.itemView.getResources().getQuantityString(R.plurals.common_plural_lessons, item.getTotalLessons(), Integer.valueOf(item.getTotalLessons())));
            journeyNextSectionItemBinding.sectionDescriptionView.setText(item.getDescription());
            journeyNextSectionItemBinding.viewAllButton.setVisibility(item.getShowViewAllButton() ? 0 : 8);
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            if (item.getAvailable()) {
                journeyNextSectionItemBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(item.getPosition()));
                journeyNextSectionItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(item.getPosition()));
                ImageView sectionImageView2 = journeyNextSectionItemBinding.sectionImageView;
                Intrinsics.checkNotNullExpressionValue(sectionImageView2, "sectionImageView");
                ImageViewExtKt.grayScale(sectionImageView2, false);
                journeyNextSectionItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label01));
                journeyNextSectionItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01));
                return;
            }
            journeyNextSectionItemBinding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked);
            journeyNextSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent);
            ImageView sectionImageView3 = journeyNextSectionItemBinding.sectionImageView;
            Intrinsics.checkNotNullExpressionValue(sectionImageView3, "sectionImageView");
            ImageViewExtKt.grayScale(sectionImageView3, true);
            journeyNextSectionItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label03));
            journeyNextSectionItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(JourneyNextSectionAdapter journeyNextSectionAdapter, JourneyNextSectionItem journeyNextSectionItem, View view) {
            journeyNextSectionAdapter.onItemClicked.invoke(journeyNextSectionItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(JourneyNextSectionAdapter journeyNextSectionAdapter, View view) {
            journeyNextSectionAdapter.onViewAllClicked.invoke();
        }
    }

    /* compiled from: JourneyNextSectionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyNextSectionAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<JourneyNextSectionItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(JourneyNextSectionItem oldItem, JourneyNextSectionItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(JourneyNextSectionItem oldItem, JourneyNextSectionItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
