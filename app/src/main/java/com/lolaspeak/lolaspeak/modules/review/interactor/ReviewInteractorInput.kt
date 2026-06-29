package com.lolaspeak.lolaspeak.modules.review.interactor

import com.google.android.gms.measurement.api.AppMeasurementSdk
import io.sentry.profilemeasurements.ProfileMeasurement
interface ReviewInteractorInput {

    fun initialize(filePath: String): Unit
    fun notifyProgressWasUpdated(progress: Int, duration: Int): Unit
    fun notifySeekingWasCompleted(): Unit
    fun notifySettingMenuDismissed(): Unit
    fun notifyVideoFinished(): Unit
    fun reportIssue(): Unit
    fun requestClose(): Unit
    fun requestPause(): Unit
    fun requestPlay(): Unit
    fun requestSeekOn(millis: Int, currentPosition: Int, duration: Int): Unit
    fun requestSeekTo(percent: Int, duration: Int): Unit
    fun requestSettingMenu(): Unit
    fun requestToChangeVideo(isNative: Boolean): Unit
    fun requestWatchAgain(): Unit
    fun switchPhrases(active: Boolean): Unit
    fun switchTranslations(active: Boolean): Unit
}
