package com.lolaspeak.lolaspeak.components

import android.app.Activity
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.PopupWindow
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.InnerNotificationBannerBinding
import com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
import java.lang.ref.WeakReference

class InnerNotificationBanner private constructor(
    private val activity: Activity,
    private val type: NotificationType,
    private val duration: Long,
    private val title: String,
    private val message: String,
    private val parentView: View?,
    private val iconUrl: String?,
    private val iconRes: Int?,
    private val bgRes: Int?,
) {
    enum class NotificationType {
        GIFT,
        POINTER,
        ERROR,
        INFORMATION,
        SUCCESS,
        WARNING,
        CUSTOM,
    }

    private var popupWindow: PopupWindow? = null
    private var handler: android.os.Handler? = null

    fun show() {
        if (Companion.getCurrentBanner() != null) {
            return
        }
        Companion.setCurrentBanner(this)

        val anchorView = parentView
            ?: activity.findViewById<View>(android.R.id.content)?.rootView
            ?: return

        if (anchorView.windowToken == null) {
            return
        }

        val binding = InnerNotificationBannerBinding.inflate(activity.layoutInflater)
        setupView(binding)

        val popup = PopupWindow(
            binding.root,
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
            false,
        ).apply {
                animationStyle = R.style.InnerNotificationBanner
                showAtLocation(anchorView, Gravity.TOP, 0, 0)
            }

        handler = android.os.Handler(android.os.Looper.getMainLooper()).also {
            it.postDelayed({ closeInternal() }, duration)
        }
        popupWindow = popup
        binding.root.setOnTouchListener(getSwipeTouchListener())
    }

    private fun closeInternal() {
        handler?.removeCallbacksAndMessages(null)
        popupWindow?.dismiss()
        Companion.setCurrentBanner(null)
    }

    private fun setupView(binding: InnerNotificationBannerBinding) {
        val (defaultBgRes, defaultIconRes) = when (type) {
            NotificationType.GIFT -> R.drawable.bg_inner_notification_gift to R.drawable.notification_icon_gift
            NotificationType.POINTER -> R.drawable.bg_inner_notification_gift to R.drawable.notification_icon_gift
            NotificationType.ERROR -> R.drawable.bg_inner_notification_error to R.drawable.notification_icon_gift
            NotificationType.INFORMATION -> R.drawable.bg_inner_notification_info to R.drawable.notification_icon_gift
            NotificationType.SUCCESS -> R.drawable.bg_inner_notification_success to R.drawable.notification_icon_gift
            NotificationType.WARNING -> R.drawable.bg_inner_notification_warning to R.drawable.notification_icon_gift
            NotificationType.CUSTOM -> null to null
        }

        val backgroundRes = if (type == NotificationType.CUSTOM) {
            bgRes ?: R.drawable.bg_inner_notification_gift
        } else {
            defaultBgRes!!
        }
        binding.container.setBackgroundResource(backgroundRes)

        if (type == NotificationType.CUSTOM) {
            when {
                !iconUrl.isNullOrEmpty() && !com.lolaspeak.lolaspeak.networking.OfflineMode.isRemoteImage(iconUrl) -> {
                    Glide.with(activity).load(iconUrl).into(binding.icon)
                }

                iconRes != null -> binding.icon.setImageResource(iconRes)
                else -> binding.icon.visibility = View.GONE
            }
        } else {
            binding.icon.setImageResource(defaultIconRes!!)
        }

        binding.title.text = title
        if (message.isNotEmpty()) {
            binding.message.text = message
        } else {
            binding.message.visibility = View.GONE
        }
    }

    private fun getSwipeTouchListener(): OnSwipeTouchListener {
        return object : OnSwipeTouchListener(activity) {
            override fun onSwipeTop() = closeInternal()
            override fun onSwipeRight() = closeInternal()
            override fun onSwipeLeft() = closeInternal()
            override fun onSingleTap(e: MotionEvent) = closeInternal()
        }
    }

    class Builder(
        private val activity: Activity,
        private val parentView: View? = null,
    ) {
        private var type = NotificationType.INFORMATION
        private var duration = 3_000L
        private var title = ""
        private var message = ""
        private var iconUrl: String? = null
        private var iconRes: Int? = null
        private var bgRes: Int? = null

        fun type(type: NotificationType) = apply { this.type = type }
        fun duration(duration: Long) = apply { this.duration = duration }
        fun title(title: String) = apply { this.title = title }
        fun message(message: String) = apply { this.message = message }
        fun iconUrl(url: String) = apply { iconUrl = url }
        fun iconRes(res: Int) = apply { iconRes = res }
        fun bgRes(res: Int) = apply { bgRes = res }

        fun build(): InnerNotificationBanner = InnerNotificationBanner(
            activity = activity,
            type = type,
            duration = duration,
            title = title,
            message = message,
            parentView = parentView,
            iconUrl = iconUrl,
            iconRes = iconRes,
            bgRes = bgRes,
        )

        fun show(): InnerNotificationBanner = build().also { it.show() }
    }

    companion object {
        /** Duration for banners that carry a sentence the user has to read. */
        const val LONG_DURATION_MS = 6_000L

        private var currentBannerRef: WeakReference<InnerNotificationBanner>? = null

        fun close() {
            currentBannerRef?.get()?.closeInternal()
        }

        private fun setCurrentBanner(banner: InnerNotificationBanner?) {
            currentBannerRef = banner?.let { WeakReference(it) }
        }

        private fun getCurrentBanner(): InnerNotificationBanner? = currentBannerRef?.get()
    }
}
