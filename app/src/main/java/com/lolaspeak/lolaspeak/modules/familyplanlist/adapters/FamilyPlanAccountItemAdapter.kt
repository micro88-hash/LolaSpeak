package com.lolaspeak.lolaspeak.modules.familyplanlist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FamilyPlanAccountItemBinding;
import com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanAccountItemAdapter.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B*\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0010H\u0016R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onDeleteClicked", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "item", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ItemViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanAccountItemAdapter extends ListAdapter<FamilyPlanAccount, RecyclerView.ViewHolder> {
    private final Function1<FamilyPlanAccount, Unit> onDeleteClicked;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FamilyPlanAccountItemAdapter(Function1<? super FamilyPlanAccount, Unit> onDeleteClicked) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onDeleteClicked, "onDeleteClicked");
        this.onDeleteClicked = onDeleteClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FamilyPlanAccountItemBinding inflate = FamilyPlanAccountItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ItemViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FamilyPlanAccount item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ItemViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FamilyPlanAccountItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountItemAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FamilyPlanAccountItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FamilyPlanAccountItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ItemViewHolder extends RecyclerView.ViewHolder {
        private final FamilyPlanAccountItemBinding binding;
        final /* synthetic */ FamilyPlanAccountItemAdapter this$0;

        /* compiled from: FamilyPlanAccountItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FamilyPlanAccountState.values().length];
                try {
                    iArr[FamilyPlanAccountState.INVITED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FamilyPlanAccountState.ACTIVATED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter, FamilyPlanAccountItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = familyPlanAccountItemAdapter;
            this.binding = binding;
        }

        public final void bind(final FamilyPlanAccount item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.itemView.getContext();
            if (context == null) {
                return;
            }
            final FamilyPlanAccountItemBinding familyPlanAccountItemBinding = this.binding;
            final FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter = this.this$0;
            familyPlanAccountItemBinding.buttonDelete.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter$ItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FamilyPlanAccountItemAdapter.ItemViewHolder.bind$lambda$0$0(FamilyPlanAccountItemAdapter.this, item, view);
                }
            });
            familyPlanAccountItemBinding.itemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanlist.adapters.FamilyPlanAccountItemAdapter$ItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FamilyPlanAccountItemAdapter.ItemViewHolder.bind$lambda$0$1(FamilyPlanAccountItemBinding.this, view);
                }
            });
            familyPlanAccountItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8);
            familyPlanAccountItemBinding.accountEmail.setText(item.getEmail());
            int i = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()];
            if (i == 1) {
                familyPlanAccountItemBinding.accountStatus.setText(context.getString(R.string.settings_family_members_state_invited));
                familyPlanAccountItemBinding.accountStatus.setTextColor(context.getColor(R.color.warnings_yellow));
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                familyPlanAccountItemBinding.accountStatus.setText(context.getString(R.string.settings_family_members_state_activated));
                familyPlanAccountItemBinding.accountStatus.setTextColor(context.getColor(R.color.warnings_green));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(FamilyPlanAccountItemAdapter familyPlanAccountItemAdapter, FamilyPlanAccount familyPlanAccount, View view) {
            familyPlanAccountItemAdapter.onDeleteClicked.invoke(familyPlanAccount);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$1(FamilyPlanAccountItemBinding familyPlanAccountItemBinding, View view) {
            familyPlanAccountItemBinding.getRoot().openEndMenu(true);
        }
    }

    /* compiled from: FamilyPlanAccountItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/adapters/FamilyPlanAccountItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FamilyPlanAccount> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FamilyPlanAccount oldItem, FamilyPlanAccount newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FamilyPlanAccount oldItem, FamilyPlanAccount newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[FamilyPlanAccountState.values().length];
        try {
            iArr[FamilyPlanAccountState.INVITED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FamilyPlanAccountState.ACTIVATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[FamilyPlanAccountState.values().length];
        try {
            iArr[FamilyPlanAccountState.INVITED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FamilyPlanAccountState.ACTIVATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
