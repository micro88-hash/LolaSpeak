package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchNotificationTimeViewHolder.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0012\u0010\u0019\u001a\u00020\u00122\b\b\u0001\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchNotificationTimeViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchNotificationTimeViewBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchNotificationTimeViewBinding;Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter;)V", "timePicker", "Landroid/widget/TimePicker;", "timeImageBase", "Landroid/widget/ImageView;", "timeImageOverlay", "timePickerContainer", "Landroid/widget/FrameLayout;", "lastHour", "", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "onTimeChanged", "hour", "minute", "checkTimeOfDay", "animateTimeImage", "imageRes", "setupHoursAndMinutes", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchNotificationTimeViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    public static final int MINUTES_INTERVAL = 15;
    private int lastHour;
    private final FirstLaunchPageAdapter parentAdapter;
    private final ImageView timeImageBase;
    private final ImageView timeImageOverlay;
    private final TimePicker timePicker;
    private final FrameLayout timePickerContainer;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> MINUTES = CollectionsKt.listOf((Object[]) new String[]{"00", "15", "30", "45"});
    private static final List<String> HOURS = CollectionsKt.listOf((Object[]) new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"});

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchNotificationTimeViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding r8, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter r9) {
        /*
            r7 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r8.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r7.<init>(r0)
            r7.parentAdapter = r9
            android.widget.TimePicker r9 = r8.timePicker
            java.lang.String r0 = "timePicker"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r7.timePicker = r9
            android.widget.ImageView r0 = r8.timeImageBase
            java.lang.String r1 = "timeImageBase"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r7.timeImageBase = r0
            android.widget.ImageView r0 = r8.timeImageOverlay
            java.lang.String r1 = "timeImageOverlay"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r7.timeImageOverlay = r0
            android.widget.FrameLayout r8 = r8.timePickerContainer
            java.lang.String r0 = "timePickerContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            r7.timePickerContainer = r8
            r0 = 19
            r7.lastHour = r0
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r1 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r2 = r7.itemView
            android.content.Context r2 = r2.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            android.graphics.drawable.Drawable r1 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.focusedTextInput$default(r1, r2, r3, r4, r5, r6)
            r8.setBackground(r1)
            r8 = 1
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r9.setIs24HourView(r8)
            r9.setHour(r0)
            r8 = 0
            r9.setMinute(r8)
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda0 r8 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda0
            r8.<init>()
            r9.setOnTimeChangedListener(r8)
            r7.setupHoursAndMinutes()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(FirstLaunchPageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        onTimeChanged(this.timePicker.getHour(), this.timePicker.getMinute());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTimeChanged(int hour, int minute) {
        this.parentAdapter.getOnNotificationTimeChanged().invoke(Integer.valueOf(hour), Integer.valueOf(minute * 15));
        checkTimeOfDay(hour);
    }

    private final void checkTimeOfDay(int hour) {
        int i = this.lastHour;
        if (i == 5 && hour == 6) {
            animateTimeImage(R.drawable.first_launch_sunrise);
        } else if (i == 11 && hour == 12) {
            animateTimeImage(R.drawable.first_launch_afternoon);
        } else if (i == 17 && hour == 18) {
            animateTimeImage(R.drawable.first_launch_sunset);
        } else if (i == 23 && hour == 0) {
            animateTimeImage(R.drawable.first_launch_night);
        } else if (i == 6 && hour == 5) {
            animateTimeImage(R.drawable.first_launch_night);
        } else if (i == 12 && hour == 11) {
            animateTimeImage(R.drawable.first_launch_sunrise);
        } else if (i == 18 && hour == 17) {
            animateTimeImage(R.drawable.first_launch_afternoon);
        } else if (i == 0 && hour == 23) {
            animateTimeImage(R.drawable.first_launch_sunset);
        }
        this.lastHour = hour;
    }

    private final void animateTimeImage(final int imageRes) {
        this.timeImageBase.animate().alpha(0.0f).setDuration(400L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchNotificationTimeViewHolder.animateTimeImage$lambda$0(FirstLaunchNotificationTimeViewHolder.this, imageRes);
            }
        });
        this.timeImageOverlay.setImageResource(imageRes);
        this.timeImageOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchNotificationTimeViewHolder.animateTimeImage$lambda$1(FirstLaunchNotificationTimeViewHolder.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateTimeImage$lambda$0(FirstLaunchNotificationTimeViewHolder firstLaunchNotificationTimeViewHolder, int i) {
        firstLaunchNotificationTimeViewHolder.timeImageBase.setAlpha(1.0f);
        firstLaunchNotificationTimeViewHolder.timeImageBase.setImageResource(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateTimeImage$lambda$1(FirstLaunchNotificationTimeViewHolder firstLaunchNotificationTimeViewHolder) {
        firstLaunchNotificationTimeViewHolder.timeImageOverlay.setAlpha(0.0f);
    }

    private final void setupHoursAndMinutes() {
        View findViewById = this.timePicker.findViewById(Resources.getSystem().getIdentifier("hour", "id", "android"));
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        if (findViewById instanceof NumberPicker) {
            NumberPicker numberPicker = (NumberPicker) findViewById;
            numberPicker.setMinValue(0);
            numberPicker.setMaxValue(23);
            numberPicker.setDisplayedValues((String[]) HOURS.toArray(new String[0]));
        }
        View findViewById2 = this.timePicker.findViewById(Resources.getSystem().getIdentifier("minute", "id", "android"));
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        if (findViewById2 instanceof NumberPicker) {
            NumberPicker numberPicker2 = (NumberPicker) findViewById2;
            numberPicker2.setMinValue(0);
            numberPicker2.setMaxValue(3);
            numberPicker2.setDisplayedValues((String[]) MINUTES.toArray(new String[0]));
        }
    }

    /* compiled from: FirstLaunchNotificationTimeViewHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchNotificationTimeViewHolder$Companion;", "", "<init>", "()V", "MINUTES_INTERVAL", "", "MINUTES", "", "", "getMINUTES", "()Ljava/util/List;", "HOURS", "getHOURS", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getMINUTES() {
            return FirstLaunchNotificationTimeViewHolder.MINUTES;
        }

        public final List<String> getHOURS() {
            return FirstLaunchNotificationTimeViewHolder.HOURS;
        }
    }
}
