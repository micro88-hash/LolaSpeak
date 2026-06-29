package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.OscarModalComponentBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import io.sentry.Session
import java.util.Arrays
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.StringCompanionObject
class OscarModalComponent : LinearLayout {
    private var xi: ,
    private var onEarnedLoscarClicked: Function0<Unit>
    fun OscarModalComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun OscarModalComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun OscarModalComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: OscarModalComponentBinding = OscarModalComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        inflate.oscarContainerProgressWidget.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.showProgressView(false)
        })
        inflate.oscarContainerWidget.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.showUnlockedView(false)
        })
        inflate.closeOscarContainerProgressView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.showProgressView(true)
        })
        inflate.closeOscarContainerView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.showUnlockedView(true)
        })
        inflate.oscarContainerProgressWidgetContainer.setForeground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        inflate.oscarContainerWidgetContainer.setForeground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun showProgressView(isWidget: Boolean): Unit {
        binding.bottomSpacer.setVisibility(0)
        if (isWidget) {
        binding.oscarContainerProgressWidget.setVisibility(0)
        binding.oscarContainerProgressView.setVisibility(8)
        } else {
        binding.oscarContainerProgressWidget.setVisibility(8)
        binding.oscarContainerProgressView.setVisibility(0)
    }
    fun showUnlockedView(isWidget: Boolean): Unit {
        binding.bottomSpacer.setVisibility(0)
        if (isWidget) {
        binding.oscarContainerWidget.setVisibility(0)
        binding.oscarContainerView.setVisibility(8)
        } else {
        binding.oscarContainerWidget.setVisibility(8)
        binding.oscarContainerView.setVisibility(0)
    }
    fun hideAll(): Unit {
        binding.bottomSpacer.setVisibility(8)
        binding.oscarContainerProgressWidget.setVisibility(8)
        binding.oscarContainerWidget.setVisibility(8)
        binding.oscarContainerView.setVisibility(8)
        binding.oscarContainerProgressView.setVisibility(8)
    }
    fun progressCalculate(count: Int, total: Int, hasOscar: Boolean): Int {
        if (hasOscar) {
        return 100
        if (total == 0) {
        return 0
        return (int) Math.min((count * 100.0d) / total, 100.0d)
    }
    fun configure(oscarModeUnlocked: Boolean, episodesOscarModeCountTotal: Int, episodesCountTotal: Int, hasOscar: Boolean, isWidget: Boolean): Unit {
        String str
        String str2
        String string
        String str3
        hideAll()
        val progressCalculate: Int = progressCalculate(episodesOscarModeCountTotal, episodesCountTotal, hasOscar)
        binding.oscarProgress.setProgress(progressCalculate)
        binding.oscarProgressWidget.setProgress(progressCalculate)
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        str = episodesCountTotal + DomExceptionUtils.SEPARATOR + episodesOscarModeCountTotal
        } else {
        str = episodesOscarModeCountTotal + DomExceptionUtils.SEPARATOR + episodesCountTotal
        val string2: String = getContext().getString(R.string.episode_info_oscar_mode_title)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val string3: String = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_miniwidget)
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        val string4: String = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_description_completed)
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)")
        val textView: TextView = binding.oscarContainerProgressWidgetDescription
        if (progressCalculate == 100) {
        str2 = string4
        } else {
        val stringCompanionObject: StringCompanionObject = StringCompanionObject.INSTANCE
        val format: String = String.format(string3, Arrays.copyOf(Object[]{str, string2}, 2))
        Intrinsics.checkNotNullExpressionValue(format, "format(...)")
        str2 = format
        textView.setText(str2)
        if (progressCalculate == 100) {
        string = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_title_bravo)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        } else {
        string = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val str4: String = string
        binding.oscarContainerProgressWidgetTitle.setText(str4)
        val string5: String = getContext().getString(R.string.screen_episodes_modal_episode_oscar_progress_description)
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)")
        val textView2: TextView = binding.oscarContainerProgressViewDescription
        if (progressCalculate == 100) {
        str3 = string4
        } else {
        val stringCompanionObject2: StringCompanionObject = StringCompanionObject.INSTANCE
        val format2: String = String.format(string5, Arrays.copyOf(Object[]{str, string2}, 2))
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)")
        str3 = format2
        textView2.setText(str3)
        binding.oscarContainerProgressViewTitle.setText(str4)
        val string6: String = getContext().getString(R.string.screen_episodes_modal_episode_oscar_unlocked_description)
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)")
        val textView3: TextView = binding.oscarContainerViewDescription
        val stringCompanionObject3: StringCompanionObject = StringCompanionObject.INSTANCE
        val format3: String = String.format(string6, Arrays.copyOf(Object[]{string2}, 1))
        Intrinsics.checkNotNullExpressionValue(format3, "format(...)")
        textView3.setText(format3)
        val string7: String = getContext().getString(R.string.screen_episodes_modal_episode_oscar_unlocked_miniwidget)
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)")
        val textView4: TextView = binding.oscarContainerWidgetDescription
        val stringCompanionObject4: StringCompanionObject = StringCompanionObject.INSTANCE
        val format4: String = String.format(string7, Arrays.copyOf(Object[]{string2}, 1))
        Intrinsics.checkNotNullExpressionValue(format4, "format(...)")
        textView4.setText(format4)
        if (oscarModeUnlocked && progressCalculate == 0) {
        showUnlockedView(isWidget)
        } else if (progressCalculate > 0) {
        showProgressView(isWidget)
        if (progressCalculate == 100) {
        binding.oscarContainerProgressWidget.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.configure$lambda$0(OscarModalComponent.this, view)
        })
        binding.oscarContainerProgressView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        OscarModalComponent.configure$lambda$1(OscarModalComponent.this, view)
        })
    }
    private var function0: Function0<Unit>
    private var function0: Function0<Unit>
}
