package com.lolaspeak.lolaspeak.modules.leaderboard.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.util.Property
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.LeaderboardComponentBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.RecyclerViewCollapsingHeaderHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardLeagueItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.adapters.LeaderboardUserItemAdapter
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
import io.sentry.rrweb.RRWebSpanEvent
import java.util.ArrayList
import java.util.Collection
import java.util.Date
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.jvm.internal.Ref
import kotlin.ranges.RangesKt
class LeaderboardComponent : ConstraintLayout {
    private var xi: ,
    private var collapsedTriggerHeight: Int
    private val leaderboardLeagueItemAdapter: LeaderboardLeagueItemAdapter
    private val leaderboardUserItemAdapter: LeaderboardUserItemAdapter
    private val starImageAnimator: ObjectAnimator
    private val starImageCollapsedAnimator: ObjectAnimator
    fun LeaderboardComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun LeaderboardComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun LeaderboardComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: LeaderboardComponentBinding = LeaderboardComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val leaderboardLeagueItemAdapter: LeaderboardLeagueItemAdapter = LeaderboardLeagueItemAdapter()
        leaderboardLeagueItemAdapter = leaderboardLeagueItemAdapter
        val leaderboardUserItemAdapter: LeaderboardUserItemAdapter = LeaderboardUserItemAdapter()
        leaderboardUserItemAdapter = leaderboardUserItemAdapter
        collapsedTriggerHeight = UIHelper.dip2px(context, 96.0f)
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        Intrinsics.checkNotNullExpressionValue(ofFloat, "apply(...)")
        starImageAnimator = ofFloat
        val ofFloat2: ObjectAnimator = ObjectAnimator.ofFloat(inflate.starImageCollapsed, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat2.setDuration(30000L)
        ofFloat2.setRepeatCount(-1)
        ofFloat2.setInterpolator(LinearInterpolator())
        ofFloat2.start()
        Intrinsics.checkNotNullExpressionValue(ofFloat2, "apply(...)")
        starImageCollapsedAnimator = ofFloat2
        inflate.leaguesViewPager.setAdapter(leaderboardLeagueItemAdapter)
        inflate.leaguesViewPager.setUserInputEnabled(false)
        val childAt: View = inflate.leaguesViewPager.getChildAt(0)
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        ((RecyclerView) childAt).setOverScrollMode(2)
        val f: Float = 0.45f
        val dip2px: Int = UIHelper.dip2px(context, ((1 - 0.45f) * 70.0f) / 2.0f)
        val width: Float = ((ContextExtKt.getFullScreenSize(context).getWidth() / 2.0f) - UIHelper.dip2px(context, 107.45f)) / 3.0f
        inflate.leaguesViewPager.setPageTransformer(ViewPager2.PageTransformer() {             override // androidx.viewpager2.widget.ViewPager2.PageTransformer
        void transformPage(View view, float f2) {
        LeaderboardComponent.lambda$0$2(f, dip2px, width, this, view, f2)
        })
        inflate.usersRecyclerView.setLayoutManager(LinearLayoutManager(context))
        inflate.usersRecyclerView.setItemAnimator(null)
        inflate.usersRecyclerView.setAdapter(leaderboardUserItemAdapter)
    }
    fun setData(endTimestamp: Long, leagues: List<LeaderboardLeagueItem>, users: List<LeaderboardUserItem>): Unit {
        String quantityString
        Object obj
        String str
        val time: Long = endTimestamp - Date().getTime()
        if (time < 3600000) {
        val i: Int = (int) (time / 60000)
        quantityString = getResources().getQuantityString(R.plurals.common_plural_minutes_left, i, Integer.valueOf(i))
        } else if (time < 86400000) {
        val i2: Int = (int) (time / 3600000)
        quantityString = getResources().getQuantityString(R.plurals.common_plural_hours_left, i2, Integer.valueOf(i2))
        } else {
        val i3: Int = (int) (time / 86400000)
        quantityString = getResources().getQuantityString(R.plurals.common_plural_days_left, i3, Integer.valueOf(i3))
        Intrinsics.checkNotNull(quantityString)
        val objectRef: ObjectRef = Ref.ObjectRef()
        objectRef.element = toMutableList((Collection) users)
        val it: Iterator<T> = users.iterator()
        while (true) {
        if (it.hasNext()) {
        obj = it.next()
        if (((LeaderboardUserItem) obj).getMe()) {
        break
        } else {
        obj = null
        break
        val leaderboardUserItem: LeaderboardUserItem = (LeaderboardUserItem) obj
        val leaderboardComponentBinding: LeaderboardComponentBinding = binding
        leaderboardComponentBinding.timeLeftView.setText(quantityString)
        val i4: Int = 0
        if (!leagues.isEmpty()) {
        leaderboardComponentBinding.leaguesViewPager.setOffscreenPageLimit(leagues.size())
        val it2: Iterator<LeaderboardLeagueItem> = leagues.iterator()
        val i5: Int = 0
        while (true) {
        if (!it2.hasNext()) {
        i5 = -1
        break
        } else if (it2.next().getCurrent()) {
        break
        } else {
        i5++
        val valueOf: Integer = Integer.valueOf(i5)
        if (valueOf.intValue() == -1) {
        valueOf = null
        val intValue: Int = valueOf != null ? valueOf.intValue() : 0
        val leaderboardLeagueItem: LeaderboardLeagueItem = (LeaderboardLeagueItem) getOrNull(leagues, intValue)
        if (leaderboardLeagueItem == null || (str = leaderboardLeagueItem.getName()) == null) {
        str = ""
        val str2: String = str
        leaderboardComponentBinding.leagueTitle.setText(str2)
        leaderboardComponentBinding.leagueTitleCollapsed.setText(str2)
        val leagueImageCollapsed: ImageView = leaderboardComponentBinding.leagueImageCollapsed
        Intrinsics.checkNotNullExpressionValue(leagueImageCollapsed, "leagueImageCollapsed")
        DownloadImageTask.execute$default(DownloadImageTask(leagueImageCollapsed), leaderboardLeagueItem != null ? leaderboardLeagueItem.getImage() : null, null, 2, null)
        leaderboardLeagueItemAdapter.submitList(leagues, Runnable() {                 override // java.lang.Runnable
        void run() {
        LeaderboardComponent.setData$lambda$1$2(LeaderboardComponentBinding.this, intValue)
        })
        leaderboardComponentBinding.hintTextView.setVisibility(8)
        leaderboardComponentBinding.noXpItemView.getRoot().setVisibility(8)
        if (leaderboardUserItem != null && getContext() != null) {
        if (leaderboardUserItem.getXp() == 0) {
        leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_complete_lesson)
        leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.m_white_08))
        leaderboardComponentBinding.hintTextView.setVisibility(0)
        ((List) objectRef.element).remove(leaderboardUserItem)
        val iterable: Iterable = (Iterable) objectRef.element
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(iterable, 10))
        val i6: Int = 0
        for (Object obj2 : iterable) {
        val i7: Int = i6 + 1
        if (i6 < 0) {
        throwIndexOverflow()
        arrayList.add(LeaderboardUserItem.copy$default((LeaderboardUserItem) obj2, 0, null, null, 0, null, false, i7, false, 191, null))
        i6 = i7
        objectRef.element = toMutableList((Collection) arrayList)
        leaderboardComponentBinding.noXpItemView.getRoot().setVisibility(0)
        leaderboardComponentBinding.noXpItemView.noXpNameTextView.setText(getResources().getString(R.string.screen_leaderboard_you, leaderboardUserItem.getName()))
        val noXpAvatarView: ImageView = leaderboardComponentBinding.noXpItemView.noXpAvatarView
        Intrinsics.checkNotNullExpressionValue(noXpAvatarView, "noXpAvatarView")
        DownloadImageTask.execute$default(DownloadImageTask(noXpAvatarView), leaderboardUserItem.getAvatar(), null, 2, null)
        } else {
        val position: Int = leaderboardUserItem.getPosition()
        if (4 <= position && position < 6) {
        leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_in_the_top_5)
        leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.m_white_08))
        leaderboardComponentBinding.hintTextView.setVisibility(0)
        } else if (leaderboardUserItem.getZone() == LeaderboardZone.DEMOTION) {
        leaderboardComponentBinding.hintTextView.setText(R.string.screen_leaderboard_close_to_dropping_out)
        leaderboardComponentBinding.hintTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.warnings_red))
        leaderboardComponentBinding.hintTextView.setVisibility(0)
        val iterable2: Iterable = (Iterable) objectRef.element
        val arrayList2: ArrayList = ArrayList()
        for (Object obj3 : iterable2) {
        if (((LeaderboardUserItem) obj3).getZone() == LeaderboardZone.PROMOTION) {
        arrayList2.add(obj3)
        val mutableList: List = toMutableList((Collection) arrayList2)
        val iterable3: Iterable = (Iterable) objectRef.element
        val arrayList3: ArrayList = ArrayList()
        for (Object obj4 : iterable3) {
        if (((LeaderboardUserItem) obj4).getZone() == LeaderboardZone.MIDDLE) {
        arrayList3.add(obj4)
        val arrayList4: ArrayList = arrayList3
        val iterable4: Iterable = (Iterable) objectRef.element
        val arrayList5: ArrayList = ArrayList()
        for (Object obj5 : iterable4) {
        if (((LeaderboardUserItem) obj5).getZone() == LeaderboardZone.DEMOTION) {
        arrayList5.add(obj5)
        val mutableList2: List = toMutableList((Collection) arrayList5)
        val list: List = mutableList
        if (!list.isEmpty()) {
        mutableList.add(LeaderboardUserItem(-1, LeaderboardZone.PROMOTION))
        val i8: Int = 0
        for (Object obj6 : mutableList) {
        val i9: Int = i8 + 1
        if (i8 < 0) {
        throwIndexOverflow()
        val leaderboardUserItem2: LeaderboardUserItem = (LeaderboardUserItem) obj6
        leaderboardUserItem2.setTopColorFraction(i8 / mutableList.size())
        leaderboardUserItem2.setBottomColorFraction(i9 / mutableList.size())
        i8 = i9
        if (!mutableList2.isEmpty()) {
        mutableList2.add(0, LeaderboardUserItem(-2, LeaderboardZone.DEMOTION))
        for (Object obj7 : mutableList2) {
        val i10: Int = i4 + 1
        if (i4 < 0) {
        throwIndexOverflow()
        val leaderboardUserItem3: LeaderboardUserItem = (LeaderboardUserItem) obj7
        leaderboardUserItem3.setTopColorFraction(i4 / mutableList2.size())
        leaderboardUserItem3.setBottomColorFraction(i10 / mutableList2.size())
        i4 = i10
        val plus: List = plus((Collection) plus((Collection) list, (Iterable) arrayList4), (Iterable) mutableList2)
        leaderboardUserItemAdapter.submitList(plus, Runnable() {             override // java.lang.Runnable
        void run() {
        LeaderboardComponent.setData$lambda$7(LeaderboardUserItem.this, plus, this)
        })
    }
    fun centerUserItem(recyclerView: RecyclerView, position: Int): Unit {
        val layoutManager: LayoutManager = recyclerView.getLayoutManager()
        val linearLayoutManager: LinearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null
        if (linearLayoutManager == null) {
        return
        if (position >= linearLayoutManager.findFirstVisibleItemPosition()) {
        position += 2
        recyclerView.smoothScrollToPosition(position)
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        starImageAnimator.cancel()
        starImageCollapsedAnimator.cancel()
    }
}
