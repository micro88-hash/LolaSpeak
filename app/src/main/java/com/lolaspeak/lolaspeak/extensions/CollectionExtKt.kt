package com.lolaspeak.lolaspeak.extensions;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollectionExt.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"getNextElement", "T", "", "currentElement", "(Ljava/util/Collection;Ljava/lang/Object;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CollectionExtKt {
    public static final <T> T getNextElement(Collection<? extends T> collection, T t) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Collection<? extends T> collection2 = collection;
        int indexOf = CollectionsKt.indexOf(collection2, t);
        if (indexOf < 0 || indexOf >= collection.size() - 1) {
            return null;
        }
        return (T) CollectionsKt.elementAt(collection2, indexOf + 1);
    }
}
