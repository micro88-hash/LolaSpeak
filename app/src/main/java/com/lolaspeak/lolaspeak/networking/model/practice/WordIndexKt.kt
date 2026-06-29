package com.lolaspeak.lolaspeak.networking.model.practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordIndex.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"merged", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "getMerged", "(Ljava/util/List;)Ljava/util/List;", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordIndexKt {
    public static final List<WordIndex> getMerged(List<WordIndex> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List sortedWith = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.lolaspeak.lolaspeak.networking.model.practice.WordIndexKt$special$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WordIndex) t).getStart()), Integer.valueOf(((WordIndex) t2).getStart()));
            }
        });
        ArrayList arrayList = new ArrayList();
        WordIndex wordIndex = (WordIndex) sortedWith.get(0);
        int size = list.size();
        for (int i = 1; i < size; i++) {
            WordIndex wordIndex2 = (WordIndex) sortedWith.get(i);
            if (wordIndex.getEnd() >= wordIndex2.getStart()) {
                wordIndex = new WordIndex(wordIndex.getStart(), Math.max(wordIndex.getEnd(), wordIndex2.getEnd()));
            } else {
                arrayList.add(wordIndex);
                wordIndex = wordIndex2;
            }
        }
        arrayList.add(wordIndex);
        return arrayList;
    }
}
