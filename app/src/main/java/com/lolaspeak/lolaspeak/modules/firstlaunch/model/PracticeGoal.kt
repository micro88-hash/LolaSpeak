package com.lolaspeak.lolaspeak.modules.firstlaunch.model;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.location.LocationRequest;
import com.lolaspeak.lolaspeak.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PracticeGoal.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "", "minutesPerDay", "", "iconResource", "graphResource", "descriptionResource", "wordsOneWeek", "phrasesFourWeeks", "minutesTwelveWeeks", "<init>", "(Ljava/lang/String;IIIIIIII)V", "getMinutesPerDay", "()I", "getIconResource", "getGraphResource", "getDescriptionResource", "getWordsOneWeek", "getPhrasesFourWeeks", "getMinutesTwelveWeeks", "MINUTES_30", "MINUTES_15", "MINUTES_5", "getTitle", "", "context", "Landroid/content/Context;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PracticeGoal {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PracticeGoal[] $VALUES;
    private final int descriptionResource;
    private final int graphResource;
    private final int iconResource;
    private final int minutesPerDay;
    private final int minutesTwelveWeeks;
    private final int phrasesFourWeeks;
    private final int wordsOneWeek;
    public static final PracticeGoal MINUTES_30 = new PracticeGoal("MINUTES_30", 0, 30, R.drawable.minutes_30_per_day, R.drawable.first_launch_30_minutes_per_day, R.string.onboarding_goals_30minutes_description, 210, 288, 2160);
    public static final PracticeGoal MINUTES_15 = new PracticeGoal("MINUTES_15", 1, 15, R.drawable.minutes_15_per_day, R.drawable.first_launch_15_minutes_per_day, R.string.onboarding_goals_15minutes_description, LocationRequest.PRIORITY_NO_POWER, 144, 1080);
    public static final PracticeGoal MINUTES_5 = new PracticeGoal("MINUTES_5", 2, 5, R.drawable.minutes_5_per_day, R.drawable.first_launch_5_minutes_per_day, R.string.onboarding_goals_5minutes_description, 35, 48, 360);

    private static final /* synthetic */ PracticeGoal[] $values() {
        return new PracticeGoal[]{MINUTES_30, MINUTES_15, MINUTES_5};
    }

    public static EnumEntries<PracticeGoal> getEntries() {
        return $ENTRIES;
    }

    public static PracticeGoal valueOf(String str) {
        return (PracticeGoal) Enum.valueOf(PracticeGoal.class, str);
    }

    public static PracticeGoal[] values() {
        return (PracticeGoal[]) $VALUES.clone();
    }

    private PracticeGoal(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.minutesPerDay = i2;
        this.iconResource = i3;
        this.graphResource = i4;
        this.descriptionResource = i5;
        this.wordsOneWeek = i6;
        this.phrasesFourWeeks = i7;
        this.minutesTwelveWeeks = i8;
    }

    public final int getMinutesPerDay() {
        return this.minutesPerDay;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final int getGraphResource() {
        return this.graphResource;
    }

    public final int getDescriptionResource() {
        return this.descriptionResource;
    }

    public final int getWordsOneWeek() {
        return this.wordsOneWeek;
    }

    public final int getPhrasesFourWeeks() {
        return this.phrasesFourWeeks;
    }

    public final int getMinutesTwelveWeeks() {
        return this.minutesTwelveWeeks;
    }

    static {
        PracticeGoal[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final String getTitle(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int i = R.plurals.practice_goal_minutes;
        int i2 = this.minutesPerDay;
        String quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }
}
