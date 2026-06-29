package com.lolaspeak.lolaspeak.modules.reward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.content.res.Resources
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.util.Property
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.media3.common.MimeTypes
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.gms.common.ConnectionResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DiscreteArcProgress
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.OscarProgressComponent
import com.lolaspeak.lolaspeak.components.OscarReflectionProgressComponent
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityRewardBinding
import com.lolaspeak.lolaspeak.databinding.ActivityRewardCorrectWordsScreenBinding
import com.lolaspeak.lolaspeak.databinding.ActivityRewardPronunciationScoreBinding
import com.lolaspeak.lolaspeak.databinding.ActivityRewardSmoothnessAndIntonationScreenBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.reward.RewardConfigurator
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractorInput
import com.lolaspeak.lolaspeak.modules.reward.model.SmoothnessIntonationAudio
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouterInput
import io.sentry.profilemeasurements.ProfileMeasurement
import java.io.IOException
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
enum class RewardActivity {
    CORRECT_WORDS("CORRECT_WORDS", 0, 0),
    SMOOTHNESS_INTONATION("SMOOTHNESS_INTONATION", 1, 1),
    PRONUNCIATION_SCORE("PRONUNCIATION_SCORE", 2, 2)

}
