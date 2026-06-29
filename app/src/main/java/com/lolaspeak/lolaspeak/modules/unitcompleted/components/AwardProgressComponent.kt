package com.lolaspeak.lolaspeak.modules.unitcompleted.components;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.AwardProgressComponentBinding;
import com.lolaspeak.lolaspeak.databinding.AwardProgressItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AwardProgressComponent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/AwardProgressComponentBinding;", "setData", "", "items", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "AwardProgressAdapter", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AwardProgressComponent extends ConstraintLayout {
    private final AwardProgressComponentBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AwardProgressComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AwardProgressComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwardProgressComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        AwardProgressComponentBinding inflate = AwardProgressComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setBackgroundResource(R.drawable.bg_award_progress_gradient);
        inflate.awardProgressRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        inflate.awardProgressRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(UIHelper.dip2px(context, 24.0f), 0, false, 6, null));
    }

    public /* synthetic */ AwardProgressComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(List<AchievementItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        RecyclerView recyclerView = this.binding.awardProgressRecyclerView;
        AwardProgressAdapter awardProgressAdapter = new AwardProgressAdapter();
        awardProgressAdapter.submitList(items);
        recyclerView.setAdapter(awardProgressAdapter);
    }

    /* compiled from: AwardProgressComponent.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent$AwardProgressAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent$AwardProgressAdapter$AwardProgressViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "AwardProgressViewHolder", "AchievementsDiffCallBack", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class AwardProgressAdapter extends ListAdapter<AchievementItem, AwardProgressViewHolder> {
        public AwardProgressAdapter() {
            super(new AchievementsDiffCallBack());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public AwardProgressViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            AwardProgressItemBinding inflate = AwardProgressItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new AwardProgressViewHolder(this, inflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(AwardProgressViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            AchievementItem item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            holder.bind(item);
        }

        /* compiled from: AwardProgressComponent.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent$AwardProgressAdapter$AwardProgressViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/AwardProgressItemBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent$AwardProgressAdapter;Lcom/lolaspeak/lolaspeak/databinding/AwardProgressItemBinding;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private final class AwardProgressViewHolder extends RecyclerView.ViewHolder {
            private final AwardProgressItemBinding binding;
            final /* synthetic */ AwardProgressAdapter this$0;

            /* compiled from: AwardProgressComponent.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AchievementKind.values().length];
                    try {
                        iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AwardProgressViewHolder(AwardProgressAdapter awardProgressAdapter, AwardProgressItemBinding binding) {
                super(binding.getRoot());
                Intrinsics.checkNotNullParameter(binding, "binding");
                this.this$0 = awardProgressAdapter;
                this.binding = binding;
            }

            public final void bind(AchievementItem item) {
                int i;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(item, "item");
                ImageView awardLogo = this.binding.awardLogo;
                Intrinsics.checkNotNullExpressionValue(awardLogo, "awardLogo");
                DownloadImageTask.execute$default(new DownloadImageTask(awardLogo), item.getImage(), null, 2, null);
                this.binding.awardLevel.setText(this.itemView.getResources().getString(R.string.achievements_level, Integer.valueOf(item.getLevel())));
                GradientProgress awardProgress = this.binding.awardProgress;
                Intrinsics.checkNotNullExpressionValue(awardProgress, "awardProgress");
                GradientProgress.setProgress$default(awardProgress, 100 * item.getProgress(), 0L, null, 6, null);
                switch (WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]) {
                    case 1:
                        i = 0;
                        break;
                    case 2:
                        i = R.string.achievements_lord_of_time_title;
                        break;
                    case 3:
                        i = R.string.achievements_pronunciation_guru_title;
                        break;
                    case 4:
                        i = R.string.achievements_speaking_master_title;
                        break;
                    case 5:
                        i = R.string.achievements_streak_power_title;
                        break;
                    case 6:
                        i = R.string.achievements_word_wizard_title;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (i != 0) {
                    this.binding.awardKind.setText(this.itemView.getResources().getString(i));
                }
                Resources resources = this.itemView.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                if (ResourcesExtKt.isRtl(resources)) {
                    str = item.getTotalAmount() + DomExceptionUtils.SEPARATOR + item.getCurrentAmount();
                } else {
                    str = item.getCurrentAmount() + DomExceptionUtils.SEPARATOR + item.getTotalAmount();
                }
                String str3 = str;
                switch (WhenMappings.$EnumSwitchMapping$0[item.getKind().ordinal()]) {
                    case 1:
                        str2 = "";
                        break;
                    case 2:
                        String quantityString = this.itemView.getResources().getQuantityString(R.plurals.common_plural_minutes, item.getTotalAmount(), str3);
                        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                        str2 = this.itemView.getResources().getString(R.string.achievements_lord_of_time_result, quantityString);
                        Intrinsics.checkNotNull(str2);
                        break;
                    case 3:
                        String quantityString2 = this.itemView.getResources().getQuantityString(R.plurals.common_plural_phrases, item.getTotalAmount(), str3);
                        Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                        str2 = this.itemView.getResources().getString(R.string.achievements_pronunciation_guru_result, quantityString2);
                        Intrinsics.checkNotNull(str2);
                        break;
                    case 4:
                        String quantityString3 = this.itemView.getResources().getQuantityString(R.plurals.common_plural_unique_words, item.getTotalAmount(), str3);
                        Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                        str2 = this.itemView.getResources().getString(R.string.achievements_speaking_master_result, quantityString3);
                        Intrinsics.checkNotNull(str2);
                        break;
                    case 5:
                        String quantityString4 = this.itemView.getResources().getQuantityString(R.plurals.common_plural_days, item.getTotalAmount(), str3);
                        Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
                        str2 = this.itemView.getResources().getString(R.string.achievements_streak_power_result, quantityString4);
                        Intrinsics.checkNotNull(str2);
                        break;
                    case 6:
                        String string = this.itemView.getResources().getString(R.string.screen_words_progress_amount_learned);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        str2 = str3 + " " + lowerCase;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                SpannableString spannableString = new SpannableString(str2);
                SpannableString spannableString2 = spannableString;
                int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, str3, 0, false, 6, (Object) null);
                spannableString.setSpan(new ForegroundColorSpan(-1), indexOf$default, str3.length() + indexOf$default, 33);
                this.binding.awardStats.setText(spannableString2, TextView.BufferType.SPANNABLE);
            }
        }

        /* compiled from: AwardProgressComponent.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/AwardProgressComponent$AwardProgressAdapter$AchievementsDiffCallBack;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "<init>", "()V", "areItemsTheSame", "", "oldItem", "newItem", "areContentsTheSame", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class AchievementsDiffCallBack extends DiffUtil.ItemCallback<AchievementItem> {
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areItemsTheSame(AchievementItem oldItem, AchievementItem newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return oldItem.getCourseId() == newItem.getCourseId();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public boolean areContentsTheSame(AchievementItem oldItem, AchievementItem newItem) {
                Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                Intrinsics.checkNotNullParameter(newItem, "newItem");
                return Intrinsics.areEqual(oldItem, newItem);
            }
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementKind.values().length];
        try {
            iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
            }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementKind.values().length];
        try {
            iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
            }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementKind.values().length];
        try {
            iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
            }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AchievementKind.values().length];
        try {
            iArr[AchievementKind.LOSCAR_AWARDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AchievementKind.LORD_OF_TIME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AchievementKind.PRONUNCIATION_GURU.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AchievementKind.SPEAKING_MASTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[AchievementKind.STREAKS_POWER.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[AchievementKind.UNSPEAKABLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
            }

}
