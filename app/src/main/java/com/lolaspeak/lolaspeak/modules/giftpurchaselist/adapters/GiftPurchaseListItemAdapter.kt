package com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.databinding.GiftPurchaseListItemBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseListItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/adapters/GiftPurchaseListItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchase;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onShareClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "GiftPurchaseItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseListItemAdapter extends ListAdapter<GiftPurchase, RecyclerView.ViewHolder> {
    private final Function1<GiftPurchase, Unit> onShareClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GiftPurchaseListItemAdapter(Function1<? super GiftPurchase, Unit> onShareClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onShareClicked, "onShareClicked");
        this.onShareClicked = onShareClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        GiftPurchaseListItemBinding inflate = GiftPurchaseListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new GiftPurchaseItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        GiftPurchase item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((GiftPurchaseItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GiftPurchaseListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/adapters/GiftPurchaseListItemAdapter$GiftPurchaseItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/GiftPurchaseListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/adapters/GiftPurchaseListItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/GiftPurchaseListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchase;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class GiftPurchaseItemViewHolder extends RecyclerView.ViewHolder {
        private final GiftPurchaseListItemBinding binding;
        final /* synthetic */ GiftPurchaseListItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GiftPurchaseItemViewHolder(GiftPurchaseListItemAdapter giftPurchaseListItemAdapter, GiftPurchaseListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = giftPurchaseListItemAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                ConstraintLayout constraintLayout = binding.shareButton;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                constraintLayout.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null));
                BitmapShaderTextView bitmapShaderTextView = binding.shareText;
                BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                bitmapShaderTextView.setBackground(backgroundFactory2.normalTextInput(context2, 12.0f, 1.0f));
            }
        }

        public final void bind(final GiftPurchase item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            GiftPurchaseListItemBinding giftPurchaseListItemBinding = this.binding;
            final GiftPurchaseListItemAdapter giftPurchaseListItemAdapter = this.this$0;
            giftPurchaseListItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8);
            giftPurchaseListItemBinding.periodText.setText(context.getResources().getQuantityString(R.plurals.common_plural_months, item.getTotalMonths(), Integer.valueOf(item.getTotalMonths())));
            if (item.getActivated()) {
                giftPurchaseListItemBinding.activatedText.setText(R.string.screen_purchased_gifts_activated);
                giftPurchaseListItemBinding.activatedText.setTextColor(ContextCompat.getColor(context, R.color.text_label03));
            } else {
                giftPurchaseListItemBinding.activatedText.setText(R.string.screen_purchased_gifts_not_activated);
                giftPurchaseListItemBinding.activatedText.setTextColor(ContextCompat.getColor(context, R.color.warnings_green));
            }
            giftPurchaseListItemBinding.shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter$GiftPurchaseItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GiftPurchaseListItemAdapter.GiftPurchaseItemViewHolder.bind$lambda$0$0(GiftPurchaseListItemAdapter.this, item, view);
                }
            });
            giftPurchaseListItemBinding.shareButton.setVisibility(item.getActivated() ? 8 : 0);
            giftPurchaseListItemBinding.activationCodeText.setText(item.getCode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(GiftPurchaseListItemAdapter giftPurchaseListItemAdapter, GiftPurchase giftPurchase, View view) {
            giftPurchaseListItemAdapter.onShareClicked.invoke(giftPurchase);
        }
    }

    /* compiled from: GiftPurchaseListItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/adapters/GiftPurchaseListItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchase;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<GiftPurchase> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(GiftPurchase oldItem, GiftPurchase newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getCode(), newItem.getCode());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(GiftPurchase oldItem, GiftPurchase newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
