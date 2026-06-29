package com.lolaspeak.lolaspeak.modules.languages.helpers;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserLanguageHelper.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/helpers/UserLanguageHelper;", "", "<init>", "()V", "ENG_LANG_CODE", "", "OTHER_LANG_ID", "", "createListItem", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "model", "Lcom/lolaspeak/lolaspeak/networking/model/languages/UsersLanguage;", "currentLanguage", "createOtherLanguageItem", "selected", "", "getIconResource", "language", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserLanguageHelper {
    public static final String ENG_LANG_CODE = "en";
    public static final UserLanguageHelper INSTANCE = new UserLanguageHelper();
    public static final int OTHER_LANG_ID = -1;

    private UserLanguageHelper() {
    }

    public final FirstLaunchListItem createListItem(UsersLanguage model, String currentLanguage) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        int id = model.getId();
        String iso = model.getIso();
        String name = model.getName();
        if (name == null) {
            name = "";
        }
        return new FirstLaunchListItem(id, iso, name, 0, Intrinsics.areEqual(model.getIso(), currentLanguage), "", getIconResource(model.getIso()), false, false, false, 896, null);
    }

    public final FirstLaunchListItem createOtherLanguageItem(boolean selected) {
        return new FirstLaunchListItem(-1, "", "", R.string.screen_language_other_language, selected, "", R.drawable.flag_other, false, false, false, 896, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int getIconResource(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        switch (language.hashCode()) {
            case 3121:
                if (language.equals("ar")) {
                    return R.drawable.flag_arabic;
                }
                break;
            case 3141:
                if (language.equals("bg")) {
                    return R.drawable.flag_bulgaria;
                }
                break;
            case 3184:
                if (language.equals("cs")) {
                    return R.drawable.flag_czech;
                }
                break;
            case 3201:
                if (language.equals("de")) {
                    return R.drawable.flag_germany;
                }
                break;
            case 3239:
                if (language.equals("el")) {
                    return R.drawable.flag_greece;
                }
                break;
            case 3246:
                if (language.equals("es")) {
                    return R.drawable.flag_spain;
                }
                break;
            case 3267:
                if (language.equals("fi")) {
                    return R.drawable.flag_finland;
                }
                break;
            case 3276:
                if (language.equals("fr")) {
                    return R.drawable.flag_france;
                }
                break;
            case 3329:
                if (language.equals("hi")) {
                    return R.drawable.flag_india;
                }
                break;
            case 3355:
                if (language.equals("id")) {
                    return R.drawable.flag_indonesia;
                }
                break;
            case 3371:
                if (language.equals("it")) {
                    return R.drawable.flag_italy;
                }
                break;
            case 3383:
                if (language.equals("ja")) {
                    return R.drawable.flag_japan;
                }
                break;
            case 3428:
                if (language.equals("ko")) {
                    return R.drawable.flag_korea;
                }
                break;
            case 3508:
                if (language.equals("nb")) {
                    return R.drawable.flag_norway;
                }
                break;
            case 3518:
                if (language.equals("nl")) {
                    return R.drawable.flag_dutch;
                }
                break;
            case 3580:
                if (language.equals("pl")) {
                    return R.drawable.flag_poland;
                }
                break;
            case 3588:
                if (language.equals("pt")) {
                    return R.drawable.flag_portugal;
                }
                break;
            case 3651:
                if (language.equals("ru")) {
                    return R.drawable.flag_russia;
                }
                break;
            case 3683:
                if (language.equals("sv")) {
                    return R.drawable.flag_sweden;
                }
                break;
            case 3710:
                if (language.equals("tr")) {
                    return R.drawable.flag_turkey;
                }
                break;
            case 3734:
                if (language.equals("uk")) {
                    return R.drawable.flag_ukraine;
                }
                break;
            case 3886:
                if (language.equals("zh")) {
                    return R.drawable.flag_china;
                }
                break;
            case 106935481:
                if (language.equals("pt-BR")) {
                    return R.drawable.flag_brazil;
                }
                break;
        }
        return R.drawable.flag_english;
    }
}
