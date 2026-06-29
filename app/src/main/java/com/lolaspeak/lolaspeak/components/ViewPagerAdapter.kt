package com.lolaspeak.lolaspeak.components

import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import java.util.List
class ViewPagerAdapter : PagerAdapter {
    private var xi: ,
    private val pages: List<View>
    fun isViewFromObject(arg0: View, arg1: Any): Boolean {
        val arg0: return == arg1
    }
    fun ViewPagerAdapter(pages: List<View>, z: Boolean): public {
        pages = pages
        isRtl = z
    }
    fun instantiateItem(container: ViewGroup, position: Int): Any {
        if (isRtl) {
        position = (pages.size() - 1) - position
        val view: View = pages.get(position)
        container.addView(view)
        return view
    }
    fun getCount(): Int {
        return pages.size()
    }
    fun destroyItem(container: ViewGroup, position: Int, object: Any): Unit {
        container.removeView((View) object)
    }
}
