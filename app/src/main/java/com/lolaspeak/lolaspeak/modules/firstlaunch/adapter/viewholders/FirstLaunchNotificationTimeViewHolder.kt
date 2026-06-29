package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.res.Resources
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.NumberPicker
import android.widget.TimePicker
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import java.util.List
import kotlin.collections.CollectionsKt
class FirstLaunchNotificationTimeViewHolder {
    private var xi: ,
    private var lastHour: Int
    private val parentAdapter: FirstLaunchPageAdapter
    private val timeImageBase: ImageView
    private val timeImageOverlay: ImageView
    private val timePicker: TimePicker
    private val timePickerContainer: FrameLayout
    fun FirstLaunchNotificationTimeViewHolder(r8: FirstLaunchNotificationTimeViewBinding, r9: FirstLaunchPageAdapter): public {
        /*
        r7 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
        val r0: String = "parentAdapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
        val r0: ConstraintLayout = r8.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r7.<init>(r0)
        r7.parentAdapter = r9
        val r9: TimePicker = r8.timePicker
        val r0: String = "timePicker"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
        r7.timePicker = r9
        val r0: ImageView = r8.timeImageBase
        val r1: String = "timeImageBase"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        r7.timeImageBase = r0
        val r0: ImageView = r8.timeImageOverlay
        val r1: String = "timeImageOverlay"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        r7.timeImageOverlay = r0
        val r8: FrameLayout = r8.timePickerContainer
        val r0: String = "timePickerContainer"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
        r7.timePickerContainer = r8
        r0 = 19
        r7.lastHour = r0
        val r1: BackgroundFactory = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
        val r2: View = r7.itemView
        val r2: Context = r2.getContext()
        val r3: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        r5 = 6
        r6 = 0
        r3 = 0
        r4 = 0
        val r1: Drawable = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.focusedTextInput$default(r1, r2, r3, r4, r5, r6)
        r8.setBackground(r1)
        r8 = 1
        val r8: Boolean = java.lang.Boolean.valueOf(r8)
        r9.setIs24HourView(r8)
        r9.setHour(r0)
        r8 = 0
        r9.setMinute(r8)
        val r8: FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda0 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda0
        r8.<init>()
        r9.setOnTimeChangedListener(r8)
        r7.setupHoursAndMinutes()
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void")
    }
    fun bind(item: FirstLaunchPageItem): Unit {
        super.bind(item)
        onTimeChanged(timePicker.getHour(), timePicker.getMinute())
    }
    fun onTimeChanged(hour: Int, minute: Int): Unit {
        parentAdapter.getOnNotificationTimeChanged().invoke(Integer.valueOf(hour), Integer.valueOf(minute * 15))
        checkTimeOfDay(hour)
    }
    fun checkTimeOfDay(hour: Int): Unit {
        val i: Int = lastHour
        if (i == 5 && hour == 6) {
        animateTimeImage(R.drawable.first_launch_sunrise)
        } else if (i == 11 && hour == 12) {
        animateTimeImage(R.drawable.first_launch_afternoon)
        } else if (i == 17 && hour == 18) {
        animateTimeImage(R.drawable.first_launch_sunset)
        } else if (i == 23 && hour == 0) {
        animateTimeImage(R.drawable.first_launch_night)
        } else if (i == 6 && hour == 5) {
        animateTimeImage(R.drawable.first_launch_night)
        } else if (i == 12 && hour == 11) {
        animateTimeImage(R.drawable.first_launch_sunrise)
        } else if (i == 18 && hour == 17) {
        animateTimeImage(R.drawable.first_launch_afternoon)
        } else if (i == 0 && hour == 23) {
        animateTimeImage(R.drawable.first_launch_sunset)
        lastHour = hour
    }
    fun animateTimeImage(imageRes: Int): Unit {
        timeImageBase.animate().alpha(0.0f).setDuration(400L).withLayer().withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchNotificationTimeViewHolder.animateTimeImage$lambda$0(FirstLaunchNotificationTimeViewHolder.this, imageRes)
        })
        timeImageOverlay.setImageResource(imageRes)
        timeImageOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchNotificationTimeViewHolder.animateTimeImage$lambda$1(FirstLaunchNotificationTimeViewHolder.this)
        })
    }
    fun setupHoursAndMinutes(): Unit {
        val findViewById: View = timePicker.findViewById(Resources.getSystem().getIdentifier("hour", "id", "android"))
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)")
        if (findViewById instanceof NumberPicker) {
        val numberPicker: NumberPicker = (NumberPicker) findViewById
        numberPicker.setMinValue(0)
        numberPicker.setMaxValue(23)
        numberPicker.setDisplayedValues((String[]) HOURS.toArray(String[0]))
        val findViewById2: View = timePicker.findViewById(Resources.getSystem().getIdentifier("minute", "id", "android"))
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)")
        if (findViewById2 instanceof NumberPicker) {
        val numberPicker2: NumberPicker = (NumberPicker) findViewById2
        numberPicker2.setMinValue(0)
        numberPicker2.setMaxValue(3)
        numberPicker2.setDisplayedValues((String[]) MINUTES.toArray(String[0]))
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun getMINUTES(): List<String> {
        return FirstLaunchNotificationTimeViewHolder.MINUTES
    }
    fun getHOURS(): List<String> {
        return FirstLaunchNotificationTimeViewHolder.HOURS
    }
}
