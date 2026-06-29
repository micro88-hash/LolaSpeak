package com.lolaspeak.lolaspeak.modules.grammartheory.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.widget.Button
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarTheoryBinding
import com.lolaspeak.lolaspeak.extensions.WebViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammartheory.GrammarTheoryConfigurator
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouterInput
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import kotlin.Unit
import kotlin.jvm.functions.Function0
class GrammarTheoryActivity : LocalizedActivity implements GrammarTheoryActivityInput {
    private var xi: ,
    private val GRAMMAR_PROGRAM_ID_EXTRA: String
    private val GRAMMAR_THEORY_ID_EXTRA: String
    private val IS_AI_CONTENT_EXTRA: String
    private val NEXT_PRACTICE_EXTRA: String
    private val SHOW_NEXT_BUTTON_EXTRA: String
    private var binding: ActivityGrammarTheoryBinding
    private var interactor: GrammarTheoryInteractorInput
    private var router: GrammarTheoryRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGrammarTheoryBinding = ActivityGrammarTheoryBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val grammarTheoryInteractorInput: GrammarTheoryInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GrammarTheoryConfigurator.INSTANCE.configure(this)
        configureView()
        val grammarTheoryInteractorInput2: GrammarTheoryInteractorInput = interactor
        if (grammarTheoryInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarTheoryInteractorInput = grammarTheoryInteractorInput2
        grammarTheoryInteractorInput.initialize()
    }
    fun configure(interactor: GrammarTheoryInteractorInput, router: GrammarTheoryRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGrammarTheoryBinding: ActivityGrammarTheoryBinding = binding
        if (activityGrammarTheoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarTheoryBinding = null
        activityGrammarTheoryBinding.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarTheoryActivity.configureView$lambda$0$0(GrammarTheoryActivity.this, view)
        })
        activityGrammarTheoryBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarTheoryActivity.configureView$lambda$0$1(GrammarTheoryActivity.this, view)
        })
        activityGrammarTheoryBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        activityGrammarTheoryBinding.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarTheoryActivity.configureView$lambda$0$2(GrammarTheoryActivity.this, view)
        })
    }
    private var grammarTheoryInteractorInput: GrammarTheoryInteractorInput
    private var grammarTheoryInteractorInput: GrammarTheoryInteractorInput
    private var grammarTheoryInteractorInput: GrammarTheoryInteractorInput
    fun close(): Unit {
        val grammarTheoryRouterInput: GrammarTheoryRouterInput = router
        if (grammarTheoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarTheoryRouterInput = null
        grammarTheoryRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityGrammarTheoryBinding: ActivityGrammarTheoryBinding = binding
        if (activityGrammarTheoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarTheoryBinding = null
        val loader: LinearLayout = activityGrammarTheoryBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayGrammarTheory(data: String): Unit {
        val activityGrammarTheoryBinding: ActivityGrammarTheoryBinding = binding
        if (activityGrammarTheoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarTheoryBinding = null
        val webView: WebView = activityGrammarTheoryBinding.webView
        Intrinsics.checkNotNullExpressionValue(webView, "webView")
        WebViewExtKt.loadHtml(webView, data, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayGrammarTheory$lambda$0
        displayGrammarTheory$lambda$0 = GrammarTheoryActivity.displayGrammarTheory$lambda$0(GrammarTheoryActivity.this)
        return displayGrammarTheory$lambda$0
        })
    }
    private var grammarTheoryInteractorInput: GrammarTheoryInteractorInput
    fun displayActivityResult(nextPractice: GrammarNextPractice): Unit {
        val intent: Intent = Intent()
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice)
        setResult(-1, intent)
    }
    fun displayIssueReportModal(contentId: Int): Unit {
        val grammarTheoryRouterInput: GrammarTheoryRouterInput = router
        if (grammarTheoryRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarTheoryRouterInput = null
        grammarTheoryRouterInput.openIssueReportModal(contentId)
    }
    fun displayNextButtonState(visible: Boolean): Unit {
        val activityGrammarTheoryBinding: ActivityGrammarTheoryBinding = binding
        if (activityGrammarTheoryBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarTheoryBinding = null
        val nextButton: Button = activityGrammarTheoryBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        nextButton.setVisibility(visible ? 0 : 8)
    }
}
