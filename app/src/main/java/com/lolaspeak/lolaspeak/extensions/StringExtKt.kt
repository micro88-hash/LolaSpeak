package com.lolaspeak.lolaspeak.extensions;

import androidx.core.text.TextDirectionHeuristicsCompat;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* compiled from: StringExt.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0002*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003\u001a4\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005*\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\f\u001a\u0010\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0005*\u00020\u0003\"\u0015\u0010\r\u001a\u00020\u0003*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u0015\u0010\u0011\u001a\u00020\u0003*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f\"\u0015\u0010\u0013\u001a\u00020\u0003*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f\"\u0015\u0010\u0015\u001a\u00020\u0003*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f\"\u0015\u0010\u0017\u001a\u00020\u0002*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001a\u001a\u00020\u0003*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f\"\u0015\u0010\u001c\u001a\u00020\u001d*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"bestLevenshteinScore", "Lkotlin/Pair;", "", "", "list", "", "levenshteinDist", "str", "getRecognizedWordsIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "recognizedText", "recognitionWords", "", "cleaned", "getCleaned", "(Ljava/lang/String;)Ljava/lang/String;", "getWordIndices", "noPunctuation", "getNoPunctuation", "noLeadingArticles", "getNoLeadingArticles", "capitalizeFirstLetter", "getCapitalizeFirstLetter", "wordsCount", "getWordsCount", "(Ljava/lang/String;)I", "splitInTwoLines", "getSplitInTwoLines", "isRtlText", "", "(Ljava/lang/String;)Z", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class StringExtKt {
    public static final Pair<Integer, Integer> bestLevenshteinScore(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(list, "list");
        Pair<Integer, Integer> pair = new Pair<>(-1, -1);
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            int levenshteinDist = levenshteinDist(str, (String) it.next());
            if (pair.getFirst().intValue() == -1 || levenshteinDist < pair.getSecond().intValue()) {
                pair = new Pair<>(Integer.valueOf(i), Integer.valueOf(levenshteinDist));
            }
            i = i2;
        }
        return pair;
    }

    public static final int levenshteinDist(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "str");
        int length = str.length();
        int length2 = str2.length();
        if (length == 0) {
            return length2;
        }
        Integer[] numArr = new Integer[length];
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(i);
        }
        Integer[] numArr2 = new Integer[length];
        for (int i2 = 0; i2 < length; i2++) {
            numArr2[i2] = 0;
        }
        int i3 = 1;
        while (i3 < length2) {
            numArr2[0] = Integer.valueOf(i3);
            for (int i4 = 1; i4 < length; i4++) {
                int i5 = i4 - 1;
                numArr2[i4] = Integer.valueOf(Math.min(Math.min(numArr[i4].intValue() + 1, numArr2[i5].intValue() + 1), numArr[i5].intValue() + (str.charAt(i5) == str2.charAt(i3 + (-1)) ? 0 : 1)));
            }
            i3++;
            Integer[] numArr3 = numArr2;
            numArr2 = numArr;
            numArr = numArr3;
        }
        return numArr[length - 1].intValue();
    }

    public static /* synthetic */ List getRecognizedWordsIndices$default(String str, String str2, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return getRecognizedWordsIndices(str, str2, map);
    }

    public static final List<WordIndex> getRecognizedWordsIndices(String str, String recognizedText, Map<String, ? extends List<String>> recognitionWords) {
        List emptyList;
        List emptyList2;
        int i;
        int length;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(recognitionWords, "recognitionWords");
        ArrayList arrayList = new ArrayList();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = recognizedText.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int i2 = 0;
        List<String> split = new Regex(" ").split(lowerCase, 0);
        int i3 = 1;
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
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase2 = str.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        List<String> split2 = new Regex(" ").split(new Regex("’").replace(lowerCase2, "'"), 0);
        if (!split2.isEmpty()) {
            ListIterator<String> listIterator2 = split2.listIterator(split2.size());
            while (listIterator2.hasPrevious()) {
                if (listIterator2.previous().length() != 0) {
                    emptyList2 = CollectionsKt.take(split2, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        emptyList2 = CollectionsKt.emptyList();
        String[] strArr2 = (String[]) emptyList2.toArray(new String[0]);
        ArrayList arrayList2 = new ArrayList();
        int length2 = strArr.length;
        int i4 = 0;
        while (i4 < length2) {
            Pattern compile = Pattern.compile("(\\W|^)(" + strArr[i4] + ")(\\W|$)");
            int length3 = strArr2.length;
            int i5 = i2;
            int i6 = i5;
            int i7 = i6;
            while (i5 < length3) {
                if (i6 != 0 || arrayList2.contains(Integer.valueOf(i5))) {
                    i = i3;
                } else {
                    i = i3;
                    String replace = new Regex("[.,:;?!]").replace(strArr2[i5], "");
                    if (!compile.matcher(replace).matches()) {
                        if (recognitionWords.containsKey(replace)) {
                            List<String> list = recognitionWords.get(replace);
                            if (list == null) {
                                list = CollectionsKt.emptyList();
                            }
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                if (compile.matcher(it.next()).matches()) {
                                }
                            }
                        }
                    }
                    if (str.length() > strArr2[i5].length() + i7) {
                        arrayList.add(new WordIndex(i7, strArr2[i5].length() + i7 + 1));
                        arrayList2.add(Integer.valueOf(i5));
                    } else if (str.length() == strArr2[i5].length() + i7) {
                        arrayList.add(new WordIndex(i7, strArr2[i5].length() + i7));
                        arrayList2.add(Integer.valueOf(i5));
                    }
                    i6 = i;
                }
                if (i5 == 0) {
                    length = strArr2[i5].length();
                } else {
                    length = strArr2[i5].length() + 1;
                }
                i7 += length;
                i5++;
                i3 = i;
            }
            i4++;
            i2 = 0;
        }
        return arrayList;
    }

    public static final String getCleaned(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.trim((CharSequence) new Regex("\\s{2,}").replace(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "ˈ", "", false, 4, (Object) null), "ˌ", "", false, 4, (Object) null), "(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null), " ")).toString();
    }

    public static final List<WordIndex> getWordIndices(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\b\\S+\\b"), str, 0, 2, null), new Function1() { // from class: com.lolaspeak.lolaspeak.extensions.StringExtKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WordIndex wordIndices$lambda$0;
                wordIndices$lambda$0 = StringExtKt.getWordIndices$lambda$0((MatchResult) obj);
                return wordIndices$lambda$0;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WordIndex getWordIndices$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new WordIndex(it.getRange().getFirst(), it.getRange().getLast() + 1);
    }

    public static final String getNoPunctuation(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[\\p{Punct}&&[^']]").replace(str, "");
    }

    public static final String getNoLeadingArticles(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("^\\s*(a|an|the|to)\\s+", RegexOption.IGNORE_CASE).replaceFirst(str, "");
    }

    public static final String getCapitalizeFirstLetter(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        StringBuilder append = sb.append((Object) (Character.isLowerCase(charAt) ? CharsKt.titlecase(charAt) : String.valueOf(charAt)));
        String substring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return append.append(substring).toString();
    }

    public static final int getWordsCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List<String> split = new Regex("\\s+").split(StringsKt.trim((CharSequence) str).toString(), 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final String getSplitInTwoLines(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() / 2;
        String str2 = str;
        int lastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str2, ' ', length, false, 4, (Object) null);
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str2, ' ', length, false, 4, (Object) null);
        if (lastIndexOf$default == -1 && indexOf$default == -1) {
            return str;
        }
        if (lastIndexOf$default == -1) {
            String substring = str.substring(0, indexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            String substring2 = str.substring(indexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
            return substring + "\n" + substring2;
        }
        if (indexOf$default == -1) {
            String substring3 = str.substring(0, lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
            String substring4 = str.substring(lastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(substring4, "substring(...)");
            return substring3 + "\n" + substring4;
        }
        if (length - lastIndexOf$default < indexOf$default - length) {
            String substring5 = str.substring(0, lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring5, "substring(...)");
            String substring6 = str.substring(lastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(substring6, "substring(...)");
            return substring5 + "\n" + substring6;
        }
        String substring7 = str.substring(0, indexOf$default);
        Intrinsics.checkNotNullExpressionValue(substring7, "substring(...)");
        String substring8 = str.substring(indexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(substring8, "substring(...)");
        return substring7 + "\n" + substring8;
    }

    public static final boolean isRtlText(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL.isRtl(str, 0, str.length());
    }
}
