package com.lolaspeak.lolaspeak.services.remoteconfig;

import androidx.media3.exoplayer.ExoPlayer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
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
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RemoteConfigService.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0016J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001aH\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020\u0010H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigService;", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "<init>", "()V", "remoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "fetch", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdateStatus", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/UpdateStatus;", "getPaywallCongratulationUrl", "", "getRecentMaxCount", "", "getAbTest19", "", "getPronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "getOnboardingSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/OnboardingSettings;", "getPronunciationModelSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationModelSettings;", "getVideoPracticeWizardSpeedSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/VideoPracticeWizardSpeedSettings;", "getAndroidPronunciationServers", "", "getGuidedSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/GuidedSpeakingConfig;", "getStudyBuddyConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/StudyBuddyConfig;", "getFreeSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/FreeSpeakingConfig;", "showLongSubscribeButtonText", "studyBuddyCollaborativeFiltering", "getReviewAccounts", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/ReviewAccount;", "featureFamilyPlanIsEnabled", "getInactiveEvents", "androidRecognitionTestEnabled", "isMixpanelEnabled", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RemoteConfigService implements RemoteConfigServiceInput {
    private static final String AB_TEST_ANDROID_19 = "ab_test_android_19";
    private static final String ANDROID_PRONUNCIATION_SERVERS = "android_pronunciation_servers";
    private static final String ANDROID_RECOGNITION_TEST_ENABLED = "android_recognition_test_enabled";
    private static final String ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT = "android_show_long_subscribe_button_text";
    private static final String FEATURE_FAMILY_PLAN_IS_ENABLED = "feature_family_plan_is_enabled";
    private static final String FREE_SPEAKING_CONFIG = "free_speaking_config";
    private static final String GUIDED_SPEAKING_CONFIG = "guided_speaking_config";
    private static final String INACTIVE_EVENTS = "inactive_events";
    private static final String IS_MIXPANEL_ENABLED = "is_mixpanel_enabled";
    private static final String MINIMAL_VERSION = "minimal_version";
    private static final String NEWEST_VERSION = "newest_version";
    private static final String ONBOARDING_SETTINGS = "onboarding_settings";
    private static final String PAYWALL_CONGRATULATION = "paywall_congratulation";
    private static final String PRONUNCIATION_MODEL_SETTINGS = "pronunciation_model_settings";
    private static final String PRONUNCIATION_SETTINGS = "pronunciation_settings";
    private static final String RECENT_MAX_COUNT = "recent_max_count";
    private static final String REVIEW_ACCOUNTS = "review_accounts";
    private static final String STUDY_BUDDY_COLLABORATIVE_FILTERING = "study_buddy_collaborative_filtering";
    private static final String STUDY_BUDDY_CONFIG = "study_buddy_config";
    private static final String VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS = "video_practice_wizard_speed_settings";
    private final FirebaseRemoteConfig remoteConfig;

    public RemoteConfigService() {
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfig, "getInstance(...)");
        this.remoteConfig = firebaseRemoteConfig;
        FirebaseRemoteConfigSettings build = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(0L).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        firebaseRemoteConfig.setConfigSettingsAsync(build);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetch(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1 r0 = (com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1 r0 = new com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService$fetch$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L49
            goto L49
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r4 = r4.remoteConfig     // Catch: java.lang.Exception -> L49
            com.google.android.gms.tasks.Task r4 = r4.fetchAndActivate()     // Catch: java.lang.Exception -> L49
            java.lang.String r5 = "fetchAndActivate(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)     // Catch: java.lang.Exception -> L49
            r0.label = r3     // Catch: java.lang.Exception -> L49
            java.lang.Object r4 = kotlinx.coroutines.tasks.TasksKt.await(r4, r0)     // Catch: java.lang.Exception -> L49
            if (r4 != r1) goto L49
            return r1
        L49:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService.fetch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public UpdateStatus getUpdateStatus() {
        String string = this.remoteConfig.getString(MINIMAL_VERSION);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.remoteConfig.getString(NEWEST_VERSION);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new UpdateStatus(string, string2);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public String getPaywallCongratulationUrl() {
        String string = this.remoteConfig.getString(PAYWALL_CONGRATULATION);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public long getRecentMaxCount() {
        return this.remoteConfig.getLong(RECENT_MAX_COUNT);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean getAbTest19() {
        return this.remoteConfig.getBoolean(AB_TEST_ANDROID_19);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public PronunciationSettings getPronunciationSettings() {
        String string = this.remoteConfig.getString(PRONUNCIATION_SETTINGS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                return new PronunciationSettings(jSONObject.getLong("endOfSpeechTimeout"), jSONObject.getInt("phonemesPerSecond"), jSONObject.getInt("sensitivity"), jSONObject.getInt("beginnerSensitivity"));
            } catch (Exception unused) {
            }
        }
        return new PronunciationSettings(0L, 0, 0, 0, 15, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public OnboardingSettings getOnboardingSettings() {
        String string = this.remoteConfig.getString(ONBOARDING_SETTINGS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                String string2 = jSONObject.getString("onboardingEpisodeID");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("reviewEpisodeID");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("permissionsWizardID");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = jSONObject.getString("prepareReviewWizardID");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = jSONObject.getString("startPracticeWizardID");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return new OnboardingSettings(string2, string3, string4, string5, string6, jSONObject.getInt("timeToSeek"));
            } catch (Exception unused) {
            }
        }
        return new OnboardingSettings(null, null, null, null, null, 0, 63, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public PronunciationModelSettings getPronunciationModelSettings() {
        String string = this.remoteConfig.getString(PRONUNCIATION_MODEL_SETTINGS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                int i = jSONObject.getInt("version");
                String string2 = jSONObject.getString("key");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("downloadUrl");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new PronunciationModelSettings(i, string2, string3);
            } catch (Exception unused) {
            }
        }
        return new PronunciationModelSettings(0, null, null, 7, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public VideoPracticeWizardSpeedSettings getVideoPracticeWizardSpeedSettings() {
        String string = this.remoteConfig.getString(VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                return new VideoPracticeWizardSpeedSettings(jSONObject.getInt("wordsCountInPhraseToCountIt"), jSONObject.getInt("phrasesCountToShowWizardAfter"), jSONObject.getInt("countOfPossibleShows"));
            } catch (Exception unused) {
            }
        }
        return new VideoPracticeWizardSpeedSettings(0, 0, 0, 7, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public List<String> getAndroidPronunciationServers() {
        String string = this.remoteConfig.getString(ANDROID_PRONUNCIATION_SERVERS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string2 = jSONArray.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(string2);
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public GuidedSpeakingConfig getGuidedSpeakingConfig() {
        String string = this.remoteConfig.getString(GUIDED_SPEAKING_CONFIG);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                return new GuidedSpeakingConfig((float) new JSONObject(string).getDouble("similarity_sensitivity"));
            } catch (Exception unused) {
            }
        }
        return new GuidedSpeakingConfig(0.5f);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public StudyBuddyConfig getStudyBuddyConfig() {
        String string = this.remoteConfig.getString(STUDY_BUDDY_CONFIG);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                double d = 1000;
                return new StudyBuddyConfig((float) jSONObject.getDouble("similarity_sensitivity"), (long) (jSONObject.getDouble("start_time_word") * d), (long) (jSONObject.getDouble("start_time_phrase") * d), (long) (jSONObject.getDouble("end_time_word") * d), (long) (jSONObject.getDouble("end_time_phrase") * d), jSONObject.getInt("phonemes_per_second"), (long) (jSONObject.getDouble("additional_time") * d));
            } catch (Exception unused) {
            }
        }
        return new StudyBuddyConfig(0.7f, 10000L, 10000L, 1500L, 2500L, 7, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public FreeSpeakingConfig getFreeSpeakingConfig() {
        String string = this.remoteConfig.getString(FREE_SPEAKING_CONFIG);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                return new FreeSpeakingConfig(new JSONObject(string).getInt("max_recording_duration_ms"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return new FreeSpeakingConfig(15000);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean showLongSubscribeButtonText() {
        return this.remoteConfig.getBoolean(ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean studyBuddyCollaborativeFiltering() {
        return this.remoteConfig.getBoolean(STUDY_BUDDY_COLLABORATIVE_FILTERING);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public List<ReviewAccount> getReviewAccounts() {
        String string = this.remoteConfig.getString(REVIEW_ACCOUNTS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string2 = jSONObject.getString("id");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String string3 = jSONObject.getString("email");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = jSONObject.getString(MixpanelDbKeys.KEY_TOKEN);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    arrayList.add(new ReviewAccount(string2, string3, string4));
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean featureFamilyPlanIsEnabled() {
        return this.remoteConfig.getBoolean(FEATURE_FAMILY_PLAN_IS_ENABLED);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public List<String> getInactiveEvents() {
        String string = this.remoteConfig.getString(INACTIVE_EVENTS);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (string.length() > 0) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string2 = jSONArray.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    arrayList.add(string2);
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean androidRecognitionTestEnabled() {
        return this.remoteConfig.getBoolean(ANDROID_RECOGNITION_TEST_ENABLED);
    }

    @Override // com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
    public boolean isMixpanelEnabled() {
        return this.remoteConfig.getBoolean(IS_MIXPANEL_ENABLED);
    }
}
