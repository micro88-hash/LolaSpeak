package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.LocaleList;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.media3.common.C;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: LocalizedActivity.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0014J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "displayXpNotification", "", "iconUrl", "", "xpDelta", "", "newPosition", "(Ljava/lang/String;ILjava/lang/Integer;)Z", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class LocalizedActivity extends AppCompatActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        List emptyList;
        Locale locale;
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        String currentLanguage = LocalStorage.createInstance(newBase).getCurrentLanguage();
        Intrinsics.checkNotNull(currentLanguage);
        String str = currentLanguage;
        if (str.length() > 0) {
            List<String> split = new Regex("[-_]").split(str, 0);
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
            if (strArr.length == 2) {
                locale = new Locale(strArr[0], strArr[1]);
            } else {
                locale = new Locale(currentLanguage);
            }
            Configuration configuration = newBase.getResources().getConfiguration();
            LocaleList localeList = new LocaleList(locale);
            LocaleList.setDefault(localeList);
            configuration.setLocales(localeList);
            super.attachBaseContext(newBase.createConfigurationContext(configuration));
            return;
        }
        super.attachBaseContext(newBase);
    }

    public static /* synthetic */ boolean displayXpNotification$default(LocalizedActivity localizedActivity, String str, int i, Integer num, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayXpNotification");
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        return localizedActivity.displayXpNotification(str, i, num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean displayXpNotification(String iconUrl, int xpDelta, Integer newPosition) {
        String string;
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        if (!getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            return false;
        }
        if (newPosition != null) {
            string = getString(R.string.screen_leaderboard_plus_xp_with_place, new Object[]{Integer.valueOf(xpDelta), newPosition});
        } else {
            string = getString(R.string.screen_leaderboard_plus_xp, new Object[]{Integer.valueOf(xpDelta)});
        }
        Intrinsics.checkNotNull(string);
        new InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.CUSTOM).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS).title(string).iconUrl(iconUrl).show();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable$default(this, null, null, 3, null);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        getWindow().setNavigationBarContrastEnforced(false);
    }
}
