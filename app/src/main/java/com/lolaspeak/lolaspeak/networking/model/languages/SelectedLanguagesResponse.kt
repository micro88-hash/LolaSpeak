package com.lolaspeak.lolaspeak.networking.model.languages;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: SelectedLanguagesResponse.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/languages/SelectedLanguagesResponse;", "", "language", "Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;", "secondLanguage", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;)V", "getLanguage", "()Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;", "getSecondLanguage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SelectedLanguagesResponse {
    private final UsersLanguage language;

    @SerializedName("second_language")
    private final UsersLanguage secondLanguage;

    public SelectedLanguagesResponse(UsersLanguage usersLanguage, UsersLanguage usersLanguage2) {
        this.language = usersLanguage;
        this.secondLanguage = usersLanguage2;
    }

    public final UsersLanguage getLanguage() {
        return this.language;
    }

    public final UsersLanguage getSecondLanguage() {
        return this.secondLanguage;
    }
}
