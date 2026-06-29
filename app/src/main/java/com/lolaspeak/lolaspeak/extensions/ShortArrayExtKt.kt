package com.lolaspeak.lolaspeak.extensions;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortArrayExt.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0017\n\u0002\b\u0007\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u0007\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"meanAmplitude", "", "", "getMeanAmplitude", "([S)I", "maxAmplitude", "getMaxAmplitude", "rmsAmplitude", "getRmsAmplitude", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShortArrayExtKt {
    public static final int getMeanAmplitude(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return 0;
        }
        long j = 0;
        for (short s : sArr) {
            j += Math.abs((int) s);
        }
        return (int) (j / sArr.length);
    }

    public static final int getMaxAmplitude(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return 0;
        }
        if (sArr.length == 0) {
            throw new NoSuchElementException();
        }
        int abs = Math.abs((int) sArr[0]);
        int lastIndex = ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                int abs2 = Math.abs((int) sArr[i]);
                if (abs < abs2) {
                    abs = abs2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return abs;
    }

    public static final int getRmsAmplitude(short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        if (sArr.length == 0) {
            return 0;
        }
        long j = 0;
        for (short s : sArr) {
            j += s * s;
        }
        return (int) Math.sqrt(j / sArr.length);
    }
}
