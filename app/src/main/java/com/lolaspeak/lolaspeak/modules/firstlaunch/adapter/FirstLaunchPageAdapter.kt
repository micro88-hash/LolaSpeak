package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchLanguageTestViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchLanguageTestViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchPageAdapter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002'(B\u007f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\fH\u0016J\u0010\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0002H\u0016J\u0010\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0016J\b\u0010%\u001a\u00020\fH\u0016J\u0018\u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006)"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "onItemsSelected", "Lkotlin/Function2;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "", "onNotificationTimeChanged", "", "onNameChanged", "Lkotlin/Function1;", "", "onNameEntered", "Lkotlin/Function0;", "onPersonalizationComplete", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOnItemsSelected", "()Lkotlin/jvm/functions/Function2;", "getOnNotificationTimeChanged", "getOnNameChanged", "()Lkotlin/jvm/functions/Function1;", "getOnNameEntered", "()Lkotlin/jvm/functions/Function0;", "getOnPersonalizationComplete", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewRecycled", "holder", "getItemViewType", "position", "getItemCount", "onBindViewHolder", "FirstLaunchPageViewHolder", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchPageAdapter extends RecyclerView.Adapter<FirstLaunchPageViewHolder> {
    private static final int ITEM_TYPE_GENERIC_LIST = 0;
    private static final int ITEM_TYPE_GOOD_COMPANY = 6;
    private static final int ITEM_TYPE_GOOD_HANDS = 5;
    private static final int ITEM_TYPE_LANGUAGE_TEST = 8;
    private static final int ITEM_TYPE_NAME = 3;
    private static final int ITEM_TYPE_NOTIFICATION_TIME = 1;
    private static final int ITEM_TYPE_PERSONALIZATION = 2;
    private static final int ITEM_TYPE_PRACTICE_GOAL = 7;
    private static final int ITEM_TYPE_SUMMARY = 9;
    private static final int ITEM_TYPE_WELCOME_ABOARD = 4;
    private final Function2<FirstLaunchPageType, List<FirstLaunchListItem>, Unit> onItemsSelected;
    private final Function1<String, Unit> onNameChanged;
    private final Function0<Unit> onNameEntered;
    private final Function2<Integer, Integer, Unit> onNotificationTimeChanged;
    private final Function0<Unit> onPersonalizationComplete;
    private final List<FirstLaunchPageItem> pages;

    /* compiled from: FirstLaunchPageAdapter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FirstLaunchPageType.values().length];
            try {
                iArr[FirstLaunchPageType.HOW_DID_YOU_FIND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirstLaunchPageType.AGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirstLaunchPageType.ENGLISH_LEVEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FirstLaunchPageType.HOWS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FirstLaunchPageType.WHYS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FirstLaunchPageType.STRUGGLES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FirstLaunchPageType.FAVORITE_TOPIC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FirstLaunchPageType.NOTIFICATION_TIME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FirstLaunchPageType.PERSONALIZATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FirstLaunchPageType.NAME.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FirstLaunchPageType.WELCOME_ABOARD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FirstLaunchPageType.GOOD_HANDS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[FirstLaunchPageType.GOOD_COMPANY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[FirstLaunchPageType.PRACTICE_GOAL.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[FirstLaunchPageType.LANGUAGE_TEST.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[FirstLaunchPageType.SUMMARY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FirstLaunchPageAdapter(List<FirstLaunchPageItem> pages, Function2<? super FirstLaunchPageType, ? super List<FirstLaunchListItem>, Unit> onItemsSelected, Function2<? super Integer, ? super Integer, Unit> onNotificationTimeChanged, Function1<? super String, Unit> onNameChanged, Function0<Unit> onNameEntered, Function0<Unit> onPersonalizationComplete) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(onItemsSelected, "onItemsSelected");
        Intrinsics.checkNotNullParameter(onNotificationTimeChanged, "onNotificationTimeChanged");
        Intrinsics.checkNotNullParameter(onNameChanged, "onNameChanged");
        Intrinsics.checkNotNullParameter(onNameEntered, "onNameEntered");
        Intrinsics.checkNotNullParameter(onPersonalizationComplete, "onPersonalizationComplete");
        this.pages = pages;
        this.onItemsSelected = onItemsSelected;
        this.onNotificationTimeChanged = onNotificationTimeChanged;
        this.onNameChanged = onNameChanged;
        this.onNameEntered = onNameEntered;
        this.onPersonalizationComplete = onPersonalizationComplete;
    }

    public final Function2<FirstLaunchPageType, List<FirstLaunchListItem>, Unit> getOnItemsSelected() {
        return this.onItemsSelected;
    }

    public final Function2<Integer, Integer, Unit> getOnNotificationTimeChanged() {
        return this.onNotificationTimeChanged;
    }

    public final Function1<String, Unit> getOnNameChanged() {
        return this.onNameChanged;
    }

    public final Function0<Unit> getOnNameEntered() {
        return this.onNameEntered;
    }

    public final Function0<Unit> getOnPersonalizationComplete() {
        return this.onPersonalizationComplete;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public FirstLaunchPageViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case 1:
                FirstLaunchNotificationTimeViewBinding inflate = FirstLaunchNotificationTimeViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                return new FirstLaunchNotificationTimeViewHolder(inflate, this);
            case 2:
                FirstLaunchPersonalizationViewBinding inflate2 = FirstLaunchPersonalizationViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)");
                return new FirstLaunchPersonalizationViewHolder(inflate2, this);
            case 3:
                FirstLaunchNameViewBinding inflate3 = FirstLaunchNameViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)");
                return new FirstLaunchNameViewHolder(inflate3, this);
            case 4:
                FirstLaunchWelcomeAboardViewBinding inflate4 = FirstLaunchWelcomeAboardViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)");
                return new FirstLaunchWelcomeAboardViewHolder(inflate4);
            case 5:
                FirstLaunchGoodHandsViewBinding inflate5 = FirstLaunchGoodHandsViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)");
                return new FirstLaunchGoodHandsViewHolder(inflate5);
            case 6:
                FirstLaunchGoodCompanyViewBinding inflate6 = FirstLaunchGoodCompanyViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)");
                return new FirstLaunchGoodCompanyViewHolder(inflate6);
            case 7:
                FirstLaunchPracticeGoalViewBinding inflate7 = FirstLaunchPracticeGoalViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)");
                return new FirstLaunchPracticeGoalViewHolder(inflate7, this);
            case 8:
                FirstLaunchLanguageTestViewBinding inflate8 = FirstLaunchLanguageTestViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)");
                return new FirstLaunchLanguageTestViewHolder(inflate8);
            case 9:
                FirstLaunchSummaryViewBinding inflate9 = FirstLaunchSummaryViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate9, "inflate(...)");
                return new FirstLaunchSummaryViewHolder(inflate9);
            default:
                FirstLaunchGenericListViewBinding inflate10 = FirstLaunchGenericListViewBinding.inflate(from, parent, false);
                Intrinsics.checkNotNullExpressionValue(inflate10, "inflate(...)");
                return new FirstLaunchGenericListViewHolder(inflate10, this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(FirstLaunchPageViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled((FirstLaunchPageAdapter) holder);
        if (holder instanceof FirstLaunchWelcomeAboardViewHolder) {
            ((FirstLaunchWelcomeAboardViewHolder) holder).releaseResources();
        } else if (holder instanceof FirstLaunchGoodHandsViewHolder) {
            ((FirstLaunchGoodHandsViewHolder) holder).releaseResources();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        switch (WhenMappings.$EnumSwitchMapping$0[this.pages.get(position).getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return 0;
            case 8:
                return 1;
            case 9:
                return 2;
            case 10:
                return 3;
            case 11:
                return 4;
            case 12:
                return 5;
            case 13:
                return 6;
            case 14:
                return 7;
            case 15:
                return 8;
            case 16:
                return 9;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.pages.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(FirstLaunchPageViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.pages.get(position));
    }

    /* compiled from: FirstLaunchPageAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\b\u0010\n\u001a\u00020\u0007H\u0014¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "applyWindowInsets", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class FirstLaunchPageViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FirstLaunchPageViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }

        public void bind(FirstLaunchPageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            applyWindowInsets();
        }

        protected void applyWindowInsets() {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Insets systemInsets = ContextExtKt.getSystemInsets(context);
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemView.setPadding(itemView.getPaddingLeft(), systemInsets.top, itemView.getPaddingRight(), systemInsets.bottom);
        }
    }
}
