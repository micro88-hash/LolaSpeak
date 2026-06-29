package com.lolaspeak.lolaspeak.services.remoteconfig;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: RemoteConfigServiceInput.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u001cH&J\b\u0010\u001d\u001a\u00020\u0016H&J\b\u0010\u001e\u001a\u00020\u0016H&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0014H&J\b\u0010!\u001a\u00020\u0016H&J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H&J\b\u0010#\u001a\u00020\u0016H&J\b\u0010$\u001a\u00020\u0016H&¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "", "fetch", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdateStatus", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/UpdateStatus;", "getPaywallCongratulationUrl", "", "getPronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "getPronunciationModelSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationModelSettings;", "getRecentMaxCount", "", "getOnboardingSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/OnboardingSettings;", "getVideoPracticeWizardSpeedSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/VideoPracticeWizardSpeedSettings;", "getAndroidPronunciationServers", "", "getAbTest19", "", "getGuidedSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/GuidedSpeakingConfig;", "getStudyBuddyConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/StudyBuddyConfig;", "getFreeSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/FreeSpeakingConfig;", "showLongSubscribeButtonText", "studyBuddyCollaborativeFiltering", "getReviewAccounts", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/ReviewAccount;", "featureFamilyPlanIsEnabled", "getInactiveEvents", "androidRecognitionTestEnabled", "isMixpanelEnabled", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface RemoteConfigServiceInput {
    boolean androidRecognitionTestEnabled();

    boolean featureFamilyPlanIsEnabled();

    Object fetch(Continuation<? super Unit> continuation);

    boolean getAbTest19();

    List<String> getAndroidPronunciationServers();

    FreeSpeakingConfig getFreeSpeakingConfig();

    GuidedSpeakingConfig getGuidedSpeakingConfig();

    List<String> getInactiveEvents();

    OnboardingSettings getOnboardingSettings();

    String getPaywallCongratulationUrl();

    PronunciationModelSettings getPronunciationModelSettings();

    PronunciationSettings getPronunciationSettings();

    long getRecentMaxCount();

    List<ReviewAccount> getReviewAccounts();

    StudyBuddyConfig getStudyBuddyConfig();

    UpdateStatus getUpdateStatus();

    VideoPracticeWizardSpeedSettings getVideoPracticeWizardSpeedSettings();

    boolean isMixpanelEnabled();

    boolean showLongSubscribeButtonText();

    boolean studyBuddyCollaborativeFiltering();
}
