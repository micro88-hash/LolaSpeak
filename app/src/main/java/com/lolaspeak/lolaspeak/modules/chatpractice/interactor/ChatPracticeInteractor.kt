package com.lolaspeak.lolaspeak.modules.chatpractice.interactor;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import com.danikula.videocache.HttpProxyCacheServer;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatFavoritesSource;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworkingInput;
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenterInput;
import com.lolaspeak.lolaspeak.modules.chatpractice.services.ChatDataService;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworkingInput;
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.grammar.GrammarService;
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType;
import com.lolaspeak.lolaspeak.services.linking.LinkingServiceType;
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse;
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig;
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings;
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechServiceInput;
import com.lolaspeak.lolaspeak.services.user.User;
import com.lolaspeak.lolaspeak.services.user.UserInput;
import io.sentry.SentryBaseEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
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

/* compiled from: ChatPracticeInteractor.kt */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\bL\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B±\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010#\u001a\u00020$\u0012\b\u0010%\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010)\u001a\u00020*¢\u0006\u0004\b+\u0010,J\b\u0010}\u001a\u00020~H\u0016J\b\u0010\u007f\u001a\u00020~H\u0016J\u0017\u0010\u0080\u0001\u001a\u00020~2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020$03H\u0016J\t\u0010\u0081\u0001\u001a\u00020~H\u0002J\u0018\u0010\u0082\u0001\u001a\u00020~2\r\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020603H\u0002J\t\u0010\u0084\u0001\u001a\u00020~H\u0002J\t\u0010\u008c\u0001\u001a\u00020~H\u0002J\t\u0010\u008d\u0001\u001a\u00020'H\u0002J\t\u0010\u008e\u0001\u001a\u00020~H\u0002J\t\u0010\u008f\u0001\u001a\u00020~H\u0002J\t\u0010\u0090\u0001\u001a\u00020~H\u0002J\t\u0010\u0091\u0001\u001a\u00020~H\u0002J\t\u0010\u0092\u0001\u001a\u00020~H\u0002J\u0012\u0010\u0093\u0001\u001a\u00020~2\u0007\u0010\u0094\u0001\u001a\u00020'H\u0016J\t\u0010\u0095\u0001\u001a\u00020~H\u0016J\u0012\u0010\u0096\u0001\u001a\u00020~2\u0007\u0010\u0097\u0001\u001a\u00020\"H\u0016J\t\u0010\u0098\u0001\u001a\u00020~H\u0016J\t\u0010\u0099\u0001\u001a\u00020~H\u0016J\u0012\u0010\u009a\u0001\u001a\u00020~2\u0007\u0010\u009b\u0001\u001a\u00020\"H\u0016J\u001b\u0010\u009c\u0001\u001a\u00020~2\u0007\u0010\u009d\u0001\u001a\u00020$2\u0007\u0010\u009e\u0001\u001a\u00020YH\u0002J\t\u0010\u009f\u0001\u001a\u00020~H\u0016J\u0012\u0010 \u0001\u001a\u00020~2\u0007\u0010\u009b\u0001\u001a\u00020\"H\u0016J\t\u0010¡\u0001\u001a\u00020~H\u0016J\t\u0010¢\u0001\u001a\u00020~H\u0016J\t\u0010£\u0001\u001a\u00020~H\u0016J\u0012\u0010¤\u0001\u001a\u00020~2\u0007\u0010¥\u0001\u001a\u00020$H\u0016J\t\u0010¦\u0001\u001a\u00020~H\u0016J\u0012\u0010§\u0001\u001a\u00020~2\u0007\u0010\u0094\u0001\u001a\u00020'H\u0002J\t\u0010¨\u0001\u001a\u00020~H\u0016J\t\u0010©\u0001\u001a\u00020~H\u0016J\t\u0010ª\u0001\u001a\u00020~H\u0002J\t\u0010«\u0001\u001a\u00020~H\u0016J\u0012\u0010¬\u0001\u001a\u00020~2\u0007\u0010\u00ad\u0001\u001a\u00020'H\u0016J\u0012\u0010®\u0001\u001a\u00020~2\u0007\u0010¯\u0001\u001a\u00020'H\u0016J\t\u0010°\u0001\u001a\u00020~H\u0016J\t\u0010±\u0001\u001a\u00020~H\u0016J\t\u0010²\u0001\u001a\u00020~H\u0016J\t\u0010³\u0001\u001a\u00020~H\u0016J\t\u0010´\u0001\u001a\u00020~H\u0016J\t\u0010µ\u0001\u001a\u00020~H\u0016J\t\u0010¶\u0001\u001a\u00020~H\u0002J\u0010\u0010·\u0001\u001a\u00020~H\u0082@¢\u0006\u0003\u0010¸\u0001J\t\u0010¹\u0001\u001a\u00020~H\u0016J\t\u0010º\u0001\u001a\u00020~H\u0002J\t\u0010»\u0001\u001a\u00020~H\u0016J\t\u0010¼\u0001\u001a\u00020~H\u0016J\t\u0010½\u0001\u001a\u00020~H\u0016J\t\u0010¾\u0001\u001a\u00020~H\u0002J\t\u0010¿\u0001\u001a\u00020~H\u0002J\t\u0010À\u0001\u001a\u00020~H\u0016J\t\u0010Á\u0001\u001a\u00020~H\u0016J\t\u0010Â\u0001\u001a\u00020~H\u0016J\u0012\u0010Ã\u0001\u001a\u00020~2\u0007\u0010\u009b\u0001\u001a\u00020\"H\u0016J\t\u0010Ä\u0001\u001a\u00020~H\u0016J\t\u0010Å\u0001\u001a\u00020~H\u0016J\t\u0010Æ\u0001\u001a\u00020~H\u0016J\u0012\u0010Ç\u0001\u001a\u00020~2\u0007\u0010È\u0001\u001a\u00020\"H\u0016J\u0013\u0010É\u0001\u001a\u00020~2\b\u0010Ê\u0001\u001a\u00030Ë\u0001H\u0016J\t\u0010Ì\u0001\u001a\u00020~H\u0016J\u0012\u0010Í\u0001\u001a\u00020~2\u0007\u0010\u009b\u0001\u001a\u00020\"H\u0016J\u001c\u0010Î\u0001\u001a\u00020~2\b\u0010Ï\u0001\u001a\u00030Ð\u00012\u0007\u0010Ñ\u0001\u001a\u00020\"H\u0016J\"\u0010Ò\u0001\u001a\u00020@2\u0007\u0010¥\u0001\u001a\u00020$2\u000e\u0010Ó\u0001\u001a\t\u0012\u0005\u0012\u00030Ô\u000103H\u0002J\t\u0010Õ\u0001\u001a\u00020~H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020'03X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020605X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010U\u001a\n\u0012\u0004\u0012\u00020V\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010W\u001a\n\u0012\u0004\u0012\u00020@\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010]\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0004\n\u0002\u0010-R\u000e\u0010^\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010_\u001a\b\u0012\u0004\u0012\u0002060`X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u0004\u0018\u00010dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020@X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020pX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010q\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010sR\u000e\u0010t\u001a\u00020'X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020'X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020wX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010x\u001a\b\u0012\u0004\u0012\u00020$03X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010y\u001a\u00020z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0017\u0010\u0085\u0001\u001a\u00020\"8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u0088\u0001\u001a\u00020@8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008b\u0001\u001a\u00020'8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010sR\u0016\u0010Ö\u0001\u001a\u00030×\u0001X\u0096\u0005¢\u0006\b\u001a\u0006\bØ\u0001\u0010Ù\u0001¨\u0006Ú\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/interactor/ChatPracticeInteractor;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/interactor/ChatPracticeInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/presenter/ChatPracticePresenterInput;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "chatPracticeNetworking", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/networking/ChatPracticeNetworkingInput;", "englishLevelNetworking", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;", "recognizer", "Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;", "pronunciationService", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;", "linkingService", "Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType;", "intonationService", "Lcom/lolaspeak/lolaspeak/services/intonation/IntonationServiceType;", "grammarService", "Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;", "remoteConfigService", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;", "textToSpeechService", "Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "internalAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "internalAnalyticsV2", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;", "chatId", "", "chatDifficulty", "", "challengeId", "isFreeSpeaking", "", "isUserGenerated", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/presenter/ChatPracticePresenterInput;Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;Lcom/lolaspeak/lolaspeak/modules/chatpractice/networking/ChatPracticeNetworkingInput;Lcom/lolaspeak/lolaspeak/modules/englishlevel/networking/EnglishLevelNetworkingInput;Lcom/lolaspeak/lolaspeak/services/recognizer/RecognizerInput;Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;Lcom/lolaspeak/lolaspeak/services/linking/LinkingServiceType;Lcom/lolaspeak/lolaspeak/services/intonation/IntonationServiceType;Lcom/lolaspeak/lolaspeak/services/grammar/GrammarServiceType;Lcom/lolaspeak/lolaspeak/services/remoteconfig/RemoteConfigServiceInput;Lcom/lolaspeak/lolaspeak/services/texttospeech/TextToSpeechServiceInput;Lcom/danikula/videocache/HttpProxyCacheServer;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/InternalAnalyticsV2Input;ILjava/lang/String;Ljava/lang/Integer;ZZLcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;)V", "Ljava/lang/Integer;", "user", "Lcom/lolaspeak/lolaspeak/services/user/UserInput;", "chatTitle", "partnerName", "isUserPhraseMap", "", "chatMessages", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "totalPhrasesCount", "freeSpeakingChatId", "freeSpeakingCompleted", "freeSpeakingTotalTasks", "freeSpeakingCompletedTasks", "freeSpeakingWordsSpoken", "freeSpeakingNativeness", "", "freeSpeakingLevel", "freeSpeakingAvailable", "currentFreeSpeakingTask", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "maxUsersPhraseCount", "nativeMediaPlayer", "Landroid/media/MediaPlayer;", "isNativeAudioPlayingNormally", "isNativeAudioPlayingSlowly", "userMediaPlayer", "isUserAudioPlaying", "pronunciationSettings", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/PronunciationSettings;", "guidedSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/GuidedSpeakingConfig;", "freeSpeakingConfig", "Lcom/lolaspeak/lolaspeak/services/remoteconfig/model/FreeSpeakingConfig;", "recognitionTestEnabled", "recordedAudioPath", "recognizedText", "currentPronunciationResult", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "currentPhonemesProbabilities", "currentGrammarResult", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult;", "currentQualityFromService", "currentIntonationResult", "chatQuality", "lastCongratulatedIndex", "userPerformedAnyActivityInChat", "partnerMessageQueue", "Ljava/util/Queue;", "tryAgainTooltipCounter", "practiceSessionId", "lastChatFavoritesSource", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatFavoritesSource;", "lastChatFavoritesIndex", "isNewRecognition", "totalRecognitionDurationSeconds", "totalUserRecordedAudioTimeSeconds", "maxRecognitionDurationSeconds", "phraseAttemptsCount", "phrasesSentCount", "aiSpeakingRecognitionTestSent", "recordingStartTime", "", "freeSpeakingHintExpanded", "Ljava/util/concurrent/atomic/AtomicBoolean;", "translationsEnabled", "getTranslationsEnabled", "()Z", "isLolaSpeakApp", "isDevBackend", "chatDataService", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/services/ChatDataService;", "availableVoiceNames", "freeSpeakingHintKey", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "getFreeSpeakingHintKey", "()Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "checkSecondLanguage", "", "initialize", "textToSpeechInitializationComplete", "startChat", "createPartnerMessageQueue", "messages", "processPartnerMessageQueue", "regularChatProgress", "getRegularChatProgress", "()I", "freeSpeakingChatCompletionRate", "getFreeSpeakingChatCompletionRate", "()F", "isChatCompleted", "setRecognizerListener", "checkRecognitionIsCorrect", "checkRecognitionLessThanHalf", "setPronunciationListener", "setLinkingListener", "setIntonationListener", "setGrammarListener", "toggleNativeAudio", "slowMode", "requestStopPlayingAllRecordings", "requestStopPlayingAllRecordingsExcluding", "excludingIndex", "requestStopIntonationAudio", "onUserAnswerGrammarClicked", "onChatMessageGrammarClicked", "itemIndex", "showGrammarSuggestions", "recognizedSentence", "grammarResult", "onFreeSpeakingHintClicked", "onTranslationRequested", "requestShowAudioOnlyChange", "checkFreeSpeakingTooltips", "requestTtsCompleted", "requestTextToSpeechPlay", "text", "requestTextToSpeechStop", "playNativeAudio", "stopNativeAudio", "toggleUserAudio", "playUserAudio", "stopUserAudio", "requestPhraseButtonsState", "enabled", "requestBottomPanelsHidden", "withAnimation", "requestContinueMessage", "notifyMessagePlaybackCompleted", "startUserAnswer", "finishUserAnswer", "cancelUserAnswer", "sendUserAnswer", "sendAiSpeakingRecognitionTestEvent", "trackChatFinishedEvents", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDestroy", "startServiceForContentType", "startOverFromReward", "startGuidedSpeakingFromReward", "startOverClicked", "startOverCurrentChat", "clearScreenBeforeStartOver", "requestContinueChat", "requireRewardScreen", "reportIssue", "onMessageVideoPlay", "closeClicked", "onNextPhraseTranslationClicked", "checkAutoplayItem", "openWatchVideo", "watchVideoId", "saveMessagePlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "onUserAnswerFavoritesClicked", "onChatMessageFavoritesClicked", "requestFavoritesAdd", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "getQuality", "recognizedIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPracticeInteractor implements ChatPracticeInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private boolean aiSpeakingRecognitionTestSent;
    private List<String> availableVoiceNames;
    private final Integer challengeId;
    private final ChatDataService chatDataService;
    private String chatDifficulty;
    private final int chatId;
    private List<ChatMessageItem> chatMessages;
    private float chatQuality;
    private String chatTitle;
    private FreeSpeakingTask currentFreeSpeakingTask;
    private GrammarResult currentGrammarResult;
    private String currentIntonationResult;
    private List<Float> currentPhonemesProbabilities;
    private List<PronunciationResult> currentPronunciationResult;
    private float currentQualityFromService;
    private final EnglishLevelNetworkingInput englishLevelNetworking;
    private boolean freeSpeakingAvailable;
    private int freeSpeakingChatId;
    private boolean freeSpeakingCompleted;
    private int freeSpeakingCompletedTasks;
    private final FreeSpeakingConfig freeSpeakingConfig;
    private AtomicBoolean freeSpeakingHintExpanded;
    private String freeSpeakingLevel;
    private float freeSpeakingNativeness;
    private int freeSpeakingTotalTasks;
    private int freeSpeakingWordsSpoken;
    private final GrammarServiceType grammarService;
    private final GuidedSpeakingConfig guidedSpeakingConfig;
    private final InternalAnalyticsInput internalAnalytics;
    private final InternalAnalyticsV2Input internalAnalyticsV2;
    private final IntonationServiceType intonationService;
    private final boolean isDevBackend;
    private final boolean isFreeSpeaking;
    private final boolean isLolaSpeakApp;
    private boolean isNativeAudioPlayingNormally;
    private boolean isNativeAudioPlayingSlowly;
    private boolean isNewRecognition;
    private boolean isUserAudioPlaying;
    private final boolean isUserGenerated;
    private List<Boolean> isUserPhraseMap;
    private int lastChatFavoritesIndex;
    private ChatFavoritesSource lastChatFavoritesSource;
    private Integer lastCongratulatedIndex;
    private final LinkingServiceType linkingService;
    private final LocalStorageInput localStorage;
    private float maxRecognitionDurationSeconds;
    private int maxUsersPhraseCount;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private MediaPlayer nativeMediaPlayer;
    private NextPhraseItem nextPhrase;
    private Queue<ChatMessageItem> partnerMessageQueue;
    private String partnerName;
    private int phraseAttemptsCount;
    private int phrasesSentCount;
    private String practiceSessionId;
    private final ChatPracticePresenterInput presenter;
    private final PronunciationServiceType pronunciationService;
    private final PronunciationSettings pronunciationSettings;
    private final boolean recognitionTestEnabled;
    private String recognizedText;
    private final RecognizerInput recognizer;
    private String recordedAudioPath;
    private long recordingStartTime;
    private final RemoteConfigServiceInput remoteConfigService;
    private final Source source;
    private int totalPhrasesCount;
    private float totalRecognitionDurationSeconds;
    private float totalUserRecordedAudioTimeSeconds;
    private int tryAgainTooltipCounter;
    private final UserInput user;
    private MediaPlayer userMediaPlayer;
    private boolean userPerformedAnyActivityInChat;

    /* compiled from: ChatPracticeInteractor.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ChatPhraseContentType.values().length];
            try {
                iArr[ChatPhraseContentType.PRONUNCIATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatPhraseContentType.LINKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatPhraseContentType.INTONATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatPhraseContentType.FREE_SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ChatFavoritesSource.values().length];
            try {
                iArr2[ChatFavoritesSource.CHAT_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ChatFavoritesSource.USER_ANSWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ChatPracticeInteractor(ChatPracticePresenterInput presenter, LocalStorageInput localStorage, ChatPracticeNetworkingInput chatPracticeNetworking, EnglishLevelNetworkingInput englishLevelNetworking, RecognizerInput recognizer, PronunciationServiceType pronunciationService, LinkingServiceType linkingService, IntonationServiceType intonationService, GrammarServiceType grammarService, RemoteConfigServiceInput remoteConfigService, TextToSpeechServiceInput textToSpeechService, HttpProxyCacheServer proxy, MixpanelAnalyticsInput mixpanelAnalytics, InternalAnalyticsInput internalAnalytics, InternalAnalyticsV2Input internalAnalyticsV2, int i, String chatDifficulty, Integer num, boolean z, boolean z2, Source source) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        Intrinsics.checkNotNullParameter(chatPracticeNetworking, "chatPracticeNetworking");
        Intrinsics.checkNotNullParameter(englishLevelNetworking, "englishLevelNetworking");
        Intrinsics.checkNotNullParameter(recognizer, "recognizer");
        Intrinsics.checkNotNullParameter(pronunciationService, "pronunciationService");
        Intrinsics.checkNotNullParameter(linkingService, "linkingService");
        Intrinsics.checkNotNullParameter(intonationService, "intonationService");
        Intrinsics.checkNotNullParameter(grammarService, "grammarService");
        Intrinsics.checkNotNullParameter(remoteConfigService, "remoteConfigService");
        Intrinsics.checkNotNullParameter(textToSpeechService, "textToSpeechService");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalytics, "internalAnalytics");
        Intrinsics.checkNotNullParameter(internalAnalyticsV2, "internalAnalyticsV2");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(source, "source");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.localStorage = localStorage;
        this.englishLevelNetworking = englishLevelNetworking;
        this.recognizer = recognizer;
        this.pronunciationService = pronunciationService;
        this.linkingService = linkingService;
        this.intonationService = intonationService;
        this.grammarService = grammarService;
        this.remoteConfigService = remoteConfigService;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.internalAnalytics = internalAnalytics;
        this.internalAnalyticsV2 = internalAnalyticsV2;
        this.chatId = i;
        this.chatDifficulty = chatDifficulty;
        this.challengeId = num;
        this.isFreeSpeaking = z;
        this.isUserGenerated = z2;
        this.source = source;
        User user = new User();
        this.user = user;
        this.chatTitle = "";
        this.partnerName = "";
        this.isUserPhraseMap = CollectionsKt.emptyList();
        this.chatMessages = new ArrayList();
        this.nextPhrase = NextPhraseItem.INSTANCE.getEMPTY();
        this.freeSpeakingLevel = "A1";
        PronunciationSettings pronunciationSettings = remoteConfigService.getPronunciationSettings();
        this.pronunciationSettings = pronunciationSettings;
        this.guidedSpeakingConfig = remoteConfigService.getGuidedSpeakingConfig();
        FreeSpeakingConfig freeSpeakingConfig = remoteConfigService.getFreeSpeakingConfig();
        this.freeSpeakingConfig = freeSpeakingConfig;
        this.recognitionTestEnabled = remoteConfigService.androidRecognitionTestEnabled();
        this.recordedAudioPath = "";
        this.recognizedText = "";
        this.currentIntonationResult = "";
        this.partnerMessageQueue = new LinkedList();
        this.practiceSessionId = "";
        this.lastChatFavoritesIndex = -1;
        this.freeSpeakingHintExpanded = new AtomicBoolean(false);
        this.isLolaSpeakApp = true;
        this.chatDataService = new ChatDataService(chatPracticeNetworking, textToSpeechService, proxy, pronunciationSettings, freeSpeakingConfig, true, ChatDifficulty.INSTANCE.parse(this.chatDifficulty), z, z2, i, localStorage.getChatsShowAudioOnly(user.getId()));
        this.availableVoiceNames = CollectionsKt.emptyList();
    }

    private final boolean getTranslationsEnabled() {
        if (!Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
            return true;
        }
        String secondLanguage = this.localStorage.getSecondLanguage();
        Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)");
        return secondLanguage.length() > 0 && !this.isFreeSpeaking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FreeSpeakingHintRequest getFreeSpeakingHintKey() {
        String str;
        String text;
        int i = this.chatId;
        ChatMessageItem chatMessageItem = (ChatMessageItem) CollectionsKt.firstOrNull((List) this.chatMessages);
        String str2 = "";
        if (chatMessageItem == null || (str = chatMessageItem.getText()) == null) {
            str = "";
        }
        FreeSpeakingTask freeSpeakingTask = this.currentFreeSpeakingTask;
        if (freeSpeakingTask != null && (text = freeSpeakingTask.getText()) != null) {
            str2 = text;
        }
        return new FreeSpeakingHintRequest(i, str, str2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void checkSecondLanguage() {
        if (Intrinsics.areEqual(this.localStorage.getCurrentLanguage(), UserLanguageHelper.ENG_LANG_CODE)) {
            String secondLanguage = this.localStorage.getSecondLanguage();
            Intrinsics.checkNotNullExpressionValue(secondLanguage, "getSecondLanguage(...)");
            if (secondLanguage.length() == 0 && Intrinsics.areEqual(this.chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString()) && !this.localStorage.getSecondLanguageGuidedSpeakingShown(this.user.getId())) {
                this.localStorage.setSecondLanguageGuidedSpeakingShown(this.user.getId(), true);
                this.presenter.presentLanguagesScreen();
                return;
            }
        }
        initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void initialize() {
        this.presenter.presentLoaderState(true);
        this.chatDataService.setTranslationsEnabled(getTranslationsEnabled());
        setRecognizerListener();
        setPronunciationListener();
        setLinkingListener();
        setIntonationListener();
        setGrammarListener();
        if (this.isFreeSpeaking) {
            this.presenter.presentTextToSpeechInitialization();
        } else {
            startChat();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void textToSpeechInitializationComplete(List<String> availableVoiceNames) {
        Intrinsics.checkNotNullParameter(availableVoiceNames, "availableVoiceNames");
        this.availableVoiceNames = availableVoiceNames;
        startChat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startChat() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.practiceSessionId = uuid;
        this.isNewRecognition = this.recognitionTestEnabled && Random.INSTANCE.nextBoolean();
        this.totalRecognitionDurationSeconds = 0.0f;
        this.totalUserRecordedAudioTimeSeconds = 0.0f;
        this.maxRecognitionDurationSeconds = 0.0f;
        this.phraseAttemptsCount = 0;
        this.phrasesSentCount = 0;
        this.aiSpeakingRecognitionTestSent = false;
        this.freeSpeakingHintExpanded.set(false);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$startChat$1(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createPartnerMessageQueue(List<ChatMessageItem> messages) {
        LinkedList linkedList = new LinkedList();
        this.partnerMessageQueue = linkedList;
        linkedList.addAll(messages);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processPartnerMessageQueue() {
        ChatMessageItem poll = this.partnerMessageQueue.poll();
        if (poll != null) {
            this.userPerformedAnyActivityInChat = true;
            poll.setAutoplay(true);
            List<ChatMessageItem> mutableList = CollectionsKt.toMutableList((Collection) this.chatMessages);
            this.chatMessages = mutableList;
            mutableList.add(0, poll);
            this.presenter.presentMessagesEnabledState(true);
            this.presenter.presentMessages(this.chatMessages);
            return;
        }
        this.presenter.presentUserInputControlsView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getRegularChatProgress() {
        if (this.totalPhrasesCount > 0) {
            return MathKt.roundToInt((this.chatMessages.size() / this.totalPhrasesCount) * 100);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getFreeSpeakingChatCompletionRate() {
        if (this.maxUsersPhraseCount > 0) {
            List<ChatMessageItem> list = this.chatMessages;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ChatMessageItem) obj).isUserPhrase()) {
                    arrayList.add(obj);
                }
            }
            return arrayList.size() / this.maxUsersPhraseCount;
        }
        int i = this.freeSpeakingTotalTasks;
        if (i > 0) {
            return this.freeSpeakingCompletedTasks / i;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isChatCompleted() {
        return this.isFreeSpeaking ? this.freeSpeakingCompleted : getRegularChatProgress() >= 100;
    }

    private final void setRecognizerListener() {
        this.recognizer.setListener(new RecognizerInput.Callback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setRecognizerListener$1
            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFinalResult(int index, String hypothesis) {
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognized(int index, String hypothesis) {
                NextPhraseItem nextPhraseItem;
                NextPhraseItem nextPhraseItem2;
                NextPhraseItem nextPhraseItem3;
                Integer num;
                NextPhraseItem nextPhraseItem4;
                ChatPracticePresenterInput chatPracticePresenterInput;
                Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
                nextPhraseItem = ChatPracticeInteractor.this.nextPhrase;
                if (nextPhraseItem.getId() == index) {
                    nextPhraseItem2 = ChatPracticeInteractor.this.nextPhrase;
                    String text = nextPhraseItem2.getText();
                    List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(text, hypothesis, null, 2, null);
                    ChatPracticeInteractor.this.recognizedText = hypothesis;
                    nextPhraseItem3 = ChatPracticeInteractor.this.nextPhrase;
                    if (nextPhraseItem3.isSpeechRecognition()) {
                        chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                        chatPracticePresenterInput.presentRecognitionPhrase(text, recognizedWordsIndices$default);
                    }
                    if (recognizedWordsIndices$default.size() == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) text).toString(), new String[]{" "}, false, 0, 6, (Object) null).size()) {
                        num = ChatPracticeInteractor.this.lastCongratulatedIndex;
                        if (num != null && num.intValue() == index) {
                            return;
                        }
                        ChatPracticeInteractor.this.lastCongratulatedIndex = Integer.valueOf(index);
                        nextPhraseItem4 = ChatPracticeInteractor.this.nextPhrase;
                        if (nextPhraseItem4.isSpeechRecognition()) {
                            ChatPracticeInteractor.this.finishUserAnswer();
                        }
                    }
                }
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onFileRecorded(int index, String filepath) {
                boolean z;
                ChatPracticePresenterInput chatPracticePresenterInput;
                ChatPracticePresenterInput chatPracticePresenterInput2;
                NextPhraseItem nextPhraseItem;
                boolean checkRecognitionIsCorrect;
                ChatPracticePresenterInput chatPracticePresenterInput3;
                ChatPracticePresenterInput chatPracticePresenterInput4;
                long j;
                long j2;
                float f;
                Intrinsics.checkNotNullParameter(filepath, "filepath");
                ChatPracticeInteractor.this.recordedAudioPath = filepath;
                z = ChatPracticeInteractor.this.isFreeSpeaking;
                if (z) {
                    j = ChatPracticeInteractor.this.recordingStartTime;
                    if (j > 0) {
                        long currentTimeMillis = System.currentTimeMillis();
                        j2 = ChatPracticeInteractor.this.recordingStartTime;
                        float f2 = (currentTimeMillis - j2) / 1000.0f;
                        ChatPracticeInteractor chatPracticeInteractor = ChatPracticeInteractor.this;
                        f = chatPracticeInteractor.totalUserRecordedAudioTimeSeconds;
                        chatPracticeInteractor.totalUserRecordedAudioTimeSeconds = f + f2;
                        ChatPracticeInteractor.this.recordingStartTime = 0L;
                    }
                }
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentRecordingFinished();
                chatPracticePresenterInput2 = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput2.presentRecordingProgressStop();
                ChatPracticeInteractor.this.requestPhraseButtonsState(true);
                nextPhraseItem = ChatPracticeInteractor.this.nextPhrase;
                if (nextPhraseItem.isSpeechRecognition()) {
                    checkRecognitionIsCorrect = ChatPracticeInteractor.this.checkRecognitionIsCorrect();
                    if (checkRecognitionIsCorrect) {
                        chatPracticePresenterInput4 = ChatPracticeInteractor.this.presenter;
                        chatPracticePresenterInput4.presentCongratulation();
                        BuildersKt.launch(ChatPracticeInteractor.this, Dispatchers.getMain(), null, new ChatPracticeInteractor$setRecognizerListener$1$onFileRecorded$1(ChatPracticeInteractor.this, null), 2, null);
                        return;
                    } else {
                        chatPracticePresenterInput3 = ChatPracticeInteractor.this.presenter;
                        chatPracticePresenterInput3.presentUserAudioPreview(filepath, true);
                        ChatPracticeInteractor.this.checkRecognitionLessThanHalf();
                        return;
                    }
                }
                ChatPracticeInteractor.this.startServiceForContentType();
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onError(String error) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                Intrinsics.checkNotNullParameter(error, "error");
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentRecognitionError();
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserIsSpeaking(boolean isSpeaking) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentUserIsSpeaking(isSpeaking);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onUserSpeechAmplitude(int amplitude) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentUserSpeechAmplitude(amplitude);
            }

            @Override // com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput.Callback
            public void onRecognitionStart() {
                boolean z;
                ChatPracticeInteractor.this.lastCongratulatedIndex = null;
                z = ChatPracticeInteractor.this.isFreeSpeaking;
                if (z) {
                    ChatPracticeInteractor.this.recordingStartTime = System.currentTimeMillis();
                }
                ChatPracticeInteractor.this.recordedAudioPath = "";
                ChatPracticeInteractor.this.recognizedText = "";
                ChatPracticeInteractor.this.currentPronunciationResult = null;
                ChatPracticeInteractor.this.currentPhonemesProbabilities = null;
                ChatPracticeInteractor.this.currentQualityFromService = 0.0f;
                ChatPracticeInteractor.this.currentIntonationResult = "";
                ChatPracticeInteractor.this.currentGrammarResult = null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkRecognitionIsCorrect() {
        return StringExtKt.getRecognizedWordsIndices$default(this.nextPhrase.getText(), this.recognizedText, null, 2, null).size() == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) this.nextPhrase.getText()).toString(), new String[]{" "}, false, 0, 6, (Object) null).size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkRecognitionLessThanHalf() {
        int i;
        if (StringExtKt.getRecognizedWordsIndices$default(this.nextPhrase.getText(), this.recognizedText, null, 2, null).size() * 2 >= StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) this.nextPhrase.getText()).toString(), new String[]{" "}, false, 0, 6, (Object) null).size() || (i = this.tryAgainTooltipCounter) >= 2) {
            return;
        }
        this.tryAgainTooltipCounter = i + 1;
        this.presenter.presentRecognitionError();
        this.presenter.presentTryAgainTooltip(true);
    }

    private final void setPronunciationListener() {
        String str;
        List<String> androidPronunciationServers = this.remoteConfigService.getAndroidPronunciationServers();
        PronunciationServiceType pronunciationServiceType = this.pronunciationService;
        List<String> list = androidPronunciationServers;
        if (!list.isEmpty()) {
            str = (String) CollectionsKt.random(list, Random.INSTANCE);
        } else {
            str = "";
        }
        pronunciationServiceType.setServerUrl(str);
        this.pronunciationService.setListener(new PronunciationServiceType.PronunciationListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setPronunciationListener$1
            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
                NextPhraseItem nextPhraseItem;
                PronunciationSettings pronunciationSettings;
                NextPhraseItem nextPhraseItem2;
                ChatPracticePresenterInput chatPracticePresenterInput;
                ChatPracticePresenterInput chatPracticePresenterInput2;
                String str2;
                ChatPracticePresenterInput chatPracticePresenterInput3;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                ChatPracticeInteractor.this.currentPronunciationResult = response.getResult();
                ChatPracticeInteractor.this.currentPhonemesProbabilities = response.getCharLevelsProbs();
                PronunciationServiceType.Companion companion = PronunciationServiceType.INSTANCE;
                nextPhraseItem = ChatPracticeInteractor.this.nextPhrase;
                String transcription = nextPhraseItem.getTranscription();
                pronunciationSettings = ChatPracticeInteractor.this.pronunciationSettings;
                int beginnerSensitivity = pronunciationSettings.getBeginnerSensitivity();
                List<Float> charLevelsProbs = response.getCharLevelsProbs();
                nextPhraseItem2 = ChatPracticeInteractor.this.nextPhrase;
                ProcessedPronunciationResult processRecognitionResult = companion.processRecognitionResult(transcription, beginnerSensitivity, charLevelsProbs, nextPhraseItem2.getTargetSymbols());
                ChatPracticeInteractor.this.currentQualityFromService = processRecognitionResult.getScore();
                if (processRecognitionResult.getScore() == 100.0f) {
                    chatPracticePresenterInput3 = ChatPracticeInteractor.this.presenter;
                    chatPracticePresenterInput3.presentCongratulation();
                }
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentTranscriptionResult(processRecognitionResult);
                chatPracticePresenterInput2 = ChatPracticeInteractor.this.presenter;
                str2 = ChatPracticeInteractor.this.recordedAudioPath;
                chatPracticePresenterInput2.presentUserAudioPreview(str2, true);
            }

            @Override // com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener
            public void pronunciationOnError(Exception exception) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                String str2;
                Intrinsics.checkNotNullParameter(exception, "exception");
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                str2 = ChatPracticeInteractor.this.recordedAudioPath;
                chatPracticePresenterInput.presentUserAudioPreview(str2, true);
            }
        });
    }

    private final void setLinkingListener() {
        this.linkingService.setListener(new LinkingServiceType.LinkingListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setLinkingListener$1
            @Override // com.lolaspeak.lolaspeak.services.linking.LinkingServiceType.LinkingListener
            public void onRecognized(LinkingResponse response) {
                NextPhraseItem nextPhraseItem;
                ChatPracticePresenterInput chatPracticePresenterInput;
                ChatPracticePresenterInput chatPracticePresenterInput2;
                String str;
                ChatPracticePresenterInput chatPracticePresenterInput3;
                Intrinsics.checkNotNullParameter(response, "response");
                String label = response.getLabel();
                nextPhraseItem = ChatPracticeInteractor.this.nextPhrase;
                boolean z = Intrinsics.areEqual(label, nextPhraseItem.getLinkingType()) && response.getResult();
                ChatPracticeInteractor.this.currentQualityFromService = z ? 100.0f : 0.0f;
                if (z) {
                    chatPracticePresenterInput3 = ChatPracticeInteractor.this.presenter;
                    chatPracticePresenterInput3.presentCongratulation();
                }
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentLinkingResult(z);
                chatPracticePresenterInput2 = ChatPracticeInteractor.this.presenter;
                str = ChatPracticeInteractor.this.recordedAudioPath;
                chatPracticePresenterInput2.presentUserAudioPreview(str, true);
            }

            @Override // com.lolaspeak.lolaspeak.services.linking.LinkingServiceType.LinkingListener
            public void onError(Exception exception) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                String str;
                Intrinsics.checkNotNullParameter(exception, "exception");
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                str = ChatPracticeInteractor.this.recordedAudioPath;
                chatPracticePresenterInput.presentUserAudioPreview(str, true);
            }
        });
    }

    private final void setIntonationListener() {
        this.intonationService.setListener(new IntonationServiceType.IntonationListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setIntonationListener$1
            @Override // com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType.IntonationListener
            public void onRecognized(String resultFilePath) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                ChatPracticePresenterInput chatPracticePresenterInput2;
                String str;
                String str2;
                ChatPracticePresenterInput chatPracticePresenterInput3;
                String str3;
                Intrinsics.checkNotNullParameter(resultFilePath, "resultFilePath");
                ChatPracticeInteractor.this.currentIntonationResult = resultFilePath;
                ChatPracticeInteractor.this.currentQualityFromService = 100.0f;
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentUserIntonationPlayer(true);
                chatPracticePresenterInput2 = ChatPracticeInteractor.this.presenter;
                str = ChatPracticeInteractor.this.recordedAudioPath;
                str2 = ChatPracticeInteractor.this.currentIntonationResult;
                chatPracticePresenterInput2.presentIntonationResult(str, str2);
                chatPracticePresenterInput3 = ChatPracticeInteractor.this.presenter;
                str3 = ChatPracticeInteractor.this.recordedAudioPath;
                chatPracticePresenterInput3.presentUserAudioPreview(str3, false);
            }

            @Override // com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType.IntonationListener
            public void onError(Exception exception) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                Intrinsics.checkNotNullParameter(exception, "exception");
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentRecognitionError();
                ChatPracticeInteractor.this.cancelUserAnswer();
            }
        });
    }

    private final void setGrammarListener() {
        this.grammarService.setListener(new GrammarServiceType.GrammarListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setGrammarListener$1
            /* JADX WARN: Removed duplicated region for block: B:19:0x00ff  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
            @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType.GrammarListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onRecognized(java.lang.String r13, com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult r14, float r15) {
                /*
                    Method dump skipped, instructions count: 286
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$setGrammarListener$1.onRecognized(java.lang.String, com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult, float):void");
            }

            @Override // com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType.GrammarListener
            public void onError(Exception exception) {
                ChatPracticePresenterInput chatPracticePresenterInput;
                ChatPracticePresenterInput chatPracticePresenterInput2;
                Intrinsics.checkNotNullParameter(exception, "exception");
                chatPracticePresenterInput = ChatPracticeInteractor.this.presenter;
                chatPracticePresenterInput.presentRecognitionError();
                ChatPracticeInteractor.this.cancelUserAnswer();
                if (exception instanceof GrammarService.TextLengthLimitException) {
                    chatPracticePresenterInput2 = ChatPracticeInteractor.this.presenter;
                    chatPracticePresenterInput2.presentTextLengthLimitWarning();
                }
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void toggleNativeAudio(boolean slowMode) {
        if ((this.isNativeAudioPlayingNormally && !slowMode) || (this.isNativeAudioPlayingSlowly && slowMode)) {
            stopNativeAudio();
            return;
        }
        stopNativeAudio();
        stopUserAudio();
        requestStopPlayingAllRecordings();
        playNativeAudio(slowMode);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestStopPlayingAllRecordings() {
        this.presenter.presentStopPlayingAllRecordings();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestStopPlayingAllRecordingsExcluding(int excludingIndex) {
        this.presenter.presentStopPlayingAllRecordingsExcluding(excludingIndex);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestStopIntonationAudio() {
        this.presenter.presentStopIntonationAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onUserAnswerGrammarClicked() {
        GrammarResult grammarResult = this.currentGrammarResult;
        if (grammarResult != null) {
            stopNativeAudio();
            stopUserAudio();
            requestStopIntonationAudio();
            showGrammarSuggestions(this.recognizedText, grammarResult);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onChatMessageGrammarClicked(int itemIndex) {
        GrammarResult grammarResult;
        ChatMessageItem chatMessageItem = (ChatMessageItem) CollectionsKt.getOrNull(this.chatMessages, itemIndex);
        if (chatMessageItem == null || (grammarResult = chatMessageItem.getGrammarResult()) == null) {
            return;
        }
        stopNativeAudio();
        requestStopIntonationAudio();
        requestStopPlayingAllRecordings();
        showGrammarSuggestions(chatMessageItem.getText(), grammarResult);
    }

    private final void showGrammarSuggestions(String recognizedSentence, GrammarResult grammarResult) {
        this.presenter.presentGrammarSuggestions(recognizedSentence, grammarResult.getCorrectedSentence(), grammarResult.getMistakeIndices(recognizedSentence), grammarResult.getImprovedIndices());
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onFreeSpeakingHintClicked() {
        if (this.freeSpeakingHintExpanded.get()) {
            this.freeSpeakingHintExpanded.set(false);
            this.presenter.presentFreeSpeakingHint(false, "");
            this.presenter.presentFreeSpeakingHintSkeleton(false);
            return;
        }
        this.freeSpeakingHintExpanded.set(true);
        String cachedFreeSpeakingHint = this.chatDataService.getCachedFreeSpeakingHint(getFreeSpeakingHintKey());
        String str = cachedFreeSpeakingHint;
        if (str == null || str.length() == 0) {
            this.presenter.presentFreeSpeakingHint(true, "");
            this.presenter.presentFreeSpeakingHintSkeleton(true);
            BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$onFreeSpeakingHintClicked$1(this, null), 2, null);
            return;
        }
        this.presenter.presentFreeSpeakingHint(true, cachedFreeSpeakingHint);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onTranslationRequested(int itemIndex) {
        ChatMessageItem chatMessageItem = (ChatMessageItem) CollectionsKt.getOrNull(this.chatMessages, itemIndex);
        if (chatMessageItem == null) {
            return;
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$onTranslationRequested$1(this, chatMessageItem, itemIndex, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestShowAudioOnlyChange() {
        boolean chatsShowAudioOnly = this.localStorage.getChatsShowAudioOnly(this.user.getId());
        boolean z = !chatsShowAudioOnly;
        this.localStorage.setChatsShowAudioOnly(this.user.getId(), z);
        this.chatDataService.setShowAudioOnly(z);
        Iterator<T> it = this.chatMessages.iterator();
        while (it.hasNext()) {
            ((ChatMessageItem) it.next()).setShowAudioOnly(z);
        }
        this.presenter.presentShowAudioOnlyButton(z);
        this.presenter.presentItemsShowAudioOnlyState();
        if (!chatsShowAudioOnly) {
            this.mixpanelAnalytics.CHATS_TAPPED_LISTEN_MODE();
        } else {
            this.mixpanelAnalytics.CHATS_TAPPED_READ_MODE();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void checkFreeSpeakingTooltips() {
        if (this.localStorage.getFreeSpeakingTooltipsShown(this.user.getId())) {
            return;
        }
        this.localStorage.setFreeSpeakingTooltipsShown(this.user.getId(), true);
        this.presenter.presentFreeSpeakingTooltips();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestTtsCompleted() {
        this.presenter.presentTtsCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestTextToSpeechPlay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$requestTextToSpeechPlay$1(this, text, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestTextToSpeechStop() {
        this.presenter.presentTextToSpeechStop();
    }

    private final void playNativeAudio(final boolean slowMode) {
        this.mixpanelAnalytics.CHATS_TAPPED_NATIVE_PHRASE(this.partnerName, this.chatTitle, this.chatDifficulty, this.nextPhrase.getText());
        this.isNativeAudioPlayingNormally = !slowMode;
        this.isNativeAudioPlayingSlowly = slowMode;
        this.presenter.presentNativeAudioAnimationPlay(slowMode);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.nativeMediaPlayer = mediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda0
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                ChatPracticeInteractor.playNativeAudio$lambda$0(ChatPracticeInteractor.this, mediaPlayer2);
            }
        });
        MediaPlayer mediaPlayer2 = this.nativeMediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                boolean playNativeAudio$lambda$1;
                playNativeAudio$lambda$1 = ChatPracticeInteractor.playNativeAudio$lambda$1(ChatPracticeInteractor.this, mediaPlayer3, i, i2);
                return playNativeAudio$lambda$1;
            }
        });
        MediaPlayer mediaPlayer3 = this.nativeMediaPlayer;
        Intrinsics.checkNotNull(mediaPlayer3);
        mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
        try {
            MediaPlayer mediaPlayer4 = this.nativeMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer4);
            mediaPlayer4.setDataSource(this.nextPhrase.getAudioSource());
            MediaPlayer mediaPlayer5 = this.nativeMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer5);
            mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer6) {
                    ChatPracticeInteractor.playNativeAudio$lambda$2(slowMode, mediaPlayer6);
                }
            });
            MediaPlayer mediaPlayer6 = this.nativeMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer6);
            mediaPlayer6.prepareAsync();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playNativeAudio$lambda$0(ChatPracticeInteractor chatPracticeInteractor, MediaPlayer mediaPlayer) {
        chatPracticeInteractor.isNativeAudioPlayingNormally = false;
        chatPracticeInteractor.isNativeAudioPlayingSlowly = false;
        chatPracticeInteractor.presenter.presentNativeAudioAnimationStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playNativeAudio$lambda$1(ChatPracticeInteractor chatPracticeInteractor, MediaPlayer mediaPlayer, int i, int i2) {
        chatPracticeInteractor.isNativeAudioPlayingNormally = false;
        chatPracticeInteractor.isNativeAudioPlayingSlowly = false;
        chatPracticeInteractor.presenter.presentNativeAudioAnimationStop();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playNativeAudio$lambda$2(boolean z, MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(z ? 0.5f : 1.0f));
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void stopNativeAudio() {
        MediaPlayer mediaPlayer;
        this.isNativeAudioPlayingNormally = false;
        this.isNativeAudioPlayingSlowly = false;
        this.presenter.presentNativeAudioAnimationStop();
        try {
            MediaPlayer mediaPlayer2 = this.nativeMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.nativeMediaPlayer) != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer3 = this.nativeMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.reset();
            }
            MediaPlayer mediaPlayer4 = this.nativeMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
            }
            this.nativeMediaPlayer = null;
        } catch (Exception unused) {
            MediaPlayer mediaPlayer5 = this.nativeMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
            }
            this.nativeMediaPlayer = null;
        } catch (Throwable th) {
            MediaPlayer mediaPlayer6 = this.nativeMediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.release();
            }
            this.nativeMediaPlayer = null;
            throw th;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void toggleUserAudio() {
        if (this.isUserAudioPlaying) {
            stopUserAudio();
        } else {
            stopNativeAudio();
            playUserAudio();
        }
    }

    private final void playUserAudio() {
        if (this.recordedAudioPath.length() > 0) {
            this.isUserAudioPlaying = true;
            this.presenter.presentReplayUserAudioButtonState(true);
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.userMediaPlayer = mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer);
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    ChatPracticeInteractor.playUserAudio$lambda$0(ChatPracticeInteractor.this, mediaPlayer2);
                }
            });
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer2);
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    boolean playUserAudio$lambda$1;
                    playUserAudio$lambda$1 = ChatPracticeInteractor.playUserAudio$lambda$1(ChatPracticeInteractor.this, mediaPlayer3, i, i2);
                    return playUserAudio$lambda$1;
                }
            });
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer3);
            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            try {
                MediaPlayer mediaPlayer4 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer4);
                mediaPlayer4.setDataSource(this.recordedAudioPath);
                MediaPlayer mediaPlayer5 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer5);
                mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$$ExternalSyntheticLambda5
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer6) {
                        mediaPlayer6.start();
                    }
                });
                MediaPlayer mediaPlayer6 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer6);
                mediaPlayer6.prepareAsync();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playUserAudio$lambda$0(ChatPracticeInteractor chatPracticeInteractor, MediaPlayer mediaPlayer) {
        chatPracticeInteractor.isUserAudioPlaying = false;
        chatPracticeInteractor.presenter.presentReplayUserAudioButtonState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playUserAudio$lambda$1(ChatPracticeInteractor chatPracticeInteractor, MediaPlayer mediaPlayer, int i, int i2) {
        chatPracticeInteractor.isUserAudioPlaying = false;
        chatPracticeInteractor.presenter.presentReplayUserAudioButtonState(false);
        return false;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void stopUserAudio() {
        MediaPlayer mediaPlayer;
        this.isUserAudioPlaying = false;
        this.presenter.presentReplayUserAudioButtonState(false);
        try {
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.userMediaPlayer) != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.reset();
            }
            MediaPlayer mediaPlayer4 = this.userMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
            }
            this.userMediaPlayer = null;
        } catch (Exception unused) {
            MediaPlayer mediaPlayer5 = this.userMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
            }
            this.userMediaPlayer = null;
        } catch (Throwable th) {
            MediaPlayer mediaPlayer6 = this.userMediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.release();
            }
            this.userMediaPlayer = null;
            throw th;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestPhraseButtonsState(boolean enabled) {
        this.presenter.presentPhraseButtonsState(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestBottomPanelsHidden(boolean withAnimation) {
        this.presenter.presentBottomPanelsHidden(withAnimation);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestContinueMessage() {
        processPartnerMessageQueue();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void notifyMessagePlaybackCompleted() {
        ChatMessageItem chatMessageItem = (ChatMessageItem) CollectionsKt.firstOrNull((List) this.chatMessages);
        if (chatMessageItem != null) {
            chatMessageItem.setAutoplay(false);
        }
        this.presenter.presentMessagesEnabledState(true);
        if (isChatCompleted() && this.partnerMessageQueue.isEmpty()) {
            if (this.userPerformedAnyActivityInChat) {
                this.presenter.presentFinishView();
                BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$notifyMessagePlaybackCompleted$1(this, null), 2, null);
                return;
            } else {
                this.presenter.presentTryAgainView();
                return;
            }
        }
        processPartnerMessageQueue();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void startUserAnswer() {
        stopNativeAudio();
        requestStopIntonationAudio();
        requestStopPlayingAllRecordings();
        this.presenter.presentTryAgainTooltip(false);
        this.presenter.showUserAnswerInProgressOverlay();
        if (this.nextPhrase.isGuidedSpeaking()) {
            this.presenter.updateGuidedSpeakingHintsAndButtons(getTranslationsEnabled());
        }
        requestPhraseButtonsState(false);
        long calculatePhraseTimeout = this.nextPhrase.calculatePhraseTimeout(this.pronunciationSettings.getPhonemesPerSecond());
        this.recognizer.start(this.nextPhrase.getId(), this.nextPhrase.getText(), calculatePhraseTimeout, this.nextPhrase.calculateEndOfSpeechTimeout(this.pronunciationSettings.getEndOfSpeechTimeout()), this.nextPhrase.isSpeechRecognition());
        if (this.nextPhrase.isFreeSpeaking()) {
            this.presenter.presentRecordingProgressStart(calculatePhraseTimeout);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void finishUserAnswer() {
        this.recognizer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void cancelUserAnswer() {
        this.presenter.hideUserAnswerInProgressOverlay();
        stopUserAudio();
        requestPhraseButtonsState(true);
        if (this.isFreeSpeaking) {
            this.presenter.presentEmptyFreeSpeakingResult();
        } else {
            if (this.nextPhrase.isGuidedSpeaking()) {
                this.presenter.presentEmptyGuidedSpeakingResult(getTranslationsEnabled());
                return;
            }
            this.presenter.presentCleanText();
            this.presenter.presentCleanTranscription(this.nextPhrase.getTargetSymbols());
            this.presenter.presentUserIntonationPlayer(false);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void sendUserAnswer() {
        float f;
        this.userPerformedAnyActivityInChat = true;
        this.tryAgainTooltipCounter = 0;
        this.freeSpeakingHintExpanded.set(false);
        if (this.isFreeSpeaking) {
            this.phrasesSentCount++;
        }
        this.presenter.hideUserAnswerInProgressOverlay();
        requestPhraseButtonsState(true);
        if (this.isFreeSpeaking) {
            this.presenter.presentEmptyFreeSpeakingResult();
        } else if (this.nextPhrase.isGuidedSpeaking()) {
            this.presenter.presentEmptyGuidedSpeakingResult(getTranslationsEnabled());
        } else {
            this.presenter.presentCleanText();
            this.presenter.presentEmptyIntonationPlayers();
            this.presenter.presentCleanTranscription(this.nextPhrase.getTargetSymbols());
        }
        stopNativeAudio();
        stopUserAudio();
        requestStopIntonationAudio();
        List<ChatMessageItem> mutableList = CollectionsKt.toMutableList((Collection) this.chatMessages);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            ((ChatMessageItem) it.next()).setAutoplay(false);
        }
        this.chatMessages = mutableList;
        List<WordIndex> recognizedWordsIndices$default = StringExtKt.getRecognizedWordsIndices$default(this.nextPhrase.getText(), this.recognizedText, null, 2, null);
        PronunciationServiceType.Companion companion = PronunciationServiceType.INSTANCE;
        String transcription = this.nextPhrase.getTranscription();
        int beginnerSensitivity = this.pronunciationSettings.getBeginnerSensitivity();
        List<Float> list = this.currentPhonemesProbabilities;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        ProcessedPronunciationResult processRecognitionResult = companion.processRecognitionResult(transcription, beginnerSensitivity, list, this.nextPhrase.getTargetSymbols());
        if (this.nextPhrase.isSpeechRecognition()) {
            f = getQuality(this.nextPhrase.getText(), recognizedWordsIndices$default);
        } else {
            f = this.currentQualityFromService;
        }
        float f2 = f;
        this.chatMessages.add(0, this.chatDataService.createUserAnswerMessage(this.nextPhrase, this.recordedAudioPath, "", "", this.recognizedText, recognizedWordsIndices$default, processRecognitionResult, this.currentGrammarResult, f2));
        requestBottomPanelsHidden(false);
        Boolean bool = (Boolean) CollectionsKt.getOrNull(this.isUserPhraseMap, this.chatMessages.size());
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        if (isChatCompleted() || booleanValue || this.isFreeSpeaking) {
            this.presenter.presentPartnerIsTyping(false);
        } else {
            this.presenter.presentPartnerIsTyping(true);
        }
        this.presenter.presentMessagesEnabledState(false);
        this.presenter.presentMessages(this.chatMessages);
        if (!this.isFreeSpeaking) {
            this.presenter.presentProgressUpdate(this.chatMessages.size());
        }
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$sendUserAnswer$2(this, f2, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAiSpeakingRecognitionTestEvent() {
        if (!this.aiSpeakingRecognitionTestSent && this.isFreeSpeaking && this.recognitionTestEnabled) {
            String str = this.isNewRecognition ? "New" : "Old";
            int i = this.phrasesSentCount;
            float f = i > 0 ? this.phraseAttemptsCount / i : 0.0f;
            int i2 = this.phraseAttemptsCount;
            this.mixpanelAnalytics.AI_SPEAKING_RECOGNITION_TEST(str, this.totalRecognitionDurationSeconds, this.totalUserRecordedAudioTimeSeconds, f, this.maxRecognitionDurationSeconds, i2, i, i2 > 0 ? this.totalRecognitionDurationSeconds / i2 : 0.0f);
            this.aiSpeakingRecognitionTestSent = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r13.freeSpeakingChatFinish(r3, r12, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (r13.chatFinish(r4, r12, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r13.eventChatFinished(r2, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object trackChatFinishedEvents(kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1
            if (r0 == 0) goto L14
            r0 = r13
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1 r0 = (com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1 r0 = new com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor$trackChatFinishedEvents$1
            r0.<init>(r12, r13)
        L19:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8d
        L30:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L38:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L79
        L3c:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5f
        L40:
            kotlin.ResultKt.throwOnFailure(r13)
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput r6 = r12.mixpanelAnalytics
            java.lang.String r7 = r12.partnerName
            java.lang.String r8 = r12.chatTitle
            java.lang.String r9 = r12.chatDifficulty
            float r10 = r12.chatQuality
            com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source r11 = r12.source
            r6.CHATS_FINISHED_TOPIC(r7, r8, r9, r10, r11)
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput r13 = r12.internalAnalytics
            float r2 = r12.chatQuality
            r0.label = r5
            java.lang.Object r13 = r13.eventChatFinished(r2, r0)
            if (r13 != r1) goto L5f
            goto L8c
        L5f:
            boolean r13 = r12.isFreeSpeaking
            r2 = 100
            if (r13 == 0) goto L7c
            r12.sendAiSpeakingRecognitionTestEvent()
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r13 = r12.internalAnalyticsV2
            java.lang.String r3 = r12.practiceSessionId
            float r12 = r12.chatQuality
            float r2 = (float) r2
            float r12 = r12 / r2
            r0.label = r4
            java.lang.Object r12 = r13.freeSpeakingChatFinish(r3, r12, r0)
            if (r12 != r1) goto L79
            goto L8c
        L79:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L7c:
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input r13 = r12.internalAnalyticsV2
            java.lang.String r4 = r12.practiceSessionId
            float r12 = r12.chatQuality
            float r2 = (float) r2
            float r12 = r12 / r2
            r0.label = r3
            java.lang.Object r12 = r13.chatFinish(r4, r12, r0)
            if (r12 != r1) goto L8d
        L8c:
            return r1
        L8d:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor.trackChatFinishedEvents(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onDestroy() {
        stopNativeAudio();
        stopUserAudio();
        requestStopIntonationAudio();
        requestStopPlayingAllRecordings();
        this.recognizer.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startServiceForContentType() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.nextPhrase.getContentType().ordinal()];
        if (i == 1) {
            this.pronunciationService.recognize(this.recordedAudioPath, this.nextPhrase.getServiceTargetText());
            return;
        }
        if (i == 2) {
            this.linkingService.recognize(this.recordedAudioPath);
            return;
        }
        if (i == 3) {
            this.intonationService.recognize(this.recordedAudioPath, this.nextPhrase.getServiceTargetText());
            return;
        }
        if (i == 4) {
            GrammarServiceType grammarServiceType = this.grammarService;
            String str = this.recordedAudioPath;
            FreeSpeakingTask freeSpeakingTask = this.currentFreeSpeakingTask;
            grammarServiceType.recognizeWithCallback(str, null, true, freeSpeakingTask != null ? freeSpeakingTask.getText() : null, this.isNewRecognition);
            return;
        }
        if (this.nextPhrase.isGuidedSpeaking()) {
            this.grammarService.recognizeWithCallback(this.recordedAudioPath, this.nextPhrase.getServiceTargetText(), false, null, false);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void startOverFromReward() {
        this.mixpanelAnalytics.CHATS_TAPPED_TRY_AGAIN_REWARD(this.partnerName, this.chatTitle, this.chatDifficulty, this.chatQuality);
        startOverCurrentChat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void startGuidedSpeakingFromReward() {
        clearScreenBeforeStartOver();
        this.localStorage.setSelectedChatDifficulty(ChatDifficulty.GUIDED_SPEAKING);
        this.chatDifficulty = ChatDifficulty.GUIDED_SPEAKING.toString();
        this.chatDataService.setChatDifficulty(ChatDifficulty.GUIDED_SPEAKING);
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$startGuidedSpeakingFromReward$1(this, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void startOverClicked() {
        this.mixpanelAnalytics.CHATS_TAPPED_START_OVER(this.partnerName, this.chatTitle, this.chatDifficulty);
        startOverCurrentChat();
    }

    private final void startOverCurrentChat() {
        clearScreenBeforeStartOver();
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$startOverCurrentChat$1(this, null), 2, null);
    }

    private final void clearScreenBeforeStartOver() {
        this.chatMessages = new ArrayList();
        requestStopPlayingAllRecordings();
        this.presenter.presentMessages(this.chatMessages);
        requestBottomPanelsHidden(true);
        if (this.isFreeSpeaking) {
            this.presenter.presentLoaderState(true);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestContinueChat() {
        this.mixpanelAnalytics.CHATS_TAPPED_CONTINUE(this.partnerName, this.chatTitle, this.chatDifficulty);
        this.presenter.presentContinueChat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requireRewardScreen() {
        int i;
        int i2;
        this.mixpanelAnalytics.CHATS_TAPPED_FINISH(this.partnerName, this.chatTitle, this.chatDifficulty, this.chatQuality);
        requestStopPlayingAllRecordings();
        if (this.isFreeSpeaking) {
            this.presenter.presentFreeSpeakingRewardScreen(MathKt.roundToInt(this.chatQuality), this.freeSpeakingTotalTasks, this.freeSpeakingCompletedTasks, this.freeSpeakingWordsSpoken, MathKt.roundToInt(this.freeSpeakingNativeness), this.freeSpeakingLevel, this.freeSpeakingAvailable);
            return;
        }
        r1 = 0;
        int i3 = 0;
        if (Intrinsics.areEqual(this.chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString())) {
            List<ChatMessageItem> list = this.chatMessages;
            if ((list instanceof Collection) && list.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (ChatMessageItem chatMessageItem : list) {
                    if (chatMessageItem.isUserPhrase() && chatMessageItem.getGrammarResult() != null && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            List<ChatMessageItem> list2 = this.chatMessages;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                for (ChatMessageItem chatMessageItem2 : list2) {
                    if (chatMessageItem2.isUserPhrase() && chatMessageItem2.getGrammarResult() != null) {
                        GrammarResult grammarResult = chatMessageItem2.getGrammarResult();
                        Intrinsics.checkNotNull(grammarResult);
                        if (grammarResult.getSimilarity() >= this.guidedSpeakingConfig.getSimilaritySensitivity() && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            List<ChatMessageItem> list3 = this.chatMessages;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (ChatMessageItem chatMessageItem3 : list3) {
                    if (chatMessageItem3.isUserPhrase() && chatMessageItem3.getGrammarResult() != null) {
                        GrammarResult grammarResult2 = chatMessageItem3.getGrammarResult();
                        Intrinsics.checkNotNull(grammarResult2);
                        if (grammarResult2.isCorrectGrammar() && (i3 = i3 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            this.presenter.presentGuidedSpeakingRewardScreen(MathKt.roundToInt(this.chatQuality), i, i2, i3);
            return;
        }
        this.presenter.presentReadingChatRewardScreen(MathKt.roundToInt(this.chatQuality), this.chatId, this.challengeId, this.source != Source.JOURNEY);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void reportIssue() {
        boolean z = this.isFreeSpeaking;
        this.presenter.presentIssueReportModal(z ? this.freeSpeakingChatId : this.chatId, this.chatDifficulty, z);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onMessageVideoPlay(int itemIndex) {
        requestBottomPanelsHidden(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void closeClicked() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ChatPracticeInteractor$closeClicked$1(this, null), 2, null);
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onNextPhraseTranslationClicked() {
        this.mixpanelAnalytics.CHATS_TAPPED_EXERCISE_TRANSLATE(this.partnerName, this.chatTitle, this.chatDifficulty, this.nextPhrase.getText());
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void checkAutoplayItem() {
        List<ChatMessageItem> list = this.chatMessages;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((ChatMessageItem) it.next()).getAutoplay()) {
                this.presenter.presentMessagesEnabledState(false);
                return;
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void openWatchVideo(int watchVideoId) {
        requestStopPlayingAllRecordings();
        this.presenter.presentWatchVideo(watchVideoId, this.isLolaSpeakApp);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void saveMessagePlaybackSpeed(ChatMessagePlaybackSpeed speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        this.localStorage.setChatMessagePlaybackSpeed(speed);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onUserAnswerFavoritesClicked() {
        stopNativeAudio();
        stopUserAudio();
        requestStopIntonationAudio();
        this.lastChatFavoritesSource = ChatFavoritesSource.USER_ANSWER;
        this.lastChatFavoritesIndex = -1;
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void onChatMessageFavoritesClicked(int itemIndex) {
        stopNativeAudio();
        requestStopIntonationAudio();
        requestStopPlayingAllRecordings();
        this.lastChatFavoritesSource = ChatFavoritesSource.CHAT_MESSAGE;
        this.lastChatFavoritesIndex = itemIndex;
        this.presenter.presentWordsCollectionSelector();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void requestFavoritesAdd(WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        String text;
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        ChatFavoritesSource chatFavoritesSource = this.lastChatFavoritesSource;
        if (chatFavoritesSource == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[chatFavoritesSource.ordinal()];
        if (i == 1) {
            ChatMessageItem chatMessageItem = (ChatMessageItem) CollectionsKt.getOrNull(this.chatMessages, this.lastChatFavoritesIndex);
            if (chatMessageItem != null) {
                if (chatMessageItem.isUserPhrase() && Intrinsics.areEqual(this.chatDifficulty, ChatDifficulty.GUIDED_SPEAKING.toString())) {
                    text = chatMessageItem.getGuidedSpeakingHintText();
                } else {
                    text = chatMessageItem.getText();
                }
                this.presenter.presentFavoritesScreen(chatMessageItem.getPhraseId(), text, chatMessageItem.getTranslation(), this.chatDifficulty, this.chatId, this.partnerName, wordsCollectionKind, wordsUserPackId);
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.presenter.presentFavoritesScreen(this.nextPhrase.getPhraseId(), this.nextPhrase.getText(), this.nextPhrase.getTranslation(), this.chatDifficulty, this.chatId, this.partnerName, wordsCollectionKind, wordsUserPackId);
        }
        this.lastChatFavoritesSource = null;
        this.lastChatFavoritesIndex = -1;
    }

    private final float getQuality(String text, List<WordIndex> recognizedIndices) {
        List emptyList;
        String str = text;
        if (str.length() == 0 || recognizedIndices.isEmpty()) {
            return 0.0f;
        }
        List<String> split = new Regex(" ").split(str, 0);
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
        int size = recognizedIndices.size();
        if (size >= length) {
            return 100.0f;
        }
        return (size * 100.0f) / length;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput
    public void close() {
        this.presenter.close();
    }
}
