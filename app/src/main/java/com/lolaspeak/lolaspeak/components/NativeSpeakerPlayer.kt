package com.lolaspeak.lolaspeak.components

import com.lolaspeak.lolaspeak.services.texttospeech.OfflineAudio
import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.widget.ImageButton
import androidx.annotation.DrawableRes
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import com.lolaspeak.lolaspeak.databinding.NativeSpeakerPlayerBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService
import java.io.File
import java.io.FileOutputStream
import java.lang.ref.WeakReference
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.ceil
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class NativeSpeakerPlayer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    enum class PlayerState {
        PLAYING_NORMALLY,
        PLAYING_SLOWLY,
        PAUSED_IN_NORMAL_MODE,
        PAUSED_IN_SLOW_MODE,
        STOPPED,
    }

    private val binding: NativeSpeakerPlayerBinding
    private var requestedProgress: Float? = null
    private var localAudioPath = ""
    private var audioBytes: ByteArray? = null
    private var mediaPlayer: MediaPlayer? = null
    private var progressTimer = Timer()
    private var onPlayerStateChanged: ((PlayerState) -> Unit)? = null
    private val isReady = AtomicBoolean(false)
    private val playRequested = AtomicBoolean(false)
    private var scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var currentState = PlayerState.STOPPED

    init {
        binding = NativeSpeakerPlayerBinding.inflate(LayoutInflater.from(context), this, true)
        binding.waveView.setOnTouchListener { _, _ ->
            parent.requestDisallowInterceptTouchEvent(true)
            false
        }
    }

    fun setOnPlayerStateChanged(listener: (PlayerState) -> Unit) {
        onPlayerStateChanged = listener
    }

    fun setNormalPlaybackButtonIcons(
        @DrawableRes playResId: Int,
        @DrawableRes stopResId: Int,
        alpha: Float,
    ) {
        setPlaybackButtonIcons(
            binding.normalPlaybackButtonPlay,
            binding.normalPlaybackButtonStop,
            playResId,
            stopResId,
            alpha,
        )
    }

    fun setSlowPlaybackButtonIcons(
        @DrawableRes playResId: Int,
        @DrawableRes stopResId: Int,
        alpha: Float,
    ) {
        setPlaybackButtonIcons(
            binding.slowPlaybackButtonPlay,
            binding.slowPlaybackButtonStop,
            playResId,
            stopResId,
            alpha,
        )
    }

    private fun setPlaybackButtonIcons(
        buttonPlay: ImageButton,
        buttonStop: ImageButton,
        @DrawableRes playResId: Int,
        @DrawableRes stopResId: Int,
        alpha: Float,
    ) {
        buttonPlay.alpha = alpha
        buttonPlay.setImageResource(playResId)
        buttonStop.alpha = alpha
        buttonStop.setImageResource(stopResId)
    }

    override fun setEnabled(enabled: Boolean) {
        super.setEnabled(enabled)
        this.alpha = if (enabled) 1f else 0.5f
        binding.waveView.isEnabled = enabled
        binding.normalPlaybackButtonPlay.isEnabled = enabled
        binding.normalPlaybackButtonStop.isEnabled = enabled
        binding.slowPlaybackButtonPlay.isEnabled = enabled
        binding.slowPlaybackButtonStop.isEnabled = enabled
    }

    /**
     * [fallbackText] is what the recording says: offline (the recording is a CDN URL) it is spoken by the
     * on-device TTS instead, and it is used when the recording cannot be downloaded.
     */
    fun setAudioUrl(audioUrl: String, fallbackText: String? = null, fallbackVoice: String = "MALE") {
        if (com.lolaspeak.lolaspeak.services.obb.ObbAssets.isBundledUri(audioUrl)) {
            // a real recording that is inside the OBB: unpack that one file and play it
            isReady.set(false)
            scope.launch {
                val file = com.lolaspeak.lolaspeak.services.obb.ObbAssets.mediaFile(getContext(), audioUrl)
                if (file == null) {
                    if (!fallbackText.isNullOrBlank()) withContext(Dispatchers.Main) { setTtsData(fallbackText, fallbackVoice) }
                    return@launch
                }
                audioBytes = file.readBytes()
                localAudioPath = file.absolutePath
                withContext(Dispatchers.Main) { onAudioReady() }
            }
            return
        }
        if (OfflineAudio.replacesSource(audioUrl, fallbackText)) {
            setTtsData(fallbackText.orEmpty(), fallbackVoice)
            return
        }
        isReady.set(false)
        Thread {
            try {
                val bytes = SimpleFileDownloader.getBytesFromUrl(audioUrl)
                audioBytes = bytes
                val tempFile = File.createTempFile("pronunciation", ".wav").apply {
                    deleteOnExit()
                }
                FileOutputStream(tempFile).use { it.write(bytes) }
                localAudioPath = tempFile.absolutePath
                post { onAudioReady() }
            } catch (_: Exception) {
                if (!fallbackText.isNullOrBlank()) post { setTtsData(fallbackText, fallbackVoice) }
            }
        }.start()
    }

    fun setTtsData(text: String, voice: String) {
        isReady.set(false)
        scope.launch {
            try {
                val appContext = context ?: return@launch
                val ttsService = TextToSpeechService(WeakReference(appContext))
                val ttsFile = ttsService.getAudioFile(text, voice) ?: return@launch
                audioBytes = ttsFile.readBytes()
                localAudioPath = ttsFile.absolutePath
                withContext(Dispatchers.Main) {
                    onAudioReady()
                }
            } catch (_: Exception) {
            }
        }
    }

    private fun onAudioReady() {
        audioBytes?.let { bytes ->
            // a recycled card can get its audio before it is laid out again: the wave view works out its bars from
            // its width, so wait for the layout (it showed a row of flat dots otherwise)
            binding.waveView.doOnLayout { binding.waveView.setRawData(bytes) }
        }
        if (localAudioPath.isNotEmpty()) {
            setupMediaPlayer()
            setupButtons()
            setupWaveView()
        }
        isReady.set(true)
        if (playRequested.get()) {
            play()
        }
    }

    private fun setupWaveView() {
        binding.waveView.onStopTracking = { progress ->
            requestedProgress = progress
            when (currentState) {
                PlayerState.PAUSED_IN_NORMAL_MODE -> setCurrentState(PlayerState.PLAYING_NORMALLY)
                PlayerState.PAUSED_IN_SLOW_MODE -> setCurrentState(PlayerState.PLAYING_SLOWLY)
                else -> Unit
            }
        }
        binding.waveView.onStartTracking = {
            when (currentState) {
                PlayerState.PLAYING_NORMALLY -> setCurrentState(PlayerState.PAUSED_IN_NORMAL_MODE)
                PlayerState.PLAYING_SLOWLY -> setCurrentState(PlayerState.PAUSED_IN_SLOW_MODE)
                else -> Unit
            }
        }
    }

    private fun setupButtons() {
        binding.normalPlaybackButtonPlay.setOnClickListener { view ->
            view.performHapticFeedback()
            setCurrentState(PlayerState.PLAYING_NORMALLY)
        }
        binding.normalPlaybackButtonStop.setOnClickListener { view ->
            view.performHapticFeedback()
            setCurrentState(PlayerState.STOPPED)
        }
        binding.slowPlaybackButtonPlay.setOnClickListener { view ->
            view.performHapticFeedback()
            setCurrentState(PlayerState.PLAYING_SLOWLY)
        }
        binding.slowPlaybackButtonStop.setOnClickListener { view ->
            view.performHapticFeedback()
            setCurrentState(PlayerState.STOPPED)
        }
    }

    private fun setupMediaPlayer() {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer()
        }
        mediaPlayer?.setOnCompletionListener {
            try {
                mediaPlayer?.reset()
                mediaPlayer?.setDataSource(localAudioPath)
            } catch (_: Exception) {
            }
            // the player has finished and was reset above: calling stop() on it would only log MEDIA_ERROR (-38)
            // and fire this listener a second time
            currentState = PlayerState.STOPPED
            applyStoppedState()
            onPlayerStateChanged?.invoke(PlayerState.STOPPED)
        }
        mediaPlayer?.setOnErrorListener { _, _, _ -> false }
        mediaPlayer?.setAudioAttributes(
            AudioAttributes.Builder()
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .build(),
        )
        try {
            mediaPlayer?.setDataSource(localAudioPath)
        } catch (_: Exception) {
        }
    }

    private fun setCurrentState(state: PlayerState) {
        when (state) {
            PlayerState.PLAYING_NORMALLY -> applyPlayingNormallyState()
            PlayerState.PLAYING_SLOWLY -> applyPlayingSlowlyState()
            PlayerState.PAUSED_IN_NORMAL_MODE, PlayerState.PAUSED_IN_SLOW_MODE -> applyPausedState()
            PlayerState.STOPPED -> applyStoppedState()
        }
        currentState = state
        onPlayerStateChanged?.invoke(state)
    }

    private fun applyPlayingNormallyState() {
        applyStoppedState()
        try {
            mediaPlayer?.prepare()
            applyRequestedProgress()
            mediaPlayer?.start()
            mediaPlayer?.playbackParams = mediaPlayer!!.playbackParams.setSpeed(1f)
            binding.normalPlaybackButtonPlay.visibility = GONE
            binding.normalPlaybackButtonStop.visibility = VISIBLE
            binding.slowPlaybackButtonPlay.visibility = VISIBLE
            binding.slowPlaybackButtonStop.visibility = GONE
            startReportingProgress()
        } catch (_: Exception) {
        }
    }

    private fun applyPlayingSlowlyState() {
        applyStoppedState()
        try {
            mediaPlayer?.prepare()
            applyRequestedProgress()
            mediaPlayer?.start()
            mediaPlayer?.playbackParams = mediaPlayer!!.playbackParams.setSpeed(0.5f)
            binding.slowPlaybackButtonPlay.visibility = GONE
            binding.slowPlaybackButtonStop.visibility = VISIBLE
            binding.normalPlaybackButtonPlay.visibility = VISIBLE
            binding.normalPlaybackButtonStop.visibility = GONE
            startReportingProgress()
        } catch (_: Exception) {
        }
    }

    private fun applyRequestedProgress() {
        val progress = requestedProgress ?: return
        val player = mediaPlayer ?: return
        val seekPosition = ((progress / 100f) * player.duration).toInt()
        player.seekTo(seekPosition)
        requestedProgress = null
    }

    private fun applyPausedState() {
        stopReportingProgress()
        mediaPlayer?.pause()
    }

    fun play() {
        if (isReady.get()) {
            playRequested.set(false)
            setCurrentState(PlayerState.PLAYING_NORMALLY)
        } else {
            playRequested.set(true)
        }
    }

    fun stop() {
        requestedProgress = 0f
        val wasActive = currentState != PlayerState.STOPPED
        applyStoppedState()
        if (wasActive) {
            // tell the listeners too (the mouth clip of the pronunciation screen follows the audio)
            currentState = PlayerState.STOPPED
            onPlayerStateChanged?.invoke(PlayerState.STOPPED)
        }
    }

    private fun applyStoppedState() {
        stopReportingProgress()
        if (currentState != PlayerState.STOPPED) {
            mediaPlayer?.stop()
        }
        binding.waveView.progress = 0f
        binding.slowPlaybackButtonPlay.visibility = VISIBLE
        binding.slowPlaybackButtonStop.visibility = GONE
        binding.normalPlaybackButtonPlay.visibility = VISIBLE
        binding.normalPlaybackButtonStop.visibility = GONE
    }

    private fun startReportingProgress() {
        stopReportingProgress()
        progressTimer = Timer()
        progressTimer.schedule(
            object : TimerTask() {
                override fun run() {
                    val player = mediaPlayer ?: return
                    if (!player.isPlaying || player.duration == 0) {
                        return
                    }
                    val progress = ceil(player.currentPosition * 100f / player.duration)
                        .coerceIn(0f, 100f)
                    try {
                        binding.waveView.progress = progress
                    } catch (_: Exception) {
                    }
                }
            },
            0L,
            100L,
        )
    }

    private fun stopReportingProgress() {
        progressTimer.cancel()
    }

    fun releaseResources() {
        audioBytes = null
        scope.cancel()
        // a RecyclerView recycles the card and binds it to another phrase: a cancelled scope would never load that
        // phrase's audio again (flat waveform, silent speaker button)
        scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        stopReportingProgress()
        isReady.set(false)
        playRequested.set(false)
        localAudioPath = ""
        currentState = PlayerState.STOPPED
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
    }
}
