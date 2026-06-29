package com.lolaspeak.lolaspeak.modules.languagetest.activity

import android.animation.ValueAnimator
import android.content.Intent
import android.content.res.Resources
import android.media.MediaPlayer
import android.os.Bundle
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.components.TimerView
import com.lolaspeak.lolaspeak.databinding.ActivityLanguageTestBinding
import com.lolaspeak.lolaspeak.databinding.GrammarTestResultsBinding
import com.lolaspeak.lolaspeak.databinding.VocabularyTestResultsBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languagetest.LanguageTestConfigurator
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput
import com.lolaspeak.lolaspeak.modules.languagetest.model.NextDate
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouterInput
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.List
import java.util.Locale
import kotlin.Unit
import kotlin.jvm.functions.Function2
import kotlin.text.CharsKt
import kotlin.text.StringsKt
class LanguageTestActivity : LocalizedActivity implements LanguageTestActivityInput {
    private var k: ,
    private val SHOW_PREPARE_SCREEN_EXTRA: String
    private val START_PRACTICE_AFTER_EXTRA: String
    private val VOCABULARY_TEST_COMPLETED_EXTRA: String
    private var binding: ActivityLanguageTestBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var grammarTestPageAdapter: GrammarTestPageAdapter
    private var interactor: LanguageTestInteractorInput
    private var lexicalTestPageAdapter: LexicalTestPageAdapter
    private val resultIntent: Intent
    private var router: LanguageTestRouterInput
    private var vocabularyTestPageAdapter: VocabularyTestPageAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityLanguageTestBinding = ActivityLanguageTestBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val languageTestInteractorInput: LanguageTestInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        LanguageTestConfigurator.INSTANCE.configure(this)
        configureView()
        val languageTestInteractorInput2: LanguageTestInteractorInput = interactor
        if (languageTestInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        languageTestInteractorInput = languageTestInteractorInput2
        languageTestInteractorInput.initialize()
    }
    fun configure(interactor: LanguageTestInteractorInput, router: LanguageTestRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val ActivityLanguageTestBinding activityLanguageTestBinding
        val languageTestActivity: LanguageTestActivity = this
        fillingProgressAudioPlayer = MediaPlayer.create(languageTestActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(languageTestActivity, R.raw.success)
        val activityLanguageTestBinding2: ActivityLanguageTestBinding = binding
        val lexicalTestPageAdapter: LexicalTestPageAdapter = null
        if (activityLanguageTestBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguageTestBinding = null
        } else {
        activityLanguageTestBinding = activityLanguageTestBinding2
        ViewCompat.setOnApplyWindowInsetsListener(activityLanguageTestBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = LanguageTestActivity.configureView$lambda$0$0(LanguageTestActivity.this, activityLanguageTestBinding, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityLanguageTestBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguageTestActivity.configureView$lambda$0$1(LanguageTestActivity.this, view)
        })
        activityLanguageTestBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, languageTestActivity, 0.0f, 0.0f, 6, null))
        activityLanguageTestBinding.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguageTestActivity.configureView$lambda$0$2(LanguageTestActivity.this, view)
        })
        activityLanguageTestBinding.skipButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguageTestActivity.configureView$lambda$0$3(LanguageTestActivity.this, view)
        })
        activityLanguageTestBinding.vocabularyPager.setOffscreenPageLimit(2)
        activityLanguageTestBinding.vocabularyPager.setUserInputEnabled(false)
        vocabularyTestPageAdapter = VocabularyTestPageAdapter(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = LanguageTestActivity.configureView$lambda$0$4(LanguageTestActivity.this, (VocabularyTestWordsLevel) obj, (List) obj2)
        return configureView$lambda$0$4
        })
        val viewPager2: ViewPager2 = activityLanguageTestBinding.vocabularyPager
        val vocabularyTestPageAdapter: VocabularyTestPageAdapter = vocabularyTestPageAdapter
        if (vocabularyTestPageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("vocabularyTestPageAdapter")
        vocabularyTestPageAdapter = null
        viewPager2.setAdapter(vocabularyTestPageAdapter)
        activityLanguageTestBinding.grammarPager.setOffscreenPageLimit(2)
        activityLanguageTestBinding.grammarPager.setUserInputEnabled(false)
        grammarTestPageAdapter = GrammarTestPageAdapter(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = LanguageTestActivity.configureView$lambda$0$5(ActivityLanguageTestBinding.this, this, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue())
        return configureView$lambda$0$5
        })
        val viewPager22: ViewPager2 = activityLanguageTestBinding.grammarPager
        val grammarTestPageAdapter: GrammarTestPageAdapter = grammarTestPageAdapter
        if (grammarTestPageAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("grammarTestPageAdapter")
        grammarTestPageAdapter = null
        viewPager22.setAdapter(grammarTestPageAdapter)
        activityLanguageTestBinding.lexicalPager.setOffscreenPageLimit(2)
        activityLanguageTestBinding.lexicalPager.setUserInputEnabled(false)
        lexicalTestPageAdapter = LexicalTestPageAdapter(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = LanguageTestActivity.configureView$lambda$0$6(ActivityLanguageTestBinding.this, this, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue())
        return configureView$lambda$0$6
        })
        val viewPager23: ViewPager2 = activityLanguageTestBinding.lexicalPager
        val lexicalTestPageAdapter2: LexicalTestPageAdapter = lexicalTestPageAdapter
        if (lexicalTestPageAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("lexicalTestPageAdapter")
        } else {
        lexicalTestPageAdapter = lexicalTestPageAdapter2
        viewPager23.setAdapter(lexicalTestPageAdapter)
        activityLanguageTestBinding.vocabularyTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json")
        activityLanguageTestBinding.grammarTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json")
        activityLanguageTestBinding.prepareAnimation.setAnimation("vocabulary_test_prepare.json")
        activityLanguageTestBinding.prepareAnimation.setRepeatMode(1)
        activityLanguageTestBinding.prepareAnimation.setRepeatCount(-1)
        val timeTextView: TextView = activityLanguageTestBinding.grammarTestInvitation.timeTextView
        Intrinsics.checkNotNullExpressionValue(timeTextView, "timeTextView")
        setInvitationTimeTextColor(timeTextView)
        val timeTextView2: TextView = activityLanguageTestBinding.lexicalTestInvitation.timeTextView
        Intrinsics.checkNotNullExpressionValue(timeTextView2, "timeTextView")
        setInvitationTimeTextColor(timeTextView2)
        val logoImage: ImageView = activityLanguageTestBinding.grammarTestInvitation.logoImage
        Intrinsics.checkNotNullExpressionValue(logoImage, "logoImage")
        setInvitationLogoSize(logoImage)
        val logoImage2: ImageView = activityLanguageTestBinding.lexicalTestInvitation.logoImage
        Intrinsics.checkNotNullExpressionValue(logoImage2, "logoImage")
        setInvitationLogoSize(logoImage2)
        setupBackPressedHandler()
    }
    fun animateVocabularyTestResult(vocabSizeToday: Int, vocabSizeNext: Int): Unit {
        val activityLanguageTestBinding: ActivityLanguageTestBinding = binding
        if (activityLanguageTestBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguageTestBinding = null
        val vocabularyTestResultsBinding: VocabularyTestResultsBinding = activityLanguageTestBinding.vocabularyTestResults
        vocabularyTestResultsBinding.resultsAnimation.playAnimation()
        vocabularyTestResultsBinding.todayText.animate().alpha(1.0f).setDuration(700L).setStartDelay(500L).withLayer().start()
        vocabularyTestResultsBinding.todayWordsCount.animate().alpha(1.0f).setDuration(200L).setStartDelay(600L).withStartAction(Runnable() {             override // java.lang.Runnable
        void run() {
        LanguageTestActivity.animateVocabularyTestResult$lambda$0$0(vocabSizeToday, vocabularyTestResultsBinding)
        }).withLayer().start()
        vocabularyTestResultsBinding.estimatedText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start()
        vocabularyTestResultsBinding.todayWordsText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start()
        vocabularyTestResultsBinding.nextWordsCount.animate().alpha(1.0f).setDuration(200L).setStartDelay(2100L).withStartAction(Runnable() {             override // java.lang.Runnable
        void run() {
        LanguageTestActivity.animateVocabularyTestResult$lambda$0$1(vocabSizeNext, vocabularyTestResultsBinding)
        }).withLayer().start()
        vocabularyTestResultsBinding.nextMilestoneText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        vocabularyTestResultsBinding.nextWordsText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        vocabularyTestResultsBinding.nextWordsDate.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        vocabularyTestResultsBinding.nextWordsMonth.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
    }
    fun stopProgressAudio(): Unit {
        try {
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.stop()
        } catch (Exception unused) {
        try {
        val mediaPlayer2: MediaPlayer = fillingProgressCompletedAudioPlayer
        if (mediaPlayer2 != null) {
        mediaPlayer2.stop()
        } catch (Exception unused2) {
    }
    fun animateGrammarTestResult(levelToday: String, levelNext: String): Unit {
        val activityLanguageTestBinding: ActivityLanguageTestBinding = binding
        if (activityLanguageTestBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguageTestBinding = null
        val grammarTestResultsBinding: GrammarTestResultsBinding = activityLanguageTestBinding.grammarTestResults
        grammarTestResultsBinding.todayLevel.setText(levelToday)
        grammarTestResultsBinding.nextLevel.setText(levelNext)
        grammarTestResultsBinding.resultsAnimation.playAnimation()
        grammarTestResultsBinding.todayText.animate().alpha(1.0f).setDuration(700L).setStartDelay(500L).withLayer().start()
        grammarTestResultsBinding.todayLevel.animate().alpha(1.0f).setDuration(200L).setStartDelay(600L).withLayer().start()
        grammarTestResultsBinding.estimatedText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start()
        grammarTestResultsBinding.nextLevel.animate().alpha(1.0f).setDuration(200L).setStartDelay(2100L).withLayer().start()
        grammarTestResultsBinding.nextMilestoneText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        grammarTestResultsBinding.nextLevelDate.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
        grammarTestResultsBinding.nextLevelMonth.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start()
    }
    fun calculateNextDate(): NextDate {
        val locale: Locale = Locale.getDefault()
        val plusMonths: LocalDate = LocalDate.now().plusMonths(1L)
        val format: String = plusMonths.format(DateTimeFormatter.ofPattern("d", locale))
        val format2: String = plusMonths.format(DateTimeFormatter.ofPattern("MMMM", locale))
        Intrinsics.checkNotNull(format2)
        if (format2.length() > 0) {
        val sb: StringBuilder = StringBuilder()
        val charAt: Char = format2.charAt(0)
        Intrinsics.checkNotNull(locale)
        val append: StringBuilder = sb.append((Object) CharsKt.uppercase(charAt, locale))
        val substring: String = format2.substring(1)
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)")
        format2 = append.append(substring).toString()
        Intrinsics.checkNotNull(format)
        return NextDate(format, format2)
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
}
