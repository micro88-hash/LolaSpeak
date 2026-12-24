package com.lolaspeak.lolaspeak.modules.chatpractice.components

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.animation.Animator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView
import com.lolaspeak.lolaspeak.databinding.ChatAnswerComponentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener

class ChatAnswerComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: ChatAnswerComponentBinding =
        ChatAnswerComponentBinding.inflate(LayoutInflater.from(context), this)

    private val yellowButtonBackground = BackgroundFactory.primaryButton(context, 40f, 2f)
    private val gradientButtonBackground = BackgroundFactory.gradientButton(context, 40f, 1f)
    private var currentState = State.IDLE
    private var onRecordingStartListener: (() -> Unit)? = null
    private var onRecordingEndListener: (() -> Unit)? = null
    private var onSendListener: (() -> Unit)? = null
    private var onCancelListener: (() -> Unit)? = null
    private var scalingAmplitudeCirclesView: ScalingAmplitudeCirclesView? = null
    private var sendButtonRadiusDp = 24f
    private val dp24ToPx = UIHelper.dip2px(context, 24f).toFloat()
    private val dp30ToPx = UIHelper.dip2px(context, 30f).toFloat()
    private var actionAnimationActive = false
    private var actionAnimationAmplitude = false

    var showProgress: Boolean = false

    val actionButton: View
        get() = binding.actionButton

    init {
        clipChildren = false
        clipToPadding = false
        val defaultSize = UIHelper.dip2px(context, 48f)
        val styledAttrs = context.obtainStyledAttributes(attrs, R.styleable.ChatAnswerComponent, 0, 0)
        try {
            val sendButtonSize = styledAttrs.getDimensionPixelSize(
                R.styleable.ChatAnswerComponent_sendButtonSize,
                defaultSize,
            )
            sendButtonRadiusDp = UIHelper.px2dip(context, sendButtonSize.toFloat()) / 2f
            binding.sendButton.layoutParams = binding.sendButton.layoutParams.apply {
                width = sendButtonSize
                height = sendButtonSize
            }
            binding.sendButton.background =
                BackgroundFactory.primaryButton(context, sendButtonRadiusDp, 2f)
        } finally {
            styledAttrs.recycle()
        }

        binding.sendButton.setOnClickListener { setSentState() }
        binding.actionButton.setOnClickListener { actionButtonClicked() }
        binding.actionButton.setOnTouchListener(object : LongTapAndReleaseListener() {
            override fun onActionStart() {
                if (currentState == State.IDLE) {
                    setRecordingState()
                }
            }

            override fun onActionEnd() {
                if (currentState == State.RECORDING) {
                    setPreparingResultsState()
                }
            }
        })
        binding.actionAnimation.setDbAnimation("DancingDots_Black.json")
        binding.actionAnimation.repeatMode = LottieDrawable.RESTART
        binding.actionAnimation.repeatCount = LottieDrawable.INFINITE
        binding.actionAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animator: Animator) = Unit

            override fun onAnimationEnd(animator: Animator) = Unit

            override fun onAnimationCancel(animator: Animator) = Unit

            override fun onAnimationRepeat(animator: Animator) {
                if (actionAnimationActive) {
                    binding.actionAnimation.setDbAnimation("Amplitude_Black.json")
                } else {
                    binding.actionAnimation.setDbAnimation("DancingDots_Black.json")
                }
                actionAnimationAmplitude = actionAnimationActive
                binding.actionAnimation.playAnimation()
            }
        })
        binding.actionAnimation.playAnimation()
    }

    fun setAmplitudeVisualizerView(view: ScalingAmplitudeCirclesView) {
        scalingAmplitudeCirclesView = view
    }

    private fun actionButtonClicked() {
        when (currentState) {
            State.IDLE -> setRecordingState()
            State.RECORDING -> setPreparingResultsState()
            State.PREPARING_RESULTS, State.SENT, State.WAITING -> Unit
            State.RECORDED -> setIdleState(onCancelListener)
        }
    }

    private fun setRecordingState() {
        currentState = State.RECORDING
        binding.actionButton.performHapticFeedback()
        binding.actionButton.background = gradientButtonBackground
        binding.actionIconMic.visibility = GONE
        binding.actionIconProgress.visibility = GONE
        binding.actionIconCancel.visibility = GONE
        binding.actionAnimation.visibility = VISIBLE
        binding.sendButton.visibility = GONE
        scalingAmplitudeCirclesView?.startAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = if (showProgress) VISIBLE else GONE
        onRecordingStartListener?.invoke()
    }

    private fun setRecordedState() {
        currentState = State.RECORDED
        binding.actionButton.performHapticFeedback()
        binding.actionButton.background = gradientButtonBackground
        binding.actionIconMic.visibility = GONE
        binding.actionIconProgress.visibility = GONE
        binding.actionIconCancel.visibility = VISIBLE
        binding.actionAnimation.visibility = INVISIBLE
        binding.sendButton.visibility = VISIBLE
        scalingAmplitudeCirclesView?.stopAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = GONE
        onRecordingEndListener?.invoke()
    }

    private fun setPreparingResultsState() {
        currentState = State.PREPARING_RESULTS
        binding.actionButton.performHapticFeedback()
        binding.actionButton.background = gradientButtonBackground
        binding.actionIconMic.visibility = GONE
        binding.actionIconProgress.visibility = VISIBLE
        binding.actionIconCancel.visibility = GONE
        binding.actionAnimation.visibility = INVISIBLE
        binding.sendButton.visibility = GONE
        scalingAmplitudeCirclesView?.stopAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = GONE
        onRecordingEndListener?.invoke()
    }

    private fun setIdleState(callback: (() -> Unit)?) {
        currentState = State.IDLE
        if (callback != null) {
            binding.actionButton.performHapticFeedback()
        }
        binding.actionButton.background = yellowButtonBackground
        binding.actionIconMic.visibility = VISIBLE
        binding.actionIconProgress.visibility = GONE
        binding.actionIconCancel.visibility = GONE
        binding.actionAnimation.visibility = INVISIBLE
        binding.sendButton.visibility = GONE
        scalingAmplitudeCirclesView?.stopAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = GONE
        callback?.invoke()
    }

    private fun setSentState() {
        currentState = State.SENT
        binding.actionButton.performHapticFeedback()
        binding.actionButton.background = yellowButtonBackground
        binding.actionIconMic.visibility = VISIBLE
        binding.actionIconProgress.visibility = GONE
        binding.actionIconCancel.visibility = GONE
        binding.actionAnimation.visibility = INVISIBLE
        binding.sendButton.visibility = GONE
        scalingAmplitudeCirclesView?.stopAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = GONE
        onSendListener?.invoke()
    }

    private fun setWaitingState() {
        currentState = State.WAITING
        binding.actionButton.performHapticFeedback()
        binding.actionButton.background = gradientButtonBackground
        binding.actionIconMic.visibility = GONE
        binding.actionIconProgress.visibility = VISIBLE
        binding.actionIconCancel.visibility = GONE
        binding.actionAnimation.visibility = INVISIBLE
        binding.sendButton.visibility = GONE
        scalingAmplitudeCirclesView?.stopAnimation()
        binding.arcProgress.progress = 0f
        binding.arcProgress.visibility = GONE
    }

    fun recordingIsReadyToSend() {
        setRecordedState()
    }

    fun onStart(listener: () -> Unit) {
        onRecordingStartListener = listener
    }

    fun onEnd(listener: () -> Unit) {
        onRecordingEndListener = listener
    }

    fun onSend(listener: () -> Unit) {
        onSendListener = listener
    }

    fun onCancel(listener: () -> Unit) {
        onCancelListener = listener
    }

    fun setRecordingFinished() {
        if (currentState == State.RECORDING) {
            setPreparingResultsState()
        }
    }

    fun resetInitialState() {
        setIdleState(null)
    }

    fun showWaitingState() {
        setWaitingState()
    }

    fun onUserIsSpeaking(isSpeaking: Boolean) {
        if (isSpeaking && !actionAnimationAmplitude) {
            actionAnimationAmplitude = true
            binding.actionAnimation.setDbAnimation("Amplitude_Black.json")
            binding.actionAnimation.playAnimation()
        }
    }

    fun updateUserSpeechAmplitude(value: Int) {
        scalingAmplitudeCirclesView?.setAmplitude(value)
    }

    fun updateArcProgress(value: Float) {
        binding.arcProgress.progress = value
    }

    private enum class State {
        IDLE,
        RECORDING,
        PREPARING_RESULTS,
        RECORDED,
        SENT,
        WAITING
    }
}
