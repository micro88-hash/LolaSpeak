package com.lolaspeak.lolaspeak.modules.languages.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.activity.OnBackPressedCallback
import androidx.core.view.isVisible
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.ActivityLanguagesBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.LanguagesConfigurator
import com.lolaspeak.lolaspeak.modules.languages.adapters.LanguagesDescriptionAdapter
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput
import java.util.Locale

class LanguagesActivity : LocalizedActivity(), LanguagesActivityInput {

    private lateinit var interactor: LanguagesInteractorInput
    private lateinit var router: LanguagesRouterInput
    private lateinit var binding: ActivityLanguagesBinding
    private lateinit var viewAdapter: FirstLaunchListItemAdapter
    private var autoSelect = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguagesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LanguagesConfigurator.configure(this)
        configureView()
        val systemLanguage = try {
            val locale = Resources.getSystem().configuration.locales[0]
            if (locale == Locale("pt", "BR")) {
                "pt-BR"
            } else {
                locale.language.substring(0, 2).lowercase(Locale.ROOT)
            }
        } catch (_: Exception) {
            ""
        }
        val languages = ArrayList<String>()
        if (systemLanguage.isNotEmpty()) {
            languages.add(systemLanguage)
        }
        val inputMethodManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        val subtypes = inputMethodManager.getEnabledInputMethodSubtypeList(null, true)
        for (subtype in subtypes) {
            val languageTag = subtype.languageTag
            if (languageTag.length >= 2) {
                val code = languageTag.substring(0, 2).lowercase(Locale.ROOT)
                if (code != systemLanguage) {
                    languages.add(code)
                }
            }
        }
        interactor.initialize(languages)
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
        binding.skipTextView.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestClose()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestApply()
        }
        binding.languageRecyclerView.layoutManager = LinearLayoutManager(this)
    }

    fun configure(interactor: LanguagesInteractorInput, router: LanguagesRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    override fun displaySkipButtonState(visible: Boolean) {
        binding.skipTextView.isVisible = visible
    }

    override fun displayHeadersAndList(screenType: LanguagesScreenType) {
        val scalingHeaderAdapter = if (screenType == LanguagesScreenType.FIRST_LAUNCH) {
            // the language is chosen automatically (see LanguagesInteractor): only the loader is shown
            autoSelect = true
            binding.languagesAlphaGradientContainer.visibility = View.INVISIBLE
            binding.bottomButtonsContainer.visibility = View.GONE
            binding.closeButton.visibility = View.GONE
            val layoutParams = binding.languagesAlphaGradientContainer.layoutParams as ViewGroup.MarginLayoutParams
            layoutParams.topMargin = 0
            binding.languagesAlphaGradientContainer.layoutParams = layoutParams
            onBackPressedDispatcher.addCallback(
                this,
                object : OnBackPressedCallback(true) {
                    override fun handleOnBackPressed() {
                    }
                }
            )
            ScalingHeaderAdapter(ScalingHeaderView.TextStyle.BIG)
        } else {
            binding.closeButton.visibility = View.VISIBLE
            val layoutParams = binding.languagesAlphaGradientContainer.layoutParams as ViewGroup.MarginLayoutParams
            layoutParams.topMargin = UIHelper.dip2px(this, 60f)
            binding.languagesAlphaGradientContainer.layoutParams = layoutParams
            ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL)
        }
        val titleResId = when (screenType) {
            LanguagesScreenType.FIRST_LAUNCH -> R.string.screen_language_select_title
            LanguagesScreenType.COMMON_LANGUAGE -> R.string.screen_language_select_title
            LanguagesScreenType.INTERFACE_LANGUAGE -> R.string.screen_language_select_interface_language_title
            LanguagesScreenType.NATIVE_LANGUAGE -> R.string.screen_language_select_native_language_title
        }
        scalingHeaderAdapter.setTitleText(getString(titleResId))
        val languagesDescriptionAdapter = LanguagesDescriptionAdapter()
        languagesDescriptionAdapter.setDescription(getString(R.string.screen_language_native_language_description))
        viewAdapter = FirstLaunchListItemAdapter(true, false) { item ->
            interactor.chooseLanguage(item)
        }
        val adapter = if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
            ConcatAdapter(scalingHeaderAdapter, languagesDescriptionAdapter, viewAdapter)
        } else {
            ConcatAdapter(scalingHeaderAdapter, viewAdapter)
        }
        binding.languageRecyclerView.adapter = adapter
        binding.languageRecyclerView.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {
                private var currentOffset = 0

                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    currentOffset += dy
                    scalingHeaderAdapter.onScrolled(currentOffset)
                }
            }
        )
    }

    override fun displayLanguages(languageList: List<FirstLaunchListItem>) {
        if (autoSelect) return
        binding.loader.visibility = View.GONE
        viewAdapter.submitList(languageList)
    }

    override fun displayMainActivity(isFirstStart: Boolean) {
        router.openMainActivity(isFirstStart)
    }

    override fun displayContinueButtonEnabledState(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displayActivityResult() {
        setResult(RESULT_OK)
    }

    override fun close() {
        router.close()
    }

    companion object {
        const val SCREEN_TYPE_EXTRA = "SCREEN_TYPE_EXTRA"
        const val SHOW_SKIP_EXTRA = "SHOW_SKIP_EXTRA"
    }
}
