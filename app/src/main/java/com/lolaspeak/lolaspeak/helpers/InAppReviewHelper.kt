package com.lolaspeak.lolaspeak.helpers

import android.app.Activity
import com.google.android.play.core.review.ReviewManagerFactory

object InAppReviewHelper {

    fun launchReviewFlow(activity: Activity, complete: () -> Unit) {
        val reviewManager = ReviewManagerFactory.create(activity)
        reviewManager.requestReviewFlow()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    reviewManager.launchReviewFlow(activity, task.result)
                        .addOnCompleteListener { complete() }
                } else {
                    complete()
                }
            }
    }
}
