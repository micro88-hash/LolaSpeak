package com.lolaspeak.lolaspeak.services.analytics.mixpanel;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType;
import com.lolaspeak.lolaspeak.services.analytics.flashfund.FlashFundAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.AddWordsCollectionKind;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.JourneySectionType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.MixpanelEvent;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SettingFieldName;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.SpeakSearchType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.StudyBuddyTaskKind;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.TrainingSetting;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WordsCollectionsSourceKind;
import com.mixpanel.android.mpmetrics.MixpanelAPI;
import io.sentry.protocol.SentryStackFrame;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MixpanelAnalytics.kt */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000  \u00022\u00020\u0001:\u0002 \u0002B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J \u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J,\u0010!\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J,\u0010&\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J4\u0010+\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J(\u0010.\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J,\u0010/\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J \u00100\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00101\u001a\u000202H\u0016J \u00103\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0016J \u00104\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0016J \u00106\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u00105\u001a\u00020\fH\u0016J0\u00107\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u00105\u001a\u00020\f2\u0006\u00108\u001a\u00020\u000eH\u0016J\b\u00109\u001a\u00020\u0010H\u0016J\b\u0010:\u001a\u00020\u0010H\u0016J\u0010\u0010;\u001a\u00020\u00102\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\fH\u0016J\b\u0010@\u001a\u00020\u0010H\u0016J\b\u0010A\u001a\u00020\u0010H\u0016J\u0010\u0010B\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\fH\u0016J\u0016\u0010D\u001a\u00020\u00102\f\u0010E\u001a\b\u0012\u0004\u0012\u00020(0\u000bH\u0016J\u0016\u0010F\u001a\u00020\u00102\f\u0010E\u001a\b\u0012\u0004\u0012\u00020(0\u000bH\u0016J\u0018\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020\fH\u0016J\u0018\u0010J\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(2\u0006\u0010I\u001a\u00020\fH\u0016J\u0016\u0010K\u001a\u00020\u00102\f\u0010L\u001a\b\u0012\u0004\u0012\u00020(0\u000bH\u0016J\u0010\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\fH\u0016J\u0010\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\fH\u0016J\u0016\u0010Q\u001a\u00020\u00102\f\u0010R\u001a\b\u0012\u0004\u0012\u00020(0\u000bH\u0016J\b\u0010S\u001a\u00020\u0010H\u0016J:\u0010T\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020(2\u0006\u0010V\u001a\u00020\f2\u0006\u0010W\u001a\u00020\fH\u0016J\u001c\u0010X\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010Y\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0016J,\u0010Z\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010'\u001a\u00020(2\u0006\u0010[\u001a\u000202H\u0016J \u0010\\\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010]\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\fH\u0016J\u0012\u0010_\u001a\u00020\u00102\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\b\u0010b\u001a\u00020\u0010H\u0016J\b\u0010c\u001a\u00020\u0010H\u0016J\b\u0010d\u001a\u00020\u0010H\u0016J\u001e\u0010e\u001a\u00020\u00102\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J$\u0010g\u001a\u00020\u00102\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020(0i2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010j\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\fH\u0016J\u0012\u0010l\u001a\u00020\u00102\b\u0010k\u001a\u0004\u0018\u00010\fH\u0016J \u0010m\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010-\u001a\u00020(H\u0016J(\u0010n\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010o\u001a\u00020(2\u0006\u0010p\u001a\u00020(H\u0016J\u0010\u0010q\u001a\u00020\u00102\u0006\u0010r\u001a\u00020\fH\u0016J\u0010\u0010s\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\fH\u0016J\u0010\u0010t\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\fH\u0016J\b\u0010u\u001a\u00020\u0010H\u0016J\u0010\u0010v\u001a\u00020\u00102\u0006\u0010w\u001a\u00020\fH\u0016J\b\u0010x\u001a\u00020\u0010H\u0016J\u0010\u0010y\u001a\u00020\u00102\u0006\u0010z\u001a\u00020(H\u0016J\u0010\u0010{\u001a\u00020\u00102\u0006\u0010z\u001a\u00020(H\u0016J \u0010|\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010}\u001a\u00020~2\u0006\u0010C\u001a\u00020(H\u0016J\u0018\u0010\u007f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\fH\u0016J\u0011\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u0010}\u001a\u00020~H\u0016J\u0011\u0010\u0081\u0001\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\fH\u0016J\t\u0010\u0082\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010\u0083\u0001\u001a\u00020\u00102\u0006\u0010}\u001a\u00020~H\u0016J\t\u0010\u0084\u0001\u001a\u00020\u0010H\u0016J\t\u0010\u0085\u0001\u001a\u00020\u0010H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0010H\u0016J+\u0010\u0087\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J3\u0010\u008a\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010-\u001a\u0002022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J4\u0010\u008b\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010k\u001a\u00020\f2\u0007\u0010\u008c\u0001\u001a\u00020\fH\u0016J+\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010-\u001a\u000202H\u0016J#\u0010\u008e\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0016J#\u0010\u008f\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0016J#\u0010\u0090\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0016J+\u0010\u0091\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010k\u001a\u00020\fH\u0016J+\u0010\u0092\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010k\u001a\u00020\fH\u0016J+\u0010\u0093\u0001\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\f2\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0006\u0010C\u001a\u00020\f2\u0006\u0010-\u001a\u000202H\u0016J\t\u0010\u0094\u0001\u001a\u00020\u0010H\u0016J\t\u0010\u0095\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010\u0096\u0001\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\fH\u0016J\u001a\u0010\u0097\u0001\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\f2\u0007\u0010\u0098\u0001\u001a\u00020\fH\u0016J#\u0010\u0099\u0001\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\f2\u0007\u0010\u009a\u0001\u001a\u00020\f2\u0007\u0010\u009b\u0001\u001a\u00020\fH\u0016J#\u0010\u009c\u0001\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\f2\u0007\u0010\u0098\u0001\u001a\u00020\f2\u0007\u0010\u009d\u0001\u001a\u00020\fH\u0016J,\u0010\u009e\u0001\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\f2\u0007\u0010\u0098\u0001\u001a\u00020\f2\u0007\u0010\u009f\u0001\u001a\u00020\f2\u0007\u0010 \u0001\u001a\u00020\fH\u0016J\u0012\u0010¡\u0001\u001a\u00020\u00102\u0007\u0010¢\u0001\u001a\u00020(H\u0016J\u0011\u0010£\u0001\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\fH\u0016J\u0012\u0010¤\u0001\u001a\u00020\u00102\u0007\u0010¥\u0001\u001a\u00020(H\u0016J\u0012\u0010¦\u0001\u001a\u00020\u00102\u0007\u0010¥\u0001\u001a\u00020(H\u0016J\u0011\u0010§\u0001\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010¨\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010©\u0001\u001a\u00020\u00102\u0007\u0010ª\u0001\u001a\u00020(H\u0016J\t\u0010«\u0001\u001a\u00020\u0010H\u0016J\t\u0010¬\u0001\u001a\u00020\u0010H\u0016J+\u0010\u00ad\u0001\u001a\u00020\u00102\u0007\u0010®\u0001\u001a\u00020\f2\u0007\u0010¯\u0001\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0016J\u0011\u0010°\u0001\u001a\u00020\u00102\u0006\u0010w\u001a\u00020\fH\u0016J\t\u0010±\u0001\u001a\u00020\u0010H\u0016J\t\u0010²\u0001\u001a\u00020\u0010H\u0016J\u001b\u0010³\u0001\u001a\u00020\u00102\u0007\u0010®\u0001\u001a\u00020\f2\u0007\u0010¯\u0001\u001a\u00020(H\u0016J+\u0010´\u0001\u001a\u00020\u00102\u0007\u0010®\u0001\u001a\u00020\f2\u0007\u0010¯\u0001\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0016J\u0011\u0010µ\u0001\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0011\u0010¶\u0001\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010·\u0001\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030¸\u0001H\u0016J\t\u0010¹\u0001\u001a\u00020\u0010H\u0016J\t\u0010º\u0001\u001a\u00020\u0010H\u0016J\t\u0010»\u0001\u001a\u00020\u0010H\u0016J\t\u0010¼\u0001\u001a\u00020\u0010H\u0016J\t\u0010½\u0001\u001a\u00020\u0010H\u0016J\t\u0010¾\u0001\u001a\u00020\u0010H\u0016J\t\u0010¿\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010À\u0001\u001a\u00020\u00102\u0007\u0010Á\u0001\u001a\u00020\fH\u0016J\t\u0010Â\u0001\u001a\u00020\u0010H\u0016J\t\u0010Ã\u0001\u001a\u00020\u0010H\u0016J\t\u0010Ä\u0001\u001a\u00020\u0010H\u0016J\u001a\u0010Å\u0001\u001a\u00020\u00102\u0006\u0010P\u001a\u00020(2\u0007\u0010Æ\u0001\u001a\u00020(H\u0016J\t\u0010Ç\u0001\u001a\u00020\u0010H\u0016J\t\u0010È\u0001\u001a\u00020\u0010H\u0016J\t\u0010É\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010Ê\u0001\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(H\u0016J\t\u0010Ë\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010Ì\u0001\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(H\u0016J\u0011\u0010Í\u0001\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(H\u0016J\t\u0010Î\u0001\u001a\u00020\u0010H\u0016J\t\u0010Ï\u0001\u001a\u00020\u0010H\u0016J\u0013\u0010Ð\u0001\u001a\u00020\u00102\b\u0010C\u001a\u0004\u0018\u00010\fH\u0016J\t\u0010Ñ\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010Ò\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020(H\u0016J\t\u0010Ó\u0001\u001a\u00020\u0010H\u0016J\t\u0010Ô\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010Õ\u0001\u001a\u00020\u00102\u0006\u0010H\u001a\u00020(H\u0016J\t\u0010Ö\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010×\u0001\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\fH\u0016J\t\u0010Ø\u0001\u001a\u00020\u0010H\u0016J\u001b\u0010Ù\u0001\u001a\u00020\u00102\u0007\u0010Ú\u0001\u001a\u00020\f2\u0007\u0010\u001a\u001a\u00030Û\u0001H\u0016J\u001b\u0010Ü\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010\u001a\u001a\u00030Û\u0001H\u0016J\u0012\u0010Ý\u0001\u001a\u00020\u00102\u0007\u0010\u001a\u001a\u00030Û\u0001H\u0016J\u0012\u0010Þ\u0001\u001a\u00020\u00102\u0007\u0010Ú\u0001\u001a\u00020\fH\u0016J\u0011\u0010ß\u0001\u001a\u00020\u00102\u0006\u0010}\u001a\u00020\fH\u0016J\u0011\u0010à\u0001\u001a\u00020\u00102\u0006\u0010}\u001a\u00020\fH\u0016J\u0011\u0010á\u0001\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010â\u0001\u001a\u00020\u0010H\u0016J\u0018\u0010ã\u0001\u001a\u00020\u00102\r\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u001b\u0010å\u0001\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030æ\u00012\u0007\u0010ç\u0001\u001a\u00020\u000eH\u0016J\u0012\u0010è\u0001\u001a\u00020\u00102\u0007\u0010é\u0001\u001a\u00020\u000eH\u0016J\t\u0010ê\u0001\u001a\u00020\u0010H\u0016J\t\u0010ë\u0001\u001a\u00020\u0010H\u0016J\u0011\u0010ì\u0001\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010í\u0001\u001a\u00020\u00102\u0007\u0010}\u001a\u00030î\u0001H\u0016J\t\u0010ï\u0001\u001a\u00020\u0010H\u0016J\t\u0010ð\u0001\u001a\u00020\u0010H\u0016J\t\u0010ñ\u0001\u001a\u00020\u0010H\u0016J\t\u0010ò\u0001\u001a\u00020\u0010H\u0016J\t\u0010ó\u0001\u001a\u00020\u0010H\u0016J\t\u0010ô\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010õ\u0001\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030ö\u0001H\u0016J\t\u0010÷\u0001\u001a\u00020\u0010H\u0016J\u0012\u0010ø\u0001\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030ö\u0001H\u0016J\t\u0010ù\u0001\u001a\u00020\u0010H\u0016J\t\u0010ú\u0001\u001a\u00020\u0010H\u0016J\t\u0010û\u0001\u001a\u00020\u0010H\u0016J\t\u0010ü\u0001\u001a\u00020\u0010H\u0016J\t\u0010ý\u0001\u001a\u00020\u0010H\u0016J\t\u0010þ\u0001\u001a\u00020\u0010H\u0016J\t\u0010ÿ\u0001\u001a\u00020\u0010H\u0016J\t\u0010\u0080\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0081\u0002\u001a\u00020\u0010H\u0016J\u0012\u0010\u0082\u0002\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030\u0083\u0002H\u0016J\u0012\u0010\u0084\u0002\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030\u0083\u0002H\u0016J\t\u0010\u0085\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0086\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0087\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0088\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0089\u0002\u001a\u00020\u0010H\u0016J\u0012\u0010\u008a\u0002\u001a\u00020\u00102\u0007\u0010\u0018\u001a\u00030\u008b\u0002H\u0016J\t\u0010\u008c\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u008d\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u008e\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u008f\u0002\u001a\u00020\u0010H\u0016J\t\u0010\u0090\u0002\u001a\u00020\u0010H\u0016J\u0012\u0010\u0091\u0002\u001a\u00020\u00102\u0007\u0010\u001a\u001a\u00030\u0092\u0002H\u0016J\t\u0010\u0093\u0002\u001a\u00020\u0010H\u0016J\u0011\u0010\u0094\u0002\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\fH\u0016J\u0012\u0010\u0095\u0002\u001a\u00020\u00102\u0007\u0010\u0096\u0002\u001a\u00020\u000eH\u0016JQ\u0010\u0097\u0002\u001a\u00020\u00102\u0007\u0010\u0098\u0002\u001a\u00020\f2\u0007\u0010\u0099\u0002\u001a\u0002022\u0007\u0010\u009a\u0002\u001a\u0002022\u0007\u0010\u009b\u0002\u001a\u0002022\u0007\u0010\u009c\u0002\u001a\u0002022\u0007\u0010\u009d\u0002\u001a\u00020(2\u0007\u0010\u009e\u0002\u001a\u00020(2\u0007\u0010\u009f\u0002\u001a\u000202H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¡\u0002"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalytics;", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mixpanel", "Lcom/mixpanel/android/mpmetrics/MixpanelAPI;", "flashFund", "Lcom/lolaspeak/lolaspeak/services/analytics/flashfund/FlashFundAnalytics;", "inactiveEvents", "", "", "mixpanelEnabled", "", "setInactiveEvents", "", "setMixpanelEnabled", "enabled", "trackEvent", "event", "props", "Lorg/json/JSONObject;", "APPLICATION_PERMISSIONS", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "type", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsType;", "result", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/PermissionsResult;", "ONBOARDING_STARTED", "ONBOARDING_SEEK", "ONBOARDING_COMPLETED", "EPISODE_START", "episodeName", "courseName", "episodeMode", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/EpisodeMode;", "EPISODE_TRAINING_SETTING", "segmentIndex", "", "trainingSetting", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/TrainingSetting;", "EPISODE_FINISH", "actionMode", "quality", "REVIEW_STARTED", "REVIEW_FINISHED", "REVIEW_AUDIO_WAS_PROCESSED", "processingDuration", "", "PAYWALL_VIEW", "PAYWALL_PRESS_PURCHASE", "duration", "PAYWALL_PURCHASE_COMPLETED", "PAYWALL_TAPPED_OPTION", "isRepeatTap", "PAYWALL_CLOSE", "PAYWALL_SCROLL", "SETTINGS_PRESS_FIELD", "fieldName", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SettingFieldName;", "FIRST_LAUNCH_LANGUAGE_SELECTED", "language", "FIRST_LAUNCH_NAME_SENT", "FIRST_LAUNCH_SKIP", "FIRST_LAUNCH_LEVEL_SELECTED", "level", "FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED", "ids", "FIRST_LAUNCH_REASON_OPTIONS_SELECTED", "FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED", "id", "title", "FIRST_LAUNCH_AGE_SELECTED", "FIRST_LAUNCH_TOPICS_SELECTED", "topics", "FIRST_LAUNCH_GOAL_SELECTED", "goal", "FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED", "time", "FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED", "chosenOptions", "FIRST_LAUNCH_START_PERSONALIZATION", "TIPS_SEGMENT_FINISHED", "tipName", "segmentText", "recognizedText", "EPISODE_TRAINING_SETTING_OPENED", "EPISODE_VIDEO_SETTING_OPENED", "EPISODE_VIDEO_SPEED_CHANGED", "speed", "EPISODE_INFO_OPENED", "APPLICATION_OPENED_NOTIFICATION", "text", "JOURNEY_TAB_OPENED", "section", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/JourneySectionType;", "JOURNEY_UNIT_COMPLETED", "JOURNEY_SECTION_COMPLETED", "JOURNEY_VIEW_SECTION_LIST", "PRONUNCIATION_OPENED", "phrases", "PRONUNCIATION_CLOSED", "qualities", "", "PRONUNCIATION_RECORD_LISTENED", "phrase", "PRONUNCIATION_TRANSLATION_VIEWED", "PRONUNCIATION_SCORE_VIEW", "PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS", "intonation", "fluency", "PRONUNCIATION_SCORE_LISTEN_SAMPLE", "sampleKind", "PRONUNCIATION_SCORE_CLOSE", "PRONUNCIATION_SCORE_SKIP", "WATCH_TAB_OPENED", "WATCH_PACK_OPENED", "packName", "RECENT_VIEW", "ACHIEVEMENTS_VIEW_TODAY_COMPLETED", "days", "ACHIEVEMENTS_SHARE_TODAY_COMPLETED", "ACHIEVEMENTS_VIEW_ACHIEVEMENT", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "ACHIEVEMENTS_VIEW_LOSCAR", "ACHIEVEMENTS_SHARE_ACHIEVEMENT", "ACHIEVEMENTS_SHARE_LOSCAR", "ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST", "ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST", "ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST", "PROGRESS_VIEW", "SETTINGS_VIEW", "CHATS_STARTED_TOPIC", "partner", "topic", "CHATS_FINISHED_TOPIC", "CHATS_PLAYED_RECORDED_PHRASE", "mode", "CHATS_TAPPED_FINISH", "CHATS_TAPPED_CONTINUE", "CHATS_TAPPED_START_OVER", "CHATS_TAPPED_CLOSE", "CHATS_TAPPED_NATIVE_PHRASE", "CHATS_TAPPED_EXERCISE_TRANSLATE", "CHATS_TAPPED_TRY_AGAIN_REWARD", "CHATS_TAPPED_READ_MODE", "CHATS_TAPPED_LISTEN_MODE", "PRONUNCIATION_DETAILS_VIEW", "PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD", "word", "PRONUNCIATION_DETAILS_SCROLL_WORD", "fromWord", "toWord", "PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL", "symbol", "PRONUNCIATION_DETAILS_SCROLL_SYMBOL", "fromSymbol", "toSymbol", "SETTINGS_CHANGED_ICON", "iconId", "SETTINGS_LEVEL_SELECTED", "FAVORITES_DELETE_WORD", "favoriteId", "FAVORITES_VOICEOVER_TAPPED", "FAVORITES_WORDS_ADDED", "FAQ_VIEW", "FAQ_TOPIC", "topicId", "FAQ_QUESTION", "WORDS_VIEW", "WORDS_START_DAILY_PRACTICE", "difficulty", "wordsCount", "WORDS_VIEW_PACK", "WORDS_VIEW_IN_PROGRESS_LIST", "WORDS_VIEW_LEARNED", "WORDS_CHANGE_DAILY", "WORDS_VIEW_DAILY_PRACTICE_RESULT", "WIDGET_ADD", "WIDGET_SKIP", "WIDGET_APP_OPENED", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WidgetAppOpenedSource;", "WIDGET_WORD_SKIP", "VOCABULARY_TEST_START", "VOCABULARY_TEST_SKIP", "VOCABULARY_TEST_VIEW_RESULT", "VOCABULARY_TEST_COMPLETE", "GRAMMAR_TEST_START", "GRAMMAR_TEST_SKIP", "GRAMMAR_TEST_VIEW_RESULT", "cefrScore", "GRAMMAR_TEST_PRESS_CLOSE", "LEXICAL_TEST_START", "LEXICAL_TEST_SKIP", "LEXICAL_TEST_VIEW_RESULT", "correct", "LEXICAL_TEST_PRESS_CLOSE", "SPEAK_VIEW", "SPEAK_AI_CHATS_VIEW", "SPEAK_AI_CHATS_TOPIC_VIEW", "SPEAK_EXPERIENCES_VIEW", "SPEAK_EXPERIENCES_EPISODE_LIST", "SPEAK_EXPERIENCES_COURSE_DETAILS", "SPEAK_PRONUNCIATION_VIEW", "SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW", "SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY", "SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW", "SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY", "SPEAK_PRONUNCIATION_FILTER_RESET", "SPEAK_READING_CHATS_VIEW", "SPEAK_READING_CHATS_PARTNER_TAP", "SPEAK_READING_CHATS_DIFFICULTY_VIEW", "SPEAK_READING_CHATS_DIFFICULTY_APPLY", "SPEAK_SEARCH_OPEN_SEARCH", "SPEAK_SEARCH_PRESS_SEARCH", "searchText", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/SpeakSearchType;", "SPEAK_SEARCH_RETURN_RESULT", "SPEAK_SEARCH_START_PRACTICE", "SPEAK_SEARCH_PRESS_SUGGESTION", "JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL", "JOURNEY_SETTINGS_DISABLED_KIND", "JOURNEY_SETTINGS_OPEN_FULL_SCREEN", "JOURNEY_SETTINGS_CLOSE_FULL_SCREEN", "JOURNEY_SETTINGS_SAVE_DISABLED_KINDS", "kinds", "WORDS_COLLECTIONS_VIEW_COLLECTION_LIST", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WordsCollectionsSourceKind;", "isAdding", "WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING", "isEditing", "WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING", "WORDS_COLLECTIONS_SAVE_COLLECTION", "WORDS_COLLECTIONS_VIEW_USER_COLLECTION", "WORDS_COLLECTIONS_ADD_WORD", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/AddWordsCollectionKind;", "GET_STARTED_VIEW", "GET_STARTED_TAPPED_GET_STARTED", "GET_STARTED_TAPPED_SIGN_IN", "GET_STARTED_TAPPED_CLOSE", "LEADERBOARD_FINISHED_WEEK_VIEW", "LEADERBOARD_FINISHED_WEEK_CLOSE", "LEADERBOARD_JOIN_VIEW", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/LeaderboardSource;", "LEADERBOARD_JOIN_CLOSE", "LEADERBOARD_TABLE_VIEW", "LEADERBOARD_TABLE_CLOSE", "LEADERBOARD_USER_INFO_VIEW", "LEADERBOARD_USER_INFO_CLOSE", "LEADERBOARD_USER_INFO_GENERATE_NAME", "LEADERBOARD_USER_INFO_SAVE", "BUDDY_OPEN", "BUDDY_CLOSE", "BUDDY_START_PRACTICE", "BUDDY_START_PHRASES", "BUDDY_HINT", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/StudyBuddyTaskKind;", "BUDDY_PAUSE", "BUDDY_MISTAKE_DETAILS", "BUDDY_VIEW_RESULTS", "BUDDY_NEXT_PRACTICE", "BUDDY_START_OVER", "GRAMMAR_TAB_OPEN", "GRAMMAR_VIEW_THEORY", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/GrammarExerciseSource;", "GRAMMAR_START_EXERCISES", "GRAMMAR_VIEW_EXERCISES_RESULT", "GRAMMAR_START_SPEAKING", "GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS", "GRAMMAR_VIEW_SPEAKING_RESULT", "GRAMMAR_PRESS_NEXT_PRACTICE", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarExerciseType;", "GRAMMAR_FEEDBACK_SHOWN", "GRAMMAR_LEVEL_CHANGE", "AB_TEST_ANDROID_PAYWALL_JAN_12_26", "isNew", "AI_SPEAKING_RECOGNITION_TEST", "recognitionModel", "recognitionTime", "userRecordedAudioTime", "phraseReRecordRate", "maxRecognitionTime", "phraseAttempts", "phraseSent", "avgRecognitionPerAttempt", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MixpanelAnalytics implements MixpanelAnalyticsInput {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FlashFundAnalytics flashFund;
    private List<String> inactiveEvents;
    private final MixpanelAPI mixpanel;
    private boolean mixpanelEnabled;

    public /* synthetic */ MixpanelAnalytics(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private MixpanelAnalytics(Context context) {
        this.inactiveEvents = CollectionsKt.emptyList();
        this.mixpanelEnabled = true;
        MixpanelAPI mixpanelAPI = MixpanelAPI.getInstance(context, BuildConfig.MIXPANEL_TOKEN, false);
        Intrinsics.checkNotNullExpressionValue(mixpanelAPI, "getInstance(...)");
        this.mixpanel = mixpanelAPI;
        this.flashFund = new FlashFundAnalytics(context);
    }

    /* compiled from: MixpanelAnalytics.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalytics$Companion;", "", "<init>", "()V", "createInstance", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "context", "Landroid/content/Context;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MixpanelAnalyticsInput createInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new MixpanelAnalytics(context, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void setInactiveEvents(List<String> inactiveEvents) {
        Intrinsics.checkNotNullParameter(inactiveEvents, "inactiveEvents");
        this.inactiveEvents = inactiveEvents;
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void setMixpanelEnabled(boolean enabled) {
        this.mixpanelEnabled = enabled;
    }

    private final void trackEvent(String event, JSONObject props) {
        if (this.inactiveEvents.contains(event)) {
            return;
        }
        if (this.mixpanelEnabled) {
            this.mixpanel.track(event, props);
        }
        this.flashFund.track(event, props);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void APPLICATION_PERMISSIONS(Source source, PermissionsType type, PermissionsResult result) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            jSONObject.put("result", result);
            trackEvent(MixpanelEvent.APPLICATION_PERMISSIONS, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ONBOARDING_STARTED() {
        trackEvent(MixpanelEvent.ONBOARDING_STARTED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ONBOARDING_SEEK() {
        trackEvent(MixpanelEvent.ONBOARDING_SEEK, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ONBOARDING_COMPLETED() {
        trackEvent(MixpanelEvent.ONBOARDING_COMPLETED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_START(String episodeName, String courseName, EpisodeMode episodeMode, Source source) {
        Intrinsics.checkNotNullParameter(episodeMode, "episodeMode");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("episodeMode", episodeMode);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.EPISODE_START, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_TRAINING_SETTING(String episodeName, String courseName, int segmentIndex, TrainingSetting trainingSetting) {
        Intrinsics.checkNotNullParameter(trainingSetting, "trainingSetting");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("segmentIndex", segmentIndex);
            jSONObject.put("trainingSetting", trainingSetting);
            trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_FINISH(String episodeName, String courseName, boolean actionMode, int quality, Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("actionMode", actionMode);
            jSONObject.put("quality", quality);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.EPISODE_FINISH, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void REVIEW_STARTED(String episodeName, String courseName, EpisodeMode episodeMode, Source source) {
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        Intrinsics.checkNotNullParameter(episodeMode, "episodeMode");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("episodeMode", episodeMode);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.REVIEW_STARTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void REVIEW_FINISHED(String episodeName, String courseName, EpisodeMode episodeMode, Source source) {
        Intrinsics.checkNotNullParameter(episodeMode, "episodeMode");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("episodeMode", episodeMode);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.REVIEW_FINISHED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void REVIEW_AUDIO_WAS_PROCESSED(String episodeName, String courseName, float processingDuration) {
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("processingDuration", processingDuration);
            trackEvent(MixpanelEvent.REVIEW_AUDIO_WAS_PROCESSED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_VIEW(Source source, String type, String episodeName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.PAYWALL_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_PRESS_PURCHASE(Source source, String type, String duration) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(duration, "duration");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            jSONObject.put("duration", duration);
            trackEvent(MixpanelEvent.PAYWALL_PRESS_PURCHASE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_PURCHASE_COMPLETED(Source source, String type, String duration) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(duration, "duration");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            jSONObject.put("duration", duration);
            trackEvent(MixpanelEvent.PAYWALL_PURCHASE_COMPLETED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_TAPPED_OPTION(Source source, String type, String episodeName, String duration, boolean isRepeatTap) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intrinsics.checkNotNullParameter(duration, "duration");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            jSONObject.put("duration", duration);
            jSONObject.put("isRepeatTap", isRepeatTap);
            trackEvent(MixpanelEvent.PAYWALL_TAPPED_OPTION, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_CLOSE() {
        trackEvent(MixpanelEvent.PAYWALL_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PAYWALL_SCROLL() {
        trackEvent(MixpanelEvent.PAYWALL_SCROLL, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SETTINGS_PRESS_FIELD(SettingFieldName fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fieldName", fieldName);
            trackEvent(MixpanelEvent.SETTINGS_PRESS_FIELD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_LANGUAGE_SELECTED(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("language", language);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_LANGUAGE_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_NAME_SENT() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_NAME_SENT, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_SKIP() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_SKIP, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_LEVEL_SELECTED(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_LEVEL_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED(List<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ids", ids);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_SOURCE_OPTIONS_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_REASON_OPTIONS_SELECTED(List<Integer> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ids", ids);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_REASON_OPTIONS_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED(int id, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            jSONObject.put("title", title);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_HOW_YOU_FIND_US_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_AGE_SELECTED(int id, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            jSONObject.put("title", title);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_AGE_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_TOPICS_SELECTED(List<Integer> topics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("topics", topics);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_TOPICS_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_GOAL_SELECTED(String goal) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("goal", goal);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_GOAL_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("notificationTime", time);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_NOTIFICATIONS_TIME_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED(List<Integer> chosenOptions) {
        Intrinsics.checkNotNullParameter(chosenOptions, "chosenOptions");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("chosenOptions", chosenOptions);
            trackEvent(MixpanelEvent.FIRST_LAUNCH_STRUGGLE_OPTIONS_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FIRST_LAUNCH_START_PERSONALIZATION() {
        trackEvent(MixpanelEvent.FIRST_LAUNCH_START_PERSONALIZATION, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void TIPS_SEGMENT_FINISHED(String tipName, String episodeName, int segmentIndex, int quality, String segmentText, String recognizedText) {
        Intrinsics.checkNotNullParameter(tipName, "tipName");
        Intrinsics.checkNotNullParameter(segmentText, "segmentText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("tipName", tipName);
            jSONObject.put("segmentIndex", segmentIndex);
            jSONObject.put("quality", quality);
            jSONObject.put("segmentText", segmentText);
            jSONObject.put("recognizedText", recognizedText);
            trackEvent(MixpanelEvent.TIPS_SEGMENT_FINISHED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_TRAINING_SETTING_OPENED(String courseName, String episodeName) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            trackEvent(MixpanelEvent.EPISODE_TRAINING_SETTING_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_VIDEO_SETTING_OPENED(String courseName, String episodeName) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            trackEvent(MixpanelEvent.EPISODE_VIDEO_SETTING_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_VIDEO_SPEED_CHANGED(String courseName, String episodeName, int segmentIndex, float speed) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("segmentIndex", segmentIndex);
            jSONObject.put("speed", speed);
            trackEvent(MixpanelEvent.EPISODE_VIDEO_SPEED_CHANGED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void EPISODE_INFO_OPENED(String courseName, String episodeName, Source source) {
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("courseName", courseName);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.EPISODE_INFO_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void APPLICATION_OPENED_NOTIFICATION(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", text);
            trackEvent(MixpanelEvent.APPLICATION_OPENED_NOTIFICATION, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_TAB_OPENED(JourneySectionType section) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("section", section);
            trackEvent(MixpanelEvent.JOURNEY_TAB_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_UNIT_COMPLETED() {
        trackEvent(MixpanelEvent.JOURNEY_UNIT_COMPLETED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SECTION_COMPLETED() {
        trackEvent(MixpanelEvent.JOURNEY_SECTION_COMPLETED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_VIEW_SECTION_LIST() {
        trackEvent(MixpanelEvent.JOURNEY_VIEW_SECTION_LIST, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_OPENED(List<String> phrases, Source source) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrases", phrases);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.PRONUNCIATION_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_CLOSED(Map<String, Integer> qualities, Source source) {
        Intrinsics.checkNotNullParameter(qualities, "qualities");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("qualities", new JSONObject(qualities));
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.PRONUNCIATION_CLOSED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_RECORD_LISTENED(String phrase) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            trackEvent(MixpanelEvent.PRONUNCIATION_RECORD_LISTENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_TRANSLATION_VIEWED(String phrase) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            trackEvent(MixpanelEvent.PRONUNCIATION_TRANSLATION_VIEWED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_SCORE_VIEW(String courseName, String episodeName, int quality) {
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseName", courseName);
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("quality", quality);
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS(String courseName, String episodeName, int intonation, int fluency) {
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseName", courseName);
            jSONObject.put("episodeName", episodeName);
            jSONObject.put("intonation", intonation);
            jSONObject.put("fluency", fluency);
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_VIEW_ADVANCED_METRICS, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_SCORE_LISTEN_SAMPLE(String sampleKind) {
        Intrinsics.checkNotNullParameter(sampleKind, "sampleKind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sampleKind", sampleKind);
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_LISTEN_SAMPLE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_SCORE_CLOSE(String episodeName) {
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_CLOSE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_SCORE_SKIP(String episodeName) {
        Intrinsics.checkNotNullParameter(episodeName, "episodeName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("episodeName", episodeName);
            trackEvent(MixpanelEvent.PRONUNCIATION_SCORE_SKIP, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WATCH_TAB_OPENED() {
        trackEvent(MixpanelEvent.WATCH_TAB_OPENED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WATCH_PACK_OPENED(String packName) {
        Intrinsics.checkNotNullParameter(packName, "packName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packName", packName);
            trackEvent(MixpanelEvent.WATCH_PACK_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void RECENT_VIEW() {
        trackEvent(MixpanelEvent.RECENT_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_TODAY_COMPLETED(int days) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("days", days);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_SHARE_TODAY_COMPLETED(int days) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("days", days);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_TODAY_COMPLETED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_ACHIEVEMENT(Source source, AchievementKind kind, int level) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("kind", kind);
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_ACHIEVEMENT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_LOSCAR(Source source, String courseName) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("courseName", courseName);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_LOSCAR, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_SHARE_ACHIEVEMENT(AchievementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kind", kind);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_ACHIEVEMENT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_SHARE_LOSCAR(String courseName) {
        Intrinsics.checkNotNullParameter(courseName, "courseName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseName", courseName);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_SHARE_LOSCAR, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST() {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_TODAY_COMPLETED_AWARD_PROGRESS_LIST, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(AchievementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kind", kind);
            trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST() {
        trackEvent(MixpanelEvent.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PROGRESS_VIEW() {
        trackEvent(MixpanelEvent.PROGRESS_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SETTINGS_VIEW() {
        trackEvent(MixpanelEvent.SETTINGS_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_STARTED_TOPIC(String partner, String topic, String level, Source source) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.CHATS_STARTED_TOPIC, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_FINISHED_TOPIC(String partner, String topic, String level, float quality, Source source) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("quality", Float.valueOf(quality));
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.CHATS_FINISHED_TOPIC, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_PLAYED_RECORDED_PHRASE(String partner, String topic, String level, String phrase, String mode) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(mode, "mode");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("phrase", phrase);
            jSONObject.put("mode", mode);
            trackEvent(MixpanelEvent.CHATS_PLAYED_RECORDED_PHRASE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_FINISH(String partner, String topic, String level, float quality) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("quality", Float.valueOf(quality));
            trackEvent(MixpanelEvent.CHATS_TAPPED_FINISH, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_CONTINUE(String partner, String topic, String level) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.CHATS_TAPPED_CONTINUE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_START_OVER(String partner, String topic, String level) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.CHATS_TAPPED_START_OVER, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_CLOSE(String partner, String topic, String level) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.CHATS_TAPPED_CLOSE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_NATIVE_PHRASE(String partner, String topic, String level, String phrase) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("phrase", phrase);
            trackEvent(MixpanelEvent.CHATS_TAPPED_NATIVE_PHRASE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_EXERCISE_TRANSLATE(String partner, String topic, String level, String phrase) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("phrase", phrase);
            trackEvent(MixpanelEvent.CHATS_TAPPED_EXERCISE_TRANSLATE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_TRY_AGAIN_REWARD(String partner, String topic, String level, float quality) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("partner", partner);
            jSONObject.put("topic", topic);
            jSONObject.put("level", level);
            jSONObject.put("quality", Float.valueOf(quality));
            trackEvent(MixpanelEvent.CHATS_TAPPED_TRY_AGAIN_REWARD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_READ_MODE() {
        trackEvent(MixpanelEvent.CHATS_TAPPED_READ_MODE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void CHATS_TAPPED_LISTEN_MODE() {
        trackEvent(MixpanelEvent.CHATS_TAPPED_LISTEN_MODE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_DETAILS_VIEW(String phrase) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(String phrase, String word) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(word, "word");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            jSONObject.put("word", word);
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_DETAILS_SCROLL_WORD(String phrase, String fromWord, String toWord) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(fromWord, "fromWord");
        Intrinsics.checkNotNullParameter(toWord, "toWord");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            jSONObject.put("fromWord", fromWord);
            jSONObject.put("toWord", toWord);
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_WORD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(String phrase, String word, String symbol) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            jSONObject.put("word", word);
            jSONObject.put(SentryStackFrame.JsonKeys.SYMBOL, symbol);
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void PRONUNCIATION_DETAILS_SCROLL_SYMBOL(String phrase, String word, String fromSymbol, String toSymbol) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(fromSymbol, "fromSymbol");
        Intrinsics.checkNotNullParameter(toSymbol, "toSymbol");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("phrase", phrase);
            jSONObject.put("word", word);
            jSONObject.put("fromSymbol", fromSymbol);
            jSONObject.put("toSymbol", toSymbol);
            trackEvent(MixpanelEvent.PRONUNCIATION_DETAILS_SCROLL_SYMBOL, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SETTINGS_CHANGED_ICON(int iconId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("iconID", iconId);
            trackEvent(MixpanelEvent.SETTINGS_CHANGED_ICON, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SETTINGS_LEVEL_SELECTED(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.SETTINGS_LEVEL_SELECTED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAVORITES_DELETE_WORD(int favoriteId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("favoriteID", favoriteId);
            trackEvent(MixpanelEvent.FAVORITES_DELETE_WORD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAVORITES_VOICEOVER_TAPPED(int favoriteId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("favoriteID", favoriteId);
            trackEvent(MixpanelEvent.FAVORITES_VOICEOVER_TAPPED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAVORITES_WORDS_ADDED(JSONObject props) {
        Intrinsics.checkNotNullParameter(props, "props");
        trackEvent(MixpanelEvent.FAVORITES_WORDS_ADDED, props);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAQ_VIEW() {
        trackEvent(MixpanelEvent.FAQ_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAQ_TOPIC(int topicId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", topicId);
            trackEvent(MixpanelEvent.FAQ_TOPIC, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void FAQ_QUESTION() {
        trackEvent(MixpanelEvent.FAQ_QUESTION, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_VIEW() {
        trackEvent(MixpanelEvent.WORDS_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_START_DAILY_PRACTICE(String difficulty, int wordsCount, Source source, String type) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("difficulty", difficulty);
            jSONObject.put("wordsCount", wordsCount);
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.WORDS_START_DAILY_PRACTICE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_VIEW_PACK(String packName) {
        Intrinsics.checkNotNullParameter(packName, "packName");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packName", packName);
            trackEvent(MixpanelEvent.WORDS_VIEW_PACK, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_VIEW_IN_PROGRESS_LIST() {
        trackEvent(MixpanelEvent.WORDS_VIEW_IN_PROGRESS_LIST, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_VIEW_LEARNED() {
        trackEvent(MixpanelEvent.WORDS_VIEW_LEARNED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_CHANGE_DAILY(String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("difficulty", difficulty);
            jSONObject.put("wordsCount", wordsCount);
            trackEvent(MixpanelEvent.WORDS_CHANGE_DAILY, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_VIEW_DAILY_PRACTICE_RESULT(String difficulty, int wordsCount, Source source, String type) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("difficulty", difficulty);
            jSONObject.put("wordsCount", wordsCount);
            jSONObject.put("source", source);
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.WORDS_VIEW_DAILY_PRACTICE_RESULT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WIDGET_ADD(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.WIDGET_ADD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WIDGET_SKIP(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.WIDGET_SKIP, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WIDGET_APP_OPENED(WidgetAppOpenedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.WIDGET_APP_OPENED, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WIDGET_WORD_SKIP() {
        trackEvent(MixpanelEvent.WIDGET_WORD_SKIP, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void VOCABULARY_TEST_START() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_START, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void VOCABULARY_TEST_SKIP() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_SKIP, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void VOCABULARY_TEST_VIEW_RESULT() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_VIEW_RESULT, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void VOCABULARY_TEST_COMPLETE() {
        trackEvent(MixpanelEvent.VOCABULARY_TEST_COMPLETE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_TEST_START() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_START, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_TEST_SKIP() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_SKIP, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_TEST_VIEW_RESULT(String cefrScore) {
        Intrinsics.checkNotNullParameter(cefrScore, "cefrScore");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("CEFR", cefrScore);
            trackEvent(MixpanelEvent.GRAMMAR_TEST_VIEW_RESULT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_TEST_PRESS_CLOSE() {
        trackEvent(MixpanelEvent.GRAMMAR_TEST_PRESS_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEXICAL_TEST_START() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_START, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEXICAL_TEST_SKIP() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_SKIP, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEXICAL_TEST_VIEW_RESULT(int time, int correct) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Time", time);
            jSONObject.put("Correct", correct);
            trackEvent(MixpanelEvent.LEXICAL_TEST_VIEW_RESULT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEXICAL_TEST_PRESS_CLOSE() {
        trackEvent(MixpanelEvent.LEXICAL_TEST_PRESS_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_AI_CHATS_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_AI_CHATS_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_AI_CHATS_TOPIC_VIEW(int id) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            trackEvent(MixpanelEvent.SPEAK_AI_CHATS_TOPIC_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_EXPERIENCES_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_EXPERIENCES_EPISODE_LIST(int id) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_EPISODE_LIST, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_EXPERIENCES_COURSE_DETAILS(int id) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            trackEvent(MixpanelEvent.SPEAK_EXPERIENCES_COURSE_DETAILS, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(String level) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(int topic) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("topic", topic);
            trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_PRONUNCIATION_FILTER_RESET() {
        trackEvent(MixpanelEvent.SPEAK_PRONUNCIATION_FILTER_RESET, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_READING_CHATS_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_READING_CHATS_PARTNER_TAP(int id) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", id);
            trackEvent(MixpanelEvent.SPEAK_READING_CHATS_PARTNER_TAP, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_READING_CHATS_DIFFICULTY_VIEW() {
        trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_READING_CHATS_DIFFICULTY_APPLY(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.SPEAK_READING_CHATS_DIFFICULTY_APPLY, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_SEARCH_OPEN_SEARCH() {
        trackEvent(MixpanelEvent.SPEAK_SEARCH_OPEN_SEARCH, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_SEARCH_PRESS_SEARCH(String searchText, SpeakSearchType type) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_text", searchText);
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SEARCH, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_SEARCH_RETURN_RESULT(String topic, SpeakSearchType type) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("topic", topic);
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.SPEAK_SEARCH_RETURN_RESULT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_SEARCH_START_PRACTICE(SpeakSearchType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.SPEAK_SEARCH_START_PRACTICE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void SPEAK_SEARCH_PRESS_SUGGESTION(String searchText) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_text", searchText);
            trackEvent(MixpanelEvent.SPEAK_SEARCH_PRESS_SUGGESTION, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kind", kind);
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_EXTENDED_FEEDBACK_MODAL, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SETTINGS_DISABLED_KIND(String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kind", kind);
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_DISABLED_KIND, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SETTINGS_OPEN_FULL_SCREEN(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_OPEN_FULL_SCREEN, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SETTINGS_CLOSE_FULL_SCREEN() {
        trackEvent(MixpanelEvent.JOURNEY_SETTINGS_CLOSE_FULL_SCREEN, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void JOURNEY_SETTINGS_SAVE_DISABLED_KINDS(List<String> kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kinds", kinds);
            trackEvent(MixpanelEvent.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_VIEW_COLLECTION_LIST(WordsCollectionsSourceKind source, boolean isAdding) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            jSONObject.put("is_adding", isAdding);
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_LIST, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING(boolean isEditing) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_editing", isEditing);
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_COLLECTION_EDITING, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING() {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_CLOSE_COLLECTION_EDITING, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_SAVE_COLLECTION() {
        trackEvent(MixpanelEvent.WORDS_COLLECTIONS_SAVE_COLLECTION, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_VIEW_USER_COLLECTION(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_VIEW_USER_COLLECTION, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void WORDS_COLLECTIONS_ADD_WORD(AddWordsCollectionKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("kind", kind);
            trackEvent(MixpanelEvent.WORDS_COLLECTIONS_ADD_WORD, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GET_STARTED_VIEW() {
        trackEvent(MixpanelEvent.GET_STARTED_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GET_STARTED_TAPPED_GET_STARTED() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_GET_STARTED, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GET_STARTED_TAPPED_SIGN_IN() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_SIGN_IN, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GET_STARTED_TAPPED_CLOSE() {
        trackEvent(MixpanelEvent.GET_STARTED_TAPPED_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_FINISHED_WEEK_VIEW() {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_FINISHED_WEEK_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_FINISHED_WEEK_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_JOIN_VIEW(LeaderboardSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.LEADERBOARD_JOIN_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_JOIN_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_JOIN_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_TABLE_VIEW(LeaderboardSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.LEADERBOARD_TABLE_VIEW, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_TABLE_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_TABLE_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_USER_INFO_VIEW() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_VIEW, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_USER_INFO_CLOSE() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_USER_INFO_GENERATE_NAME() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_GENERATE_NAME, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void LEADERBOARD_USER_INFO_SAVE() {
        trackEvent(MixpanelEvent.LEADERBOARD_USER_INFO_SAVE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_OPEN() {
        trackEvent(MixpanelEvent.BUDDY_OPEN, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_CLOSE() {
        trackEvent(MixpanelEvent.BUDDY_CLOSE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_START_PRACTICE() {
        trackEvent(MixpanelEvent.BUDDY_START_PRACTICE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_START_PHRASES() {
        trackEvent(MixpanelEvent.BUDDY_START_PHRASES, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_HINT(StudyBuddyTaskKind source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.BUDDY_HINT, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_PAUSE(StudyBuddyTaskKind source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.BUDDY_PAUSE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_MISTAKE_DETAILS() {
        trackEvent(MixpanelEvent.BUDDY_MISTAKE_DETAILS, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_VIEW_RESULTS() {
        trackEvent(MixpanelEvent.BUDDY_VIEW_RESULTS, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_NEXT_PRACTICE() {
        trackEvent(MixpanelEvent.BUDDY_NEXT_PRACTICE, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void BUDDY_START_OVER() {
        trackEvent(MixpanelEvent.BUDDY_START_OVER, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_TAB_OPEN() {
        trackEvent(MixpanelEvent.GRAMMAR_TAB_OPEN, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_VIEW_THEORY(GrammarExerciseSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source", source);
            trackEvent(MixpanelEvent.GRAMMAR_VIEW_THEORY, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_START_EXERCISES() {
        trackEvent(MixpanelEvent.GRAMMAR_START_EXERCISES, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_VIEW_EXERCISES_RESULT() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_EXERCISES_RESULT, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_START_SPEAKING() {
        trackEvent(MixpanelEvent.GRAMMAR_START_SPEAKING, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_MISTAKE_DETAILS, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_VIEW_SPEAKING_RESULT() {
        trackEvent(MixpanelEvent.GRAMMAR_VIEW_SPEAKING_RESULT, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_PRESS_NEXT_PRACTICE(GrammarExerciseType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", type);
            trackEvent(MixpanelEvent.GRAMMAR_PRESS_NEXT_PRACTICE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_FEEDBACK_SHOWN() {
        trackEvent(MixpanelEvent.GRAMMAR_FEEDBACK_SHOWN, null);
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void GRAMMAR_LEVEL_CHANGE(String level) {
        Intrinsics.checkNotNullParameter(level, "level");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("level", level);
            trackEvent(MixpanelEvent.GRAMMAR_LEVEL_CHANGE, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void AB_TEST_ANDROID_PAYWALL_JAN_12_26(boolean isNew) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("test_case", isNew ? "new_flow" : "old_flow");
            trackEvent(MixpanelEvent.AB_TEST_ANDROID_PAYWALL_JAN_12_26, jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
    public void AI_SPEAKING_RECOGNITION_TEST(String recognitionModel, float recognitionTime, float userRecordedAudioTime, float phraseReRecordRate, float maxRecognitionTime, int phraseAttempts, int phraseSent, float avgRecognitionPerAttempt) {
        Intrinsics.checkNotNullParameter(recognitionModel, "recognitionModel");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recognition_model", recognitionModel);
            jSONObject.put("recognition_time", recognitionTime);
            jSONObject.put("user_recorded_audio_time", userRecordedAudioTime);
            jSONObject.put("phrase_re_record_rate", phraseReRecordRate);
            jSONObject.put("max_recognition_time", maxRecognitionTime);
            jSONObject.put("phrase_attempts", phraseAttempts);
            jSONObject.put("phrase_sent", phraseSent);
            jSONObject.put("avg_recognition_per_attempt", avgRecognitionPerAttempt);
            trackEvent(MixpanelEvent.AI_SPEAKING_RECOGNITION_TEST, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
