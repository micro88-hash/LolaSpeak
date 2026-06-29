package com.lolaspeak.lolaspeak.modules.appiconselector.presenter

import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragmentInput
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class AppIconSelectorPresenter : AppIconSelectorPresenterInput {
    private var xi: ,
    fun AppIconSelectorPresenter(fragment: WeakReference<AppIconSelectorFragmentInput>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val appIconSelectorFragmentInput: AppIconSelectorFragmentInput = fragment.get()
        if (appIconSelectorFragmentInput != null) {
        appIconSelectorFragmentInput.close()
    }
    fun presentIconChange(selectedIconId: Int): Unit {
        val appIconSelectorFragmentInput: AppIconSelectorFragmentInput = fragment.get()
        if (appIconSelectorFragmentInput != null) {
        appIconSelectorFragmentInput.displayIconChange(selectedIconId)
    }
    fun presentIcons(models: List<AppIconItem>): Unit {
        val appIconSelectorFragmentInput: AppIconSelectorFragmentInput = fragment.get()
        if (appIconSelectorFragmentInput != null) {
        appIconSelectorFragmentInput.displayIcons(models)
    }
}
