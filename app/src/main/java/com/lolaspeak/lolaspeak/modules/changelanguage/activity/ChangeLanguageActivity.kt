package com.lolaspeak.lolaspeak.modules.changelanguage.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import com.google.firebase.remoteconfig.RemoteConfigConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityChangeLanguageBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.changelanguage.ChangeLanguageConfigurator
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouterInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.r0adkll.slidr.Slidr
class ChangeLanguageActivity : LocalizedActivity implements ChangeLanguageActivityInput {
    private var xi: ,
    private var interactor: ChangeLanguageInteractorInput
    private var router: ChangeLanguageRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityChangeLanguageBinding = ActivityChangeLanguageBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        ChangeLanguageConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: ChangeLanguageInteractorInput, router: ChangeLanguageRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityChangeLanguageBinding: ActivityChangeLanguageBinding = binding
        val activityChangeLanguageBinding2: ActivityChangeLanguageBinding = null
        if (activityChangeLanguageBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding = null
        activityChangeLanguageBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChangeLanguageActivity.configureView$lambda$0(ChangeLanguageActivity.this, view)
        })
        val activityChangeLanguageBinding3: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding3 = null
        activityChangeLanguageBinding3.changeInterfaceButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChangeLanguageActivity.configureView$lambda$1(ChangeLanguageActivity.this, view)
        })
        val activityChangeLanguageBinding4: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding4 = null
        activityChangeLanguageBinding4.changeNativeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChangeLanguageActivity.configureView$lambda$2(ChangeLanguageActivity.this, view)
        })
        val activityChangeLanguageBinding5: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChangeLanguageBinding2 = activityChangeLanguageBinding5
        activityChangeLanguageBinding2.nativeLanguageDelete.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ChangeLanguageActivity.configureView$lambda$3(ChangeLanguageActivity.this, view)
        })
    }
    private var changeLanguageInteractorInput: ChangeLanguageInteractorInput
    private var changeLanguageInteractorInput: ChangeLanguageInteractorInput
    private var changeLanguageInteractorInput: ChangeLanguageInteractorInput
    private var changeLanguageInteractorInput: ChangeLanguageInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val changeLanguageInteractorInput: ChangeLanguageInteractorInput = interactor
        if (changeLanguageInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        changeLanguageInteractorInput = null
        changeLanguageInteractorInput.initialize()
    }
    fun close(): Unit {
        val changeLanguageRouterInput: ChangeLanguageRouterInput = router
        if (changeLanguageRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        changeLanguageRouterInput = null
        changeLanguageRouterInput.close()
    }
    fun displayLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val changeLanguageRouterInput: ChangeLanguageRouterInput = router
        if (changeLanguageRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        changeLanguageRouterInput = null
        changeLanguageRouterInput.openLanguagesScreen(screenType)
    }
    fun displayInterfaceLanguage(languageCode: String, languageName: String): Unit {
        val activityChangeLanguageBinding: ActivityChangeLanguageBinding = binding
        val activityChangeLanguageBinding2: ActivityChangeLanguageBinding = null
        if (activityChangeLanguageBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding = null
        activityChangeLanguageBinding.interfaceLanguageIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(languageCode))
        val activityChangeLanguageBinding3: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChangeLanguageBinding2 = activityChangeLanguageBinding3
        activityChangeLanguageBinding2.interfaceLanguageName.setText(languageName)
    }
    fun displayNativeLanguage(languageCode: String, languageName: String): Unit {
        val activityChangeLanguageBinding: ActivityChangeLanguageBinding = null
        if (languageCode.length() > 0) {
        val str: String = languageName
        if (str.length() > 0) {
        val activityChangeLanguageBinding2: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding2 = null
        activityChangeLanguageBinding2.nativeLanguageIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(languageCode))
        val activityChangeLanguageBinding3: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding3 = null
        activityChangeLanguageBinding3.nativeLanguageName.setText(str)
        val activityChangeLanguageBinding4: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChangeLanguageBinding = activityChangeLanguageBinding4
        val nativeLanguageDelete: ImageButton = activityChangeLanguageBinding.nativeLanguageDelete
        Intrinsics.checkNotNullExpressionValue(nativeLanguageDelete, "nativeLanguageDelete")
        nativeLanguageDelete.setVisibility(0)
        return
        val activityChangeLanguageBinding5: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding5 = null
        activityChangeLanguageBinding5.nativeLanguageIcon.setImageResource(R.drawable.flag_other)
        val activityChangeLanguageBinding6: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChangeLanguageBinding6 = null
        activityChangeLanguageBinding6.nativeLanguageName.setText(R.string.screen_language_other_or_not_selected)
        val activityChangeLanguageBinding7: ActivityChangeLanguageBinding = binding
        if (activityChangeLanguageBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChangeLanguageBinding = activityChangeLanguageBinding7
        val nativeLanguageDelete2: ImageButton = activityChangeLanguageBinding.nativeLanguageDelete
        Intrinsics.checkNotNullExpressionValue(nativeLanguageDelete2, "nativeLanguageDelete")
        nativeLanguageDelete2.setVisibility(8)
    }
}
