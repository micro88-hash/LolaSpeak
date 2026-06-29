package com.lolaspeak.lolaspeak.modules.practice.interactor;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.danikula.videocache.HttpProxyCacheServer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode;
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState;
import com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.practice.presenter.PracticePresenterInput;
import com.lolaspeak.lolaspeak.modules.practice.services.ShuffleRandomizer;
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentData;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentProgress;
import com.lolaspeak.lolaspeak.networking.model.practice.SegmentPronunciationData;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.random.Random;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: PracticeInteractor.kt */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 £\u00012\u00020\u00012\u00020\u0002:\u0002£\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\b\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020\fH\u0016J\b\u0010T\u001a\u00020QH\u0002J\b\u0010U\u001a\u00020QH\u0002J\b\u0010V\u001a\u00020QH\u0002J\b\u0010W\u001a\u00020QH\u0002J\u0010\u0010X\u001a\u00020Q2\u0006\u0010Y\u001a\u00020,H\u0016J\b\u0010Z\u001a\u00020QH\u0016J\b\u0010[\u001a\u00020QH\u0016J\b\u0010\\\u001a\u00020QH\u0016J\b\u0010]\u001a\u00020QH\u0016J\b\u0010^\u001a\u00020QH\u0016J\b\u0010_\u001a\u00020QH\u0016J\b\u0010`\u001a\u00020QH\u0016J\b\u0010a\u001a\u00020QH\u0016J\b\u0010b\u001a\u00020QH\u0016J\b\u0010c\u001a\u00020QH\u0016J\b\u0010d\u001a\u00020QH\u0016J\b\u0010e\u001a\u00020QH\u0016J\u0018\u0010f\u001a\u00020Q2\u0006\u0010S\u001a\u00020\f2\u0006\u0010g\u001a\u00020\fH\u0016J\b\u0010h\u001a\u00020QH\u0016J\b\u0010i\u001a\u00020QH\u0016J\b\u0010j\u001a\u00020QH\u0016J\b\u0010k\u001a\u00020QH\u0016J\u0010\u0010l\u001a\u00020Q2\u0006\u0010m\u001a\u00020\u000fH\u0016J\u0010\u0010n\u001a\u00020Q2\u0006\u0010m\u001a\u00020\u000fH\u0016J\b\u0010o\u001a\u00020QH\u0016J\b\u0010p\u001a\u00020QH\u0016J\b\u0010q\u001a\u00020QH\u0016J\b\u0010r\u001a\u00020QH\u0016J\b\u0010s\u001a\u00020QH\u0016J\u0010\u0010t\u001a\u00020Q2\u0006\u0010u\u001a\u00020<H\u0016J\b\u0010v\u001a\u00020QH\u0016J\b\u0010w\u001a\u00020QH\u0016J\b\u0010x\u001a\u00020QH\u0016J\u0018\u0010y\u001a\u00020Q2\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020\fH\u0016J\b\u0010}\u001a\u00020QH\u0016J\u0011\u0010~\u001a\u00020Q2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J\t\u0010\u0081\u0001\u001a\u00020QH\u0016J\t\u0010\u0082\u0001\u001a\u00020QH\u0016J\u0013\u0010\u0083\u0001\u001a\u00020Q2\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0002J\u0011\u0010\u0086\u0001\u001a\u00020Q2\u0006\u0010S\u001a\u00020\fH\u0002J\t\u0010\u0087\u0001\u001a\u00020QH\u0002J\u001b\u0010\u0088\u0001\u001a\u00020Q2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010\u008a\u0001\u001a\u00020<H\u0002J$\u0010\u008b\u0001\u001a\u00020Q2\u0007\u0010\u008c\u0001\u001a\u0002072\u0007\u0010\u008d\u0001\u001a\u00020<2\u0007\u0010\u008e\u0001\u001a\u00020\fH\u0002J\t\u0010\u008f\u0001\u001a\u00020QH\u0002J\u0012\u0010\u0090\u0001\u001a\u00020Q2\u0007\u0010\u0091\u0001\u001a\u00020<H\u0002J\t\u0010\u0092\u0001\u001a\u00020\fH\u0002J\u0011\u0010\u0093\u0001\u001a\u00020\f2\u0006\u0010S\u001a\u00020\fH\u0002J\u001a\u0010\u0094\u0001\u001a\u00020Q2\u0006\u0010S\u001a\u00020\f2\u0007\u0010\u0095\u0001\u001a\u00020\fH\u0002J\t\u0010\u0096\u0001\u001a\u00020QH\u0002J\t\u0010\u0097\u0001\u001a\u00020\u000fH\u0002J\t\u0010\u0098\u0001\u001a\u00020QH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u00105\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020706j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u000207`8X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020<06j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020<`8X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020<06j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020<`8X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020J0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010L\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\"R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0099\u0001\u001a\u00030\u009a\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0085\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u009f\u0001\u001a\u00030 \u0001X\u0096\u0005¢\u0006\b\u001a\u0006\b¡\u0001\u0010¢\u0001¨\u0006¤\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/practice/interactor/PracticeInteractor;", "Lcom/lolaspeak/lolaspeak/modules/practice/interactor/PracticeInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/practice/presenter/PracticePresenterInput;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "pronunciationService", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;", "networking", "Lcom/lolaspeak/lolaspeak/modules/practice/networking/PracticeNetworkingInput;", "episodeId", "", "unitId", "nonePauseMode", "", "useReadAndSpeakMode", "improveEpisodesPronunciation", "activitySource", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/practice/presenter/PracticePresenterInput;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;Lcom/lolaspeak/lolaspeak/modules/practice/networking/PracticeNetworkingInput;ILjava/lang/Integer;ZZZLcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/danikula/videocache/HttpProxyCacheServer;)V", "Ljava/lang/Integer;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "randomizer", "Lcom/lolaspeak/lolaspeak/modules/practice/services/ShuffleRandomizer;", "recognizedSegments", "currentIndex", "settingMenuOpened", "closeMenuOpened", "currentPracticeMode", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeMode;", "currentPracticeState", "Lcom/lolaspeak/lolaspeak/modules/practice/model/PracticeState;", "rateIsSlower", "seeking", "wasRewind", "shuffleMode", "currentSegmentTime", "currentSegmentStartTime", "phrasesResults", "Ljava/util/HashMap;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "Lkotlin/collections/HashMap;", "subtitlesService", "Lcom/lolaspeak/lolaspeak/modules/practice/services/SubtitlesService;", "recognizedPhrases", "", "recordedFiles", "wasNotRecognized", "numberOfAttempts", "lastRecognitionSegmentIndex", "lastWordWasNotRecognized", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "videoPracticeWizardSpeedSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/VideoPracticeWizardSpeedSettings;", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "segmentProgressList", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/SegmentProgress;", "progress", "needToSeekTo", "currentAlignedTextItem", "Lcom/lolaspeak/lolaspeak/networking/model/common/AlignedTextItem;", "practiceSessionId", "initialize", "", "setVideoProgress", "milliseconds", "checkModeTooltipAndPlay", "checkTooFastWizard", "showTooFastWizard", "requestInitialPracticeMode", "setPracticeMode", "mode", "requestPause", "requestPlay", "destroyServices", "setActivityPaused", "setActivityResume", "setActivityStop", "requestRecognition", "requestRewindForward", "requestRewindBackward", "requestUpdateSpeed", "requestPlayAudio", "requestPauseAudio", "setProgressAudio", "duration", "requestToggleSettingMenu", "notifySettingMenuDismissed", "requestToggleCloseMenu", "requestLeavingEpisode", "switchTranslations", "active", "switchPhrases", "setVideoCompleted", "backToEpisodeInfo", "notifySeekingCompleted", "notifyModeSettingOpened", "requestRepeat", "onWordClicked", "word", "requestWizardClose", "requestWizardSlowSpeed", "reportIssue", "requestAddToFavorites", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "favoritesClosed", "trackMicrophonePermissionsResult", "permissionsResult", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "requestWordsCollectionSelector", "toggleShuffleMode", "openRewardScreen", "quality", "", "seekVideoTo", "setRecognizerListener", "startPronunciationService", "segmentIndex", "filepath", "saveRecognitionResult", "phraseProgress", "filePath", "segment_id", "congratulate", "errorHandler", "err", "getCurrentSegmentStartTime", "findSegmentIndex", "setCurrentSegmentProgress", "index", "applySegmentModifiers", "currentSegmentIsInteractive", "setEmptySegment", "trainingSetting", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/TrainingSetting;", "getTrainingSetting", "()Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/TrainingSetting;", "getQuality", "()F", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PracticeInteractor implements PracticeInteractorInput, CoroutineScope {
    private static final String FIRST_EPISODE_NAME = "Remember yesterday?";
    private static final String TAG = "PracticeInteractor";
    private static final String WIZARD_ID_PRESS_TO_SPEAK = "pressToSpeak";
    private static final String WIZARD_ID_SUBTITLES_SETTINGS_HOLLYWOOD = "subtitlesSettingsHollywood";
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Source activitySource;
    private boolean closeMenuOpened;
    private AlignedTextItem currentAlignedTextItem;
    private int currentIndex;
    private PracticeMode currentPracticeMode;
    private PracticeState currentPracticeState;
    private int currentSegmentStartTime;
    private int currentSegmentTime;
    private EpisodeData episode;
    private final int episodeId;
    private final boolean improveEpisodesPronunciation;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private int lastRecognitionSegmentIndex;
    private boolean lastWordWasNotRecognized;
    private final LocalStorageInput localStorage;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private Integer needToSeekTo;
    private final PracticeNetworkingInput networking;
    private final boolean nonePauseMode;
    private int numberOfAttempts;
    private HashMap<Integer, PronunciationProgressRequestData> phrasesResults;
    private final String practiceSessionId;
    private final PracticePresenterInput presenter;
    private int progress;
    private final PronunciationServiceType pronunciationService;
    private final PronunciationSettings pronunciationSettings;
    private final HttpProxyCacheServer proxy;
    private final ShuffleRandomizer randomizer;
    private boolean rateIsSlower;
    private final HashMap<Integer, String> recognizedPhrases;
    private int recognizedSegments;
    private final RecognizerInput recognizer;
    private final HashMap<Integer, String> recordedFiles;
    private final RemoteConfigServiceInput remoteConfigService;
    private boolean seeking;
    private final List<SegmentProgress> segmentProgressList;
    private boolean settingMenuOpened;
    private boolean shuffleMode;
    private final SubtitlesService subtitlesService;
    private final Integer unitId;
    private final boolean useReadAndSpeakMode;
    private final UserInput user;
    private VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings;
    private boolean wasNotRecognized;
    private boolean wasRewind;

    /* compiled from: PracticeInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PracticeState.values().length];
            try {
                iArr[PracticeState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PracticeState.RECOGNITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PracticeState.WAITING_FOR_RECOGNITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PracticeState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PracticeMode.values().length];
            try {
                iArr2[PracticeMode.READ_SPEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PracticeMode.HIDDEN_WORDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PracticeMode.LISTEN_SPEAK.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setActivityResume() {
    }

    public PracticeInteractor(PracticePresenterInput presenter, RecognizerInput recognizer, PronunciationServiceType pronunciationService, PracticeNetworkingInput networking, int i, Integer num, boolean z, boolean z2, boolean z3, Source activitySource, RemoteConfigServiceInput remoteConfigService, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, MixpanelAnalyticsInput mixpanelAnalytics, LocalStorageInput localStorage, HttpProxyCacheServer proxy) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(pronunciationService, "pronunciationService");
        Intrinsics.checkNotNullParameter(networking, "networking");
        Intrinsics.checkNotNullParameter(activitySource, "activitySource");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.recognizer = recognizer;
        this.pronunciationService = pronunciationService;
        this.networking = networking;
        this.episodeId = i;
        this.unitId = num;
        this.nonePauseMode = z;
        this.useReadAndSpeakMode = z2;
        this.improveEpisodesPronunciation = z3;
        this.activitySource = activitySource;
        this.remoteConfigService = remoteConfigService;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.localStorage = localStorage;
        this.proxy = proxy;
        this.user = new User();
        this.randomizer = new ShuffleRandomizer();
        this.currentIndex = -1;
        this.currentPracticeMode = PracticeMode.READ_SPEAK;
        this.currentPracticeState = PracticeState.PLAYING;
        this.shuffleMode = true;
        this.phrasesResults = new HashMap<>();
        this.subtitlesService = new SubtitlesService(localStorage.getCurrentLanguage(), new SubtitlesService.Callback() { // from class: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$$ExternalSyntheticLambda0
            @Override // com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService.Callback
            public final void onVisibleSubtitlesUpdate(SubtitlesService.Subtitles subtitles) {
                PracticeInteractor.subtitlesService$lambda$0(PracticeInteractor.this, subtitles);
            }
        });
        this.recognizedPhrases = new HashMap<>();
        this.recordedFiles = new HashMap<>();
        this.lastRecognitionSegmentIndex = -1;
        this.pronunciationSettings = remoteConfigService.getPronunciationSettings();
        this.segmentProgressList = new ArrayList();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subtitlesService$lambda$0(PracticeInteractor practiceInteractor, SubtitlesService.Subtitles subtitles) {
        practiceInteractor.presenter.presentSubtitles(subtitles);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void initialize() {
        String str;
        setRecognizerListener();
        List<String> androidPronunciationServers = this.remoteConfigService.getAndroidPronunciationServers();
        PronunciationServiceType pronunciationServiceType = this.pronunciationService;
        List<String> list = androidPronunciationServers;
        if (!list.isEmpty()) {
            str = (String) CollectionsKt.random(list, Random.INSTANCE);
        } else {
            str = "";
        }
        pronunciationServiceType.setServerUrl(str);
        if (this.nonePauseMode) {
            this.presenter.presentModesSetting(false);
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PracticeInteractor$initialize$1(this, null), 2, null);
        this.videoPracticeWizardSpeedSettings = this.remoteConfigService.getVideoPracticeWizardSpeedSettings();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setVideoProgress(int milliseconds) {
        int i;
        if (this.episode == null) {
            return;
        }
        if (milliseconds == 0) {
            this.currentIndex = -1;
        }
        this.progress = milliseconds;
        this.presenter.presentCurrentProgress((int) Math.ceil((milliseconds * 1000) / r0.getDuration()));
        int findSegmentIndex = findSegmentIndex(milliseconds);
        this.currentSegmentTime = milliseconds - this.currentSegmentStartTime;
        setCurrentSegmentProgress(milliseconds, findSegmentIndex);
        if (findSegmentIndex < 0) {
            setEmptySegment();
            return;
        }
        if (findSegmentIndex != this.currentIndex && currentSegmentIsInteractive() && this.wasNotRecognized && (i = this.numberOfAttempts) < 2) {
            this.numberOfAttempts = i + 1;
            requestRewindBackward();
            return;
        }
        int i2 = this.currentIndex;
        if (findSegmentIndex != i2 || this.wasRewind) {
            Log.d(">>>>>", String.valueOf(i2));
            this.wasRewind = false;
            this.currentIndex = findSegmentIndex;
            this.currentAlignedTextItem = null;
            applySegmentModifiers();
            if (this.lastWordWasNotRecognized && !this.rateIsSlower) {
                checkTooFastWizard();
            }
            this.lastWordWasNotRecognized = false;
            checkModeTooltipAndPlay();
        }
    }

    private final void checkModeTooltipAndPlay() {
        if (this.nonePauseMode || this.useReadAndSpeakMode) {
            return;
        }
        EpisodeData episodeData = this.episode;
        if ((episodeData == null || !episodeData.getReadAndSpeakOnly()) && !this.localStorage.getPracticeModeTooltipShown(this.user.getId())) {
            this.localStorage.setPracticeModeTooltipShown(this.user.getId(), true);
            requestPause();
            this.presenter.presentPracticeModeTooltip();
        }
    }

    private final void checkTooFastWizard() {
        int unrecognizedPhrasesCount = this.localStorage.getUnrecognizedPhrasesCount(this.user.getId()) + 1;
        this.localStorage.setUnrecognizedPhrasesCount(this.user.getId(), unrecognizedPhrasesCount);
        VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings = this.videoPracticeWizardSpeedSettings;
        Intrinsics.checkNotNull(videoPracticeWizardSpeedSettings);
        if (unrecognizedPhrasesCount == videoPracticeWizardSpeedSettings.getPhrasesCountToShowWizardAfter()) {
            this.localStorage.setUnrecognizedPhrasesCount(this.user.getId(), 0);
            this.localStorage.setTooFastWizardShowsCount(this.user.getId(), this.localStorage.getTooFastWizardShowsCount(this.user.getId()) + 1);
            showTooFastWizard();
        }
    }

    private final void showTooFastWizard() {
        requestPause();
        this.presenter.presentTooFastWizard(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestInitialPracticeMode() {
        EpisodeData episodeData;
        if (this.useReadAndSpeakMode || ((episodeData = this.episode) != null && episodeData.getReadAndSpeakOnly())) {
            this.currentPracticeMode = PracticeMode.READ_SPEAK;
            this.shuffleMode = false;
            this.presenter.presentModesSetting(false);
        } else {
            PracticeMode currentPracticeMode = this.localStorage.getCurrentPracticeMode();
            Intrinsics.checkNotNullExpressionValue(currentPracticeMode, "getCurrentPracticeMode(...)");
            this.currentPracticeMode = currentPracticeMode;
            this.shuffleMode = this.localStorage.getShufflePracticeMode();
        }
        this.presenter.presentCurrentMode(this.currentPracticeMode);
        this.presenter.presentShuffleMode(this.shuffleMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setPracticeMode(PracticeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == this.currentPracticeMode) {
            return;
        }
        this.currentPracticeMode = mode;
        this.localStorage.setCurrentPracticeMode(mode);
        this.subtitlesService.setMode(this.currentPracticeMode);
        this.presenter.presentCurrentMode(this.currentPracticeMode);
        if (this.currentPracticeState == PracticeState.RECOGNITION) {
            requestPause();
        }
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        EpisodeData episodeData = this.episode;
        String name = episodeData != null ? episodeData.getName() : null;
        EpisodeData episodeData2 = this.episode;
        mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, this.currentIndex, getTrainingSetting());
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestPause() {
        PracticeState practiceState;
        int i = WhenMappings.$EnumSwitchMapping$0[this.currentPracticeState.ordinal()];
        if (i == 1) {
            practiceState = PracticeState.PAUSED;
        } else if (i != 2) {
            return;
        } else {
            practiceState = PracticeState.WAITING_FOR_RECOGNITION;
        }
        this.currentPracticeState = practiceState;
        this.recognizer.stop();
        this.presenter.presentCurrentState(this.currentPracticeState, this.currentPracticeMode);
        if (this.currentSegmentTime > 0) {
            seekVideoTo(getCurrentSegmentStartTime());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestPlay() {
        if (this.currentPracticeState != PracticeState.WAITING_FOR_RECOGNITION) {
            PracticeState practiceState = PracticeState.PLAYING;
            this.currentPracticeState = practiceState;
            this.presenter.presentCurrentState(practiceState, this.currentPracticeMode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void destroyServices() {
        this.recognizer.destroy();
        this.presenter.destroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setActivityPaused() {
        requestPause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setActivityStop() {
        destroyServices();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestRecognition() {
        int i = this.currentIndex;
        if (i < 0 || this.episode == null) {
            return;
        }
        this.recognizedPhrases.remove(Integer.valueOf(i));
        this.presenter.presentRecognitionPhrase(new ArrayList(), new ArrayList());
        EpisodeData episodeData = this.episode;
        Intrinsics.checkNotNull(episodeData);
        SegmentData segmentData = episodeData.getTimeline().get(this.currentIndex);
        this.currentPracticeState = PracticeState.RECOGNITION;
        Integer num = this.needToSeekTo;
        if (num != null) {
            PracticePresenterInput practicePresenterInput = this.presenter;
            Intrinsics.checkNotNull(num);
            practicePresenterInput.seekVideoTo(num.intValue());
            this.needToSeekTo = null;
        }
        int i2 = this.lastRecognitionSegmentIndex;
        int i3 = this.currentIndex;
        if (i2 != i3) {
            this.lastRecognitionSegmentIndex = i3;
            this.numberOfAttempts = 0;
        }
        this.recognizer.start(segmentData.getId() + "-" + this.currentIndex, this.currentIndex, this.rateIsSlower, segmentData.getSubtitlesSource());
        this.presenter.presentCurrentState(this.currentPracticeState, this.currentPracticeMode);
        this.presenter.presentPressToSpeakWizard(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestRewindForward() {
        int startTime;
        EpisodeData episodeData = this.episode;
        if (episodeData == null || this.currentPracticeState == PracticeState.RECOGNITION || this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            return;
        }
        if (this.currentIndex >= episodeData.getTimeline().size() - 1) {
            startTime = ((int) episodeData.getDuration()) * 1000;
        } else {
            startTime = episodeData.getTimeline().get(this.currentIndex + 1).getStartTime();
        }
        this.recognizer.stop();
        this.seeking = true;
        this.currentPracticeState = PracticeState.PLAYING;
        seekVideoTo(startTime);
        this.presenter.presentCurrentState(this.currentPracticeState, this.currentPracticeMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestRewindBackward() {
        int i;
        SegmentData segmentData;
        EpisodeData episodeData = this.episode;
        if (episodeData == null) {
            return;
        }
        boolean z = false;
        if (this.currentIndex >= 0) {
            if (((this.currentPracticeState == PracticeState.PAUSED || this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) || this.currentSegmentTime <= 1000) && this.currentIndex > 0) {
                segmentData = (SegmentData) CollectionsKt.getOrNull(episodeData.getTimeline(), this.currentIndex - 1);
                this.wasNotRecognized = false;
                this.numberOfAttempts = 0;
                z = true;
            } else {
                segmentData = (SegmentData) CollectionsKt.getOrNull(episodeData.getTimeline(), this.currentIndex);
            }
            if (segmentData != null) {
                i = segmentData.getStartTime();
            } else {
                requestLeavingEpisode();
                return;
            }
        } else {
            i = 0;
        }
        this.recognizer.stop();
        this.wasRewind = !z;
        this.seeking = true;
        this.currentPracticeState = PracticeState.PLAYING;
        seekVideoTo(i);
        this.presenter.presentCurrentState(this.currentPracticeState, this.currentPracticeMode);
        this.recognizedPhrases.remove(Integer.valueOf(this.currentIndex));
        this.presenter.presentRecognitionPhrase(new ArrayList(), new ArrayList());
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestUpdateSpeed() {
        boolean z = !this.rateIsSlower;
        this.rateIsSlower = z;
        this.presenter.presentRateState(z);
        if (this.currentPracticeState == PracticeState.RECOGNITION) {
            requestPause();
        }
        if (this.rateIsSlower) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            EpisodeData episodeData = this.episode;
            String courseTitle = episodeData != null ? episodeData.getCourseTitle() : null;
            EpisodeData episodeData2 = this.episode;
            mixpanelAnalyticsInput.EPISODE_VIDEO_SPEED_CHANGED(courseTitle, episodeData2 != null ? episodeData2.getName() : null, this.currentIndex, 0.75f);
            return;
        }
        MixpanelAnalyticsInput mixpanelAnalyticsInput2 = this.mixpanelAnalytics;
        EpisodeData episodeData3 = this.episode;
        String courseTitle2 = episodeData3 != null ? episodeData3.getCourseTitle() : null;
        EpisodeData episodeData4 = this.episode;
        mixpanelAnalyticsInput2.EPISODE_VIDEO_SPEED_CHANGED(courseTitle2, episodeData4 != null ? episodeData4.getName() : null, this.currentIndex, 1.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestPlayAudio() {
        if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            this.presenter.playAudio(this.currentIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestPauseAudio() {
        if (this.currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            this.presenter.pauseAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setProgressAudio(int milliseconds, int duration) {
        this.presenter.presentAudioProgress((int) Math.ceil((milliseconds * 100) / duration));
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestToggleSettingMenu() {
        boolean z = this.settingMenuOpened;
        this.settingMenuOpened = !z;
        if (!z) {
            requestPause();
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            EpisodeData episodeData = this.episode;
            String courseTitle = episodeData != null ? episodeData.getCourseTitle() : null;
            EpisodeData episodeData2 = this.episode;
            mixpanelAnalyticsInput.EPISODE_VIDEO_SETTING_OPENED(courseTitle, episodeData2 != null ? episodeData2.getName() : null);
        }
        this.presenter.presentSettingMenu(this.settingMenuOpened, this.subtitlesService.isTranslationSubtitlesEnabled(), this.subtitlesService.isSubtitlesEnabled(), !Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE));
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void notifySettingMenuDismissed() {
        this.settingMenuOpened = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestToggleCloseMenu() {
        boolean z = this.closeMenuOpened;
        this.closeMenuOpened = !z;
        if (!z) {
            requestPause();
        }
        this.presenter.presentCloseMenu(this.closeMenuOpened);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestLeavingEpisode() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PracticeInteractor$requestLeavingEpisode$1(this, null), 2, null);
        this.presenter.leaveEpisode();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void switchTranslations(boolean active) {
        this.localStorage.setTranslationsEnabled(active);
        this.subtitlesService.setTranslationSubtitlesEnabledSetting(active);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void switchPhrases(boolean active) {
        this.localStorage.setSubtitlesEnabled(active);
        this.subtitlesService.setActorSubtitlesEnabledSetting(active);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void setVideoCompleted() {
        if (this.activitySource == Source.DEEP_LINK) {
            this.presenter.leaveEpisode();
            return;
        }
        float quality = getQuality();
        this.presenter.presentActivityResult(MathKt.roundToInt(quality));
        openRewardScreen(quality);
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        EpisodeData episodeData = this.episode;
        String name = episodeData != null ? episodeData.getName() : null;
        EpisodeData episodeData2 = this.episode;
        mixpanelAnalyticsInput.EPISODE_FINISH(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, this.nonePauseMode, MathKt.roundToInt(quality), this.activitySource);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PracticeInteractor$setVideoCompleted$1(this, quality, null), 2, null);
        ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(this.localStorage);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void backToEpisodeInfo() {
        this.presenter.backToEpisodeInfo();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void notifySeekingCompleted() {
        this.seeking = false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void notifyModeSettingOpened() {
        MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
        EpisodeData episodeData = this.episode;
        String courseTitle = episodeData != null ? episodeData.getCourseTitle() : null;
        EpisodeData episodeData2 = this.episode;
        mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING_OPENED(courseTitle, episodeData2 != null ? episodeData2.getName() : null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestRepeat() {
        this.presenter.presentRepeat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void onWordClicked(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.presenter.presentTextToSpeech(word);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestWizardClose() {
        this.presenter.presentTooFastWizard(false);
        requestPlay();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestWizardSlowSpeed() {
        requestUpdateSpeed();
        requestWizardClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void reportIssue() {
        requestToggleSettingMenu();
        PracticePresenterInput practicePresenterInput = this.presenter;
        EpisodeData episodeData = this.episode;
        practicePresenterInput.presentIssueReportModal(episodeData != null ? episodeData.getId() : -1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestAddToFavorites(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        FavoritesWordsAddedSource favoritesWordsAddedSource;
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        EpisodeData episodeData = this.episode;
        if (episodeData == null) {
            return;
        }
        SegmentData segmentData = episodeData.getTimeline().get(this.currentIndex);
        if (segmentData.getPronunciation() != null) {
            this.needToSeekTo = Integer.valueOf(segmentData.getStartTime());
            if (this.activitySource == Source.JOURNEY) {
                favoritesWordsAddedSource = FavoritesWordsAddedSource.JOURNEY_EPISODE;
            } else {
                favoritesWordsAddedSource = FavoritesWordsAddedSource.SPEAK_EPISODE;
            }
            FavoritesWordsAddedSource favoritesWordsAddedSource2 = favoritesWordsAddedSource;
            PracticePresenterInput practicePresenterInput = this.presenter;
            int id = segmentData.getPronunciation().getId();
            String subtitlesSource = segmentData.getSubtitlesSource();
            String subtitlesTarget = segmentData.getSubtitlesTarget();
            int id2 = episodeData.getId();
            String courseTitle = episodeData.getCourseTitle();
            if (courseTitle == null) {
                courseTitle = "";
            }
            practicePresenterInput.presentFavoritesScreen(id, subtitlesSource, subtitlesTarget, favoritesWordsAddedSource2, id2, courseTitle, wordsCollectionKind, wordsUserPackId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void favoritesClosed() {
        Integer num = this.needToSeekTo;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            int findSegmentIndex = findSegmentIndex(num.intValue());
            PracticePresenterInput practicePresenterInput = this.presenter;
            Integer num2 = this.needToSeekTo;
            Intrinsics.checkNotNull(num2);
            practicePresenterInput.seekVideoTo(num2.intValue());
            this.needToSeekTo = null;
            EpisodeData episodeData = this.episode;
            if (episodeData == null || episodeData.getTimeline().get(findSegmentIndex).getRecognition()) {
                return;
            }
            requestPlay();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void trackMicrophonePermissionsResult(PermissionsResult permissionsResult) {
        Intrinsics.checkNotNullParameter(permissionsResult, "permissionsResult");
        this.mixpanelAnalytics.APPLICATION_PERMISSIONS(Source.EPISODE, PermissionsType.MICROPHONE, permissionsResult);
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void requestWordsCollectionSelector() {
        EpisodeData episodeData = this.episode;
        if (episodeData == null) {
            return;
        }
        SegmentData segmentData = episodeData.getTimeline().get(this.currentIndex);
        if (segmentData.getPronunciation() != null) {
            this.needToSeekTo = Integer.valueOf(segmentData.getStartTime());
            this.presenter.presentWordsCollectionSelector();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
    public void toggleShuffleMode() {
        boolean z = !this.shuffleMode;
        this.shuffleMode = z;
        Log.d("toggleShuffleMode", new StringBuilder().append(z).toString());
        this.localStorage.setShufflePracticeMode(this.shuffleMode);
        this.presenter.presentCurrentMode(this.currentPracticeMode);
        this.presenter.presentShuffleMode(this.shuffleMode);
        if (this.shuffleMode) {
            MixpanelAnalyticsInput mixpanelAnalyticsInput = this.mixpanelAnalytics;
            EpisodeData episodeData = this.episode;
            String name = episodeData != null ? episodeData.getName() : null;
            EpisodeData episodeData2 = this.episode;
            mixpanelAnalyticsInput.EPISODE_TRAINING_SETTING(name, episodeData2 != null ? episodeData2.getCourseTitle() : null, this.currentIndex, TrainingSetting.SHUFFLE_MODE);
        }
    }

    private final void openRewardScreen(float quality) {
        int courseEpisodesOscarFinishedCount;
        EpisodeData episodeData = this.episode;
        if (episodeData == null) {
            return;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (PronunciationProgressRequestData pronunciationProgressRequestData : this.phrasesResults.values()) {
            Intrinsics.checkNotNullExpressionValue(pronunciationProgressRequestData, "next(...)");
            PronunciationProgressRequestData pronunciationProgressRequestData2 = pronunciationProgressRequestData;
            f += pronunciationProgressRequestData2.getQuality();
            f2 += pronunciationProgressRequestData2.getFluencyQuality();
            f3 += pronunciationProgressRequestData2.getIntonationQuality();
        }
        if (!this.phrasesResults.isEmpty()) {
            f /= this.phrasesResults.size();
            f2 /= this.phrasesResults.size();
            f3 /= this.phrasesResults.size();
        }
        if (this.nonePauseMode && quality >= 80.0f && episodeData.getLastOscarQuality() == null) {
            courseEpisodesOscarFinishedCount = episodeData.getCourseEpisodesOscarFinishedCount() + 1;
        } else {
            courseEpisodesOscarFinishedCount = episodeData.getCourseEpisodesOscarFinishedCount();
        }
        this.presenter.presentRewardActivity(episodeData.getId(), episodeData.getName(), MathKt.roundToInt(quality), this.nonePauseMode, this.improveEpisodesPronunciation, episodeData.getCourseEpisodesCount(), courseEpisodesOscarFinishedCount, episodeData.getCourseTitle(), Float.isNaN(f) ? 0 : MathKt.roundToInt(f), Float.isNaN(f2) ? 0 : MathKt.roundToInt(f2), Float.isNaN(f3) ? 0 : MathKt.roundToInt(f3));
    }

    private final void seekVideoTo(int milliseconds) {
        this.seeking = true;
        this.presenter.seekVideoTo(milliseconds);
        this.presenter.presentRecognitionPhrase(new ArrayList(), this.subtitlesService.getVisibleSubtitles().hiddenIndexes);
    }

    private final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                int i;
                boolean z;
                EpisodeData episodeData;
                EpisodeData episodeData2;
                List list;
                Object obj;
                HashMap hashMap;
                int i2;
                boolean z2;
                PracticePresenterInput practicePresenterInput;
                SubtitlesService subtitlesService;
                List emptyList;
                boolean z3;
                boolean z4;
                VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings;
                VideoPracticeWizardSpeedSettings videoPracticeWizardSpeedSettings2;
                LocalStorageInput localStorageInput;
                UserInput userInput;
                List list2;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                i = PracticeInteractor.this.currentIndex;
                z = PracticeInteractor.this.seeking;
                Log.d("onRecognized", hypothesis + " - " + index + " - " + i + " - " + z);
                if (index >= 0) {
                    episodeData = PracticeInteractor.this.episode;
                    if (episodeData != null) {
                        episodeData2 = PracticeInteractor.this.episode;
                        Intrinsics.checkNotNull(episodeData2);
                        SegmentData segmentData = episodeData2.getTimeline().get(index);
                        list = PracticeInteractor.this.segmentProgressList;
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            } else {
                                obj = it.next();
                                if (((SegmentProgress) obj).getSegmentId() == segmentData.getId()) {
                                    break;
                                }
                            }
                        }
                        SegmentProgress segmentProgress = (SegmentProgress) obj;
                        if (segmentProgress == null) {
                            list2 = PracticeInteractor.this.segmentProgressList;
                            list2.add(new SegmentProgress(segmentData.getId(), null, hypothesis, 0.0f));
                        } else {
                            segmentProgress.setRecognizedText(hypothesis);
                        }
                        hashMap = PracticeInteractor.this.recognizedPhrases;
                        hashMap.put(Integer.valueOf(index), hypothesis);
                        i2 = PracticeInteractor.this.currentIndex;
                        if (i2 == index) {
                            z2 = PracticeInteractor.this.seeking;
                            if (!z2) {
                                List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(segmentData.getSubtitlesSource(), hypothesis, null, 2, null);
                                practicePresenterInput = PracticeInteractor.this.presenter;
                                subtitlesService = PracticeInteractor.this.subtitlesService;
                                practicePresenterInput.presentRecognitionPhrase(recognizedWordsIndices$default, subtitlesService.getVisibleSubtitles().hiddenIndexes);
                                List<String> split = new Regex(" ").split(segmentData.getSubtitlesSource(), 0);
                                if (!split.isEmpty()) {
                                    ListIterator<String> listIterator = split.listIterator(split.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() != 0) {
                                            emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                }
                                emptyList = CollectionsKt.emptyList();
                                String[] strArr = (String[]) emptyList.toArray(new String[0]);
                                if (recognizedWordsIndices$default.size() == strArr.length) {
                                    PracticeInteractor.this.congratulate();
                                    PracticeInteractor.this.lastWordWasNotRecognized = false;
                                } else {
                                    z3 = PracticeInteractor.this.nonePauseMode;
                                    if (!z3) {
                                        z4 = PracticeInteractor.this.rateIsSlower;
                                        if (!z4) {
                                            if (hypothesis.length() > 0) {
                                                if (!(strArr.length == 0)) {
                                                    int length = strArr.length;
                                                    videoPracticeWizardSpeedSettings = PracticeInteractor.this.videoPracticeWizardSpeedSettings;
                                                    Intrinsics.checkNotNull(videoPracticeWizardSpeedSettings);
                                                    if (length >= videoPracticeWizardSpeedSettings.getWordsCountInPhraseToCountIt()) {
                                                        videoPracticeWizardSpeedSettings2 = PracticeInteractor.this.videoPracticeWizardSpeedSettings;
                                                        Intrinsics.checkNotNull(videoPracticeWizardSpeedSettings2);
                                                        int countOfPossibleShows = videoPracticeWizardSpeedSettings2.getCountOfPossibleShows();
                                                        localStorageInput = PracticeInteractor.this.localStorage;
                                                        userInput = PracticeInteractor.this.user;
                                                        if (countOfPossibleShows > localStorageInput.getTooFastWizardShowsCount(userInput.getId())) {
                                                            PracticeInteractor.this.lastWordWasNotRecognized = !StringsKt.contains$default((CharSequence) r9, (CharSequence) strArr[strArr.length - 1], false, 2, (Object) null);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (hypothesis.length() > 0) {
                    PracticeInteractor.this.wasNotRecognized = false;
                    PracticeInteractor.this.numberOfAttempts = 0;
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                HashMap hashMap;
                boolean z;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                hashMap = PracticeInteractor.this.recordedFiles;
                hashMap.put(Integer.valueOf(index), filepath);
                z = PracticeInteractor.this.nonePauseMode;
                if (z) {
                    return;
                }
                PracticeInteractor.this.startPronunciationService(index, filepath);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                PracticeInteractor.this.errorHandler(error);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                PracticePresenterInput practicePresenterInput;
                practicePresenterInput = PracticeInteractor.this.presenter;
                practicePresenterInput.presentSpeakAnimation(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
                PracticeInteractor.this.wasNotRecognized = true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPronunciationService(int segmentIndex, String filepath) {
        final SegmentData segmentData;
        final SegmentPronunciationData pronunciation;
        EpisodeData episodeData = this.episode;
        if (episodeData == null || (pronunciation = (segmentData = episodeData.getTimeline().get(segmentIndex)).getPronunciation()) == null) {
            return;
        }
        this.pronunciationService.setListener(new PronunciationServiceType.PronunciationListener() { // from class: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor$startPronunciationService$1
            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public /* bridge */ void pronunciationOnError(Exception exc) {
                super.pronunciationOnError(exc);
            }

            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
                HashMap hashMap;
                HashMap hashMap2;
                PronunciationSettings pronunciationSettings;
                HashMap hashMap3;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                hashMap = PracticeInteractor.this.phrasesResults;
                if (hashMap.get(Integer.valueOf(pronunciation.getId())) == null) {
                    hashMap3 = PracticeInteractor.this.phrasesResults;
                    hashMap3.put(Integer.valueOf(pronunciation.getId()), new PronunciationProgressRequestData(null, pronunciation.getId(), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, EnglishLevel.INTERMEDIATE.toString(), 445, null));
                }
                hashMap2 = PracticeInteractor.this.phrasesResults;
                PronunciationProgressRequestData pronunciationProgressRequestData = (PronunciationProgressRequestData) hashMap2.get(Integer.valueOf(pronunciation.getId()));
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setResults(response.getResult());
                }
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setPhonemesProbabilities(response.getCharLevelsProbs());
                }
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setFluencyQuality(response.getFluency());
                }
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setIntonationQuality(response.getIntonation());
                }
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setCharsPerSecond(response.getCharsPerSecond());
                }
                PronunciationServiceType.Companion companion = PronunciationServiceType.INSTANCE;
                String cleaned = StringExtKt.getCleaned(pronunciation.getTranscription());
                pronunciationSettings = PracticeInteractor.this.pronunciationSettings;
                float score = PronunciationServiceType.Companion.processRecognitionResult$default(companion, cleaned, pronunciationSettings.getBeginnerSensitivity(), response.getCharLevelsProbs(), null, 8, null).getScore();
                if (pronunciationProgressRequestData != null) {
                    pronunciationProgressRequestData.setQuality(score);
                }
                if (pronunciationProgressRequestData != null) {
                    PracticeInteractor.this.saveRecognitionResult(pronunciationProgressRequestData, filePath, segmentData.getId());
                }
            }
        });
        this.pronunciationService.recognize(filepath, StringExtKt.getCleaned(pronunciation.getTranscription()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveRecognitionResult(PronunciationProgressRequestData phraseProgress, String filePath, int segmentId) {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new PracticeInteractor$saveRecognitionResult$1(filePath, phraseProgress, this, segmentId, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void congratulate() {
        this.recognizer.stop();
        this.presenter.congratulate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void errorHandler(String err) {
        Log.d(TAG, "errorHandler: " + err);
    }

    private final int getCurrentSegmentStartTime() {
        EpisodeData episodeData;
        if (this.currentIndex >= 0 && (episodeData = this.episode) != null) {
            Intrinsics.checkNotNull(episodeData);
            try {
                return episodeData.getTimeline().get(this.currentIndex).getStartTime();
            } catch (IllegalArgumentException e) {
                EpisodeData episodeData2 = this.episode;
                Intrinsics.checkNotNull(episodeData2);
                Sentry.captureMessage("Illegal argument on episode: " + episodeData2.getName() + ". " + e.getMessage());
                this.requestLeavingEpisode();
            }
        }
        return 0;
    }

    private final int findSegmentIndex(int milliseconds) {
        EpisodeData episodeData = this.episode;
        int i = 0;
        if (episodeData == null) {
            return 0;
        }
        Intrinsics.checkNotNull(episodeData);
        for (SegmentData segmentData : episodeData.getTimeline()) {
            if (segmentData.getStartTime() <= milliseconds && segmentData.getEndTime() >= milliseconds) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private final void setCurrentSegmentProgress(int milliseconds, int index) {
        EpisodeData episodeData;
        Object obj;
        if (index < 0 || (episodeData = this.episode) == null) {
            return;
        }
        Intrinsics.checkNotNull(episodeData);
        SegmentData segmentData = episodeData.getTimeline().get(index);
        if (segmentData.getRecognition()) {
            try {
                this.presenter.presentSegmentProgress(((milliseconds - segmentData.getStartTime()) / (segmentData.getEndTime() - segmentData.getStartTime())) * 100);
                return;
            } catch (IllegalArgumentException e) {
                EpisodeData episodeData2 = this.episode;
                Intrinsics.checkNotNull(episodeData2);
                Sentry.captureMessage("Illegal argument on episode: " + episodeData2.getName() + ". " + e.getMessage());
                requestLeavingEpisode();
                return;
            }
        }
        float startTime = (milliseconds - segmentData.getStartTime()) / 1000.0f;
        if (segmentData.getAlignedText() != null) {
            List<AlignedTextItem> alignedText = segmentData.getAlignedText();
            Intrinsics.checkNotNull(alignedText);
            Iterator<T> it = alignedText.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                AlignedTextItem alignedTextItem = (AlignedTextItem) obj;
                if (alignedTextItem.getStart() <= startTime && alignedTextItem.getEnd() >= startTime) {
                    break;
                }
            }
            AlignedTextItem alignedTextItem2 = (AlignedTextItem) obj;
            if (alignedTextItem2 == null || Intrinsics.areEqual(alignedTextItem2, this.currentAlignedTextItem)) {
                return;
            }
            this.currentAlignedTextItem = alignedTextItem2;
            List<AlignedTextItem> alignedText2 = segmentData.getAlignedText();
            Intrinsics.checkNotNull(alignedText2);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : alignedText2) {
                if (((AlignedTextItem) obj2).getStart() > startTime) {
                    break;
                } else {
                    arrayList.add(obj2);
                }
            }
            this.presenter.presentAlignedText(CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.split$default((CharSequence) segmentData.getSubtitlesSource(), new String[]{" "}, false, 0, 6, (Object) null), arrayList.size()), " ", null, null, 0, null, null, 62, null).length());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void applySegmentModifiers() {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractor.applySegmentModifiers():void");
    }

    private final boolean currentSegmentIsInteractive() {
        EpisodeData episodeData;
        if (this.currentIndex < 0 || (episodeData = this.episode) == null) {
            return false;
        }
        Intrinsics.checkNotNull(episodeData);
        return episodeData.getTimeline().get(this.currentIndex).getRecognition();
    }

    private final void setEmptySegment() {
        this.subtitlesService.setSubtitles(new SubtitlesService.Subtitles("", "", false, "", new ArrayList()));
        PracticeState practiceState = PracticeState.PLAYING;
        this.currentPracticeState = practiceState;
        this.presenter.presentCurrentState(practiceState, this.currentPracticeMode);
        this.recognizer.stop();
    }

    private final TrainingSetting getTrainingSetting() {
        if (this.shuffleMode) {
            return TrainingSetting.SHUFFLE_MODE;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[this.currentPracticeMode.ordinal()];
        if (i == 1) {
            return TrainingSetting.READ_SPEAK;
        }
        if (i == 2) {
            return TrainingSetting.HIDDEN_WORDS;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return TrainingSetting.LISTEN_SPEAK;
    }

    private final float getQuality() {
        List<SegmentData> timeline;
        List emptyList;
        ArrayList arrayList = new ArrayList();
        EpisodeData episodeData = this.episode;
        if (episodeData == null || (timeline = episodeData.getTimeline()) == null) {
            return 0.0f;
        }
        int size = timeline.size();
        for (int i = 0; i < size; i++) {
            if (timeline.get(i).getRecognition()) {
                List<String> split = new Regex(" ").split(timeline.get(i).getSubtitlesSource(), 0);
                if (!split.isEmpty()) {
                    ListIterator<String> listIterator = split.listIterator(split.size());
                    while (listIterator.hasPrevious()) {
                        if (listIterator.previous().length() != 0) {
                            emptyList = CollectionsKt.take(split, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                emptyList = CollectionsKt.emptyList();
                int length = emptyList.toArray(new String[0]).length;
                String str = this.recognizedPhrases.get(Integer.valueOf(i));
                if (str != null) {
                    int size2 = StringExtKt.getRecognizedWordsIndices$default(timeline.get(i).getSubtitlesSource(), str, null, 2, null).size();
                    if (size2 >= length) {
                        arrayList.add(100);
                    } else {
                        arrayList.add(Integer.valueOf((size2 * 100) / length));
                    }
                }
            }
        }
        float f = 0.0f;
        while (arrayList.iterator().hasNext()) {
            f += ((Number) r11.next()).intValue();
        }
        if (arrayList.size() == 0) {
            return 0.0f;
        }
        return f / arrayList.size();
    }
}
