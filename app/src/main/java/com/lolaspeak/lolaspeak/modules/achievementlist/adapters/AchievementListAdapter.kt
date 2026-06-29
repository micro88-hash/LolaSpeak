package com.lolaspeak.lolaspeak.modules.achievementlist.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.AchievementListItemBinding;
import com.lolaspeak.lolaspeak.databinding.AchievementSeeMoreItemBinding;
import com.lolaspeak.lolaspeak.databinding.LoscarAwardsListItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* compiled from: AchievementListAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0019\u001a\u001b\u001c\u001dB=\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onSeeMoreClicked", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "", "onItemClicked", "centerItems", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemViewType", "inProgressItemPosition", "getInProgressItemPosition", "()I", "SeeMoreItemViewHolder", "LoscarAwardsViewHolder", "AchievementViewHolder", "AchievementsDiffCallBack", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementListAdapter extends ListAdapter<AchievementItem, RecyclerView.ViewHolder> {
    private static final int TYPE_ITEM_ACHIEVEMENT = 1;
    private static final int TYPE_ITEM_LOSCAR_AWARD = 0;
    private static final int TYPE_ITEM_SEE_MORE = 2;
    private final boolean centerItems;
    private final Function1<AchievementItem, Unit> onItemClicked;
    private final Function1<AchievementKind, Unit> onSeeMoreClicked;

    public AchievementListAdapter() {
        this(null, null, false, 7, null);
    }

    public /* synthetic */ AchievementListAdapter(Function1 function1, Function1 function12, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = AchievementListAdapter._init_$lambda$0((AchievementKind) obj);
                return _init_$lambda$0;
            }
        } : function1, (i & 2) != 0 ? new Function1() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$1;
                _init_$lambda$1 = AchievementListAdapter._init_$lambda$1((AchievementItem) obj);
                return _init_$lambda$1;
            }
        } : function12, (i & 4) != 0 ? false : z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AchievementKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AchievementListAdapter(Function1<? super AchievementKind, Unit> onSeeMoreClicked, Function1<? super AchievementItem, Unit> onItemClicked, boolean z) {
        super(new AchievementsDiffCallBack());
        Intrinsics.checkNotNullParameter(onSeeMoreClicked, "onSeeMoreClicked");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onSeeMoreClicked = onSeeMoreClicked;
        this.onItemClicked = onItemClicked;
        this.centerItems = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            LoscarAwardsListItemBinding inflate = LoscarAwardsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new LoscarAwardsViewHolder(this, inflate);
        }
        if (viewType == 1) {
            AchievementListItemBinding inflate2 = AchievementListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
            return new AchievementViewHolder(this, inflate2);
        }
        AchievementSeeMoreItemBinding inflate3 = AchievementSeeMoreItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
        return new SeeMoreItemViewHolder(this, inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LoscarAwardsViewHolder) {
            AchievementItem item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            ((LoscarAwardsViewHolder) holder).bind(item);
        } else if (holder instanceof AchievementViewHolder) {
            AchievementItem item2 = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item2, "getItem(...)");
            ((AchievementViewHolder) holder).bind(item2);
        } else if (holder instanceof SeeMoreItemViewHolder) {
            AchievementItem item3 = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item3, "getItem(...)");
            ((SeeMoreItemViewHolder) holder).bind(item3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (getCurrentList().get(position).isSeeMoreItem()) {
            return 2;
        }
        return getCurrentList().get(position).getKind() == AchievementKind.LOSCAR_AWARDS ? 0 : 1;
    }

    public final int getInProgressItemPosition() {
        List<AchievementItem> currentList = getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        Iterator<AchievementItem> it = currentList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getProgress() < 1.0f) {
                break;
            }
            i++;
        }
        if (i == -1 || i == 0) {
            return 0;
        }
        return i - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AchievementListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter$SeeMoreItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/AchievementSeeMoreItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter;Lcom/lolaspeak/lolaspeak/databinding/AchievementSeeMoreItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class SeeMoreItemViewHolder extends RecyclerView.ViewHolder {
        private final AchievementSeeMoreItemBinding binding;
        final /* synthetic */ AchievementListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeeMoreItemViewHolder(AchievementListAdapter achievementListAdapter, AchievementSeeMoreItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = achievementListAdapter;
            this.binding = binding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AchievementListAdapter achievementListAdapter, AchievementItem achievementItem, View view) {
            achievementListAdapter.onSeeMoreClicked.invoke(achievementItem.getKind());
        }

        public final void bind(final AchievementItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ImageView imageView = this.binding.borderView;
            final AchievementListAdapter achievementListAdapter = this.this$0;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$SeeMoreItemViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AchievementListAdapter.SeeMoreItemViewHolder.bind$lambda$0(AchievementListAdapter.this, item, view);
                }
            });
            TextView textView = this.binding.seeMoreText;
            final AchievementListAdapter achievementListAdapter2 = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$SeeMoreItemViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AchievementListAdapter.SeeMoreItemViewHolder.bind$lambda$1(AchievementListAdapter.this, item, view);
                }
            });
            float f = item.getKind() == AchievementKind.LOSCAR_AWARDS ? 52.0f : 14.0f;
            ImageView borderView = this.binding.borderView;
            Intrinsics.checkNotNullExpressionValue(borderView, "borderView");
            ImageView imageView2 = borderView;
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams2.topMargin = UIHelper.dip2px(context, f);
                imageView2.setLayoutParams(layoutParams2);
                float f2 = item.getKind() == AchievementKind.LOSCAR_AWARDS ? 0.0f : 16.0f;
                ImageView borderView2 = this.binding.borderView;
                Intrinsics.checkNotNullExpressionValue(borderView2, "borderView");
                ImageView imageView3 = borderView2;
                ViewGroup.LayoutParams layoutParams3 = imageView3.getLayoutParams();
                if (layoutParams3 != null) {
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    layoutParams4.leftMargin = UIHelper.dip2px(context2, f2);
                    imageView3.setLayoutParams(layoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1(AchievementListAdapter achievementListAdapter, AchievementItem achievementItem, View view) {
            achievementListAdapter.onSeeMoreClicked.invoke(achievementItem.getKind());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AchievementListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter$LoscarAwardsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LoscarAwardsListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter;Lcom/lolaspeak/lolaspeak/databinding/LoscarAwardsListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class LoscarAwardsViewHolder extends RecyclerView.ViewHolder {
        private final LoscarAwardsListItemBinding binding;
        final /* synthetic */ AchievementListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoscarAwardsViewHolder(AchievementListAdapter achievementListAdapter, LoscarAwardsListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = achievementListAdapter;
            this.binding = binding;
            if (achievementListAdapter.centerItems) {
                binding.getRoot().getLayoutParams().width = -1;
            }
        }

        public final void bind(final AchievementItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final AchievementListAdapter achievementListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$LoscarAwardsViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AchievementListAdapter.LoscarAwardsViewHolder.bind$lambda$0(AchievementListAdapter.LoscarAwardsViewHolder.this, achievementListAdapter, item, view2);
                }
            });
            this.binding.loscarProgress.setImageLevel(MathKt.roundToInt(item.getProgress() * 10000));
            ImageView courseLogo = this.binding.courseLogo;
            Intrinsics.checkNotNullExpressionValue(courseLogo, "courseLogo");
            DownloadImageTask.execute$default(new DownloadImageTask(courseLogo), item.getImage(), null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(LoscarAwardsViewHolder loscarAwardsViewHolder, AchievementListAdapter achievementListAdapter, AchievementItem achievementItem, View view) {
            View itemView = loscarAwardsViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewExtKt.performHapticFeedback(itemView);
            achievementListAdapter.onItemClicked.invoke(achievementItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AchievementListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter$AchievementViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/AchievementListItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter;Lcom/lolaspeak/lolaspeak/databinding/AchievementListItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class AchievementViewHolder extends RecyclerView.ViewHolder {
        private final AchievementListItemBinding binding;
        final /* synthetic */ AchievementListAdapter this$0;

        /* compiled from: AchievementListAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AchievementViewHolder(AchievementListAdapter achievementListAdapter, AchievementListItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = achievementListAdapter;
            this.binding = binding;
            if (achievementListAdapter.centerItems) {
                binding.getRoot().getLayoutParams().width = -1;
            }
            if (this.itemView.getContext() != null) {
                View view = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.normalTextInput(context, 6.0f, 1.0f));
            }
        }

        public final void bind(final AchievementItem item) {
            int i;
            float progress;
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final AchievementListAdapter achievementListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter$AchievementViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AchievementListAdapter.AchievementViewHolder.bind$lambda$0(AchievementItem.this, this, achievementListAdapter, view2);
                }
            });
            AchievementListItemBinding achievementListItemBinding = this.binding;
            ImageView achievementLogo = achievementListItemBinding.achievementLogo;
            Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo");
            DownloadImageTask.execute$default(new DownloadImageTask(achievementLogo), item.getImage(), null, 2, null);
            if (item.getKind() == AchievementKind.UNSPEAKABLE) {
                TextView textView = achievementListItemBinding.achievementUnit;
                String string = this.itemView.getResources().getString(R.string.screen_words_progress_amount_learned);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                textView.setText(lowerCase);
            } else {
                int i2 = WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()];
                if (i2 == 1) {
                    i = R.plurals.common_plural_minutes;
                } else if (i2 == 2) {
                    i = R.plurals.common_plural_phrases;
                } else if (i2 == 3) {
                    i = R.plurals.common_plural_words;
                } else {
                    i = i2 != 4 ? 0 : R.plurals.common_plural_days;
                }
                if (i != 0) {
                    TextView textView2 = achievementListItemBinding.achievementUnit;
                    String quantityString = this.itemView.getResources().getQuantityString(i, (item.getCurrentAmount() == 0 || item.getState() == AchievementState.COMPLETED) ? item.getTotalAmount() : 100, "");
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    textView2.setText(StringsKt.trim((CharSequence) quantityString).toString());
                }
            }
            GradientProgress achievementProgress = achievementListItemBinding.achievementProgress;
            Intrinsics.checkNotNullExpressionValue(achievementProgress, "achievementProgress");
            int i3 = WhenMappings.$EnumSwitchMapping$1[item.getState().ordinal()];
            if (i3 != 1) {
                progress = i3 != 2 ? 0.0f : 100.0f;
            } else {
                progress = item.getProgress() * 100;
            }
            GradientProgress.setProgress$default(achievementProgress, progress, 0L, null, 6, null);
            int i4 = WhenMappings.$EnumSwitchMapping$1[item.getState().ordinal()];
            if (i4 == 1) {
                if (item.getCurrentAmount() > 0) {
                    achievementListItemBinding.slash.setVisibility(0);
                    achievementListItemBinding.achievementCurrent.setVisibility(0);
                    achievementListItemBinding.achievementCurrent.setText(String.valueOf(item.getCurrentAmount()));
                    achievementListItemBinding.achievementTotal.setVisibility(0);
                    achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()));
                    return;
                }
                achievementListItemBinding.slash.setVisibility(8);
                achievementListItemBinding.achievementCurrent.setVisibility(8);
                achievementListItemBinding.achievementTotal.setVisibility(0);
                achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()));
                return;
            }
            if (i4 == 2) {
                achievementListItemBinding.slash.setVisibility(8);
                achievementListItemBinding.achievementTotal.setVisibility(8);
                achievementListItemBinding.achievementCurrent.setVisibility(0);
                achievementListItemBinding.achievementCurrent.setText(String.valueOf(item.getTotalAmount()));
                return;
            }
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            achievementListItemBinding.slash.setVisibility(8);
            achievementListItemBinding.achievementCurrent.setVisibility(8);
            achievementListItemBinding.achievementTotal.setVisibility(0);
            achievementListItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AchievementItem achievementItem, AchievementViewHolder achievementViewHolder, AchievementListAdapter achievementListAdapter, View view) {
            if (achievementItem.getState() == AchievementState.COMPLETED) {
                View itemView = achievementViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
            }
            achievementListAdapter.onItemClicked.invoke(achievementItem);
        }
    }

    /* compiled from: AchievementListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/adapters/AchievementListAdapter$AchievementsDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class AchievementsDiffCallBack extends DiffUtil.ItemCallback<AchievementItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AchievementItem oldItem, AchievementItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getCourseId() == newItem.getCourseId() && oldItem.getLevel() == newItem.getLevel();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AchievementItem oldItem, AchievementItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;
    public static final /* synthetic */ int[] $EnumSwitchMapping$1;

    static {
        int[] iArr = new int[AchievementKind.values().length];
        try {
            iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AchievementKind.STREAKS_POWER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
        int[] iArr2 = new int[AchievementState.values().length];
        try {
            iArr2[AchievementState.STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AchievementState.COMPLETED.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[AchievementState.LOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        $EnumSwitchMapping$1 = iArr2;
    }
        }

}
