package com.lolaspeak.lolaspeak.modules.freespeaking.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingProgramTopicItemBinding;
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramItemAdapter;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItem;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingProgramItemState;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingProgramItemAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramItemAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemSelected", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ViewHolder", "ItemDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingProgramItemAdapter extends ListAdapter<FreeSpeakingProgramItem, RecyclerView.ViewHolder> {
    private final Function1<FreeSpeakingProgramItem, Unit> onItemSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FreeSpeakingProgramItemAdapter(Function1<? super FreeSpeakingProgramItem, Unit> onItemSelected) {
        super(new ItemDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        this.onItemSelected = onItemSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FreeSpeakingProgramTopicItemBinding inflate = FreeSpeakingProgramTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        FreeSpeakingProgramItem item = getItem(position);
        Intrinsics.checkNotNull(item);
        ((ViewHolder) holder).bind(item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FreeSpeakingProgramItemAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramItemAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingProgramTopicItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramItemAdapter;Lcom/lolaspeak/lolaspeak/databinding/FreeSpeakingProgramTopicItemBinding;)V", "normalBackground", "Landroid/graphics/drawable/Drawable;", "currentBackground", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class ViewHolder extends RecyclerView.ViewHolder {
        private final FreeSpeakingProgramTopicItemBinding binding;
        private final Drawable currentBackground;
        private final Drawable normalBackground;
        final /* synthetic */ FreeSpeakingProgramItemAdapter this$0;

        /* compiled from: FreeSpeakingProgramItemAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[FreeSpeakingProgramItemState.values().length];
                try {
                    iArr[FreeSpeakingProgramItemState.NORMAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FreeSpeakingProgramItemState.CURRENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FreeSpeakingProgramItemState.FUTURE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FreeSpeakingProgramItemState.LOCKED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(FreeSpeakingProgramItemAdapter freeSpeakingProgramItemAdapter, FreeSpeakingProgramTopicItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = freeSpeakingProgramItemAdapter;
            this.binding = binding;
            BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.normalBackground = backgroundFactory.secondaryButton(context, 24.0f, 1.0f);
            BackgroundFactory backgroundFactory2 = BackgroundFactory.INSTANCE;
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.currentBackground = backgroundFactory2.highlightedButton(context2, 24.0f, 1.0f);
        }

        public final void bind(final FreeSpeakingProgramItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Context context = this.binding.getRoot().getContext();
            if (context == null) {
                return;
            }
            FreeSpeakingProgramTopicItemBinding freeSpeakingProgramTopicItemBinding = this.binding;
            final FreeSpeakingProgramItemAdapter freeSpeakingProgramItemAdapter = this.this$0;
            freeSpeakingProgramTopicItemBinding.clickableArea.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingProgramItemAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreeSpeakingProgramItemAdapter.ViewHolder.bind$lambda$0$0(FreeSpeakingProgramItemAdapter.this, item, view);
                }
            });
            ShapeableImageView topicImage = freeSpeakingProgramTopicItemBinding.topicImage;
            Intrinsics.checkNotNullExpressionValue(topicImage, "topicImage");
            DownloadImageTask.execute$default(new DownloadImageTask(topicImage), item.getImage(), null, 2, null);
            freeSpeakingProgramTopicItemBinding.topicDescription.setText(item.getDescription());
            freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setDashCount(item.getGoalsCount());
            int i = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()];
            if (i == 1) {
                freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true);
                freeSpeakingProgramTopicItemBinding.getRoot().setBackground(this.normalBackground);
                ShapeableImageView topicImage2 = freeSpeakingProgramTopicItemBinding.topicImage;
                Intrinsics.checkNotNullExpressionValue(topicImage2, "topicImage");
                ImageViewExtKt.grayScale(topicImage2, false);
                freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
                View arrowIcon = freeSpeakingProgramTopicItemBinding.arrowIcon;
                Intrinsics.checkNotNullExpressionValue(arrowIcon, "arrowIcon");
                arrowIcon.setVisibility(8);
                DashedCircularProgressView topicGoalsProgress = freeSpeakingProgramTopicItemBinding.topicGoalsProgress;
                Intrinsics.checkNotNullExpressionValue(topicGoalsProgress, "topicGoalsProgress");
                topicGoalsProgress.setVisibility(0);
                freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setProgress(item.getGoalsPassed());
                freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setAlpha(1.0f);
                freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setBgGradientColorsRes(R.color.text_label02, R.color.text_label02);
                View topicGoalsStar = freeSpeakingProgramTopicItemBinding.topicGoalsStar;
                Intrinsics.checkNotNullExpressionValue(topicGoalsStar, "topicGoalsStar");
                topicGoalsStar.setVisibility(0);
                freeSpeakingProgramTopicItemBinding.topicGoalsStar.setAlpha(1.0f);
                freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundTintList(null);
                freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundResource(item.getGoalsPassed() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02);
                View lockIcon = freeSpeakingProgramTopicItemBinding.lockIcon;
                Intrinsics.checkNotNullExpressionValue(lockIcon, "lockIcon");
                lockIcon.setVisibility(8);
                return;
            }
            if (i == 2) {
                freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true);
                freeSpeakingProgramTopicItemBinding.getRoot().setBackground(this.currentBackground);
                ShapeableImageView topicImage3 = freeSpeakingProgramTopicItemBinding.topicImage;
                Intrinsics.checkNotNullExpressionValue(topicImage3, "topicImage");
                ImageViewExtKt.grayScale(topicImage3, false);
                freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label01));
                View arrowIcon2 = freeSpeakingProgramTopicItemBinding.arrowIcon;
                Intrinsics.checkNotNullExpressionValue(arrowIcon2, "arrowIcon");
                arrowIcon2.setVisibility(0);
                DashedCircularProgressView topicGoalsProgress2 = freeSpeakingProgramTopicItemBinding.topicGoalsProgress;
                Intrinsics.checkNotNullExpressionValue(topicGoalsProgress2, "topicGoalsProgress");
                topicGoalsProgress2.setVisibility(8);
                View topicGoalsStar2 = freeSpeakingProgramTopicItemBinding.topicGoalsStar;
                Intrinsics.checkNotNullExpressionValue(topicGoalsStar2, "topicGoalsStar");
                topicGoalsStar2.setVisibility(8);
                View lockIcon2 = freeSpeakingProgramTopicItemBinding.lockIcon;
                Intrinsics.checkNotNullExpressionValue(lockIcon2, "lockIcon");
                lockIcon2.setVisibility(8);
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(true);
                freeSpeakingProgramTopicItemBinding.getRoot().setBackground(this.normalBackground);
                ShapeableImageView topicImage4 = freeSpeakingProgramTopicItemBinding.topicImage;
                Intrinsics.checkNotNullExpressionValue(topicImage4, "topicImage");
                ImageViewExtKt.grayScale(topicImage4, true);
                freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label04));
                View arrowIcon3 = freeSpeakingProgramTopicItemBinding.arrowIcon;
                Intrinsics.checkNotNullExpressionValue(arrowIcon3, "arrowIcon");
                arrowIcon3.setVisibility(8);
                DashedCircularProgressView topicGoalsProgress3 = freeSpeakingProgramTopicItemBinding.topicGoalsProgress;
                Intrinsics.checkNotNullExpressionValue(topicGoalsProgress3, "topicGoalsProgress");
                topicGoalsProgress3.setVisibility(8);
                View topicGoalsStar3 = freeSpeakingProgramTopicItemBinding.topicGoalsStar;
                Intrinsics.checkNotNullExpressionValue(topicGoalsStar3, "topicGoalsStar");
                topicGoalsStar3.setVisibility(8);
                View lockIcon3 = freeSpeakingProgramTopicItemBinding.lockIcon;
                Intrinsics.checkNotNullExpressionValue(lockIcon3, "lockIcon");
                lockIcon3.setVisibility(0);
                return;
            }
            freeSpeakingProgramTopicItemBinding.getRoot().setEnabled(false);
            freeSpeakingProgramTopicItemBinding.getRoot().setBackground(this.normalBackground);
            ShapeableImageView topicImage5 = freeSpeakingProgramTopicItemBinding.topicImage;
            Intrinsics.checkNotNullExpressionValue(topicImage5, "topicImage");
            ImageViewExtKt.grayScale(topicImage5, true);
            freeSpeakingProgramTopicItemBinding.topicDescription.setTextColor(ContextCompat.getColor(context, R.color.text_label04));
            View arrowIcon4 = freeSpeakingProgramTopicItemBinding.arrowIcon;
            Intrinsics.checkNotNullExpressionValue(arrowIcon4, "arrowIcon");
            arrowIcon4.setVisibility(8);
            DashedCircularProgressView topicGoalsProgress4 = freeSpeakingProgramTopicItemBinding.topicGoalsProgress;
            Intrinsics.checkNotNullExpressionValue(topicGoalsProgress4, "topicGoalsProgress");
            topicGoalsProgress4.setVisibility(0);
            freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setProgress(0);
            freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setAlpha(0.1f);
            freeSpeakingProgramTopicItemBinding.topicGoalsProgress.setBgGradientColorsRes(R.color.text_label01, R.color.text_label01);
            View topicGoalsStar4 = freeSpeakingProgramTopicItemBinding.topicGoalsStar;
            Intrinsics.checkNotNullExpressionValue(topicGoalsStar4, "topicGoalsStar");
            topicGoalsStar4.setVisibility(0);
            freeSpeakingProgramTopicItemBinding.topicGoalsStar.setAlpha(0.1f);
            freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundTintList(ContextCompat.getColorStateList(context, R.color.text_label01));
            freeSpeakingProgramTopicItemBinding.topicGoalsStar.setBackgroundResource(R.drawable.ic_star_24_label02);
            View lockIcon4 = freeSpeakingProgramTopicItemBinding.lockIcon;
            Intrinsics.checkNotNullExpressionValue(lockIcon4, "lockIcon");
            lockIcon4.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0$0(FreeSpeakingProgramItemAdapter freeSpeakingProgramItemAdapter, FreeSpeakingProgramItem freeSpeakingProgramItem, View view) {
            freeSpeakingProgramItemAdapter.onItemSelected.invoke(freeSpeakingProgramItem);
        }
    }

    /* compiled from: FreeSpeakingProgramItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/adapters/FreeSpeakingProgramItemAdapter$ItemDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingProgramItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ItemDiffCallBack extends DiffUtil.ItemCallback<FreeSpeakingProgramItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(FreeSpeakingProgramItem oldItem, FreeSpeakingProgramItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getId() == newItem.getId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(FreeSpeakingProgramItem oldItem, FreeSpeakingProgramItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[FreeSpeakingProgramItemState.values().length];
        try {
            iArr[FreeSpeakingProgramItemState.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.CURRENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.FUTURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.LOCKED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[FreeSpeakingProgramItemState.values().length];
        try {
            iArr[FreeSpeakingProgramItemState.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.CURRENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.FUTURE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[FreeSpeakingProgramItemState.LOCKED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
