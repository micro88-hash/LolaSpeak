package com.lolaspeak.lolaspeak.modules.languages.helpers

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.model.languages.UsersLanguage
object UserLanguageHelper {
    private var xi: ,
    private val OTHER_LANG_ID: Int
    fun UserLanguageHelper(): private {

    }
    fun createListItem(model: UsersLanguage, currentLanguage: String): FirstLaunchListItem {
        val id: Int = model.getId()
        val iso: String = model.getIso()
        val name: String = model.getName()
        if (name == null) {
        name = ""
        return FirstLaunchListItem(id, iso, name, 0, Intrinsics.areEqual(model.getIso(), currentLanguage), "", getIconResource(model.getIso()), false, false, false, 896, null)
    }
    fun createOtherLanguageItem(selected: Boolean): FirstLaunchListItem {
        return FirstLaunchListItem(-1, "", "", R.string.screen_language_other_language, selected, "", R.drawable.flag_other, false, false, false, 896, null)
    }
    fun getIconResource(language: String): Int {
        switch (language.hashCode()) {
        case 3121:
        if (language.equals("ar")) {
        return R.drawable.flag_arabic
        break
        case 3141:
        if (language.equals("bg")) {
        return R.drawable.flag_bulgaria
        break
        case 3184:
        if (language.equals("cs")) {
        return R.drawable.flag_czech
        break
        case 3201:
        if (language.equals("de")) {
        return R.drawable.flag_germany
        break
        case 3239:
        if (language.equals("el")) {
        return R.drawable.flag_greece
        break
        case 3246:
        if (language.equals("es")) {
        return R.drawable.flag_spain
        break
        case 3267:
        if (language.equals("fi")) {
        return R.drawable.flag_finland
        break
        case 3276:
        if (language.equals("fr")) {
        return R.drawable.flag_france
        break
        case 3329:
        if (language.equals("hi")) {
        return R.drawable.flag_india
        break
        case 3355:
        if (language.equals("id")) {
        return R.drawable.flag_indonesia
        break
        case 3371:
        if (language.equals("it")) {
        return R.drawable.flag_italy
        break
        case 3383:
        if (language.equals("ja")) {
        return R.drawable.flag_japan
        break
        case 3428:
        if (language.equals("ko")) {
        return R.drawable.flag_korea
        break
        case 3508:
        if (language.equals("nb")) {
        return R.drawable.flag_norway
        break
        case 3518:
        if (language.equals("nl")) {
        return R.drawable.flag_dutch
        break
        case 3580:
        if (language.equals("pl")) {
        return R.drawable.flag_poland
        break
        case 3588:
        if (language.equals("pt")) {
        return R.drawable.flag_portugal
        break
        case 3651:
        if (language.equals("ru")) {
        return R.drawable.flag_russia
        break
        case 3683:
        if (language.equals("sv")) {
        return R.drawable.flag_sweden
        break
        case 3710:
        if (language.equals("tr")) {
        return R.drawable.flag_turkey
        break
        case 3734:
        if (language.equals("uk")) {
        return R.drawable.flag_ukraine
        break
        case 3886:
        if (language.equals("zh")) {
        return R.drawable.flag_china
        break
        case 106935481:
        if (language.equals("pt-BR")) {
        return R.drawable.flag_brazil
        break
        return R.drawable.flag_english
    }
}
