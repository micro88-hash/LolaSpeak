package com.lolaspeak.lolaspeak.helpers

import android.app.Activity
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory
import kotlin.Unit
import kotlin.jvm.functions.Function0
object InAppReviewHelper {
    private var xi: ,
    private val create: ReviewManager
    private var requestReviewFlow: Task<ReviewInfo>
    fun OnCompleteListener(): new {
        override // com.google.android.gms.tasks.OnCompleteListener
        void onComplete(Task task) {
        InAppReviewHelper.launchReviewFlow$lambda$0(ReviewManager.this, activity, complete, task)
    }
    private var launchReviewFlow: Task<Void>
    fun OnCompleteListener(): new {
        override // com.google.android.gms.tasks.OnCompleteListener
        void onComplete(Task task2) {
        InAppReviewHelper.launchReviewFlow$lambda$0$0(Function0.this, task2)
    }
}
