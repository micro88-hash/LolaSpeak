package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageOneBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageTwoBinding
import java.util.List
class WhatYouGetAdapter : LoopingPagerAdapter<Integer> {
    private var xi: ,
    fun WhatYouGetAdapter(itemList: List<Integer>): public {
        super(itemList, true)
    }
    fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        if (listPosition % 2 == 0) {
        val inflate: ShortOnboardingWhatYouGetPageOneBinding = ShortOnboardingWhatYouGetPageOneBinding.inflate(LayoutInflater.from(container.getContext()), container, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val root: LinearLayout = inflate.getRoot()
        Intrinsics.checkNotNull(root)
        return root
        val inflate2: ShortOnboardingWhatYouGetPageTwoBinding = ShortOnboardingWhatYouGetPageTwoBinding.inflate(LayoutInflater.from(container.getContext()), container, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        val root2: LinearLayout = inflate2.getRoot()
        Intrinsics.checkNotNull(root2)
        return root2
    }
}
