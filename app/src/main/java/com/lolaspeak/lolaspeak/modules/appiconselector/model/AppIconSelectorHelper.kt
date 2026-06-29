package com.lolaspeak.lolaspeak.modules.appiconselector.model

import com.lolaspeak.lolaspeak.R
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
object AppIconSelectorHelper {
    private var xi: ,
    fun AppIconSelectorHelper(): private {

    }
    fun getAppIcons(): List<AppIcon> {
        return appIcons
    }
    fun hasIcon(iconId: Int): Boolean {
        val it: Iterator<AppIcon> = appIcons.iterator()
        val i: Int = 0
        while (true) {
        if (!it.hasNext()) {
        i = -1
        break
        if (it.next().getId() == iconId) {
        break
        i++
        return i != -1
    }
    fun getIconData(iconId: Int): AppIcon {
        Object obj
        val it: Iterator<T> = appIcons.iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        if (((AppIcon) obj).getId() == iconId) {
        break
        val appIcon: AppIcon = (AppIcon) obj
        val appIcon: return == null ? (AppIcon) first((List) appIcons) : appIcon
    }
    fun getAvailableIcons(lastAvailableIconNumber: Int): List<AppIcon> {
        if (lastAvailableIconNumber >= 0) {
        val list: List<AppIcon> = appIcons
        val arrayList: ArrayList = ArrayList()
        for (Object obj : list) {
        if (((AppIcon) obj).getId() > lastAvailableIconNumber) {
        break
        arrayList.add(obj)
        return arrayList
        return emptyList()
    }
}
