package com.lolaspeak.lolaspeak.modules.streakaward.activity;

import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType;
import kotlin.Metadata;

/* compiled from: StreakAwardActivityInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakaward/activity/StreakAwardActivityInput;", "", "close", "", "displayStreakDay", "goal", "", "displayStarImage", "visible", "", "displayGiftText", "type", "Lcom/lolaspeak/lolaspeak/modules/streakaward/model/StreaksReachedGoalType;", "count", "displayGiftImage", "iconId", "displayContinueButton", "displayContinueBroadcast", "displayUpdateModal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StreakAwardActivityInput {
    void close();

    void displayContinueBroadcast(StreaksReachedGoalType type);

    void displayContinueButton(StreaksReachedGoalType type);

    void displayGiftImage(StreaksReachedGoalType type, int count, int iconId);

    void displayGiftText(StreaksReachedGoalType type, int count);

    void displayStarImage(boolean visible);

    void displayStreakDay(int goal);

    void displayUpdateModal();
}
