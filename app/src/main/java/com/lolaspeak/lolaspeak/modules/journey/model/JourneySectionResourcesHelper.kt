package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.R
object JourneySectionResourcesHelper {
    private var xi: ,
    fun getSectionGlowResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.bg_section_glow_1
        if (i == 2) {
        return R.drawable.bg_section_glow_2
        if (i == 3) {
        return R.drawable.bg_section_glow_3
        if (i == 4) {
        return R.drawable.bg_section_glow_4
        return R.drawable.bg_section_glow_5
    }
    fun getSectionCompletedGlowResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.bg_section_completed_glow_1
        if (i == 2) {
        return R.drawable.bg_section_completed_glow_2
        if (i == 3) {
        return R.drawable.bg_section_completed_glow_3
        if (i == 4) {
        return R.drawable.bg_section_completed_glow_4
        return R.drawable.bg_section_completed_glow_5
    }
    fun getSectionBackgroundResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.bg_section_background_1
        if (i == 2) {
        return R.drawable.bg_section_background_2
        if (i == 3) {
        return R.drawable.bg_section_background_3
        if (i == 4) {
        return R.drawable.bg_section_background_4
        return R.drawable.bg_section_background_5
    }
    fun getSectionButtonResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.bg_section_button_1
        if (i == 2) {
        return R.drawable.bg_section_button_2
        if (i == 3) {
        return R.drawable.bg_section_button_3
        if (i == 4) {
        return R.drawable.bg_section_button_4
        return R.drawable.bg_section_button_5
    }
    fun getSectionBorderResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.section_border_gradient_1
        if (i == 2) {
        return R.drawable.section_border_gradient_2
        if (i == 3) {
        return R.drawable.section_border_gradient_3
        if (i == 4) {
        return R.drawable.section_border_gradient_4
        return R.drawable.section_border_gradient_5
    }
    fun getUnitRingResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.journey_unit_ring_1
        if (i == 2) {
        return R.drawable.journey_unit_ring_2
        if (i == 3) {
        return R.drawable.journey_unit_ring_3
        if (i == 4) {
        return R.drawable.journey_unit_ring_4
        return R.drawable.journey_unit_ring_5
    }
    fun getTopLineResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.journey_top_line_1
        if (i == 2) {
        return R.drawable.journey_top_line_2
        if (i == 3) {
        return R.drawable.journey_top_line_3
        if (i == 4) {
        return R.drawable.journey_top_line_4
        return R.drawable.journey_top_line_5
    }
    fun getBottomLineResource(sectionNumber: Int): Int {
        val i: Int = sectionNumber % 5
        if (i == 1) {
        return R.drawable.journey_bottom_line_1
        if (i == 2) {
        return R.drawable.journey_bottom_line_2
        if (i == 3) {
        return R.drawable.journey_bottom_line_3
        if (i == 4) {
        return R.drawable.journey_bottom_line_4
        return R.drawable.journey_bottom_line_5
    }
}
