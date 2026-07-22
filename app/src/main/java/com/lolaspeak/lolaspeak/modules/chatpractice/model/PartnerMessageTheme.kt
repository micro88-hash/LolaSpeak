package com.lolaspeak.lolaspeak.modules.chatpractice.model

import androidx.annotation.DrawableRes
import com.lolaspeak.lolaspeak.R

enum class PartnerMessageTheme(
    @DrawableRes val backgroundRes: Int,
) {
    ORANGE(R.drawable.chat_partner_text_message_orange_bg),
    PINK(R.drawable.chat_partner_text_message_pink_bg),
    GREEN(R.drawable.chat_partner_text_message_green_bg),
    YELLOW(R.drawable.chat_partner_text_message_yellow_bg),
    LIGHT_BLUE(R.drawable.chat_partner_text_message_light_blue_bg),
    DEFAULT(R.drawable.chat_partner_text_message_default_bg)
    ;

    companion object {
        fun parse(value: String?): PartnerMessageTheme {
            return when (value) {
                "ORANGE" -> ORANGE
                "PINK" -> PINK
                "GREEN" -> GREEN
                "YELLOW" -> YELLOW
                "LIGHT_BLUE" -> LIGHT_BLUE
                else -> DEFAULT
            }
        }
    }
}
