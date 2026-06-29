package com.lolaspeak.lolaspeak.modules.moreaboutcourse.model



class StatsItem {
    private var xi: ,
    private val labelId: Int
    private val percentage: Int
    private val value: Int
    fun StatsItem(i: Int, i2: Int, i3: Int, i4: Int): public {
        labelId = i
        gradientId = i2
        value = i3
        percentage = i4
    }
    fun getLabelId(): Int {
        return labelId
    }
    fun getGradientId(): Int {
        return gradientId
    }
    fun getValue(): Int {
        return value
    }
    fun getPercentage(): Int {
        return percentage
    }
}
