package com.lolaspeak.lolaspeak.modules.journey.model;

import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;

/* compiled from: JourneySectionResourcesHelper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneySectionResourcesHelper;", "", "<init>", "()V", "getColorResource", "", "sectionNumber", "getSectionGlowResource", "getSectionCompletedGlowResource", "getSectionBackgroundResource", "getSectionButtonResource", "getSectionBorderResource", "getUnitRingResource", "getTopLineResource", "getBottomLineResource", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionResourcesHelper {
    public static final JourneySectionResourcesHelper INSTANCE = new JourneySectionResourcesHelper();

    private JourneySectionResourcesHelper() {
    }

    public final int getColorResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.color.section_color_1;
        }
        if (i == 2) {
            return R.color.section_color_2;
        }
        if (i == 3) {
            return R.color.section_color_3;
        }
        if (i == 4) {
            return R.color.section_color_4;
        }
        return R.color.section_color_5;
    }

    public final int getSectionGlowResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.bg_section_glow_1;
        }
        if (i == 2) {
            return R.drawable.bg_section_glow_2;
        }
        if (i == 3) {
            return R.drawable.bg_section_glow_3;
        }
        if (i == 4) {
            return R.drawable.bg_section_glow_4;
        }
        return R.drawable.bg_section_glow_5;
    }

    public final int getSectionCompletedGlowResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.bg_section_completed_glow_1;
        }
        if (i == 2) {
            return R.drawable.bg_section_completed_glow_2;
        }
        if (i == 3) {
            return R.drawable.bg_section_completed_glow_3;
        }
        if (i == 4) {
            return R.drawable.bg_section_completed_glow_4;
        }
        return R.drawable.bg_section_completed_glow_5;
    }

    public final int getSectionBackgroundResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.bg_section_background_1;
        }
        if (i == 2) {
            return R.drawable.bg_section_background_2;
        }
        if (i == 3) {
            return R.drawable.bg_section_background_3;
        }
        if (i == 4) {
            return R.drawable.bg_section_background_4;
        }
        return R.drawable.bg_section_background_5;
    }

    public final int getSectionButtonResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.bg_section_button_1;
        }
        if (i == 2) {
            return R.drawable.bg_section_button_2;
        }
        if (i == 3) {
            return R.drawable.bg_section_button_3;
        }
        if (i == 4) {
            return R.drawable.bg_section_button_4;
        }
        return R.drawable.bg_section_button_5;
    }

    public final int getSectionBorderResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.section_border_gradient_1;
        }
        if (i == 2) {
            return R.drawable.section_border_gradient_2;
        }
        if (i == 3) {
            return R.drawable.section_border_gradient_3;
        }
        if (i == 4) {
            return R.drawable.section_border_gradient_4;
        }
        return R.drawable.section_border_gradient_5;
    }

    public final int getUnitRingResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.journey_unit_ring_1;
        }
        if (i == 2) {
            return R.drawable.journey_unit_ring_2;
        }
        if (i == 3) {
            return R.drawable.journey_unit_ring_3;
        }
        if (i == 4) {
            return R.drawable.journey_unit_ring_4;
        }
        return R.drawable.journey_unit_ring_5;
    }

    public final int getTopLineResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.journey_top_line_1;
        }
        if (i == 2) {
            return R.drawable.journey_top_line_2;
        }
        if (i == 3) {
            return R.drawable.journey_top_line_3;
        }
        if (i == 4) {
            return R.drawable.journey_top_line_4;
        }
        return R.drawable.journey_top_line_5;
    }

    public final int getBottomLineResource(int sectionNumber) {
        int i = sectionNumber % 5;
        if (i == 1) {
            return R.drawable.journey_bottom_line_1;
        }
        if (i == 2) {
            return R.drawable.journey_bottom_line_2;
        }
        if (i == 3) {
            return R.drawable.journey_bottom_line_3;
        }
        if (i == 4) {
            return R.drawable.journey_bottom_line_4;
        }
        return R.drawable.journey_bottom_line_5;
    }
}
