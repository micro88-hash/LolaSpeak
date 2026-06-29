package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor

import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import java.util.List
interface FirstLaunchInteractorInput {

    fun initialize(): Unit
    fun notificationPermissionCompleted(granted: Boolean): Unit
    fun onChangeTime(h: Int, m: Int): Unit
    fun onKeyboardStateChanged(visible: Boolean): Unit
    fun onListItemsSelected(pageType: FirstLaunchPageType, selectedItems: List<FirstLaunchListItem>): Unit
    fun onNameChanged(name: String): Unit
    fun onPageSelected(position: Int): Unit
    fun prevStep(): Unit
    fun requestNextStep(): Unit
    fun requestSkipToNextStep(): Unit
    fun struggleTipsCompleted(completedStrugglesCount: Int): Unit
    fun vocabularyTestCompleted(testCompleted: Boolean): Unit
}
