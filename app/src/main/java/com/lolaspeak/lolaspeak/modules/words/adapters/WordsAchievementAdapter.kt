package com.lolaspeak.lolaspeak.modules.words.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.WordsAchievementsItemBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: WordsAchievementAdapter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u001d\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsAchievementAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onItemClicked", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "inProgressItemPosition", "getInProgressItemPosition", "()I", "AchievementViewHolder", "AchievementsDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsAchievementAdapter extends ListAdapter<AchievementItem, RecyclerView.ViewHolder> {
    private final Function1<AchievementItem, Unit> onItemClicked;

    /* JADX WARN: Multi-variable type inference failed */
    public WordsAchievementAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ WordsAchievementAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = WordsAchievementAdapter._init_$lambda$0((AchievementItem) obj);
                return _init_$lambda$0;
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AchievementItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WordsAchievementAdapter(Function1<? super AchievementItem, Unit> onItemClicked) {
        super(new AchievementsDiffCallBack());
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        this.onItemClicked = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        WordsAchievementsItemBinding inflate = WordsAchievementsItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new AchievementViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AchievementItem item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        ((AchievementViewHolder) holder).bind(item);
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
            if (it.next().getCompletedFraction() < 1.0f) {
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
    /* compiled from: WordsAchievementAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsAchievementAdapter$AchievementViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsAchievementsItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsAchievementAdapter;Lcom/lolaspeak/lolaspeak/databinding/WordsAchievementsItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class AchievementViewHolder extends RecyclerView.ViewHolder {
        private final WordsAchievementsItemBinding binding;
        final /* synthetic */ WordsAchievementAdapter this$0;

        /* compiled from: WordsAchievementAdapter.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AchievementState.values().length];
                try {
                    iArr[AchievementState.COMPLETED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AchievementState.STARTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AchievementState.LOCKED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AchievementViewHolder(WordsAchievementAdapter wordsAchievementAdapter, WordsAchievementsItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = wordsAchievementAdapter;
            this.binding = binding;
            if (this.itemView.getContext() != null) {
                View view = binding.progressBackgroundView;
                BackgroundFactory backgroundFactory = BackgroundFactory.INSTANCE;
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view.setBackground(backgroundFactory.normalTextInput(context, 5.0f, 1.0f));
            }
        }

        public final void bind(final AchievementItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            View view = this.itemView;
            final WordsAchievementAdapter wordsAchievementAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter$AchievementViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WordsAchievementAdapter.AchievementViewHolder.bind$lambda$0(AchievementItem.this, this, wordsAchievementAdapter, view2);
                }
            });
            WordsAchievementsItemBinding wordsAchievementsItemBinding = this.binding;
            ImageView achievementLogo = wordsAchievementsItemBinding.achievementLogo;
            Intrinsics.checkNotNullExpressionValue(achievementLogo, "achievementLogo");
            DownloadImageTask.execute$default(new DownloadImageTask(achievementLogo), item.getImage(), null, 2, null);
            wordsAchievementsItemBinding.inProgressText.setVisibility(8);
            wordsAchievementsItemBinding.inProgressImage.setVisibility(8);
            wordsAchievementsItemBinding.completedImage.setVisibility(8);
            wordsAchievementsItemBinding.progressBackgroundView.setVisibility(8);
            int i = WhenMappings.$EnumSwitchMapping$0[item.getState().ordinal()];
            if (i == 1) {
                wordsAchievementsItemBinding.slash.setVisibility(8);
                wordsAchievementsItemBinding.achievementTotal.setVisibility(8);
                wordsAchievementsItemBinding.achievementCurrent.setVisibility(0);
                wordsAchievementsItemBinding.achievementCurrent.setText(String.valueOf(item.getTotalAmount()));
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                wordsAchievementsItemBinding.slash.setVisibility(8);
                wordsAchievementsItemBinding.achievementCurrent.setVisibility(8);
                wordsAchievementsItemBinding.achievementTotal.setVisibility(0);
                wordsAchievementsItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()));
                return;
            }
            wordsAchievementsItemBinding.slash.setVisibility(0);
            wordsAchievementsItemBinding.achievementCurrent.setVisibility(0);
            wordsAchievementsItemBinding.achievementCurrent.setText(String.valueOf(item.getCompletedAmount()));
            wordsAchievementsItemBinding.achievementTotal.setVisibility(0);
            wordsAchievementsItemBinding.achievementTotal.setText(String.valueOf(item.getTotalAmount()));
            wordsAchievementsItemBinding.inProgressText.setVisibility(0);
            wordsAchievementsItemBinding.inProgressImage.setVisibility(0);
            wordsAchievementsItemBinding.completedImage.setVisibility(0);
            wordsAchievementsItemBinding.progressBackgroundView.setVisibility(0);
            float f = 10000;
            int roundToInt = MathKt.roundToInt(item.getCompletedFraction() * f);
            wordsAchievementsItemBinding.inProgressImage.setImageLevel(MathKt.roundToInt(item.getInProgressFraction() * f) + roundToInt);
            wordsAchievementsItemBinding.completedImage.setImageLevel(roundToInt);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AchievementItem achievementItem, AchievementViewHolder achievementViewHolder, WordsAchievementAdapter wordsAchievementAdapter, View view) {
            if (achievementItem.getState() == AchievementState.COMPLETED) {
                View itemView = achievementViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ViewExtKt.performHapticFeedback(itemView);
            }
            wordsAchievementAdapter.onItemClicked.invoke(achievementItem);
        }
    }

    /* compiled from: WordsAchievementAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsAchievementAdapter$AchievementsDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    static {
        int[] iArr = new int[AchievementState.values().length];
        try {
            iArr[AchievementState.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementState.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementState.LOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementState.values().length];
        try {
            iArr[AchievementState.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementState.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementState.LOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementState.values().length];
        try {
            iArr[AchievementState.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementState.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementState.LOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementState.values().length];
        try {
            iArr[AchievementState.COMPLETED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementState.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementState.LOCKED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
