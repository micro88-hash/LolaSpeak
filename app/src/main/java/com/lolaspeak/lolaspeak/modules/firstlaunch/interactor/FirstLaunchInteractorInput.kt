package com.lolaspeak.lolaspeak.modules.firstlaunch.interactor;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FirstLaunchInteractorInput.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH&J\b\u0010\u0010\u001a\u00020\u0003H&J\u001e\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\rH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/interactor/FirstLaunchInteractorInput;", "", "initialize", "", "requestSkipToNextStep", "requestNextStep", "onPageSelected", "position", "", "struggleTipsCompleted", "completedStrugglesCount", "vocabularyTestCompleted", "testCompleted", "", "notificationPermissionCompleted", "granted", "prevStep", "onListItemsSelected", "pageType", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageType;", "selectedItems", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "onChangeTime", "h", "m", "onNameChanged", "name", "", "onKeyboardStateChanged", "visible", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FirstLaunchInteractorInput {
    void initialize();

    void notificationPermissionCompleted(boolean granted);

    void onChangeTime(int h, int m);

    void onKeyboardStateChanged(boolean visible);

    void onListItemsSelected(FirstLaunchPageType pageType, List<FirstLaunchListItem> selectedItems);

    void onNameChanged(String name);

    void onPageSelected(int position);

    void prevStep();

    void requestNextStep();

    void requestSkipToNextStep();

    void struggleTipsCompleted(int completedStrugglesCount);

    void vocabularyTestCompleted(boolean testCompleted);
}
