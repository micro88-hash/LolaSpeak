package com.lolaspeak.lolaspeak.modules.faqlist.activity

import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFaqListBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.faqlist.FaqListConfigurator
import com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter
import com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput
import com.lolaspeak.lolaspeak.modules.faqlist.router.FaqListRouterInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import com.r0adkll.slidr.Slidr

class FaqListActivity : LocalizedActivity(), FaqListActivityInput {

    private lateinit var interactor: FaqListInteractorInput
    private lateinit var router: FaqListRouterInput
    private lateinit var binding: ActivityFaqListBinding
    private lateinit var faqListItemAdapter: FaqListItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFaqListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        FaqListConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: FaqListInteractorInput, router: FaqListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.faqRecyclerView.layoutManager = LinearLayoutManager(this)
        faqListItemAdapter = FaqListItemAdapter {
            textInputClearFocus()
            binding.faqRecyclerView.performHapticFeedback()
            interactor.requestFaqItem(it)
        }
        binding.faqRecyclerView.adapter = faqListItemAdapter
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            if (imeVisible) {
                binding.contentScrollView.setPadding(
                    binding.contentScrollView.paddingLeft,
                    systemBars.top,
                    binding.contentScrollView.paddingRight,
                    imeBottom
                )
                binding.contentScrollView.post {
                    binding.contentScrollView.fullScroll(View.FOCUS_DOWN)
                }
            } else {
                binding.contentScrollView.setPadding(
                    binding.contentScrollView.paddingLeft,
                    systemBars.top,
                    binding.contentScrollView.paddingRight,
                    systemBars.bottom
                )
            }
            insets
        }
        binding.questionTextInput.background = BackgroundFactory.textInput(this)
        binding.questionTextInput.doOnTextChanged { text, _, _, _ ->
            interactor.questionTextChanged((text ?: "").toString())
        }
        binding.sendButton.background = BackgroundFactory.primaryButton(this)
        binding.sendButton.setOnClickListener {
            textInputClearFocus()
            binding.sendButton.performHapticFeedback()
            interactor.sendQuestion((binding.questionTextInput.text ?: "").toString())
            binding.questionTextInput.text.clear()
        }
        binding.contentScrollView.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                if (!binding.questionTextInput.isFocused) {
                    return@setOnTouchListener false
                }
                textInputClearFocus()
            }
            false
        }
    }

    private fun textInputClearFocus() {
        binding.questionTextInput.hideKeyboard()
        binding.questionTextInput.clearFocus()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.isVisible = visible
    }

    override fun displaySendButtonState(enabled: Boolean) {
        binding.sendButton.isEnabled = enabled
    }

    override fun displayFaqItems(items: List<FaqItem>) {
        faqListItemAdapter.submitList(items)
    }

    override fun displayFaqItem(item: FaqItem) {
        router.openFaqItem(item)
    }

    override fun displayGratitudeBanner() {
        InnerNotificationBanner.Builder(this)
            .type(InnerNotificationBanner.NotificationType.SUCCESS)
            .duration(6000L)
            .title(getString(R.string.banner_issue_gratitude_title))
            .message(getString(R.string.banner_issue_gratitude_subtitle))
            .show()
    }
}
