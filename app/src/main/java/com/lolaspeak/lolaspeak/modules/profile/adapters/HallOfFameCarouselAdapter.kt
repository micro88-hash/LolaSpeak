package com.lolaspeak.lolaspeak.modules.profile.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.lolaspeak.lolaspeak.databinding.HallOfFameCarouselItemBinding;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: HallOfFameCarouselAdapter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\u000f\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\u0011\u001a\u00020\u0012J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u001c\u0010\u0017\u001a\u00020\n2\n\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/adapters/HallOfFameCarouselAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/profile/adapters/HallOfFameCarouselAdapter$CarouselViewHolder;", "<init>", "()V", "items", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "onItemClick", "Lkotlin/Function1;", "", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "setOnItemClick", "(Lkotlin/jvm/functions/Function1;)V", "setItems", "newItems", "getCenterPosition", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "position", "getItemCount", "CarouselViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameCarouselAdapter extends RecyclerView.Adapter<CarouselViewHolder> {
    private List<AchievementItem> items = CollectionsKt.emptyList();
    private Function1<? super AchievementItem, Unit> onItemClick;

    public final Function1<AchievementItem, Unit> getOnItemClick() {
        return this.onItemClick;
    }

    public final void setOnItemClick(Function1<? super AchievementItem, Unit> function1) {
        this.onItemClick = function1;
    }

    public final void setItems(List<AchievementItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items = newItems;
        notifyDataSetChanged();
    }

    public final int getCenterPosition() {
        if (this.items.isEmpty()) {
            return 0;
        }
        return LockFreeTaskQueueCore.MAX_CAPACITY_MASK - (LockFreeTaskQueueCore.MAX_CAPACITY_MASK % this.items.size());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public CarouselViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        HallOfFameCarouselItemBinding inflate = HallOfFameCarouselItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new CarouselViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(CarouselViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.items.isEmpty()) {
            return;
        }
        holder.bind(this.items.get(position % this.items.size()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.isEmpty() ? 0 : Integer.MAX_VALUE;
    }

    /* compiled from: HallOfFameCarouselAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/adapters/HallOfFameCarouselAdapter$CarouselViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/HallOfFameCarouselItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/profile/adapters/HallOfFameCarouselAdapter;Lcom/lolaspeak/lolaspeak/databinding/HallOfFameCarouselItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CarouselViewHolder extends RecyclerView.ViewHolder {
        private final HallOfFameCarouselItemBinding binding;
        final /* synthetic */ HallOfFameCarouselAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CarouselViewHolder(HallOfFameCarouselAdapter hallOfFameCarouselAdapter, HallOfFameCarouselItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = hallOfFameCarouselAdapter;
            this.binding = binding;
        }

        public final void bind(final AchievementItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Glide.with(this.binding.achievementImage.getContext()).load(item.getImage()).into(this.binding.achievementImage);
            FrameLayout root = this.binding.getRoot();
            final HallOfFameCarouselAdapter hallOfFameCarouselAdapter = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter$CarouselViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HallOfFameCarouselAdapter.CarouselViewHolder.bind$lambda$0(HallOfFameCarouselAdapter.this, item, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(HallOfFameCarouselAdapter hallOfFameCarouselAdapter, AchievementItem achievementItem, View view) {
            Function1<AchievementItem, Unit> onItemClick = hallOfFameCarouselAdapter.getOnItemClick();
            if (onItemClick != null) {
                onItemClick.invoke(achievementItem);
            }
        }
    }
}
