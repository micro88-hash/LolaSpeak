package com.lolaspeak.lolaspeak.modules.unitcompleted.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.SectionCompletedComponentBinding;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.SectionData;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionCompletedComponent.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/components/SectionCompletedComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SectionCompletedComponentBinding;", "setData", "", "sectionData", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/SectionData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SectionCompletedComponent extends ConstraintLayout {
    private final SectionCompletedComponentBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SectionCompletedComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SectionCompletedComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionCompletedComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        SectionCompletedComponentBinding inflate = SectionCompletedComponentBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ SectionCompletedComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(SectionData sectionData) {
        Intrinsics.checkNotNullParameter(sectionData, "sectionData");
        SectionCompletedComponentBinding sectionCompletedComponentBinding = this.binding;
        ImageView sectionImageView = sectionCompletedComponentBinding.sectionImageView;
        Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView");
        DownloadImageTask.execute$default(new DownloadImageTask(sectionImageView), sectionData.getSectionImage(), null, 2, null);
        sectionCompletedComponentBinding.sectionNameView.setText(sectionData.getSectionName());
        sectionCompletedComponentBinding.sectionNameView.setTextColor(getContext().getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(sectionData.getSectionNumber())));
        sectionCompletedComponentBinding.lessonsCountView.setText(getResources().getQuantityString(R.plurals.common_plural_lessons, sectionData.getSectionLessons(), Integer.valueOf(sectionData.getSectionLessons())));
        sectionCompletedComponentBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(sectionData.getSectionNumber()));
        sectionCompletedComponentBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionCompletedGlowResource(sectionData.getSectionNumber()));
        sectionCompletedComponentBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), JourneySectionResourcesHelper.INSTANCE.getColorResource(sectionData.getSectionNumber())));
    }
}
