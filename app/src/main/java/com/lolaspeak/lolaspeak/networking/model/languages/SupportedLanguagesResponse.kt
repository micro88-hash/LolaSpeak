package com.lolaspeak.lolaspeak.networking.model.languages;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SupportedLanguagesResponse.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SupportedLanguagesResponse {
    private final List<UsersLanguage> data;

    /* JADX WARN: Multi-variable type inference failed */
    public SupportedLanguagesResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SupportedLanguagesResponse(List<UsersLanguage> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public /* synthetic */ SupportedLanguagesResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<UsersLanguage> getData() {
        return this.data;
    }
}
