package com.lolaspeak.lolaspeak.helpers;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.view.WindowMetrics;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DeviceInfoUtils.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/DeviceInfoUtils;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "hasHdrSupport", "", "getScreenDiagonalInInches", "", "getScreenSizeInInches", "Landroid/graphics/PointF;", "getCpuCoresInfo", "", "", "getNetworkType", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeviceInfoUtils {
    private final Context context;

    public DeviceInfoUtils(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean hasHdrSupport() {
        try {
            Object systemService = this.context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int[] supportedHdrTypes = ((WindowManager) systemService).getDefaultDisplay().getHdrCapabilities().getSupportedHdrTypes();
            Intrinsics.checkNotNull(supportedHdrTypes);
            return !(supportedHdrTypes.length == 0);
        } catch (Exception unused) {
            return false;
        }
    }

    public final float getScreenDiagonalInInches() {
        PointF screenSizeInInches = getScreenSizeInInches();
        try {
            double d = 2;
            return (float) Math.sqrt(((float) Math.pow(screenSizeInInches.x, d)) + ((float) Math.pow(screenSizeInInches.y, d)));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public final PointF getScreenSizeInInches() {
        int i;
        int i2;
        try {
            Object systemService = this.context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                Rect bounds = currentWindowMetrics.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                i = bounds.width();
                i2 = bounds.height();
                Display display = this.context.getDisplay();
                if (display != null) {
                    display.getRealMetrics(displayMetrics);
                }
            } else {
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                i = displayMetrics.widthPixels;
                i2 = displayMetrics.heightPixels;
            }
            return new PointF(i / displayMetrics.xdpi, i2 / displayMetrics.ydpi);
        } catch (Exception unused) {
            return new PointF();
        }
    }

    public final List<Integer> getCpuCoresInfo() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
            if (!file.exists()) {
                return arrayList;
            }
            try {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) FilesKt.readText$default(file, null, 1, null)).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            } catch (Exception unused) {
            }
            i++;
        }
    }

    public final String getNetworkType() {
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            Object systemService = this.context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            connectivityManager = (ConnectivityManager) systemService;
            activeNetwork = connectivityManager.getActiveNetwork();
        } catch (Exception unused) {
        }
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return "";
        }
        return networkCapabilities.hasTransport(1) ? "WIFI" : networkCapabilities.hasTransport(0) ? "MOBILE" : "";
    }
}
