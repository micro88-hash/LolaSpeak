package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.CustomTabLayout
import io.sentry.Session
class CustomTabItem : View {
    private var xi: ,
    private var tabAlphaSelected: Float
    private var tabIconNormal: Int
    private var tabIconSelected: Int
    private var tabTag: String
    private var tabTitle: String
    fun CustomTabItem(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun CustomTabItem(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun CustomTabItem(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        tabAlphaNormal = 1.0f
        tabAlphaSelected = 1.0f
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, R.styleable.CustomTabItem)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        try {
        tabTitle = obtainStyledAttributes.getString(R.styleable.CustomTabItem_tabText)
        tabIconNormal = obtainStyledAttributes.getResourceId(R.styleable.CustomTabItem_tabIconNormal, 0)
        tabIconSelected = obtainStyledAttributes.getResourceId(R.styleable.CustomTabItem_tabIconSelected, 0)
        tabTag = obtainStyledAttributes.getString(R.styleable.CustomTabItem_tabTag)
        tabAlphaNormal = obtainStyledAttributes.getFloat(R.styleable.CustomTabItem_tabAlphaNormal, 1.0f)
        tabAlphaSelected = obtainStyledAttributes.getFloat(R.styleable.CustomTabItem_tabAlphaSelected, 1.0f)
        obtainStyledAttributes.recycle()
        setVisibility(8)
        } catch (Throwable th) {
        obtainStyledAttributes.recycle()
        throw th
    }
    fun getTabTitle(): String {
        return tabTitle
    }
    fun getTabIconNormal(): Int {
        return tabIconNormal
    }
    fun getTabIconSelected(): Int {
        return tabIconSelected
    }
    fun getTabTag(): String {
        return tabTag
    }
    fun getTabAlphaNormal(): Float {
        return tabAlphaNormal
    }
    fun getTabAlphaSelected(): Float {
        return tabAlphaSelected
    }
    fun toTabItemData(): TabItem {
        val str: String = tabTitle
        if (str == null) {
        str = ""
        return CustomTabLayout.TabItem(str, tabIconNormal, tabIconSelected, tabTag, tabAlphaNormal, tabAlphaSelected)
    }
}
