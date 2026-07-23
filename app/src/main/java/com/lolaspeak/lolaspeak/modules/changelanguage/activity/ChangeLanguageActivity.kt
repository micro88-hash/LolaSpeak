package com.lolaspeak.lolaspeak.modules.changelanguage.activity

import android.os.Bundle
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityChangeLanguageBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.changelanguage.ChangeLanguageConfigurator
import com.lolaspeak.lolaspeak.modules.changelanguage.interactor.ChangeLanguageInteractorInput
import com.lolaspeak.lolaspeak.modules.changelanguage.router.ChangeLanguageRouterInput
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.r0adkll.slidr.Slidr

class ChangeLanguageActivity : LocalizedActivity(), ChangeLanguageActivityInput {

    private lateinit var interactor: ChangeLanguageInteractorInput
    private lateinit var router: ChangeLanguageRouterInput
    private lateinit var binding: ActivityChangeLanguageBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        ChangeLanguageConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: ChangeLanguageInteractorInput, router: ChangeLanguageRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.changeInterfaceButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestLanguagesScreen(LanguagesScreenType.INTERFACE_LANGUAGE)
        }
        binding.changeNativeButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestLanguagesScreen(LanguagesScreenType.NATIVE_LANGUAGE)
        }
        binding.nativeLanguageDelete.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.deleteNativeLanguage()
        }
    }

    override fun onResume() {
        super.onResume()
        interactor.initialize()
    }

    override fun close() {
        router.close()
    }

    override fun displayLanguagesScreen(screenType: LanguagesScreenType) {
        router.openLanguagesScreen(screenType)
    }

    override fun displayInterfaceLanguage(languageCode: String, languageName: String) {
        binding.interfaceLanguageIcon.setImageResource(
            UserLanguageHelper.INSTANCE.getIconResource(languageCode)
        )
        binding.interfaceLanguageName.text = languageName
    }

    override fun displayNativeLanguage(languageCode: String, languageName: String) {
        if (languageCode.isNotEmpty() && languageName.isNotEmpty()) {
            binding.nativeLanguageIcon.setImageResource(
                UserLanguageHelper.INSTANCE.getIconResource(languageCode)
            )
            binding.nativeLanguageName.text = languageName
            binding.nativeLanguageDelete.visibility = View.VISIBLE
        } else {
            binding.nativeLanguageIcon.setImageResource(R.drawable.flag_other)
            binding.nativeLanguageName.setText(R.string.screen_language_other_or_not_selected)
            binding.nativeLanguageDelete.visibility = View.GONE
        }
    }
}
