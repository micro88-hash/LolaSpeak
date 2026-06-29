package com.lolaspeak.lolaspeak.modules.leaderboard.components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.LeaderboardComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardLeagueItemAdapter;
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardUserItemAdapter;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import io.sentry.rrweb.RRWebSpanEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* compiled from: LeaderboardComponent.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0017J*\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eJ\u0018\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0007H\u0002J\b\u0010&\u001a\u00020\u0017H\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/components/LeaderboardComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/LeaderboardComponentBinding;", "getBinding", "()Lcom/lolaspeak/lolaspeak/databinding/LeaderboardComponentBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "starImageCollapsedAnimator", "leaderboardLeagueItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardLeagueItemAdapter;", "leaderboardUserItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/adapters/LeaderboardUserItemAdapter;", "collapsedTriggerHeight", "setTopPadding", "", "topPadding", "initCollapsableHeader", "setData", "end_timestamp", "", "leagues", "", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardLeagueItem;", "users", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "centerUserItem", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "position", "onDetachedFromWindow", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardComponent extends ConstraintLayout {
    private final LeaderboardComponentBinding binding;
    private int collapsedTriggerHeight;
    private final LeaderboardLeagueItemAdapter leaderboardLeagueItemAdapter;
    private final LeaderboardUserItemAdapter leaderboardUserItemAdapter;
    private final ObjectAnimator starImageAnimator;
    private final ObjectAnimator starImageCollapsedAnimator;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LeaderboardComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LeaderboardComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LeaderboardComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LeaderboardComponentBinding inflate = LeaderboardComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LeaderboardLeagueItemAdapter leaderboardLeagueItemAdapter = new LeaderboardLeagueItemAdapter();
        this.leaderboardLeagueItemAdapter = leaderboardLeagueItemAdapter;
        LeaderboardUserItemAdapter leaderboardUserItemAdapter = new LeaderboardUserItemAdapter();
        this.leaderboardUserItemAdapter = leaderboardUserItemAdapter;
        this.collapsedTriggerHeight = UIHelper.dip2px(context, 96.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)");
        this.starImageAnimator = ofFloat;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(inflate.starImageCollapsed, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat2.setDuration(30000L);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.start();
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "apply(...)");
        this.starImageCollapsedAnimator = ofFloat2;
        inflate.leaguesViewPager.setAdapter(leaderboardLeagueItemAdapter);
        inflate.leaguesViewPager.setUserInputEnabled(false);
        View childAt = inflate.leaguesViewPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        final float f = 0.45f;
        final int dip2px = UIHelper.dip2px(context, ((1 - 0.45f) * 70.0f) / 2.0f);
        final float width = ((ContextExtKt.getFullScreenSize(context).getWidth() / 2.0f) - UIHelper.dip2px(context, 107.45f)) / 3.0f;
        inflate.leaguesViewPager.setPageTransformer(new ViewPager2.PageTransformer() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent$$ExternalSyntheticLambda2
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f2) {
                LeaderboardComponent.lambda$0$2(f, dip2px, width, this, view, f2);
            }
        });
        inflate.usersRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        inflate.usersRecyclerView.setItemAnimator(null);
        inflate.usersRecyclerView.setAdapter(leaderboardUserItemAdapter);
    }

    public /* synthetic */ LeaderboardComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final LeaderboardComponentBinding getBinding() {
        return this.binding;
    }

    static final void lambda$0$2(float f, int i, float f2, LeaderboardComponent leaderboardComponent, View page, float f3) {
        Intrinsics.checkNotNullParameter(page, "page");
        float coerceIn = RangesKt.coerceIn(f3, -1.0f, 1.0f);
        float abs = (1 - Math.abs(coerceIn)) + (f * Math.abs(coerceIn));
        page.setScaleX(abs);
        page.setScaleY(abs);
        float f4 = i;
        float f5 = ((coerceIn * f4) - ((2 * f3) * f4)) + (f3 * f2);
        Intrinsics.checkNotNullExpressionValue(leaderboardComponent.getResources(), "getResources(...)");
        page.setTranslationX(f5 * ResourcesExtKt.getLayoutDirectionSign(r3));
    }

    public final void setTopPadding(int topPadding) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        LeaderboardComponentBinding leaderboardComponentBinding = this.binding;
        RecyclerView usersRecyclerView = leaderboardComponentBinding.usersRecyclerView;
        Intrinsics.checkNotNullExpressionValue(usersRecyclerView, "usersRecyclerView");
        RecyclerView recyclerView = usersRecyclerView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), UIHelper.dip2px(context, 230.0f) + topPadding, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        ConstraintLayout expandedHeader = leaderboardComponentBinding.expandedHeader;
        Intrinsics.checkNotNullExpressionValue(expandedHeader, "expandedHeader");
        ConstraintLayout constraintLayout = expandedHeader;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), topPadding, constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        ConstraintLayout expandedHeader2 = leaderboardComponentBinding.expandedHeader;
        Intrinsics.checkNotNullExpressionValue(expandedHeader2, "expandedHeader");
        ConstraintLayout constraintLayout2 = expandedHeader2;
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = UIHelper.dip2px(context, 230.0f) + topPadding;
            constraintLayout2.setLayoutParams(layoutParams);
            ConstraintLayout collapsedHeaderContent = leaderboardComponentBinding.collapsedHeaderContent;
            Intrinsics.checkNotNullExpressionValue(collapsedHeaderContent, "collapsedHeaderContent");
            ConstraintLayout constraintLayout3 = collapsedHeaderContent;
            constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), topPadding, constraintLayout3.getPaddingRight(), constraintLayout3.getPaddingBottom());
            ConstraintLayout collapsedHeaderContent2 = leaderboardComponentBinding.collapsedHeaderContent;
            Intrinsics.checkNotNullExpressionValue(collapsedHeaderContent2, "collapsedHeaderContent");
            ConstraintLayout constraintLayout4 = collapsedHeaderContent2;
            ViewGroup.LayoutParams layoutParams2 = constraintLayout4.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = UIHelper.dip2px(context, 80.0f) + topPadding;
                constraintLayout4.setLayoutParams(layoutParams2);
                this.collapsedTriggerHeight = UIHelper.dip2px(context, 96.0f) + topPadding;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void initCollapsableHeader() {
        RecyclerViewCollapsingHeaderHelper recyclerViewCollapsingHeaderHelper = RecyclerViewCollapsingHeaderHelper.INSTANCE;
        RecyclerView usersRecyclerView = this.binding.usersRecyclerView;
        Intrinsics.checkNotNullExpressionValue(usersRecyclerView, "usersRecyclerView");
        ConstraintLayout expandedHeader = this.binding.expandedHeader;
        Intrinsics.checkNotNullExpressionValue(expandedHeader, "expandedHeader");
        LinearLayout collapsedHeader = this.binding.collapsedHeader;
        Intrinsics.checkNotNullExpressionValue(collapsedHeader, "collapsedHeader");
        recyclerViewCollapsingHeaderHelper.setup(usersRecyclerView, expandedHeader, collapsedHeader, Integer.valueOf(this.collapsedTriggerHeight));
    }

    /* JADX WARN: Type inference failed for: r1v36, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v12, types: [T, java.util.List] */
    public final void setData(long endTimestamp, List<LeaderboardLeagueItem> leagues, List<LeaderboardUserItem> users) {
        String quantityString;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(users, "users");
        long time = endTimestamp - new Date().getTime();
        if (time < 3600000) {
            int i = (int) (time / 60000);
            quantityString = getResources().getQuantityString(R.plurals.common_plural_minutes_left, i, Integer.valueOf(i));
        } else if (time < 86400000) {
            int i2 = (int) (time / 3600000);
            quantityString = getResources().getQuantityString(R.plurals.common_plural_hours_left, i2, Integer.valueOf(i2));
        } else {
            int i3 = (int) (time / 86400000);
            quantityString = getResources().getQuantityString(R.plurals.common_plural_days_left, i3, Integer.valueOf(i3));
        }
        Intrinsics.checkNotNull(quantityString);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.toMutableList((Collection) users);
        Iterator<T> it = users.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((LeaderboardUserItem) obj).getMe()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        final LeaderboardUserItem leaderboardUserItem = (LeaderboardUserItem) obj;
        final LeaderboardComponentBinding leaderboardComponentBinding = this.binding;
        leaderboardComponentBinding.timeLeftView.setText(quantityString);
        int i4 = 0;
        if (!leagues.isEmpty()) {
            leaderboardComponentBinding.leaguesViewPager.setOffscreenPageLimit(leagues.size());
            Iterator<LeaderboardLeagueItem> it2 = leagues.iterator();
            int i5 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i5 = -1;
                    break;
                } else if (it2.next().getCurrent()) {
                    break;
                } else {
                    i5++;
                }
            }
            Integer valueOf = Integer.valueOf(i5);
            if (valueOf.intValue() == -1) {
                valueOf = null;
            }
            final int intValue = valueOf != null ? valueOf.intValue() : 0;
            LeaderboardLeagueItem leaderboardLeagueItem = (LeaderboardLeagueItem) CollectionsKt.getOrNull(leagues, intValue);
            if (leaderboardLeagueItem == null || (str = leaderboardLeagueItem.getName()) == null) {
                str = "";
            }
            String str2 = str;
            leaderboardComponentBinding.leagueTitle.setText(str2);
            leaderboardComponentBinding.leagueTitleCollapsed.setText(str2);
            ImageView leagueImageCollapsed = leaderboardComponentBinding.leagueImageCollapsed;
            Intrinsics.checkNotNullExpressionValue(leagueImageCollapsed, "leagueImageCollapsed");
            DownloadImageTask.execute$default(new DownloadImageTask(leagueImageCollapsed), leaderboardLeagueItem != null ? leaderboardLeagueItem.getImage() : null, null, 2, null);
            this.leaderboardLeagueItemAdapter.submitList(leagues, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LeaderboardComponent.setData$lambda$1$2(LeaderboardComponentBinding.this, intValue);
                }
            });
        }
        leaderboardComponentBinding.hintTextView.setVisibility(8);
        leaderboardComponentBinding.noXpItemView.getRoot().setVisibility(8);
        if (leaderboardUserItem != null && getContext() != null) {
            if (leaderboardUserItem.getXp() == 0) {
                leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_complete_lesson);
                leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.m_white_08));
                leaderboardComponentBinding.hintTextView.setVisibility(0);
                ((List) objectRef.element).remove(leaderboardUserItem);
                Iterable iterable = (Iterable) objectRef.element;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                int i6 = 0;
                for (Object obj2 : iterable) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add(LeaderboardUserItem.copy$default((LeaderboardUserItem) obj2, 0, null, null, 0, null, false, i7, false, 191, null));
                    i6 = i7;
                }
                objectRef.element = CollectionsKt.toMutableList((Collection) arrayList);
                leaderboardComponentBinding.noXpItemView.getRoot().setVisibility(0);
                leaderboardComponentBinding.noXpItemView.noXpNameTextView.setText(getResources().getString(R.string.screen_leaderboard_you, leaderboardUserItem.getName()));
                ImageView noXpAvatarView = leaderboardComponentBinding.noXpItemView.noXpAvatarView;
                Intrinsics.checkNotNullExpressionValue(noXpAvatarView, "noXpAvatarView");
                DownloadImageTask.execute$default(new DownloadImageTask(noXpAvatarView), leaderboardUserItem.getAvatar(), null, 2, null);
            } else {
                int position = leaderboardUserItem.getPosition();
                if (4 <= position && position < 6) {
                    leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_in_the_top_5);
                    leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.m_white_08));
                    leaderboardComponentBinding.hintTextView.setVisibility(0);
                } else if (leaderboardUserItem.getZone() == LeaderboardZone.DEMOTION) {
                    leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_close_to_dropping_out);
                    leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.warnings_red));
                    leaderboardComponentBinding.hintTextView.setVisibility(0);
                }
            }
        }
        Iterable iterable2 = (Iterable) objectRef.element;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : iterable2) {
            if (((LeaderboardUserItem) obj3).getZone() == LeaderboardZone.PROMOTION) {
                arrayList2.add(obj3);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList2);
        Iterable iterable3 = (Iterable) objectRef.element;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : iterable3) {
            if (((LeaderboardUserItem) obj4).getZone() == LeaderboardZone.MIDDLE) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = arrayList3;
        Iterable iterable4 = (Iterable) objectRef.element;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : iterable4) {
            if (((LeaderboardUserItem) obj5).getZone() == LeaderboardZone.DEMOTION) {
                arrayList5.add(obj5);
            }
        }
        List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList5);
        List list = mutableList;
        if (!list.isEmpty()) {
            mutableList.add(new LeaderboardUserItem(-1, LeaderboardZone.PROMOTION));
            int i8 = 0;
            for (Object obj6 : mutableList) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LeaderboardUserItem leaderboardUserItem2 = (LeaderboardUserItem) obj6;
                leaderboardUserItem2.setTopColorFraction(i8 / mutableList.size());
                leaderboardUserItem2.setBottomColorFraction(i9 / mutableList.size());
                i8 = i9;
            }
        }
        if (!mutableList2.isEmpty()) {
            mutableList2.add(0, new LeaderboardUserItem(-2, LeaderboardZone.DEMOTION));
            for (Object obj7 : mutableList2) {
                int i10 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LeaderboardUserItem leaderboardUserItem3 = (LeaderboardUserItem) obj7;
                leaderboardUserItem3.setTopColorFraction(i4 / mutableList2.size());
                leaderboardUserItem3.setBottomColorFraction(i10 / mutableList2.size());
                i4 = i10;
            }
        }
        final List plus = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) list, (Iterable) arrayList4), (Iterable) mutableList2);
        this.leaderboardUserItemAdapter.submitList(plus, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                LeaderboardComponent.setData$lambda$7(LeaderboardUserItem.this, plus, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$1$2(LeaderboardComponentBinding leaderboardComponentBinding, int i) {
        leaderboardComponentBinding.leaguesViewPager.setCurrentItem(i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setData$lambda$7(LeaderboardUserItem leaderboardUserItem, List list, final LeaderboardComponent leaderboardComponent) {
        final int indexOf;
        if (leaderboardUserItem == null || leaderboardUserItem.getXp() == 0 || (indexOf = list.indexOf(leaderboardUserItem)) == -1) {
            return;
        }
        LeaderboardComponent leaderboardComponent2 = leaderboardComponent;
        if (leaderboardComponent2.isLaidOut() && !leaderboardComponent2.isLayoutRequested()) {
            RecyclerView usersRecyclerView = leaderboardComponent.getBinding().usersRecyclerView;
            Intrinsics.checkNotNullExpressionValue(usersRecyclerView, "usersRecyclerView");
            leaderboardComponent.centerUserItem(usersRecyclerView, indexOf);
            return;
        }
        leaderboardComponent2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent$setData$lambda$7$$inlined$doOnLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                view.removeOnLayoutChangeListener(this);
                LeaderboardComponent leaderboardComponent3 = LeaderboardComponent.this;
                RecyclerView usersRecyclerView2 = leaderboardComponent3.getBinding().usersRecyclerView;
                Intrinsics.checkNotNullExpressionValue(usersRecyclerView2, "usersRecyclerView");
                leaderboardComponent3.centerUserItem(usersRecyclerView2, indexOf);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void centerUserItem(RecyclerView recyclerView, int position) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        if (position >= linearLayoutManager.findFirstVisibleItemPosition()) {
            position += 2;
        }
        recyclerView.smoothScrollToPosition(position);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.starImageAnimator.cancel();
        this.starImageCollapsedAnimator.cancel();
    }
}
