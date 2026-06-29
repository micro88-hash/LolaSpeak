package com.lolaspeak.lolaspeak.modules.journeysettings.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.JourneySettingsListItemBinding;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter;
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySettingsItemAdapter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B?\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/adapters/JourneySettingsItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemChanged", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "item", "", "disabled", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "JourneySettingsItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySettingsItemAdapter extends ListAdapter<JourneySettingsItem, RecyclerView.ViewHolder> {
    private final Function2<JourneySettingsItem, Boolean, Unit> onItemChanged;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JourneySettingsItemAdapter(Function2<? super JourneySettingsItem, ? super Boolean, Unit> onItemChanged) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemChanged, "onItemChanged");
        this.onItemChanged = onItemChanged;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JourneySettingsListItemBinding inflate = JourneySettingsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new JourneySettingsItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        JourneySettingsItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((JourneySettingsItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JourneySettingsItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/adapters/JourneySettingsItemAdapter$JourneySettingsItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/JourneySettingsListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/journeysettings/adapters/JourneySettingsItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/JourneySettingsListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class JourneySettingsItemViewHolder extends RecyclerView.ViewHolder {
        private final JourneySettingsListItemBinding binding;
        final /* synthetic */ JourneySettingsItemAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JourneySettingsItemViewHolder(JourneySettingsItemAdapter journeySettingsItemAdapter, JourneySettingsListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = journeySettingsItemAdapter;
            this.binding = binding;
        }

        public final void bind(final JourneySettingsItem item) {
            int titleTextRes;
            Intrinsics.checkNotNullParameter(item, "item");
            JourneySettingsListItemBinding journeySettingsListItemBinding = this.binding;
            final JourneySettingsItemAdapter journeySettingsItemAdapter = this.this$0;
            journeySettingsListItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8);
            journeySettingsListItemBinding.typeSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter$JourneySettingsItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    JourneySettingsItemAdapter.JourneySettingsItemViewHolder.bind$lambda$0$0(JourneySettingsItem.this, journeySettingsItemAdapter, compoundButton, z);
                }
            });
            journeySettingsListItemBinding.typeSwitch.setChecked(!item.getDisabled());
            TextView textView = journeySettingsListItemBinding.typeTextView;
            if (item.getItemType() == JourneyItemType.WORDS) {
                titleTextRes = R.string.content_kind_settings_words;
            } else {
                titleTextRes = item.getItemType().getTitleTextRes();
            }
            textView.setText(titleTextRes);
            journeySettingsListItemBinding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.getItemType().getIcon24Res(), 0, 0, 0);
            if (this.itemView.getContext() != null) {
                journeySettingsListItemBinding.typeTextView.setTextColor(this.itemView.getContext().getColor(item.getItemType().getTitleColorRes()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(JourneySettingsItem journeySettingsItem, JourneySettingsItemAdapter journeySettingsItemAdapter, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            if (z != (!journeySettingsItem.getDisabled())) {
                journeySettingsItemAdapter.onItemChanged.invoke(journeySettingsItem, Boolean.valueOf(!z));
            }
        }
    }

    /* compiled from: JourneySettingsItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/adapters/JourneySettingsItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/journeysettings/model/JourneySettingsItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<JourneySettingsItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(JourneySettingsItem oldItem, JourneySettingsItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getItemType() == newItem.getItemType();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(JourneySettingsItem oldItem, JourneySettingsItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
