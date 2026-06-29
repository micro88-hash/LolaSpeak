package com.lolaspeak.lolaspeak.modules.chatpractice.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.components.ShimmerLayout;
import com.lolaspeak.lolaspeak.databinding.ActivityChatPracticeBinding;
import com.lolaspeak.lolaspeak.databinding.ChatUserInputControlsViewBinding;
import com.lolaspeak.lolaspeak.databinding.ChatUserInputHintBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.ChatPracticeConfigurator;
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.IntonationPlayer;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ResultHintBalloon;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.TaskCompletedNotificationView;
import com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractorInput;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouterInput;
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.ForwardToSettingsCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import com.permissionx.guolindev.request.ForwardScope;
import com.skydoves.balloon.Balloon;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: ChatPracticeActivity.kt */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 õ\u00012\u00020\u00012\u00020\u0002:\u0002õ\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u000206H\u0002J\u0012\u00108\u001a\u0002022\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\u0016\u0010;\u001a\u0002022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010<\u001a\u000202H\u0003J\u0010\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020?H\u0002J\u0016\u0010@\u001a\u0002022\f\u0010A\u001a\b\u0012\u0004\u0012\u0002020BH\u0002J\u0010\u0010C\u001a\u0002022\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u000202H\u0002J\b\u0010G\u001a\u000202H\u0002J\u0018\u0010H\u001a\u0002022\u0006\u0010D\u001a\u00020E2\u0006\u0010I\u001a\u00020JH\u0002J\b\u0010K\u001a\u000202H\u0016J\u0010\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020?H\u0016J\u0018\u0010N\u001a\u0002022\u0006\u0010O\u001a\u00020E2\u0006\u0010P\u001a\u00020EH\u0016J\u0010\u0010Q\u001a\u0002022\u0006\u0010R\u001a\u000206H\u0016J&\u0010S\u001a\u0002022\u0006\u0010O\u001a\u00020E2\u0006\u0010P\u001a\u00020E2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020V0UH\u0016J \u0010W\u001a\u0002022\u0006\u0010X\u001a\u0002062\u0006\u0010Y\u001a\u0002062\u0006\u0010Z\u001a\u00020EH\u0016J\u0010\u0010[\u001a\u0002022\u0006\u0010\\\u001a\u00020EH\u0016J\u0016\u0010]\u001a\u0002022\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0UH\u0016J\u001a\u0010`\u001a\u0002022\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010VH\u0016J\u001a\u0010d\u001a\u0002022\u0006\u0010a\u001a\u00020b2\b\u0010c\u001a\u0004\u0018\u00010VH\u0002J\u0018\u0010e\u001a\u0002022\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u000206H\u0002J\u001e\u0010i\u001a\u0002022\u0006\u0010h\u001a\u0002062\f\u0010j\u001a\b\u0012\u0004\u0012\u0002060UH\u0002J\b\u0010k\u001a\u000202H\u0016J\u0010\u0010l\u001a\u0002022\u0006\u0010m\u001a\u00020?H\u0016J$\u0010n\u001a\u0002022\u0006\u0010o\u001a\u0002062\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002020pH\u0002J\u0010\u0010q\u001a\u0002022\u0006\u0010r\u001a\u00020?H\u0016J\u0010\u0010s\u001a\u0002022\u0006\u0010t\u001a\u00020EH\u0016J\b\u0010u\u001a\u000202H\u0016J\b\u0010v\u001a\u000202H\u0016J\u001e\u0010w\u001a\u0002022\u0006\u0010x\u001a\u0002062\f\u0010y\u001a\b\u0012\u0004\u0012\u00020z0UH\u0016J\b\u0010{\u001a\u000202H\u0016J\b\u0010|\u001a\u000202H\u0016J\u0010\u0010}\u001a\u0002022\u0006\u0010~\u001a\u00020?H\u0016J\b\u0010\u007f\u001a\u000202H\u0016J\u001b\u0010\u0080\u0001\u001a\u0002022\u0007\u0010\u0081\u0001\u001a\u0002062\u0007\u0010\u0082\u0001\u001a\u00020?H\u0016J\u0012\u0010\u0083\u0001\u001a\u0002022\u0007\u0010\u0084\u0001\u001a\u00020?H\u0016J\t\u0010\u0085\u0001\u001a\u000202H\u0016J\t\u0010\u0086\u0001\u001a\u000202H\u0016J\t\u0010\u0087\u0001\u001a\u000202H\u0016J5\u0010\u0088\u0001\u001a\u0002022\u0007\u0010\u0089\u0001\u001a\u00020E2\u0007\u0010\u008a\u0001\u001a\u00020E2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010E2\u0007\u0010\u008c\u0001\u001a\u00020?H\u0016¢\u0006\u0003\u0010\u008d\u0001JF\u0010\u008e\u0001\u001a\u0002022\u0007\u0010\u008f\u0001\u001a\u00020E2\u0006\u0010O\u001a\u00020E2\u0006\u0010P\u001a\u00020E2\u0007\u0010\u0090\u0001\u001a\u00020E2\u0007\u0010\u0091\u0001\u001a\u00020E2\u0007\u0010\u0092\u0001\u001a\u0002062\u0007\u0010\u0093\u0001\u001a\u00020?H\u0016J-\u0010\u0094\u0001\u001a\u0002022\u0007\u0010\u008f\u0001\u001a\u00020E2\u0007\u0010\u0095\u0001\u001a\u00020E2\u0007\u0010\u0096\u0001\u001a\u00020E2\u0007\u0010\u0097\u0001\u001a\u00020EH\u0016J\t\u0010\u0098\u0001\u001a\u000202H\u0016J\u0012\u0010\u0099\u0001\u001a\u0002022\u0007\u0010\u009a\u0001\u001a\u00020?H\u0016J\t\u0010\u009b\u0001\u001a\u000202H\u0016J\u0011\u0010\u009c\u0001\u001a\u0002022\u0006\u0010>\u001a\u00020?H\u0016JR\u0010\u009d\u0001\u001a\u0002022\u0007\u0010\u009e\u0001\u001a\u00020E2\u0007\u0010\u009f\u0001\u001a\u0002062\u0007\u0010 \u0001\u001a\u0002062\u0007\u0010¡\u0001\u001a\u0002062\u0007\u0010¢\u0001\u001a\u00020E2\u0007\u0010£\u0001\u001a\u0002062\b\u0010¤\u0001\u001a\u00030¥\u00012\u0007\u0010¦\u0001\u001a\u00020EH\u0016J\u001b\u0010§\u0001\u001a\u0002022\u0007\u0010¨\u0001\u001a\u0002062\u0007\u0010©\u0001\u001a\u000206H\u0016J\u0011\u0010ª\u0001\u001a\u0002022\u0006\u0010M\u001a\u00020?H\u0016J\t\u0010«\u0001\u001a\u000202H\u0016JN\u0010¬\u0001\u001a\u0002022\u0007\u0010\u00ad\u0001\u001a\u0002062\u0007\u0010®\u0001\u001a\u0002062\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\r\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010±\u00012\u0007\u0010²\u0001\u001a\u00020?H\u0016J\u0015\u0010³\u0001\u001a\u0002022\n\u0010\u0091\u0001\u001a\u0005\u0018\u00010±\u0001H\u0002JK\u0010´\u0001\u001a\u0002022\u0007\u0010µ\u0001\u001a\u0002062\u0007\u0010\u0096\u0001\u001a\u00020?2\u0007\u0010\u00ad\u0001\u001a\u0002062\u0007\u0010®\u0001\u001a\u0002062\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\r\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020z0UH\u0016J9\u0010¶\u0001\u001a\u0002022\u0007\u0010\u00ad\u0001\u001a\u0002062\u0007\u0010®\u0001\u001a\u0002062\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\r\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020z0UH\u0002J$\u0010·\u0001\u001a\u0002022\u0007\u0010\u0097\u0001\u001a\u00020?2\u0007\u0010\u0096\u0001\u001a\u00020?2\u0007\u0010µ\u0001\u001a\u000206H\u0002J!\u0010¸\u0001\u001a\u0002022\u0007\u0010®\u0001\u001a\u0002062\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0UH\u0002J\u0012\u0010¹\u0001\u001a\u0002022\u0007\u0010µ\u0001\u001a\u000206H\u0002Ja\u0010º\u0001\u001a\u0002022\u0007\u0010»\u0001\u001a\u00020!2\b\u0010¼\u0001\u001a\u00030½\u00012\t\b\u0001\u0010¾\u0001\u001a\u00020E2\u0006\u0010h\u001a\u0002062\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\u0007\u0010¿\u0001\u001a\u00020?2\u0007\u0010À\u0001\u001a\u00020?2\u000f\b\u0002\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u0002020BH\u0002J9\u0010Â\u0001\u001a\u0002022\u0007\u0010\u00ad\u0001\u001a\u0002062\u0007\u0010®\u0001\u001a\u0002062\r\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020z0U2\r\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020z0UH\u0016J\t\u0010Ã\u0001\u001a\u000202H\u0016J\u0012\u0010Ä\u0001\u001a\u0002022\u0007\u0010Å\u0001\u001a\u00020?H\u0016J\u0012\u0010Æ\u0001\u001a\u0002022\u0007\u0010Å\u0001\u001a\u00020?H\u0016J\u0013\u0010Ç\u0001\u001a\u0002022\b\u0010È\u0001\u001a\u00030É\u0001H\u0016J\t\u0010Ê\u0001\u001a\u000202H\u0016J\t\u0010Ë\u0001\u001a\u000202H\u0016J\u001a\u0010Ì\u0001\u001a\u0002022\u0006\u0010M\u001a\u00020?2\u0007\u0010Í\u0001\u001a\u000206H\u0016J\u0011\u0010Î\u0001\u001a\u0002022\u0006\u0010M\u001a\u00020?H\u0016J\u0011\u0010Ï\u0001\u001a\u0002022\u0006\u0010D\u001a\u00020EH\u0016J\u0012\u0010Ð\u0001\u001a\u0002022\u0007\u0010Ñ\u0001\u001a\u00020?H\u0016J\t\u0010Ò\u0001\u001a\u000202H\u0016J\t\u0010Ó\u0001\u001a\u000202H\u0016J\u0011\u0010Ô\u0001\u001a\u0002022\u0006\u0010M\u001a\u00020?H\u0016J\t\u0010Õ\u0001\u001a\u000202H\u0016J\u0013\u0010Ö\u0001\u001a\u0002022\b\u0010×\u0001\u001a\u00030Ø\u0001H\u0016J\u0011\u0010Ù\u0001\u001a\u0002022\u0006\u0010h\u001a\u000206H\u0016J\t\u0010Ú\u0001\u001a\u000202H\u0016J\t\u0010Û\u0001\u001a\u000202H\u0016J\t\u0010Ü\u0001\u001a\u000202H\u0016J\u001a\u0010Ý\u0001\u001a\u0002022\u0006\u0010M\u001a\u00020?2\u0007\u0010Þ\u0001\u001a\u000206H\u0017J#\u0010ß\u0001\u001a\u0002022\b\u0010à\u0001\u001a\u00030½\u00012\u0006\u0010M\u001a\u00020?2\u0006\u0010m\u001a\u00020?H\u0002J\t\u0010á\u0001\u001a\u000202H\u0016J\u0017\u0010â\u0001\u001a\u0002022\f\u0010j\u001a\b\u0012\u0004\u0012\u0002060UH\u0016J\t\u0010ã\u0001\u001a\u000202H\u0016J\t\u0010ä\u0001\u001a\u000202H\u0014J\t\u0010å\u0001\u001a\u000202H\u0016J$\u0010æ\u0001\u001a\u0002022\u0007\u0010\u008a\u0001\u001a\u00020E2\u0007\u0010¡\u0001\u001a\u0002062\u0007\u0010ç\u0001\u001a\u00020?H\u0016J\u0012\u0010è\u0001\u001a\u0002022\u0007\u00103\u001a\u00030é\u0001H\u0016J\u0011\u0010ê\u0001\u001a\u0002022\u0006\u00103\u001a\u00020?H\u0016J\u0011\u0010ë\u0001\u001a\u0002022\u0006\u0010>\u001a\u00020?H\u0016J\u001b\u0010ì\u0001\u001a\u0002022\u0007\u0010í\u0001\u001a\u00020E2\u0007\u0010î\u0001\u001a\u00020?H\u0016J\u0013\u0010ï\u0001\u001a\u0002022\b\u0010ð\u0001\u001a\u00030ñ\u0001H\u0016J\u0012\u0010ò\u0001\u001a\u0002022\u0007\u0010ó\u0001\u001a\u00020EH\u0016J\t\u0010ô\u0001\u001a\u000202H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b'\u0010#R\u001c\u0010)\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010-\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010.\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00100\u001a\u0010\u0012\f\u0012\n ,*\u0004\u0018\u00010+0+0*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006ö\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/activity/ChatPracticeActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/interactor/ChatPracticeInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/router/ChatPracticeRouterInput;", "chatMessageAdapter", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/adapters/ChatMessageAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityChatPracticeBinding;", "congratulateSound", "Landroid/media/MediaPlayer;", "chatPartnerTextToSpeech", "Landroid/speech/tts/TextToSpeech;", "chatPartnerAudioPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "hintsTextToSpeech", "recordingProgressAnimator", "Landroid/animation/ValueAnimator;", "hintExpandAnimator", "Landroid/animation/Animator;", "freeSpeakingErrorAnswerBackground", "Landroid/graphics/drawable/Drawable;", "freeSpeakingTaskContainerNormal", "readingChatTaskContainerNormal", "meaningResultNormalBackground", "meaningResultSelectedBackground", "grammarResultNormalBackground", "grammarResultSelectedBackground", "resultMeaningBalloon", "Lcom/skydoves/balloon/Balloon;", "getResultMeaningBalloon", "()Lcom/skydoves/balloon/Balloon;", "resultMeaningBalloon$delegate", "Lkotlin/Lazy;", "resultGrammarBalloon", "getResultGrammarBalloon", "resultGrammarBalloon$delegate", "wordsCollectionSelectorLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "readingChatRewardResultLauncher", "freeSpeakingRewardResultLauncher", "guidedSpeakingRewardResultLauncher", "languagesLauncher", "processRewardActivityResult", "", "result", "Landroidx/activity/result/ActivityResult;", "tryAgainExtra", "", "tryGuidedExtra", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setShowAudioOnlyButtonState", "enabled", "", "checkAndRestoreBottomPanel", "block", "Lkotlin/Function0;", "onMessageVideoClicked", "itemIndex", "", "onVideoPlay", "onVideoPause", "onAnimationCompleted", "state", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/MessageViewState;", "displayTextToSpeechInitialization", "displayLoaderState", "visible", "displayFreeSpeakingHeader", "totalTasks", "completedTasks", "displayFreeSpeakingVoice", "voiceName", "displayTasksUpdate", "newCompletedTasks", "", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingTask;", "displayNormalHeader", "partnerName", "title", "totalPhrasesCount", "displayProgressUpdate", "value", "displayMessages", "messages", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessageItem;", "bindUserInputControlsView", "nextPhrase", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/NextPhraseItem;", "currentTask", "showUserInputHint", "bindUserInputTextView", "textView", "Landroid/widget/TextView;", "text", "bindUserPronunciationView", "targetSymbols", "displayUserInputControlsView", "displayBottomPanelsHidden", "withAnimation", "checkPermission", "permission", "Lkotlin/Function1;", "displayUserIsSpeaking", "isSpeaking", "displayUserSpeechAmplitude", "amplitude", "displayRecordingFinished", "displayRecognitionError", "displayRecognitionPhrase", "textSource", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "showUserAnswerInProgressOverlay", "hideUserAnswerInProgressOverlay", "displayPartnerIsTyping", "withName", "displayFinishView", "displayUserAudioPreview", "filepath", "showAudioButton", "displayReplayUserAudioButtonState", "isPlaying", "displayStartOverView", "displayContinueChat", "displayTryAgainView", "displayReadingChatRewardScreen", "quality", "chatId", "challengeId", "showGuidedSpeakingButton", "(IILjava/lang/Integer;Z)V", "displayFreeSpeakingRewardScreen", "score", "wordsSpoken", "nativeness", "level", "available", "displayGuidedSpeakingRewardScreen", "phrasesCount", "correctMeaning", "correctGrammar", "displayCongratulation", "displayNativeAudioAnimationPlay", "slowMode", "displayNativeAudioAnimationStop", "displayPhraseButtonsState", "displayFavoritesScreen", "phraseId", "phraseText", "translation", "chatDifficulty", "topicId", "speakerName", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayIntonationResult", "audioSource", "imageSource", "displayUserIntonationPlayer", "displayEmptyIntonationPlayers", "displayFreeSpeakingResult", "recognizedText", "correctedText", "improvedIndices", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/services/grammar/model/GrammarResult$Nativeness;", "goalCompleted", "displayPhraseLevelResult", "displayGuidedSpeakingResult", "targetText", "displayGrammarResult", "displayMeaningResult", "showGrammarResultHint", "showMeaningResultHint", "showResultHint", "resultBalloon", "anchor", "Landroid/view/View;", "titleRes", "playButtonVisible", "grammarButtonVisible", "onDismiss", "displayGrammarSuggestions", "displayEmptyFreeSpeakingResult", "displayEmptyGuidedSpeakingResult", "translationsEnabled", "updateGuidedSpeakingHintsAndButtons", "displayRecordingProgressStart", "duration", "", "displayRecordingProgressStop", "displayTextLengthLimitWarning", "displayFreeSpeakingHint", "hintText", "displayFreeSpeakingHintSkeleton", "displayFreeSpeakingTranslationReady", "displayShowAudioOnlyButton", "showAudioOnly", "displayItemsShowAudioOnlyState", "displayFreeSpeakingTooltips", "displayTryAgainTooltip", "displayTtsCompleted", "displayRemoteTextToSpeech", "ttsFile", "Ljava/io/File;", "displayLocalTextToSpeech", "displayTextToSpeechStop", "displayWordsCollectionSelector", "displayLanguagesScreen", "displayRecognitionModel", "type", "updateBottomPanelViewVisibility", "view", "displayCleanText", "displayCleanTranscription", "close", "onDestroy", "displayStopPlayingAllRecordings", "displayIssueReportModal", "isFreeSpeaking", "displayTranscriptionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "displayLinkingResult", "displayMessagesEnabledState", "displayWatchVideo", "watchVideoId", "showFavorites", "displayCurrentPlaybackSpeed", "speed", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/ChatMessagePlaybackSpeed;", "displayStopPlayingAllRecordingsExcluding", "excludingIndex", "displayStopIntonationAudio", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChatPracticeActivity extends LocalizedActivity implements ChatPracticeActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String CHALLENGE_ID_EXTRA = "CHALLENGE_ID_EXTRA";
    public static final String CHAT_DIFFICULTY_EXTRA = "CHAT_DIFFICULTY_EXTRA";
    public static final String CHAT_ID_EXTRA = "CHAT_ID_EXTRA";
    public static final String IS_FREE_SPEAKING_EXTRA = "IS_FREE_SPEAKING_EXTRA";
    public static final String IS_USER_GENERATED_EXTRA = "IS_USER_GENERATED_EXTRA";
    private ActivityChatPracticeBinding binding;
    private ChatMessageAdapter chatMessageAdapter;
    private ExoPlayer chatPartnerAudioPlayer;
    private TextToSpeech chatPartnerTextToSpeech;
    private MediaPlayer congratulateSound;
    private Drawable freeSpeakingErrorAnswerBackground;
    private final ActivityResultLauncher<Intent> freeSpeakingRewardResultLauncher;
    private Drawable freeSpeakingTaskContainerNormal;
    private Drawable grammarResultNormalBackground;
    private Drawable grammarResultSelectedBackground;
    private final ActivityResultLauncher<Intent> guidedSpeakingRewardResultLauncher;
    private Animator hintExpandAnimator;
    private TextToSpeech hintsTextToSpeech;
    private ChatPracticeInteractorInput interactor;
    private final ActivityResultLauncher<Intent> languagesLauncher;
    private Drawable meaningResultNormalBackground;
    private Drawable meaningResultSelectedBackground;
    private final ActivityResultLauncher<Intent> readingChatRewardResultLauncher;
    private Drawable readingChatTaskContainerNormal;
    private ValueAnimator recordingProgressAnimator;
    private ChatPracticeRouterInput router;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;

    /* renamed from: resultMeaningBalloon$delegate, reason: from kotlin metadata */
    private final Lazy resultMeaningBalloon = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda61
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Balloon resultMeaningBalloon_delegate$lambda$0;
            resultMeaningBalloon_delegate$lambda$0 = ChatPracticeActivity.resultMeaningBalloon_delegate$lambda$0(ChatPracticeActivity.this);
            return resultMeaningBalloon_delegate$lambda$0;
        }
    });

    /* renamed from: resultGrammarBalloon$delegate, reason: from kotlin metadata */
    private final Lazy resultGrammarBalloon = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda62
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Balloon resultGrammarBalloon_delegate$lambda$0;
            resultGrammarBalloon_delegate$lambda$0 = ChatPracticeActivity.resultGrammarBalloon_delegate$lambda$0(ChatPracticeActivity.this);
            return resultGrammarBalloon_delegate$lambda$0;
        }
    });

    /* compiled from: ChatPracticeActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatPhraseContentType.values().length];
            try {
                iArr[ChatPhraseContentType.SPEECH_RECOGNITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatPhraseContentType.PRONUNCIATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatPhraseContentType.LINKING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatPhraseContentType.INTONATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatPhraseContentType.FREE_SPEAKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ChatPracticeActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda63
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChatPracticeActivity.wordsCollectionSelectorLauncher$lambda$0(ChatPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda64
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChatPracticeActivity.readingChatRewardResultLauncher$lambda$0(ChatPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.readingChatRewardResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda65
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChatPracticeActivity.freeSpeakingRewardResultLauncher$lambda$0(ChatPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.freeSpeakingRewardResultLauncher = registerForActivityResult3;
        ActivityResultLauncher<Intent> registerForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda67
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChatPracticeActivity.guidedSpeakingRewardResultLauncher$lambda$0(ChatPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)");
        this.guidedSpeakingRewardResultLauncher = registerForActivityResult4;
        ActivityResultLauncher<Intent> registerForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda68
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ChatPracticeActivity.languagesLauncher$lambda$0(ChatPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult5, "registerForActivityResult(...)");
        this.languagesLauncher = registerForActivityResult5;
    }

    private final Balloon getResultMeaningBalloon() {
        return (Balloon) this.resultMeaningBalloon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Balloon resultMeaningBalloon_delegate$lambda$0(ChatPracticeActivity chatPracticeActivity) {
        return ResultHintBalloon.INSTANCE.create(chatPracticeActivity, chatPracticeActivity);
    }

    private final Balloon getResultGrammarBalloon() {
        return (Balloon) this.resultGrammarBalloon.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Balloon resultGrammarBalloon_delegate$lambda$0(ChatPracticeActivity chatPracticeActivity) {
        return ResultHintBalloon.INSTANCE.create(chatPracticeActivity, chatPracticeActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        ChatPracticeInteractorInput chatPracticeInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            ChatPracticeInteractorInput chatPracticeInteractorInput2 = chatPracticeActivity.interactor;
            if (chatPracticeInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                chatPracticeInteractorInput = chatPracticeInteractorInput2;
            }
            chatPracticeInteractorInput.requestFavoritesAdd(wordsCollectionKind, intExtra);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readingChatRewardResultLauncher$lambda$0(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNull(activityResult);
        chatPracticeActivity.processRewardActivityResult(activityResult, "TRY_AGAIN_EXTRA", ReadingChatRewardActivity.TRY_GUIDED_EXTRA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freeSpeakingRewardResultLauncher$lambda$0(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNull(activityResult);
        processRewardActivityResult$default(chatPracticeActivity, activityResult, "TRY_AGAIN_EXTRA", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void guidedSpeakingRewardResultLauncher$lambda$0(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNull(activityResult);
        processRewardActivityResult$default(chatPracticeActivity, activityResult, "TRY_AGAIN_EXTRA", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void languagesLauncher$lambda$0(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.initialize();
    }

    static /* synthetic */ void processRewardActivityResult$default(ChatPracticeActivity chatPracticeActivity, ActivityResult activityResult, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        chatPracticeActivity.processRewardActivityResult(activityResult, str, str2);
    }

    private final void processRewardActivityResult(ActivityResult result, String tryAgainExtra, String tryGuidedExtra) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = null;
        if (result.getResultCode() == -1 && result.getData() != null) {
            Intent data = result.getData();
            Intrinsics.checkNotNull(data);
            boolean z = false;
            boolean booleanExtra = data.getBooleanExtra(tryAgainExtra, false);
            if (tryGuidedExtra.length() > 0) {
                Intent data2 = result.getData();
                Intrinsics.checkNotNull(data2);
                z = data2.getBooleanExtra(tryGuidedExtra, false);
            }
            if (booleanExtra) {
                ChatPracticeInteractorInput chatPracticeInteractorInput2 = this.interactor;
                if (chatPracticeInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    chatPracticeInteractorInput = chatPracticeInteractorInput2;
                }
                chatPracticeInteractorInput.startOverFromReward();
                return;
            }
            if (z) {
                ChatPracticeInteractorInput chatPracticeInteractorInput3 = this.interactor;
                if (chatPracticeInteractorInput3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    chatPracticeInteractorInput = chatPracticeInteractorInput3;
                }
                chatPracticeInteractorInput.startGuidedSpeakingFromReward();
                return;
            }
            ChatPracticeInteractorInput chatPracticeInteractorInput4 = this.interactor;
            if (chatPracticeInteractorInput4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                chatPracticeInteractorInput = chatPracticeInteractorInput4;
            }
            chatPracticeInteractorInput.close();
            return;
        }
        ChatPracticeInteractorInput chatPracticeInteractorInput5 = this.interactor;
        if (chatPracticeInteractorInput5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput = chatPracticeInteractorInput5;
        }
        chatPracticeInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityChatPracticeBinding inflate = ActivityChatPracticeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ChatPracticeInteractorInput chatPracticeInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        getWindow().addFlags(128);
        ChatPracticeConfigurator.INSTANCE.configure(this);
        configureView();
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = this.interactor;
        if (chatPracticeInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput = chatPracticeInteractorInput2;
        }
        chatPracticeInteractorInput.checkSecondLanguage();
    }

    public final void configure(ChatPracticeInteractorInput interactor, ChatPracticeRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ChatPracticeActivity chatPracticeActivity = this;
        this.freeSpeakingErrorAnswerBackground = BackgroundFactory.chatFreeSpeakingErrorAnswer$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null);
        this.freeSpeakingTaskContainerNormal = BackgroundFactory.chatTaskContainerNormal$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null);
        this.readingChatTaskContainerNormal = BackgroundFactory.chatTaskContainerNormal$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null);
        this.meaningResultNormalBackground = BackgroundFactory.INSTANCE.secondaryButton(chatPracticeActivity, 16.0f, 1.0f);
        this.meaningResultSelectedBackground = BackgroundFactory.INSTANCE.greenButton(chatPracticeActivity, 16.0f, 1.0f);
        this.grammarResultNormalBackground = BackgroundFactory.INSTANCE.secondaryButton(chatPracticeActivity, 16.0f, 1.0f);
        this.grammarResultSelectedBackground = BackgroundFactory.INSTANCE.greenButton(chatPracticeActivity, 16.0f, 1.0f);
        this.hintsTextToSpeech = new TextToSpeech(chatPracticeActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda72
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                ChatPracticeActivity.configureView$lambda$0(ChatPracticeActivity.this, i);
            }
        }, "com.google.android.tts");
        this.chatMessageAdapter = new ChatMessageAdapter(chatPracticeActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = ChatPracticeActivity.configureView$lambda$1(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = ChatPracticeActivity.configureView$lambda$2(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$2;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$3;
                configureView$lambda$3 = ChatPracticeActivity.configureView$lambda$3(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$3;
            }
        }, new ChatPracticeActivity$configureView$2(this), new ChatPracticeActivity$configureView$3(this), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$4;
                configureView$lambda$4 = ChatPracticeActivity.configureView$lambda$4(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$4;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$5;
                configureView$lambda$5 = ChatPracticeActivity.configureView$lambda$5(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$5;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$6;
                configureView$lambda$6 = ChatPracticeActivity.configureView$lambda$6(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$6;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$7;
                configureView$lambda$7 = ChatPracticeActivity.configureView$lambda$7(ChatPracticeActivity.this);
                return configureView$lambda$7;
            }
        }, new ChatPracticeActivity$configureView$4(this), new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$8;
                configureView$lambda$8 = ChatPracticeActivity.configureView$lambda$8(ChatPracticeActivity.this, ((Integer) obj).intValue());
                return configureView$lambda$8;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$9;
                configureView$lambda$9 = ChatPracticeActivity.configureView$lambda$9(ChatPracticeActivity.this, (ChatMessagePlaybackSpeed) obj);
                return configureView$lambda$9;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$10;
                configureView$lambda$10 = ChatPracticeActivity.configureView$lambda$10(ChatPracticeActivity.this, (String) obj);
                return configureView$lambda$10;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$11;
                configureView$lambda$11 = ChatPracticeActivity.configureView$lambda$11(ChatPracticeActivity.this);
                return configureView$lambda$11;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$12;
                configureView$lambda$12 = ChatPracticeActivity.configureView$lambda$12(ChatPracticeActivity.this);
                return configureView$lambda$12;
            }
        });
        final ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ChatMessageAdapter chatMessageAdapter = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityChatPracticeBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$13$0;
                configureView$lambda$13$0 = ChatPracticeActivity.configureView$lambda$13$0(ActivityChatPracticeBinding.this, this, view, windowInsetsCompat);
                return configureView$lambda$13$0;
            }
        });
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null);
        activityChatPracticeBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        activityChatPracticeBinding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        activityChatPracticeBinding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityChatPracticeBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$1(ChatPracticeActivity.this, view);
            }
        });
        activityChatPracticeBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$2(ChatPracticeActivity.this, view);
            }
        });
        RecyclerView recyclerView = activityChatPracticeBinding.chatRecyclerView;
        ChatMessageAdapter chatMessageAdapter2 = this.chatMessageAdapter;
        if (chatMessageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
        } else {
            chatMessageAdapter = chatMessageAdapter2;
        }
        recyclerView.setAdapter(chatMessageAdapter);
        RecyclerView recyclerView2 = activityChatPracticeBinding.chatRecyclerView;
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(300L);
        recyclerView2.setItemAnimator(defaultItemAnimator);
        activityChatPracticeBinding.chatRecyclerView.setLayoutManager(new LinearLayoutManager() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$configureView$17$5
            {
                super(ChatPracticeActivity.this, 1, true);
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager
            protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
                int height = ContextExtKt.getFullScreenSize(ChatPracticeActivity.this).getHeight() / 2;
                extraLayoutSpace[0] = height;
                extraLayoutSpace[1] = height;
            }
        });
        activityChatPracticeBinding.partnerIsMessagingView.setBackground(BackgroundFactory.INSTANCE.chatInfoItem(chatPracticeActivity));
        activityChatPracticeBinding.partnerIsMessagingAnimation.setAnimation("Messaging.json");
        activityChatPracticeBinding.partnerIsMessagingAnimation.setRepeatMode(1);
        activityChatPracticeBinding.partnerIsMessagingAnimation.setRepeatCount(-1);
        activityChatPracticeBinding.partnerIsMessagingAnimation.playAnimation();
        activityChatPracticeBinding.continueView.setBackground(BackgroundFactory.INSTANCE.chatBottomPanel(chatPracticeActivity));
        activityChatPracticeBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null));
        activityChatPracticeBinding.startOverButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null));
        activityChatPracticeBinding.startOverButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$4(ChatPracticeActivity.this, view);
            }
        });
        final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.userInputControlsContainer.setBackground(BackgroundFactory.INSTANCE.chatBottomPanel(chatPracticeActivity));
        chatUserInputControlsViewBinding.meaningResultButton.setBackground(this.meaningResultNormalBackground);
        chatUserInputControlsViewBinding.grammarResultButton.setBackground(this.grammarResultNormalBackground);
        chatUserInputControlsViewBinding.playAudioButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$0(ChatPracticeActivity.this, view);
            }
        });
        chatUserInputControlsViewBinding.playSlowAudioButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$1(ChatPracticeActivity.this, view);
            }
        });
        chatUserInputControlsViewBinding.translateButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$13$5$2;
                configureView$lambda$13$5$2 = ChatPracticeActivity.configureView$lambda$13$5$2(ChatUserInputControlsViewBinding.this, this, view, motionEvent);
                return configureView$lambda$13$5$2;
            }
        });
        chatUserInputControlsViewBinding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$3(ChatPracticeActivity.this, view);
            }
        });
        chatUserInputControlsViewBinding.sampleIntonationPlayer.onAudioPlay(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$4;
                configureView$lambda$13$5$4 = ChatPracticeActivity.configureView$lambda$13$5$4(ChatUserInputControlsViewBinding.this, this);
                return configureView$lambda$13$5$4;
            }
        });
        chatUserInputControlsViewBinding.userIntonationPlayer.onAudioPlay(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$5;
                configureView$lambda$13$5$5 = ChatPracticeActivity.configureView$lambda$13$5$5(ChatUserInputControlsViewBinding.this, this);
                return configureView$lambda$13$5$5;
            }
        });
        ChatAnswerComponent chatAnswerComponent = chatUserInputControlsViewBinding.chatAnswerComponent;
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = chatUserInputControlsViewBinding.scalingAmplitudeCirclesView;
        Intrinsics.checkNotNullExpressionValue(scalingAmplitudeCirclesView, "scalingAmplitudeCirclesView");
        chatAnswerComponent.setAmplitudeVisualizerView(scalingAmplitudeCirclesView);
        chatUserInputControlsViewBinding.chatAnswerComponent.onStart(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$6;
                configureView$lambda$13$5$6 = ChatPracticeActivity.configureView$lambda$13$5$6(ChatPracticeActivity.this);
                return configureView$lambda$13$5$6;
            }
        });
        chatUserInputControlsViewBinding.chatAnswerComponent.onEnd(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$7;
                configureView$lambda$13$5$7 = ChatPracticeActivity.configureView$lambda$13$5$7(ChatPracticeActivity.this);
                return configureView$lambda$13$5$7;
            }
        });
        chatUserInputControlsViewBinding.chatAnswerComponent.onSend(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$8;
                configureView$lambda$13$5$8 = ChatPracticeActivity.configureView$lambda$13$5$8(ChatPracticeActivity.this);
                return configureView$lambda$13$5$8;
            }
        });
        chatUserInputControlsViewBinding.chatAnswerComponent.onCancel(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$13$5$9;
                configureView$lambda$13$5$9 = ChatPracticeActivity.configureView$lambda$13$5$9(ChatPracticeActivity.this);
                return configureView$lambda$13$5$9;
            }
        });
        chatUserInputControlsViewBinding.replayUserAudioButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$10(ChatPracticeActivity.this, view);
            }
        });
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$13$5$11;
                configureView$lambda$13$5$11 = ChatPracticeActivity.configureView$lambda$13$5$11(ChatUserInputControlsViewBinding.this, view, motionEvent);
                return configureView$lambda$13$5$11;
            }
        });
        chatUserInputControlsViewBinding.userInputHint.userInputHintButton.setBackground(BackgroundFactory.chatHintButton$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null));
        chatUserInputControlsViewBinding.userInputHint.userInputHintButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$12(ChatPracticeActivity.this, view);
            }
        });
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().setTranslationX((ContextExtKt.getFullScreenSize(chatPracticeActivity).getWidth() / 2.0f) * ResourcesExtKt.getLayoutDirectionSign(r5));
        chatUserInputControlsViewBinding.freeSpeakingGrammarButton.setBackground(BackgroundFactory.greenButton$default(BackgroundFactory.INSTANCE, chatPracticeActivity, 0.0f, 0.0f, 6, null));
        chatUserInputControlsViewBinding.freeSpeakingGrammarButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$5$13(ChatPracticeActivity.this, view);
            }
        });
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityChatPracticeBinding.fire);
        activityChatPracticeBinding.showAudioOnlyButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.configureView$lambda$13$6(ChatPracticeActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(ChatPracticeActivity chatPracticeActivity, int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = chatPracticeActivity.hintsTextToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestStopPlayingAllRecordingsExcluding(i);
        chatPracticeActivity.onMessageVideoClicked(i);
        chatPracticeActivity.setShowAudioOnlyButtonState(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$3(ChatPracticeActivity chatPracticeActivity, int i) {
        chatPracticeActivity.onVideoPause();
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.notifyMessagePlaybackCompleted();
        chatPracticeActivity.setShowAudioOnlyButtonState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(final ChatPracticeActivity chatPracticeActivity, final int i) {
        chatPracticeActivity.setShowAudioOnlyButtonState(true);
        chatPracticeActivity.checkAndRestoreBottomPanel(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1$0;
                configureView$lambda$1$0 = ChatPracticeActivity.configureView$lambda$1$0(ChatPracticeActivity.this, i);
                return configureView$lambda$1$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$0(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = null;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.stopNativeAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput3 = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput3 = null;
        }
        chatPracticeInteractorInput3.requestStopIntonationAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput4 = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput2 = chatPracticeInteractorInput4;
        }
        chatPracticeInteractorInput2.requestStopPlayingAllRecordingsExcluding(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$4(final ChatPracticeActivity chatPracticeActivity, final int i) {
        chatPracticeActivity.setShowAudioOnlyButtonState(true);
        chatPracticeActivity.checkAndRestoreBottomPanel(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda54
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$4$0;
                configureView$lambda$4$0 = ChatPracticeActivity.configureView$lambda$4$0(ChatPracticeActivity.this, i);
                return configureView$lambda$4$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$4$0(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onChatMessageFavoritesClicked(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$5(final ChatPracticeActivity chatPracticeActivity, final int i) {
        chatPracticeActivity.setShowAudioOnlyButtonState(true);
        chatPracticeActivity.checkAndRestoreBottomPanel(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$5$0;
                configureView$lambda$5$0 = ChatPracticeActivity.configureView$lambda$5$0(ChatPracticeActivity.this, i);
                return configureView$lambda$5$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$5$0(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onChatMessageGrammarClicked(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$6(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onTranslationRequested(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$7(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.checkAutoplayItem();
        chatPracticeActivity.setShowAudioOnlyButtonState(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$8(ChatPracticeActivity chatPracticeActivity, int i) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.openWatchVideo(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$9(ChatPracticeActivity chatPracticeActivity, ChatMessagePlaybackSpeed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.saveMessagePlaybackSpeed(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$10(ChatPracticeActivity chatPracticeActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestTextToSpeechPlay(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$11(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestTextToSpeechStop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$12(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.checkFreeSpeakingTooltips();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$13$0(ActivityChatPracticeBinding activityChatPracticeBinding, ChatPracticeActivity chatPracticeActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ConstraintLayout headerView = activityChatPracticeBinding.headerView;
        Intrinsics.checkNotNullExpressionValue(headerView, "headerView");
        ConstraintLayout constraintLayout = headerView;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        ConstraintLayout continueView = activityChatPracticeBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        ConstraintLayout constraintLayout2 = continueView;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), insets2.bottom);
        ConstraintLayout userInputControlsContainer = activityChatPracticeBinding.userInputControlsView.userInputControlsContainer;
        Intrinsics.checkNotNullExpressionValue(userInputControlsContainer, "userInputControlsContainer");
        ConstraintLayout constraintLayout3 = userInputControlsContainer;
        constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), constraintLayout3.getPaddingTop(), constraintLayout3.getPaddingRight(), insets2.bottom);
        LinearLayout partnerIsMessagingView = activityChatPracticeBinding.partnerIsMessagingView;
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView");
        LinearLayout linearLayout = partnerIsMessagingView;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = insets2.bottom + UIHelper.dip2px(chatPracticeActivity, 24.0f);
            linearLayout.setLayoutParams(marginLayoutParams);
            Space bottomPanelViewSpacer = activityChatPracticeBinding.bottomPanelViewSpacer;
            Intrinsics.checkNotNullExpressionValue(bottomPanelViewSpacer, "bottomPanelViewSpacer");
            Space space = bottomPanelViewSpacer;
            ViewGroup.LayoutParams layoutParams2 = space.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = insets2.bottom;
                space.setLayoutParams(layoutParams2);
                return insets;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$1(ChatPracticeActivity chatPracticeActivity, View view) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.closeClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$2(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$4(ChatPracticeActivity chatPracticeActivity, View view) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.startOverClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$0(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.toggleNativeAudio(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$1(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.toggleNativeAudio(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$13$5$2(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, ChatPracticeActivity chatPracticeActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            chatUserInputControlsViewBinding.userTextView.setVisibility(8);
            chatUserInputControlsViewBinding.userTranslationView.setVisibility(0);
            ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
            if (chatPracticeInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                chatPracticeInteractorInput = null;
            }
            chatPracticeInteractorInput.onNextPhraseTranslationClicked();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            chatUserInputControlsViewBinding.userTextView.setVisibility(0);
            chatUserInputControlsViewBinding.userTranslationView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$3(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onUserAnswerFavoritesClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$4(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, ChatPracticeActivity chatPracticeActivity) {
        IntonationPlayer sampleIntonationPlayer = chatUserInputControlsViewBinding.sampleIntonationPlayer;
        Intrinsics.checkNotNullExpressionValue(sampleIntonationPlayer, "sampleIntonationPlayer");
        ViewExtKt.performHapticFeedback(sampleIntonationPlayer);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = null;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestStopIntonationAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput3 = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput2 = chatPracticeInteractorInput3;
        }
        chatPracticeInteractorInput2.requestStopPlayingAllRecordings();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$5(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, ChatPracticeActivity chatPracticeActivity) {
        IntonationPlayer userIntonationPlayer = chatUserInputControlsViewBinding.userIntonationPlayer;
        Intrinsics.checkNotNullExpressionValue(userIntonationPlayer, "userIntonationPlayer");
        ViewExtKt.performHapticFeedback(userIntonationPlayer);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = null;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestStopIntonationAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput3 = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput2 = chatPracticeInteractorInput3;
        }
        chatPracticeInteractorInput2.requestStopPlayingAllRecordings();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$6(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.startUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$7(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.finishUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$8(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.sendUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$13$5$9(ChatPracticeActivity chatPracticeActivity) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.cancelUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$10(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.toggleUserAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$13$5$11(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(8);
            chatUserInputControlsViewBinding.guidedSpeakingTargetTextView.setVisibility(0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(0);
            chatUserInputControlsViewBinding.guidedSpeakingTargetTextView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$12(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onFreeSpeakingHintClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$5$13(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onUserAnswerGrammarClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$13$6(ChatPracticeActivity chatPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestShowAudioOnlyChange();
    }

    private final void setShowAudioOnlyButtonState(boolean enabled) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.showAudioOnlyButton.setAlpha(enabled ? 1.0f : 0.5f);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding2.showAudioOnlyButton.setEnabled(enabled);
    }

    private final void checkAndRestoreBottomPanel(Function0<Unit> block) {
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        ActivityChatPracticeBinding activityChatPracticeBinding = null;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        boolean hasMaximizedVideos = chatMessageAdapter.getHasMaximizedVideos();
        block.invoke();
        if (hasMaximizedVideos) {
            ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
            if (activityChatPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityChatPracticeBinding = activityChatPracticeBinding2;
            }
            activityChatPracticeBinding.chatRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda40
                @Override // java.lang.Runnable
                public final void run() {
                    ChatPracticeActivity.checkAndRestoreBottomPanel$lambda$0(ChatPracticeActivity.this);
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndRestoreBottomPanel$lambda$0(ChatPracticeActivity chatPracticeActivity) {
        chatPracticeActivity.onVideoPause();
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = null;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestBottomPanelsHidden(false);
        ChatPracticeInteractorInput chatPracticeInteractorInput3 = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput2 = chatPracticeInteractorInput3;
        }
        chatPracticeInteractorInput2.notifyMessagePlaybackCompleted();
    }

    private final void onMessageVideoClicked(int itemIndex) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = this.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onMessageVideoPlay(itemIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoPlay() {
        ChatPracticeInteractorInput chatPracticeInteractorInput = this.interactor;
        ChatPracticeInteractorInput chatPracticeInteractorInput2 = null;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.stopNativeAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput3 = this.interactor;
        if (chatPracticeInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput3 = null;
        }
        chatPracticeInteractorInput3.requestStopIntonationAudio();
        ChatPracticeInteractorInput chatPracticeInteractorInput4 = this.interactor;
        if (chatPracticeInteractorInput4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            chatPracticeInteractorInput2 = chatPracticeInteractorInput4;
        }
        chatPracticeInteractorInput2.requestPhraseButtonsState(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onVideoPause() {
        ChatPracticeInteractorInput chatPracticeInteractorInput = this.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestPhraseButtonsState(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAnimationCompleted(int itemIndex, MessageViewState state) {
        if (state == MessageViewState.LARGE_VIDEO_PLAYER) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            activityChatPracticeBinding.chatRecyclerView.smoothScrollToPosition(itemIndex);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTextToSpeechInitialization() {
        ChatPracticeActivity chatPracticeActivity = this;
        TextToSpeech textToSpeech = new TextToSpeech(chatPracticeActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda38
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                ChatPracticeActivity.displayTextToSpeechInitialization$lambda$0(ChatPracticeActivity.this, i);
            }
        }, "com.google.android.tts");
        this.chatPartnerTextToSpeech = textToSpeech;
        Intrinsics.checkNotNull(textToSpeech);
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayTextToSpeechInitialization$2
            @Override // android.speech.tts.UtteranceProgressListener
            public void onStart(String utteranceId) {
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onDone(String utteranceId) {
                ChatPracticeInteractorInput chatPracticeInteractorInput;
                chatPracticeInteractorInput = ChatPracticeActivity.this.interactor;
                if (chatPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    chatPracticeInteractorInput = null;
                }
                chatPracticeInteractorInput.requestTtsCompleted();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            @Deprecated(message = "Deprecated in Java")
            public void onError(String utteranceId) {
                ChatPracticeInteractorInput chatPracticeInteractorInput;
                chatPracticeInteractorInput = ChatPracticeActivity.this.interactor;
                if (chatPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    chatPracticeInteractorInput = null;
                }
                chatPracticeInteractorInput.requestTtsCompleted();
            }
        });
        ExoPlayer build = new ExoPlayer.Builder(chatPracticeActivity).build();
        this.chatPartnerAudioPlayer = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayTextToSpeechInitialization$3
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                ChatPracticeInteractorInput chatPracticeInteractorInput;
                if (playbackState == 4) {
                    chatPracticeInteractorInput = ChatPracticeActivity.this.interactor;
                    if (chatPracticeInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        chatPracticeInteractorInput = null;
                    }
                    chatPracticeInteractorInput.requestTtsCompleted();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTextToSpeechInitialization$lambda$0(ChatPracticeActivity chatPracticeActivity, int i) {
        ArrayList emptyList;
        Set<Voice> voices;
        TextToSpeech textToSpeech;
        if (i != -1 && (textToSpeech = chatPracticeActivity.chatPartnerTextToSpeech) != null) {
            textToSpeech.setLanguage(Locale.US);
        }
        TextToSpeech textToSpeech2 = chatPracticeActivity.chatPartnerTextToSpeech;
        if (textToSpeech2 == null || (voices = textToSpeech2.getVoices()) == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            Set<Voice> set = voices;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((Voice) it.next()).getName());
            }
            emptyList = arrayList;
        }
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.textToSpeechInitializationComplete(emptyList);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        LinearLayout loader = activityChatPracticeBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingHeader(int totalTasks, int completedTasks) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.titleLabel.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding3 = null;
        }
        activityChatPracticeBinding3.segmentedProgressBar.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
        if (activityChatPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding4 = null;
        }
        activityChatPracticeBinding4.tasksProgressComponent.setVisibility(0);
        ActivityChatPracticeBinding activityChatPracticeBinding5 = this.binding;
        if (activityChatPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding5;
        }
        activityChatPracticeBinding2.tasksProgressComponent.setData(totalTasks, completedTasks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingVoice(String voiceName) {
        TextToSpeech textToSpeech;
        Set<Voice> voices;
        Intrinsics.checkNotNullParameter(voiceName, "voiceName");
        TextToSpeech textToSpeech2 = this.chatPartnerTextToSpeech;
        Voice voice = null;
        if (textToSpeech2 != null && (voices = textToSpeech2.getVoices()) != null) {
            Iterator<T> it = voices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Voice) next).getName(), voiceName)) {
                    voice = next;
                    break;
                }
            }
            voice = voice;
        }
        if (voice == null || (textToSpeech = this.chatPartnerTextToSpeech) == null) {
            return;
        }
        textToSpeech.setVoice(voice);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTasksUpdate(int totalTasks, int completedTasks, List<FreeSpeakingTask> newCompletedTasks) {
        Intrinsics.checkNotNullParameter(newCompletedTasks, "newCompletedTasks");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.tasksProgressComponent.setData(totalTasks, completedTasks);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        TaskCompletedNotificationView taskCompletedNotificationView = activityChatPracticeBinding2.taskCompletedNotificationView;
        Intrinsics.checkNotNullExpressionValue(taskCompletedNotificationView, "taskCompletedNotificationView");
        TaskCompletedNotificationView.addNotifications$default(taskCompletedNotificationView, newCompletedTasks, 0L, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayNormalHeader(String partnerName, String title, int totalPhrasesCount) {
        Intrinsics.checkNotNullParameter(partnerName, "partnerName");
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.tasksProgressComponent.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding3 = null;
        }
        activityChatPracticeBinding3.segmentedProgressBar.setVisibility(0);
        ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
        if (activityChatPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding4 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityChatPracticeBinding4.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, totalPhrasesCount, 0, 2, null);
        ActivityChatPracticeBinding activityChatPracticeBinding5 = this.binding;
        if (activityChatPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding5 = null;
        }
        activityChatPracticeBinding5.titleLabel.setVisibility(0);
        ActivityChatPracticeBinding activityChatPracticeBinding6 = this.binding;
        if (activityChatPracticeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding6 = null;
        }
        activityChatPracticeBinding6.titleLabel.setText(title);
        ActivityChatPracticeBinding activityChatPracticeBinding7 = this.binding;
        if (activityChatPracticeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding7;
        }
        activityChatPracticeBinding2.partnerIsMessagingTextView.setText(getResources().getString(R.string.screen_chats_topic_partner_messaging, partnerName));
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayProgressUpdate(int value) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.segmentedProgressBar.setProgress(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayMessages(List<ChatMessageItem> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        ActivityChatPracticeBinding activityChatPracticeBinding = null;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        chatMessageAdapter.submitList(messages);
        ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
        if (activityChatPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding2 = null;
        }
        activityChatPracticeBinding2.chatRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.displayMessages$lambda$0(ChatPracticeActivity.this);
            }
        }, 100L);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding.chatRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda55
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.displayMessages$lambda$1(ChatPracticeActivity.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMessages$lambda$0(ChatPracticeActivity chatPracticeActivity) {
        ActivityChatPracticeBinding activityChatPracticeBinding = chatPracticeActivity.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.chatRecyclerView.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMessages$lambda$1(ChatPracticeActivity chatPracticeActivity) {
        ActivityChatPracticeBinding activityChatPracticeBinding = chatPracticeActivity.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.chatRecyclerView.smoothScrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void bindUserInputControlsView(NextPhraseItem nextPhrase, FreeSpeakingTask currentTask) {
        Intrinsics.checkNotNullParameter(nextPhrase, "nextPhrase");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(8);
        chatUserInputControlsViewBinding.freeSpeakingGrammarButton.setVisibility(8);
        chatUserInputControlsViewBinding.meaningResultButton.setVisibility(8);
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(8);
        if (nextPhrase.isFreeSpeaking()) {
            int dip2px = UIHelper.dip2px(this, 24.0f);
            FrameLayout freeAndGuidedSpeakingTextContainer = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer;
            Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer, "freeAndGuidedSpeakingTextContainer");
            FrameLayout frameLayout = freeAndGuidedSpeakingTextContainer;
            frameLayout.setPadding(frameLayout.getPaddingLeft(), dip2px, frameLayout.getPaddingRight(), dip2px);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent);
            chatUserInputControlsViewBinding.chatAnswerComponent.setShowProgress(true);
            chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(8);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView.setTextAlignment(2);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView.setText("");
            chatUserInputControlsViewBinding.guidedSpeakingTargetTextView.setText("");
            chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setText("");
        } else if (nextPhrase.isGuidedSpeaking()) {
            int dip2px2 = UIHelper.dip2px(this, 8.0f);
            FrameLayout freeAndGuidedSpeakingTextContainer2 = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer;
            Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer2, "freeAndGuidedSpeakingTextContainer");
            FrameLayout frameLayout2 = freeAndGuidedSpeakingTextContainer2;
            frameLayout2.setPadding(frameLayout2.getPaddingLeft(), dip2px2, frameLayout2.getPaddingRight(), dip2px2);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0);
            chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(0);
            chatUserInputControlsViewBinding.chatAnswerComponent.setShowProgress(false);
            chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(8);
            TextView freeAndGuidedSpeakingTextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView;
            Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView");
            bindUserInputTextView(freeAndGuidedSpeakingTextView, "");
            if (nextPhrase.getTranslationsEnabled()) {
                TextView guidedSpeakingTranslationView = chatUserInputControlsViewBinding.guidedSpeakingTranslationView;
                Intrinsics.checkNotNullExpressionValue(guidedSpeakingTranslationView, "guidedSpeakingTranslationView");
                bindUserInputTextView(guidedSpeakingTranslationView, nextPhrase.getTranslation());
                TextView guidedSpeakingTargetTextView = chatUserInputControlsViewBinding.guidedSpeakingTargetTextView;
                Intrinsics.checkNotNullExpressionValue(guidedSpeakingTargetTextView, "guidedSpeakingTargetTextView");
                bindUserInputTextView(guidedSpeakingTargetTextView, nextPhrase.getText());
                chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(0);
            } else {
                TextView guidedSpeakingTranslationView2 = chatUserInputControlsViewBinding.guidedSpeakingTranslationView;
                Intrinsics.checkNotNullExpressionValue(guidedSpeakingTranslationView2, "guidedSpeakingTranslationView");
                bindUserInputTextView(guidedSpeakingTranslationView2, nextPhrase.getText());
                TextView guidedSpeakingTargetTextView2 = chatUserInputControlsViewBinding.guidedSpeakingTargetTextView;
                Intrinsics.checkNotNullExpressionValue(guidedSpeakingTargetTextView2, "guidedSpeakingTargetTextView");
                bindUserInputTextView(guidedSpeakingTargetTextView2, "");
                chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8);
            }
        } else {
            chatUserInputControlsViewBinding.chatAnswerComponent.setShowProgress(false);
            chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(0);
            chatUserInputControlsViewBinding.userIntonationPlayer.setVisibility(8);
            TextView userTextView = chatUserInputControlsViewBinding.userTextView;
            Intrinsics.checkNotNullExpressionValue(userTextView, "userTextView");
            bindUserInputTextView(userTextView, nextPhrase.getText());
            TextView userTranslationView = chatUserInputControlsViewBinding.userTranslationView;
            Intrinsics.checkNotNullExpressionValue(userTranslationView, "userTranslationView");
            bindUserInputTextView(userTranslationView, nextPhrase.getTranslation());
            if (nextPhrase.getContentType() == ChatPhraseContentType.PRONUNCIATION) {
                bindUserPronunciationView(nextPhrase.getTranscription(), nextPhrase.getTargetSymbols());
            } else {
                chatUserInputControlsViewBinding.transcriptionView.setVisibility(8);
                chatUserInputControlsViewBinding.transcriptionView.setText("");
            }
            chatUserInputControlsViewBinding.translateButton.setVisibility(nextPhrase.getTranslation().length() == 0 ? 8 : 0);
            chatUserInputControlsViewBinding.favoritesButton.setVisibility(nextPhrase.getShowFavorites() ? 0 : 8);
            if (nextPhrase.getContentType() == ChatPhraseContentType.INTONATION) {
                chatUserInputControlsViewBinding.phraseUIContainer.setBackgroundResource(R.drawable.bg_radius_12_gradient_top_square);
                chatUserInputControlsViewBinding.playAudioButton.setVisibility(8);
                chatUserInputControlsViewBinding.playSlowAudioButton.setVisibility(8);
                chatUserInputControlsViewBinding.sampleIntonationPlayer.setVisibility(0);
                chatUserInputControlsViewBinding.sampleIntonationPlayer.setData(nextPhrase.getAudioSource(), nextPhrase.getImageSource());
            } else {
                chatUserInputControlsViewBinding.phraseUIContainer.setBackground(this.readingChatTaskContainerNormal);
                chatUserInputControlsViewBinding.playAudioButton.setVisibility(0);
                chatUserInputControlsViewBinding.playSlowAudioButton.setVisibility(0);
                chatUserInputControlsViewBinding.sampleIntonationPlayer.setVisibility(8);
            }
        }
        showUserInputHint(nextPhrase, currentTask);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showUserInputHint(com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem r15, com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask r16) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity.showUserInputHint(com.lolaspeak.lolaspeak.modules.chatpractice.model.NextPhraseItem, com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingTask):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence showUserInputHint$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DomExceptionUtils.SEPARATOR + it + DomExceptionUtils.SEPARATOR;
    }

    private final void bindUserInputTextView(final TextView textView, String text) {
        textView.setText("");
        textView.setAutoSizeTextTypeWithDefaults(0);
        textView.setTextSize(UIHelper.dip2px(this, 24.0f));
        textView.setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, 1);
        textView.setText(text);
        textView.setVisibility(0);
        textView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                textView.requestLayout();
            }
        });
    }

    private final void bindUserPronunciationView(String text, final List<String> targetSymbols) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.transcriptionView.setText("");
        PronunciationTranscriptionView pronunciationTranscriptionView = chatUserInputControlsViewBinding.transcriptionView;
        Intrinsics.checkNotNull(pronunciationTranscriptionView, "null cannot be cast to non-null type android.widget.TextView");
        pronunciationTranscriptionView.setAutoSizeTextTypeWithDefaults(0);
        chatUserInputControlsViewBinding.transcriptionView.setTextSize(UIHelper.dip2px(this, 24.0f));
        PronunciationTranscriptionView pronunciationTranscriptionView2 = chatUserInputControlsViewBinding.transcriptionView;
        Intrinsics.checkNotNull(pronunciationTranscriptionView2, "null cannot be cast to non-null type android.widget.TextView");
        pronunciationTranscriptionView2.setAutoSizeTextTypeUniformWithConfiguration(8, 24, 1, 1);
        chatUserInputControlsViewBinding.transcriptionView.setText(text);
        chatUserInputControlsViewBinding.transcriptionView.setVisibility(0);
        chatUserInputControlsViewBinding.transcriptionView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda57
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.bindUserPronunciationView$lambda$0$0(ChatUserInputControlsViewBinding.this, targetSymbols);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindUserPronunciationView$lambda$0$0(final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, final List list) {
        PronunciationTranscriptionView transcriptionView = chatUserInputControlsViewBinding.transcriptionView;
        Intrinsics.checkNotNullExpressionValue(transcriptionView, "transcriptionView");
        transcriptionView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$bindUserPronunciationView$lambda$0$0$$inlined$doOnNextLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                view.removeOnLayoutChangeListener(this);
                ChatUserInputControlsViewBinding.this.transcriptionView.setTargetSymbols(list);
            }
        });
        chatUserInputControlsViewBinding.transcriptionView.requestLayout();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayUserInputControlsView() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.resetInitialState();
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding3 = null;
        }
        activityChatPracticeBinding3.userInputControlsView.userTranslationView.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
        if (activityChatPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding4 = null;
        }
        activityChatPracticeBinding4.userInputControlsView.guidedSpeakingTargetTextView.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding5 = this.binding;
        if (activityChatPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding5 = null;
        }
        LinearLayout partnerIsMessagingView = activityChatPracticeBinding5.partnerIsMessagingView;
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView");
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, true);
        ActivityChatPracticeBinding activityChatPracticeBinding6 = this.binding;
        if (activityChatPracticeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding6 = null;
        }
        ConstraintLayout root = activityChatPracticeBinding6.userInputControlsView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        updateBottomPanelViewVisibility(root, true, true);
        ActivityChatPracticeBinding activityChatPracticeBinding7 = this.binding;
        if (activityChatPracticeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding7;
        }
        activityChatPracticeBinding2.bottomPanelView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.displayUserInputControlsView$lambda$0(ChatPracticeActivity.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayUserInputControlsView$lambda$0(final ChatPracticeActivity chatPracticeActivity) {
        chatPracticeActivity.checkPermission("android.permission.RECORD_AUDIO", new Function1() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayUserInputControlsView$lambda$0$0;
                displayUserInputControlsView$lambda$0$0 = ChatPracticeActivity.displayUserInputControlsView$lambda$0$0(ChatPracticeActivity.this, ((Boolean) obj).booleanValue());
                return displayUserInputControlsView$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayUserInputControlsView$lambda$0$0(ChatPracticeActivity chatPracticeActivity, boolean z) {
        if (!z) {
            ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
            if (chatPracticeInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                chatPracticeInteractorInput = null;
            }
            chatPracticeInteractorInput.close();
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayBottomPanelsHidden(boolean withAnimation) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ConstraintLayout root = activityChatPracticeBinding.userInputControlsView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        updateBottomPanelViewVisibility(root, false, withAnimation);
        ConstraintLayout continueView = activityChatPracticeBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, false, withAnimation);
        LinearLayout partnerIsMessagingView = activityChatPracticeBinding.partnerIsMessagingView;
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView");
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, withAnimation);
    }

    private final void checkPermission(String permission, final Function1<? super Boolean, Unit> result) {
        try {
            PermissionX.init(this).permissions(permission).onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda51
                @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                public final void onExplainReason(ExplainScope explainScope, List list) {
                    ChatPracticeActivity.checkPermission$lambda$0(ChatPracticeActivity.this, explainScope, list);
                }
            }).onForwardToSettings(new ForwardToSettingsCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda52
                @Override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
                public final void onForwardToSettings(ForwardScope forwardScope, List list) {
                    ChatPracticeActivity.checkPermission$lambda$1(ChatPracticeActivity.this, forwardScope, list);
                }
            }).request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda53
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    ChatPracticeActivity.checkPermission$lambda$2(Function1.this, z, list, list2);
                }
            });
        } catch (Exception unused) {
            result.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$0(ChatPracticeActivity chatPracticeActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = chatPracticeActivity.getString(R.string.screen_chats_enable_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = chatPracticeActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, chatPracticeActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(ChatPracticeActivity chatPracticeActivity, ForwardScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = chatPracticeActivity.getString(R.string.screen_chats_enable_permissions_in_settings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = chatPracticeActivity.getString(R.string.common_settings);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showForwardToSettingsDialog(deniedList, string, string2, chatPracticeActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$2(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayUserIsSpeaking(boolean isSpeaking) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.onUserIsSpeaking(isSpeaking);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayUserSpeechAmplitude(int amplitude) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.updateUserSpeechAmplitude(amplitude);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecordingFinished() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.setRecordingFinished();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecognitionError() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.resetInitialState();
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding2.userInputControlsView.replayUserAudioButton.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecognitionPhrase(String textSource, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(indices, "indices");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        TextView userTextView = activityChatPracticeBinding.userInputControlsView.userTextView;
        Intrinsics.checkNotNullExpressionValue(userTextView, "userTextView");
        TextViewExtKt.setText(userTextView, textSource, indices, R.color.warnings_green);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void showUserAnswerInProgressOverlay() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userAnswerInProgressOverlay.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void hideUserAnswerInProgressOverlay() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userAnswerInProgressOverlay.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding2.userInputControlsView.replayUserAudioButton.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayPartnerIsTyping(boolean withName) {
        ActivityChatPracticeBinding activityChatPracticeBinding = null;
        if (withName) {
            ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
            if (activityChatPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding2 = null;
            }
            activityChatPracticeBinding2.partnerIsMessagingTextView.setVisibility(0);
        } else {
            ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
            if (activityChatPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding3 = null;
            }
            activityChatPracticeBinding3.partnerIsMessagingTextView.setVisibility(8);
        }
        ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
        if (activityChatPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding = activityChatPracticeBinding4;
        }
        LinearLayout partnerIsMessagingView = activityChatPracticeBinding.partnerIsMessagingView;
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView");
        updateBottomPanelViewVisibility(partnerIsMessagingView, true, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFinishView() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.startOverButton.setVisibility(8);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding3 = null;
        }
        activityChatPracticeBinding3.continueButton.setText(R.string.screen_practice_modal_exit_button_close);
        ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
        if (activityChatPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding4 = null;
        }
        activityChatPracticeBinding4.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda66
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.displayFinishView$lambda$0(ChatPracticeActivity.this, view);
            }
        });
        ActivityChatPracticeBinding activityChatPracticeBinding5 = this.binding;
        if (activityChatPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding5 = null;
        }
        LinearLayout partnerIsMessagingView = activityChatPracticeBinding5.partnerIsMessagingView;
        Intrinsics.checkNotNullExpressionValue(partnerIsMessagingView, "partnerIsMessagingView");
        updateBottomPanelViewVisibility(partnerIsMessagingView, false, false);
        ActivityChatPracticeBinding activityChatPracticeBinding6 = this.binding;
        if (activityChatPracticeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding6;
        }
        ConstraintLayout continueView = activityChatPracticeBinding2.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFinishView$lambda$0(ChatPracticeActivity chatPracticeActivity, View view) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requireRewardScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayUserAudioPreview(String filepath, boolean showAudioButton) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.chatAnswerComponent.recordingIsReadyToSend();
        chatUserInputControlsViewBinding.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_round_bg);
        ImageView replayUserAudioButton = chatUserInputControlsViewBinding.replayUserAudioButton;
        Intrinsics.checkNotNullExpressionValue(replayUserAudioButton, "replayUserAudioButton");
        replayUserAudioButton.setVisibility(showAudioButton ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayReplayUserAudioButtonState(boolean isPlaying) {
        int i;
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ImageView imageView = activityChatPracticeBinding.userInputControlsView.replayUserAudioButton;
        if (isPlaying) {
            i = R.drawable.ic_stop_round_bg;
        } else {
            i = R.drawable.ic_record_voice_over_round_bg;
        }
        imageView.setImageResource(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayStartOverView() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.startOverButton.setVisibility(0);
        activityChatPracticeBinding.continueButton.setText(R.string.common_continue);
        activityChatPracticeBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda37
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.displayStartOverView$lambda$0$0(ChatPracticeActivity.this, view);
            }
        });
        ConstraintLayout continueView = activityChatPracticeBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayStartOverView$lambda$0$0(ChatPracticeActivity chatPracticeActivity, View view) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.requestContinueChat();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayContinueChat() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ConstraintLayout continueView = activityChatPracticeBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, false, true);
        displayUserInputControlsView();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTryAgainView() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.startOverButton.setVisibility(8);
        activityChatPracticeBinding.continueButton.setText(R.string.common_try_again);
        activityChatPracticeBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.displayTryAgainView$lambda$0$0(ChatPracticeActivity.this, view);
            }
        });
        ConstraintLayout continueView = activityChatPracticeBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTryAgainView$lambda$0$0(ChatPracticeActivity chatPracticeActivity, View view) {
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.startOverClicked();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayReadingChatRewardScreen(int quality, int chatId, Integer challengeId, boolean showGuidedSpeakingButton) {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openReadingChatRewardScreen(this.readingChatRewardResultLauncher, quality, chatId, challengeId, showGuidedSpeakingButton);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingRewardScreen(int score, int totalTasks, int completedTasks, int wordsSpoken, int nativeness, String level, boolean available) {
        Intrinsics.checkNotNullParameter(level, "level");
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openFreeSpeakingRewardScreen(this.freeSpeakingRewardResultLauncher, score, totalTasks, completedTasks, wordsSpoken, nativeness, level, available);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayGuidedSpeakingRewardScreen(int score, int phrasesCount, int correctMeaning, int correctGrammar) {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openGuidedSpeakingRewardScreen(this.guidedSpeakingRewardResultLauncher, score, phrasesCount, correctMeaning, correctGrammar);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayCongratulation() {
        if (this.congratulateSound == null) {
            this.congratulateSound = MediaPlayer.create(this, R.raw.fire_sound);
        }
        final ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        Drawable drawable = activityChatPracticeBinding.fire.getDrawable();
        if (drawable instanceof GifDrawable) {
            GifDrawable gifDrawable = (GifDrawable) drawable;
            gifDrawable.stop();
            gifDrawable.startFromFirstFrame();
        }
        MediaPlayer mediaPlayer = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.start();
        ImageView fire = activityChatPracticeBinding.fire;
        Intrinsics.checkNotNullExpressionValue(fire, "fire");
        ViewExtKt.performHapticFeedback(fire);
        activityChatPracticeBinding.fire.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda70
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.displayCongratulation$lambda$0$0(ActivityChatPracticeBinding.this);
            }
        });
        MediaPlayer mediaPlayer2 = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda71
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer3) {
                ChatPracticeActivity.displayCongratulation$lambda$0$1(ActivityChatPracticeBinding.this, mediaPlayer3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$0$0(ActivityChatPracticeBinding activityChatPracticeBinding) {
        activityChatPracticeBinding.fire.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$0$1(ActivityChatPracticeBinding activityChatPracticeBinding, MediaPlayer mediaPlayer) {
        activityChatPracticeBinding.fire.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayNativeAudioAnimationPlay(boolean slowMode) {
        ActivityChatPracticeBinding activityChatPracticeBinding = null;
        if (slowMode) {
            ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
            if (activityChatPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityChatPracticeBinding = activityChatPracticeBinding2;
            }
            activityChatPracticeBinding.userInputControlsView.playSlowAudioButton.setImageResource(R.drawable.ic_stop_glassy);
            return;
        }
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding.userInputControlsView.playAudioButton.setImageResource(R.drawable.ic_stop_glassy);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayNativeAudioAnimationStop() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.playAudioButton.setImageResource(R.drawable.ic_sound_glassy);
        chatUserInputControlsViewBinding.playSlowAudioButton.setImageResource(R.drawable.ic_snail_glassy);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayPhraseButtonsState(boolean enabled) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.playAudioButton.setEnabled(enabled);
        chatUserInputControlsViewBinding.playAudioButton.setAlpha(enabled ? 1.0f : 0.5f);
        chatUserInputControlsViewBinding.playSlowAudioButton.setEnabled(enabled);
        chatUserInputControlsViewBinding.playSlowAudioButton.setAlpha(enabled ? 1.0f : 0.5f);
        chatUserInputControlsViewBinding.favoritesButton.setEnabled(enabled);
        chatUserInputControlsViewBinding.favoritesButton.setAlpha(enabled ? 1.0f : 0.5f);
        chatUserInputControlsViewBinding.translateButton.setEnabled(enabled);
        chatUserInputControlsViewBinding.translateButton.setAlpha(enabled ? 1.0f : 0.5f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFavoritesScreen(int phraseId, String phraseText, String translation, String chatDifficulty, int topicId, String speakerName, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openFavoritesScreen(phraseId, phraseText, translation, chatDifficulty, topicId, speakerName, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayIntonationResult(String audioSource, String imageSource) {
        Intrinsics.checkNotNullParameter(audioSource, "audioSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.userIntonationPlayer.setData(audioSource, imageSource);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayUserIntonationPlayer(boolean visible) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        if (visible) {
            chatUserInputControlsViewBinding.userIntonationPlayer.setVisibility(0);
            chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(8);
        } else {
            chatUserInputControlsViewBinding.userIntonationPlayer.clear();
            chatUserInputControlsViewBinding.userIntonationPlayer.setVisibility(8);
            chatUserInputControlsViewBinding.phraseUIContainer.setVisibility(0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayEmptyIntonationPlayers() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.userIntonationPlayer.clear();
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding2.userInputControlsView.sampleIntonationPlayer.clear();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingResult(String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices, GrammarResult.Nativeness nativeness, boolean goalCompleted) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackground(this.freeSpeakingErrorAnswerBackground);
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0);
        displayPhraseLevelResult(nativeness);
        TextView freeAndGuidedSpeakingTextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView");
        TextViewExtKt.setText(freeAndGuidedSpeakingTextView, recognizedText, mistakeIndices, R.color.new_chats_error);
        chatUserInputControlsViewBinding.freeSpeakingGrammarButton.setVisibility(0);
    }

    private final void displayPhraseLevelResult(GrammarResult.Nativeness nativeness) {
        String level;
        if (nativeness == null || (level = nativeness.getLevel()) == null || level.length() == 0) {
            return;
        }
        String string = getString(R.string.screen_chats_free_speaking_phrase_level, new Object[]{nativeness.getLevel()});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        SpannableString spannableString2 = spannableString;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, nativeness.getLevel(), 0, false, 6, (Object) null);
        int length = nativeness.getLevel().length() + indexOf$default;
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.interface_int01)), indexOf$default, length, 33);
        spannableString.setSpan(new StyleSpan(1), indexOf$default, length, 33);
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.phraseLevelTextView.setText(spannableString2, TextView.BufferType.SPANNABLE);
        chatUserInputControlsViewBinding.phraseLevelTextView.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayGuidedSpeakingResult(String targetText, boolean correctMeaning, String recognizedText, String correctedText, List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices) {
        Intrinsics.checkNotNullParameter(targetText, "targetText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        int dip2px = UIHelper.dip2px(this, 24.0f);
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        FrameLayout freeAndGuidedSpeakingTextContainer = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer, "freeAndGuidedSpeakingTextContainer");
        FrameLayout frameLayout = freeAndGuidedSpeakingTextContainer;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), dip2px, frameLayout.getPaddingRight(), dip2px);
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackground(this.freeSpeakingTaskContainerNormal);
        boolean z = false;
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0);
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8);
        chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(8);
        if (improvedIndices.isEmpty() && mistakeIndices.isEmpty()) {
            z = true;
        }
        displayMeaningResult(z, correctMeaning, targetText);
        displayGrammarResult(recognizedText, correctedText, improvedIndices, mistakeIndices);
    }

    private final void displayGrammarResult(String recognizedText, final String correctedText, final List<WordIndex> improvedIndices, List<WordIndex> mistakeIndices) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(0);
        if (improvedIndices.isEmpty() && mistakeIndices.isEmpty()) {
            chatUserInputControlsViewBinding.grammarResultButton.setBackgroundResource(R.color.transparent);
            chatUserInputControlsViewBinding.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0);
            chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView.setText(recognizedText);
            chatUserInputControlsViewBinding.grammarResultButton.setOnClickListener(null);
            return;
        }
        chatUserInputControlsViewBinding.grammarResultButton.setBackground(this.grammarResultNormalBackground);
        chatUserInputControlsViewBinding.grammarResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0);
        TextView freeAndGuidedSpeakingTextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView");
        TextViewExtKt.setText(freeAndGuidedSpeakingTextView, recognizedText, mistakeIndices, R.color.new_chats_error);
        chatUserInputControlsViewBinding.grammarResultButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.displayGrammarResult$lambda$0$0(ChatUserInputControlsViewBinding.this, this, correctedText, improvedIndices, view);
            }
        });
        showGrammarResultHint(correctedText, improvedIndices);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayGrammarResult$lambda$0$0(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, ChatPracticeActivity chatPracticeActivity, String str, List list, View view) {
        FrameLayout grammarResultButton = chatUserInputControlsViewBinding.grammarResultButton;
        Intrinsics.checkNotNullExpressionValue(grammarResultButton, "grammarResultButton");
        ViewExtKt.performHapticFeedback(grammarResultButton);
        chatPracticeActivity.showGrammarResultHint(str, list);
    }

    private final void displayMeaningResult(boolean correctGrammar, boolean correctMeaning, final String targetText) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.meaningResultButton.setVisibility(0);
        if (correctMeaning) {
            chatUserInputControlsViewBinding.meaningResultButton.setBackgroundResource(R.color.transparent);
            chatUserInputControlsViewBinding.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_green_tick_in_circle_24, 0, 0, 0);
            chatUserInputControlsViewBinding.meaningResultButton.setOnClickListener(null);
        } else {
            chatUserInputControlsViewBinding.meaningResultButton.setBackground(this.meaningResultNormalBackground);
            chatUserInputControlsViewBinding.meaningResultTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.ic_red_cross_in_circle_24_2, 0, 0, 0);
            chatUserInputControlsViewBinding.meaningResultButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda58
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatPracticeActivity.displayMeaningResult$lambda$0$0(ChatUserInputControlsViewBinding.this, this, targetText, view);
                }
            });
            if (correctGrammar) {
                showMeaningResultHint(targetText);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMeaningResult$lambda$0$0(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding, ChatPracticeActivity chatPracticeActivity, String str, View view) {
        FrameLayout meaningResultButton = chatUserInputControlsViewBinding.meaningResultButton;
        Intrinsics.checkNotNullExpressionValue(meaningResultButton, "meaningResultButton");
        ViewExtKt.performHapticFeedback(meaningResultButton);
        chatPracticeActivity.showMeaningResultHint(str);
    }

    private final void showGrammarResultHint(String correctedText, List<WordIndex> improvedIndices) {
        Balloon resultGrammarBalloon = getResultGrammarBalloon();
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        FrameLayout grammarResultButton = activityChatPracticeBinding.userInputControlsView.grammarResultButton;
        Intrinsics.checkNotNullExpressionValue(grammarResultButton, "grammarResultButton");
        showResultHint$default(this, resultGrammarBalloon, grammarResultButton, R.string.chats_conversation_guided_speaking_corrected_version, correctedText, improvedIndices, false, true, null, 128, null);
    }

    private final void showMeaningResultHint(String targetText) {
        Balloon resultMeaningBalloon = getResultMeaningBalloon();
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        FrameLayout meaningResultButton = activityChatPracticeBinding.userInputControlsView.meaningResultButton;
        Intrinsics.checkNotNullExpressionValue(meaningResultButton, "meaningResultButton");
        showResultHint$default(this, resultMeaningBalloon, meaningResultButton, R.string.chats_conversation_guided_speaking_meaning_hint, targetText, CollectionsKt.emptyList(), false, false, null, 128, null);
    }

    static /* synthetic */ void showResultHint$default(ChatPracticeActivity chatPracticeActivity, Balloon balloon, View view, int i, String str, List list, boolean z, boolean z2, Function0 function0, int i2, Object obj) {
        chatPracticeActivity.showResultHint(balloon, view, i, str, list, z, z2, (i2 & 128) != 0 ? new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        } : function0);
    }

    private final void showResultHint(final Balloon resultBalloon, final View anchor, int titleRes, final String text, List<WordIndex> improvedIndices, boolean playButtonVisible, boolean grammarButtonVisible, final Function0<Unit> onDismiss) {
        for (Balloon balloon : CollectionsKt.listOf((Object[]) new Balloon[]{getResultGrammarBalloon(), getResultMeaningBalloon()})) {
            if (!Intrinsics.areEqual(balloon, resultBalloon) && balloon.getIsShowing()) {
                balloon.dismiss();
            }
        }
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        if (Intrinsics.areEqual(anchor, activityChatPracticeBinding.userInputControlsView.grammarResultButton)) {
            ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
            if (activityChatPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding2 = null;
            }
            activityChatPracticeBinding2.userInputControlsView.grammarResultButton.setBackground(this.grammarResultSelectedBackground);
        } else {
            ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
            if (activityChatPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding3 = null;
            }
            if (Intrinsics.areEqual(anchor, activityChatPracticeBinding3.userInputControlsView.meaningResultButton)) {
                ActivityChatPracticeBinding activityChatPracticeBinding4 = this.binding;
                if (activityChatPracticeBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityChatPracticeBinding4 = null;
                }
                activityChatPracticeBinding4.userInputControlsView.meaningResultButton.setBackground(this.meaningResultSelectedBackground);
            }
        }
        Balloon.showAlignTop$default(resultBalloon, anchor, 0, 0, 6, null);
        resultBalloon.setOnBalloonDismissListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showResultHint$lambda$2;
                showResultHint$lambda$2 = ChatPracticeActivity.showResultHint$lambda$2(anchor, this, onDismiss);
                return showResultHint$lambda$2;
            }
        });
        final View findViewById = resultBalloon.getContentView().findViewById(R.id.closeButton);
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatPracticeActivity.showResultHint$lambda$3(findViewById, resultBalloon, view);
            }
        });
        View findViewById2 = resultBalloon.getContentView().findViewById(R.id.hintTitleContainer);
        ((TextView) resultBalloon.getContentView().findViewById(R.id.hintTitle)).setText(titleRes);
        TextView textView = (TextView) resultBalloon.getContentView().findViewById(R.id.hintText);
        Intrinsics.checkNotNull(textView);
        TextViewExtKt.setText(textView, text, improvedIndices, R.color.warnings_green);
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) resultBalloon.getContentView().findViewById(R.id.playButton);
        final View findViewById3 = resultBalloon.getContentView().findViewById(R.id.grammarButton);
        if (grammarButtonVisible) {
            findViewById3.setVisibility(0);
            findViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatPracticeActivity.showResultHint$lambda$4(findViewById3, this, view);
                }
            });
        } else {
            findViewById3.setOnClickListener(null);
            findViewById3.setVisibility(8);
        }
        TextToSpeech textToSpeech = this.hintsTextToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        lottieAnimationView.cancelAnimation();
        if (playButtonVisible) {
            lottieAnimationView.setAnimation("playback_static.json");
            lottieAnimationView.setRepeatMode(1);
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.setVisibility(0);
            int dip2px = UIHelper.dip2px(this, 40.0f);
            Intrinsics.checkNotNull(findViewById2);
            ViewGroup.LayoutParams layoutParams = findViewById2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
            marginLayoutParams2.setMarginStart(dip2px);
            marginLayoutParams2.setMarginEnd(dip2px);
            findViewById2.setLayoutParams(marginLayoutParams);
            final Function0 function0 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean showResultHint$lambda$6;
                    showResultHint$lambda$6 = ChatPracticeActivity.showResultHint$lambda$6(LottieAnimationView.this);
                    return Boolean.valueOf(showResultHint$lambda$6);
                }
            };
            final Function0 function02 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean showResultHint$lambda$7;
                    showResultHint$lambda$7 = ChatPracticeActivity.showResultHint$lambda$7(LottieAnimationView.this);
                    return Boolean.valueOf(showResultHint$lambda$7);
                }
            };
            lottieAnimationView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda49
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatPracticeActivity.showResultHint$lambda$8(ChatPracticeActivity.this, text, view);
                }
            });
            TextToSpeech textToSpeech2 = this.hintsTextToSpeech;
            if (textToSpeech2 != null) {
                textToSpeech2.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$showResultHint$8
                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onStart(String utteranceId) {
                        function02.invoke();
                    }

                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onDone(String utteranceId) {
                        function0.invoke();
                    }

                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onError(String utteranceId) {
                        function0.invoke();
                    }

                    @Override // android.speech.tts.UtteranceProgressListener
                    public void onStop(String utteranceId, boolean interrupted) {
                        super.onStop(utteranceId, interrupted);
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        lottieAnimationView.setVisibility(4);
        Intrinsics.checkNotNull(findViewById2);
        ViewGroup.LayoutParams layoutParams2 = findViewById2.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams3;
        marginLayoutParams4.setMarginStart(0);
        marginLayoutParams4.setMarginEnd(0);
        findViewById2.setLayoutParams(marginLayoutParams3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showResultHint$lambda$2(View view, ChatPracticeActivity chatPracticeActivity, Function0 function0) {
        ActivityChatPracticeBinding activityChatPracticeBinding = chatPracticeActivity.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        if (Intrinsics.areEqual(view, activityChatPracticeBinding.userInputControlsView.grammarResultButton)) {
            ActivityChatPracticeBinding activityChatPracticeBinding3 = chatPracticeActivity.binding;
            if (activityChatPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityChatPracticeBinding2 = activityChatPracticeBinding3;
            }
            activityChatPracticeBinding2.userInputControlsView.grammarResultButton.setBackground(chatPracticeActivity.grammarResultNormalBackground);
        } else {
            ActivityChatPracticeBinding activityChatPracticeBinding4 = chatPracticeActivity.binding;
            if (activityChatPracticeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding4 = null;
            }
            if (Intrinsics.areEqual(view, activityChatPracticeBinding4.userInputControlsView.meaningResultButton)) {
                ActivityChatPracticeBinding activityChatPracticeBinding5 = chatPracticeActivity.binding;
                if (activityChatPracticeBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityChatPracticeBinding2 = activityChatPracticeBinding5;
                }
                activityChatPracticeBinding2.userInputControlsView.meaningResultButton.setBackground(chatPracticeActivity.meaningResultNormalBackground);
            }
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showResultHint$lambda$3(View view, Balloon balloon, View view2) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        balloon.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showResultHint$lambda$4(View view, ChatPracticeActivity chatPracticeActivity, View view2) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        ChatPracticeInteractorInput chatPracticeInteractorInput = chatPracticeActivity.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onUserAnswerGrammarClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showResultHint$lambda$6(final LottieAnimationView lottieAnimationView) {
        return lottieAnimationView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda69
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.showResultHint$lambda$6$0(LottieAnimationView.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showResultHint$lambda$6$0(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.cancelAnimation();
        lottieAnimationView.setAnimation("playback_static.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showResultHint$lambda$7(final LottieAnimationView lottieAnimationView) {
        return lottieAnimationView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda56
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.showResultHint$lambda$7$0(LottieAnimationView.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showResultHint$lambda$7$0(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setAnimation("playback_dynamic.json");
        lottieAnimationView.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showResultHint$lambda$8(ChatPracticeActivity chatPracticeActivity, String str, View view) {
        TextToSpeech textToSpeech = chatPracticeActivity.hintsTextToSpeech;
        if (textToSpeech != null && textToSpeech.isSpeaking()) {
            TextToSpeech textToSpeech2 = chatPracticeActivity.hintsTextToSpeech;
            if (textToSpeech2 != null) {
                textToSpeech2.stop();
                return;
            }
            return;
        }
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        TextToSpeech textToSpeech3 = chatPracticeActivity.hintsTextToSpeech;
        if (textToSpeech3 != null) {
            textToSpeech3.speak(str, 0, null, uuid);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayGrammarSuggestions(String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openGrammarSuggestions(recognizedText, correctedText, mistakeIndices, improvedIndices);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayEmptyFreeSpeakingResult() {
        if (getResultGrammarBalloon().getIsShowing()) {
            getResultGrammarBalloon().dismiss();
        }
        TextToSpeech textToSpeech = this.hintsTextToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(8);
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(8);
        chatUserInputControlsViewBinding.phraseLevelTextView.setVisibility(8);
        TextView freeAndGuidedSpeakingTextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView");
        bindUserInputTextView(freeAndGuidedSpeakingTextView, "");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayEmptyGuidedSpeakingResult(boolean translationsEnabled) {
        if (getResultMeaningBalloon().getIsShowing()) {
            getResultMeaningBalloon().dismiss();
        }
        if (getResultGrammarBalloon().getIsShowing()) {
            getResultGrammarBalloon().dismiss();
        }
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        if (translationsEnabled) {
            chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(0);
        } else {
            chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8);
            chatUserInputControlsViewBinding.userInputHint.userInputHintTextView.setText(getString(R.string.chats_conversation_hint_guided_speaking_remember));
        }
        chatUserInputControlsViewBinding.grammarResultButton.setVisibility(8);
        chatUserInputControlsViewBinding.meaningResultButton.setVisibility(8);
        chatUserInputControlsViewBinding.guidedSpeakingTranslationView.setVisibility(0);
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(0);
        TextView freeAndGuidedSpeakingTextView = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextView;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextView, "freeAndGuidedSpeakingTextView");
        bindUserInputTextView(freeAndGuidedSpeakingTextView, "");
        int dip2px = UIHelper.dip2px(this, 8.0f);
        FrameLayout freeAndGuidedSpeakingTextContainer = chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer;
        Intrinsics.checkNotNullExpressionValue(freeAndGuidedSpeakingTextContainer, "freeAndGuidedSpeakingTextContainer");
        FrameLayout frameLayout = freeAndGuidedSpeakingTextContainer;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), dip2px, frameLayout.getPaddingRight(), dip2px);
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingTextContainer.setBackgroundResource(R.color.transparent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void updateGuidedSpeakingHintsAndButtons(boolean translationsEnabled) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.guidedSpeakingHintButton.setVisibility(8);
        if (translationsEnabled) {
            return;
        }
        chatUserInputControlsViewBinding.userInputHint.userInputHintTextView.setText(getString(R.string.chats_conversation_hint_guided_speaking_say));
        chatUserInputControlsViewBinding.freeAndGuidedSpeakingUIContainer.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecordingProgressStart(long duration) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.recordingProgressAnimator = ofFloat;
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimator = this.recordingProgressAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setDuration(duration);
        ValueAnimator valueAnimator2 = this.recordingProgressAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda60
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                ChatPracticeActivity.displayRecordingProgressStart$lambda$0(ChatPracticeActivity.this, valueAnimator3);
            }
        });
        ValueAnimator valueAnimator3 = this.recordingProgressAnimator;
        Intrinsics.checkNotNull(valueAnimator3);
        valueAnimator3.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayRecordingProgressStart$lambda$0(ChatPracticeActivity chatPracticeActivity, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ActivityChatPracticeBinding activityChatPracticeBinding = chatPracticeActivity.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.chatAnswerComponent.updateArcProgress(floatValue);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecordingProgressStop() {
        ValueAnimator valueAnimator = this.recordingProgressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.recordingProgressAnimator = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTextLengthLimitWarning() {
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.WARNING).duration(5000L);
        String string = getString(R.string.screen_chats_free_speaking_text_length_limit_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InnerNotificationBanner.Builder title = duration.title(string);
        String string2 = getString(R.string.screen_chats_free_speaking_text_length_limit_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        title.message(string2).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingHint(boolean visible, final String hintText) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        final ChatUserInputHintBinding chatUserInputHintBinding = activityChatPracticeBinding.userInputControlsView.userInputHint;
        if (visible) {
            chatUserInputHintBinding.userInputExtraHintTextView.setText(hintText);
        }
        chatUserInputHintBinding.userInputHintButtonChevron.animate().rotation(visible ? 180.0f : 0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        Animator animator = this.hintExpandAnimator;
        if (animator != null) {
            animator.cancel();
        }
        int i = (int) (100 * getResources().getDisplayMetrics().density);
        if (visible) {
            Integer valueOf = Integer.valueOf(chatUserInputHintBinding.getRoot().getWidth());
            Integer num = valueOf.intValue() > 0 ? valueOf : null;
            chatUserInputHintBinding.userInputExtraHintTextView.measure(View.MeasureSpec.makeMeasureSpec(num != null ? num.intValue() : getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int max = Math.max(chatUserInputHintBinding.userInputExtraHintTextView.getMeasuredHeight(), i);
            TextView userInputExtraHintTextView = chatUserInputHintBinding.userInputExtraHintTextView;
            Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView, "userInputExtraHintTextView");
            if (userInputExtraHintTextView.getVisibility() == 0) {
                int max2 = Math.max(chatUserInputHintBinding.userInputExtraHintTextView.getHeight(), 1);
                AnimatorSet animatorSet = new AnimatorSet();
                ValueAnimator ofInt = ValueAnimator.ofInt(max2, max);
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda34
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$1$0$0(ChatUserInputHintBinding.this, valueAnimator);
                    }
                });
                Unit unit = Unit.INSTANCE;
                animatorSet.playTogether(ofInt, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, chatUserInputHintBinding.userInputExtraHintTextView.getAlpha(), 1.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, chatUserInputHintBinding.userInputHintExpandedBackground.getAlpha(), 1.0f));
                animatorSet.setDuration(300L);
                animatorSet.setInterpolator(new DecelerateInterpolator());
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayFreeSpeakingHint$1$1$2
                    private boolean cancelled;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.cancelled = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (this.cancelled) {
                            return;
                        }
                        TextView userInputExtraHintTextView2 = ChatUserInputHintBinding.this.userInputExtraHintTextView;
                        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView2, "userInputExtraHintTextView");
                        TextView textView = userInputExtraHintTextView2;
                        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -2;
                            textView.setLayoutParams(layoutParams);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                });
                animatorSet.start();
                this.hintExpandAnimator = animatorSet;
                return;
            }
            ShimmerLayout userInputHintSkeleton = chatUserInputHintBinding.userInputHintSkeleton;
            Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton");
            int max3 = userInputHintSkeleton.getVisibility() == 0 ? Math.max(chatUserInputHintBinding.userInputHintSkeleton.getHeight(), 1) : 1;
            TextView userInputExtraHintTextView2 = chatUserInputHintBinding.userInputExtraHintTextView;
            Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView2, "userInputExtraHintTextView");
            TextView textView = userInputExtraHintTextView2;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = max3;
                textView.setLayoutParams(layoutParams);
                ShimmerLayout userInputHintSkeleton2 = chatUserInputHintBinding.userInputHintSkeleton;
                Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton2, "userInputHintSkeleton");
                ShimmerLayout shimmerLayout = userInputHintSkeleton2;
                ViewGroup.LayoutParams layoutParams2 = shimmerLayout.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = max3;
                    shimmerLayout.setLayoutParams(layoutParams2);
                    chatUserInputHintBinding.userInputExtraHintTextView.setAlpha(0.0f);
                    chatUserInputHintBinding.userInputHintExpandedBackground.setAlpha(0.0f);
                    chatUserInputHintBinding.userInputHintExpandedBackground.setVisibility(0);
                    chatUserInputHintBinding.userInputExtraHintTextView.setVisibility(0);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(max3, max);
                    ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda35
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$4$0$0(ChatUserInputHintBinding.this, valueAnimator);
                        }
                    });
                    Unit unit2 = Unit.INSTANCE;
                    animatorSet2.playTogether(ofInt2, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, 0.0f, 1.0f));
                    animatorSet2.setDuration(300L);
                    animatorSet2.setInterpolator(new DecelerateInterpolator());
                    animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayFreeSpeakingHint$1$4$2
                        private boolean cancelled;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.cancelled = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            if (this.cancelled) {
                                return;
                            }
                            TextView userInputExtraHintTextView3 = ChatUserInputHintBinding.this.userInputExtraHintTextView;
                            Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView3, "userInputExtraHintTextView");
                            TextView textView2 = userInputExtraHintTextView3;
                            ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                            if (layoutParams3 != null) {
                                layoutParams3.height = -2;
                                textView2.setLayoutParams(layoutParams3);
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    });
                    animatorSet2.start();
                    this.hintExpandAnimator = animatorSet2;
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int height = chatUserInputHintBinding.userInputExtraHintTextView.getHeight();
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator ofInt3 = ValueAnimator.ofInt(height, 1);
        ofInt3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda36
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ChatPracticeActivity.displayFreeSpeakingHint$lambda$0$5$0$0(ChatUserInputHintBinding.this, valueAnimator);
            }
        });
        Unit unit3 = Unit.INSTANCE;
        animatorSet3.playTogether(ofInt3, ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputExtraHintTextView, (Property<TextView, Float>) View.ALPHA, chatUserInputHintBinding.userInputExtraHintTextView.getAlpha(), 0.0f), ObjectAnimator.ofFloat(chatUserInputHintBinding.userInputHintExpandedBackground, (Property<ShapeableImageView, Float>) View.ALPHA, chatUserInputHintBinding.userInputHintExpandedBackground.getAlpha(), 0.0f));
        animatorSet3.setDuration(300L);
        animatorSet3.setInterpolator(new DecelerateInterpolator());
        animatorSet3.addListener(new AnimatorListenerAdapter() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$displayFreeSpeakingHint$1$5$2
            private boolean cancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.cancelled) {
                    return;
                }
                ChatUserInputHintBinding.this.userInputExtraHintTextView.setText(hintText);
                ChatUserInputHintBinding.this.userInputHintExpandedBackground.setVisibility(8);
                ChatUserInputHintBinding.this.userInputExtraHintTextView.setVisibility(8);
                ChatUserInputHintBinding.this.userInputExtraHintTextView.setAlpha(1.0f);
                TextView userInputExtraHintTextView3 = ChatUserInputHintBinding.this.userInputExtraHintTextView;
                Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView3, "userInputExtraHintTextView");
                TextView textView2 = userInputExtraHintTextView3;
                ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = -2;
                    textView2.setLayoutParams(layoutParams3);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        });
        animatorSet3.start();
        this.hintExpandAnimator = animatorSet3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFreeSpeakingHint$lambda$0$1$0$0(ChatUserInputHintBinding chatUserInputHintBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView userInputExtraHintTextView = chatUserInputHintBinding.userInputExtraHintTextView;
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView, "userInputExtraHintTextView");
        TextView textView = userInputExtraHintTextView;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            textView.setLayoutParams(layoutParams);
            ShimmerLayout userInputHintSkeleton = chatUserInputHintBinding.userInputHintSkeleton;
            Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton");
            ShimmerLayout shimmerLayout = userInputHintSkeleton;
            ViewGroup.LayoutParams layoutParams2 = shimmerLayout.getLayoutParams();
            if (layoutParams2 != null) {
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams2.height = ((Integer) animatedValue2).intValue();
                shimmerLayout.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFreeSpeakingHint$lambda$0$4$0$0(ChatUserInputHintBinding chatUserInputHintBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView userInputExtraHintTextView = chatUserInputHintBinding.userInputExtraHintTextView;
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView, "userInputExtraHintTextView");
        TextView textView = userInputExtraHintTextView;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            textView.setLayoutParams(layoutParams);
            ShimmerLayout userInputHintSkeleton = chatUserInputHintBinding.userInputHintSkeleton;
            Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton");
            ShimmerLayout shimmerLayout = userInputHintSkeleton;
            ViewGroup.LayoutParams layoutParams2 = shimmerLayout.getLayoutParams();
            if (layoutParams2 != null) {
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams2.height = ((Integer) animatedValue2).intValue();
                shimmerLayout.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFreeSpeakingHint$lambda$0$5$0$0(ChatUserInputHintBinding chatUserInputHintBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TextView userInputExtraHintTextView = chatUserInputHintBinding.userInputExtraHintTextView;
        Intrinsics.checkNotNullExpressionValue(userInputExtraHintTextView, "userInputExtraHintTextView");
        TextView textView = userInputExtraHintTextView;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            textView.setLayoutParams(layoutParams);
            ShimmerLayout userInputHintSkeleton = chatUserInputHintBinding.userInputHintSkeleton;
            Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton");
            ShimmerLayout shimmerLayout = userInputHintSkeleton;
            ViewGroup.LayoutParams layoutParams2 = shimmerLayout.getLayoutParams();
            if (layoutParams2 != null) {
                Object animatedValue2 = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                layoutParams2.height = ((Integer) animatedValue2).intValue();
                shimmerLayout.setLayoutParams(layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingHintSkeleton(boolean visible) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ShimmerLayout userInputHintSkeleton = activityChatPracticeBinding.userInputControlsView.userInputHint.userInputHintSkeleton;
        Intrinsics.checkNotNullExpressionValue(userInputHintSkeleton, "userInputHintSkeleton");
        userInputHintSkeleton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingTranslationReady(int itemIndex) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        Object findViewHolderForAdapterPosition = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(itemIndex);
        ChatMessageAdapter.TranslatableChatItemViewHolder translatableChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.TranslatableChatItemViewHolder ? (ChatMessageAdapter.TranslatableChatItemViewHolder) findViewHolderForAdapterPosition : null;
        if (translatableChatItemViewHolder != null) {
            translatableChatItemViewHolder.onTranslationReady();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayShowAudioOnlyButton(boolean showAudioOnly) {
        ActivityChatPracticeBinding activityChatPracticeBinding = null;
        if (showAudioOnly) {
            ActivityChatPracticeBinding activityChatPracticeBinding2 = this.binding;
            if (activityChatPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityChatPracticeBinding = activityChatPracticeBinding2;
            }
            activityChatPracticeBinding.showAudioOnlyButton.setImageResource(R.drawable.button_chat_show_text);
            return;
        }
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding.showAudioOnlyButton.setImageResource(R.drawable.button_chat_show_wave);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayItemsShowAudioOnlyState() {
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        int itemCount = chatMessageAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            Object findViewHolderForAdapterPosition = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i);
            ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder showAudioOnlyChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder ? (ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder) findViewHolderForAdapterPosition : null;
            if (showAudioOnlyChatItemViewHolder != null) {
                showAudioOnlyChatItemViewHolder.updateShowAudioOnlyState();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayFreeSpeakingTooltips() {
        BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ChatPracticeActivity$displayFreeSpeakingTooltips$1(this, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTryAgainTooltip(boolean visible) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        final ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        if (visible) {
            LinearLayout root = chatUserInputControlsViewBinding.tryAgainTooltip.getRoot();
            float width = ContextExtKt.getFullScreenSize(this).getWidth() / 2.0f;
            Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
            root.setTranslationX(width * ResourcesExtKt.getLayoutDirectionSign(r6));
            chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().setVisibility(0);
            chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().animate().translationX(0.0f).setDuration(200L).withLayer().start();
            return;
        }
        ViewPropertyAnimator animate = chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().animate();
        float width2 = ContextExtKt.getFullScreenSize(this).getWidth() / 2.0f;
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        animate.translationX(width2 * ResourcesExtKt.getLayoutDirectionSign(r6)).setDuration(200L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity$$ExternalSyntheticLambda59
            @Override // java.lang.Runnable
            public final void run() {
                ChatPracticeActivity.displayTryAgainTooltip$lambda$0$0(ChatUserInputControlsViewBinding.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTryAgainTooltip$lambda$0$0(ChatUserInputControlsViewBinding chatUserInputControlsViewBinding) {
        chatUserInputControlsViewBinding.tryAgainTooltip.getRoot().setVisibility(4);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTtsCompleted() {
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        int itemCount = chatMessageAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            Object findViewHolderForAdapterPosition = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i);
            ChatMessageAdapter.TextToSpeechItemViewHolder textToSpeechItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.TextToSpeechItemViewHolder ? (ChatMessageAdapter.TextToSpeechItemViewHolder) findViewHolderForAdapterPosition : null;
            if (textToSpeechItemViewHolder != null) {
                textToSpeechItemViewHolder.onTtsCompleted();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRemoteTextToSpeech(File ttsFile) {
        Intrinsics.checkNotNullParameter(ttsFile, "ttsFile");
        MediaItem fromUri = MediaItem.fromUri(Uri.fromFile(ttsFile));
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.chatPartnerAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer2 = this.chatPartnerAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.prepare();
        }
        ExoPlayer exoPlayer3 = this.chatPartnerAudioPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayLocalTextToSpeech(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextToSpeech textToSpeech = this.chatPartnerTextToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(text, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTextToSpeechStop() {
        TextToSpeech textToSpeech;
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.chatPartnerAudioPlayer;
        if (exoPlayer2 != null && exoPlayer2.isPlaying() && (exoPlayer = this.chatPartnerAudioPlayer) != null) {
            exoPlayer.stop();
        }
        TextToSpeech textToSpeech2 = this.chatPartnerTextToSpeech;
        if (textToSpeech2 == null || !textToSpeech2.isSpeaking() || (textToSpeech = this.chatPartnerTextToSpeech) == null) {
            return;
        }
        textToSpeech.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayWordsCollectionSelector() {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayLanguagesScreen() {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openLanguagesScreen(this.languagesLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayRecognitionModel(boolean visible, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        ActivityChatPracticeBinding activityChatPracticeBinding2 = null;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        TextView recognitionModelText = activityChatPracticeBinding.userInputControlsView.recognitionModelText;
        Intrinsics.checkNotNullExpressionValue(recognitionModelText, "recognitionModelText");
        recognitionModelText.setVisibility(visible ? 0 : 8);
        ActivityChatPracticeBinding activityChatPracticeBinding3 = this.binding;
        if (activityChatPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityChatPracticeBinding2 = activityChatPracticeBinding3;
        }
        activityChatPracticeBinding2.userInputControlsView.recognitionModelText.setText("Recognition Model: " + type);
    }

    private final void updateBottomPanelViewVisibility(View view, boolean visible, boolean withAnimation) {
        if (withAnimation) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            ViewParent parent = activityChatPracticeBinding.bottomPanelView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            TransitionManager.beginDelayedTransition((ViewGroup) parent, new ChangeBounds());
        }
        if (visible) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.topToBottom = -1;
            layoutParams3.bottomToBottom = 0;
            view.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if (layoutParams4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5;
        layoutParams6.topToBottom = 0;
        layoutParams6.bottomToBottom = -1;
        view.setLayoutParams(layoutParams5);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayCleanText() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.userTextView.setText(chatUserInputControlsViewBinding.userTextView.getText().toString());
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayCleanTranscription(List<String> targetSymbols) {
        Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.transcriptionView.clearFormatting();
        chatUserInputControlsViewBinding.transcriptionView.setTargetSymbols(targetSymbols);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void close() {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.close();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ChatPracticeInteractorInput chatPracticeInteractorInput = this.interactor;
        if (chatPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            chatPracticeInteractorInput = null;
        }
        chatPracticeInteractorInput.onDestroy();
        TextToSpeech textToSpeech = this.chatPartnerTextToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        TextToSpeech textToSpeech2 = this.chatPartnerTextToSpeech;
        if (textToSpeech2 != null) {
            textToSpeech2.shutdown();
        }
        this.chatPartnerTextToSpeech = null;
        ExoPlayer exoPlayer = this.chatPartnerAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.chatPartnerAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.chatPartnerAudioPlayer = null;
        TextToSpeech textToSpeech3 = this.hintsTextToSpeech;
        if (textToSpeech3 != null) {
            textToSpeech3.stop();
        }
        TextToSpeech textToSpeech4 = this.hintsTextToSpeech;
        if (textToSpeech4 != null) {
            textToSpeech4.shutdown();
        }
        this.hintsTextToSpeech = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayStopPlayingAllRecordings() {
        displayStopPlayingAllRecordingsExcluding(-1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayIssueReportModal(int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openIssueReportModal(chatId, chatDifficulty, isFreeSpeaking);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayTranscriptionResult(ProcessedPronunciationResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        activityChatPracticeBinding.userInputControlsView.transcriptionView.setPronunciationResult(result);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayLinkingResult(boolean result) {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        TextView userTextView = activityChatPracticeBinding.userInputControlsView.userTextView;
        Intrinsics.checkNotNullExpressionValue(userTextView, "userTextView");
        TextViewExtKt.setLinkingResult(userTextView, result);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayMessagesEnabledState(boolean enabled) {
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        chatMessageAdapter.setEnabled(enabled);
        ChatMessageAdapter chatMessageAdapter2 = this.chatMessageAdapter;
        if (chatMessageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter2 = null;
        }
        int itemCount = chatMessageAdapter2.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            Object findViewHolderForAdapterPosition = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i);
            ChatMessageAdapter.EnabledStateChatItemViewHolder enabledStateChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.EnabledStateChatItemViewHolder ? (ChatMessageAdapter.EnabledStateChatItemViewHolder) findViewHolderForAdapterPosition : null;
            if (enabledStateChatItemViewHolder != null) {
                enabledStateChatItemViewHolder.setEnabledState(enabled);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayWatchVideo(int watchVideoId, boolean showFavorites) {
        ChatPracticeRouterInput chatPracticeRouterInput = this.router;
        if (chatPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            chatPracticeRouterInput = null;
        }
        chatPracticeRouterInput.openWatchVideo(watchVideoId, showFavorites);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayCurrentPlaybackSpeed(ChatMessagePlaybackSpeed speed) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        chatMessageAdapter.setCurrentPlaybackSpeed(speed);
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayStopPlayingAllRecordingsExcluding(int excludingIndex) {
        ChatMessageAdapter chatMessageAdapter = this.chatMessageAdapter;
        if (chatMessageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatMessageAdapter");
            chatMessageAdapter = null;
        }
        int itemCount = chatMessageAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
            if (activityChatPracticeBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityChatPracticeBinding = null;
            }
            Object findViewHolderForAdapterPosition = activityChatPracticeBinding.chatRecyclerView.findViewHolderForAdapterPosition(i);
            ChatMessageAdapter.StopPlayingChatItemViewHolder stopPlayingChatItemViewHolder = findViewHolderForAdapterPosition instanceof ChatMessageAdapter.StopPlayingChatItemViewHolder ? (ChatMessageAdapter.StopPlayingChatItemViewHolder) findViewHolderForAdapterPosition : null;
            if (stopPlayingChatItemViewHolder != null) {
                stopPlayingChatItemViewHolder.stopPlaying(excludingIndex);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivityInput
    public void displayStopIntonationAudio() {
        ActivityChatPracticeBinding activityChatPracticeBinding = this.binding;
        if (activityChatPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityChatPracticeBinding = null;
        }
        ChatUserInputControlsViewBinding chatUserInputControlsViewBinding = activityChatPracticeBinding.userInputControlsView;
        chatUserInputControlsViewBinding.sampleIntonationPlayer.stopAudio();
        chatUserInputControlsViewBinding.userIntonationPlayer.stopAudio();
    }
}
