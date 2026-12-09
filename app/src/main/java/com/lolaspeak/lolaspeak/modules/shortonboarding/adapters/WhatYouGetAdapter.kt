package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.asksira.loopingviewpager.LoopingPagerAdapter
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageOneBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageTwoBinding

class WhatYouGetAdapter(
    itemList: List<Int>
) : LoopingPagerAdapter<Int>(itemList, true) {

    override fun inflateView(viewType: Int, container: ViewGroup, listPosition: Int): View {
        return if (listPosition % 2 == 0) {
            ShortOnboardingWhatYouGetPageOneBinding.inflate(
                LayoutInflater.from(container.context),
                container,
                false
            ).root
        } else {
            ShortOnboardingWhatYouGetPageTwoBinding.inflate(
                LayoutInflater.from(container.context),
                container,
                false
            ).root
        }
    }

    override fun bindView(convertView: View, listPosition: Int, viewType: Int) {
    }
}
