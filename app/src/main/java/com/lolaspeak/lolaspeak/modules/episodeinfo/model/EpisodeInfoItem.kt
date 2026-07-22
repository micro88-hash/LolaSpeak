package com.lolaspeak.lolaspeak.modules.episodeinfo.model

import com.lolaspeak.lolaspeak.R

data class EpisodeInfoItem(
    val type: ButtonType,
    var state: ButtonState,
    val percent: Int? = null,
    val tipsCount: Int? = null,
    val tipsWithProgress: Int? = null,
) {
    var prevItemState: ButtonState? = null
    var nextItemState: ButtonState? = null

    enum class ButtonState {
        DISABLED,
        ENABLED,
        ACTIVE,
        COMPLETED;

        val icon: Int
            get() = when (this) {
                DISABLED -> R.drawable.ic_ep_info_state_closed
                ENABLED -> R.drawable.ic_ep_info_state_ready
                ACTIVE -> R.drawable.ic_ep_info_state_ready
                COMPLETED -> R.drawable.ic_ep_info_state_done
            }

        val arrowIcon: Int
            get() = if (this == ACTIVE) {
                R.drawable.ic_arrow_next_yellow
            } else {
                R.drawable.ic_arrow_yellow
            }

        val titleColor: Int
            get() = when (this) {
                DISABLED -> R.color.text_label03
                ENABLED -> R.color.text_label01
                ACTIVE -> R.color.text_label01
                COMPLETED -> R.color.text_label01
            }
    }

    enum class ButtonType {
        TRAINING,
        PRONUNCIATION,
        TIPS,
        ACTION,
        RECORDING;

        val icon: Int
            get() = when (this) {
                TRAINING -> R.drawable.ic_training_icon
                PRONUNCIATION -> R.drawable.ic_pronunciation_icon
                TIPS -> R.drawable.ic_tips_icon
                ACTION -> R.drawable.ic_action_icon
                RECORDING -> R.drawable.ic_review_icon
            }

        val title: Int
            get() = when (this) {
                TRAINING -> R.string.episode_info_training_mode_title
                PRONUNCIATION -> R.string.episode_info_part_pronunciation_title
                TIPS -> R.string.episode_info_tips_title
                ACTION -> R.string.episode_info_oscar_mode_title
                RECORDING -> R.string.screen_practice_recording_blurview_label
            }

        val defaultDescription: Int
            get() = when (this) {
                TRAINING -> R.string.episode_info_training_mode_description
                PRONUNCIATION -> R.string.episode_info_part_pronunciation_description
                TIPS -> R.string.episode_info_tips_description
                ACTION -> R.string.episode_info_oscar_mode_description
                RECORDING -> 0
            }

        val backgroundImage: Int
            get() = when (this) {
                TRAINING -> R.drawable.ep_info_training
                PRONUNCIATION -> R.drawable.ep_info_pronunciation
                TIPS -> R.drawable.ep_info_tips
                ACTION -> R.drawable.ep_info_oscar
                RECORDING -> 0
            }

        val itemViewType: Int
            get() = if (this == RECORDING) 1 else 0
    }
}
