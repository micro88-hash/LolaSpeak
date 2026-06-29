package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
class FirstLaunchGoodCompanyViewHolder {
    private var xi: ,
    fun FirstLaunchGoodCompanyViewHolder(r3: FirstLaunchGoodCompanyViewBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: ConstraintLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding):void")
    }
    fun playAnimation(): Unit {
        if (itemView.getContext() == null) {
        return
        val f: Float = -UIHelper.dip2px(r0, 140.0f)
        val firstLaunchGoodCompanyViewBinding: FirstLaunchGoodCompanyViewBinding = binding
        firstLaunchGoodCompanyViewBinding.usersView.animate().cancel()
        firstLaunchGoodCompanyViewBinding.usersView.setAlpha(0.0f)
        firstLaunchGoodCompanyViewBinding.usersView.setTranslationY(f)
        firstLaunchGoodCompanyViewBinding.ratingsView.animate().cancel()
        firstLaunchGoodCompanyViewBinding.ratingsView.setAlpha(0.0f)
        firstLaunchGoodCompanyViewBinding.ratingsView.setTranslationY(f)
        firstLaunchGoodCompanyViewBinding.averageRatingView.animate().cancel()
        firstLaunchGoodCompanyViewBinding.averageRatingView.setAlpha(0.0f)
        firstLaunchGoodCompanyViewBinding.averageRatingView.setTranslationY(f)
        firstLaunchGoodCompanyViewBinding.usersView.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).withLayer().withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchGoodCompanyViewHolder.playAnimation$lambda$0$0(FirstLaunchGoodCompanyViewBinding.this)
        }).setStartDelay(300L).start()
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        FirstLaunchGoodCompanyViewHolder.playAnimation$lambda$0$0$0(FirstLaunchGoodCompanyViewBinding.this)
    }
}
