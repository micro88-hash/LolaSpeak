package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.R

object JourneySectionResourcesHelper {
    fun getColorResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.color.section_color_1
        2 -> R.color.section_color_2
        3 -> R.color.section_color_3
        4 -> R.color.section_color_4
        else -> R.color.section_color_5
    }

    fun getSectionGlowResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.bg_section_glow_1
        2 -> R.drawable.bg_section_glow_2
        3 -> R.drawable.bg_section_glow_3
        4 -> R.drawable.bg_section_glow_4
        else -> R.drawable.bg_section_glow_5
    }

    fun getSectionCompletedGlowResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.bg_section_completed_glow_1
        2 -> R.drawable.bg_section_completed_glow_2
        3 -> R.drawable.bg_section_completed_glow_3
        4 -> R.drawable.bg_section_completed_glow_4
        else -> R.drawable.bg_section_completed_glow_5
    }

    fun getSectionBackgroundResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.bg_section_background_1
        2 -> R.drawable.bg_section_background_2
        3 -> R.drawable.bg_section_background_3
        4 -> R.drawable.bg_section_background_4
        else -> R.drawable.bg_section_background_5
    }

    fun getSectionButtonResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.bg_section_button_1
        2 -> R.drawable.bg_section_button_2
        3 -> R.drawable.bg_section_button_3
        4 -> R.drawable.bg_section_button_4
        else -> R.drawable.bg_section_button_5
    }

    fun getSectionBorderResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.section_border_gradient_1
        2 -> R.drawable.section_border_gradient_2
        3 -> R.drawable.section_border_gradient_3
        4 -> R.drawable.section_border_gradient_4
        else -> R.drawable.section_border_gradient_5
    }

    fun getUnitRingResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.journey_unit_ring_1
        2 -> R.drawable.journey_unit_ring_2
        3 -> R.drawable.journey_unit_ring_3
        4 -> R.drawable.journey_unit_ring_4
        else -> R.drawable.journey_unit_ring_5
    }

    fun getTopLineResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.journey_top_line_1
        2 -> R.drawable.journey_top_line_2
        3 -> R.drawable.journey_top_line_3
        4 -> R.drawable.journey_top_line_4
        else -> R.drawable.journey_top_line_5
    }

    fun getBottomLineResource(sectionNumber: Int): Int = when (sectionNumber % 5) {
        1 -> R.drawable.journey_bottom_line_1
        2 -> R.drawable.journey_bottom_line_2
        3 -> R.drawable.journey_bottom_line_3
        4 -> R.drawable.journey_bottom_line_4
        else -> R.drawable.journey_bottom_line_5
    }
}
