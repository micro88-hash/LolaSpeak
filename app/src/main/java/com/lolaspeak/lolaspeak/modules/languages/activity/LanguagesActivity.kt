package com.lolaspeak.lolaspeak.modules.languages.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.view.inputmethod.InputMethodSubtype
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.ActivityLanguagesBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.languages.LanguagesConfigurator
import com.lolaspeak.lolaspeak.modules.languages.adapters.LanguagesDescriptionAdapter
import com.lolaspeak.lolaspeak.modules.languages.interactor.LanguagesInteractorInput
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.languages.router.LanguagesRouterInput
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class LanguagesActivity : LocalizedActivity implements LanguagesActivityInput {
    private var xi: ,
    private val SHOW_SKIP_EXTRA: String
    private var binding: ActivityLanguagesBinding
    private var interactor: LanguagesInteractorInput
    private var router: LanguagesRouterInput
    private var viewAdapter: FirstLaunchListItemAdapter
    private var mv: 3,
    private var iArr: Array<Int>
    fun onCreate(savedInstanceState: Bundle): Unit {
        String str
        super.onCreate(savedInstanceState)
        val inflate: ActivityLanguagesBinding = ActivityLanguagesBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val languagesInteractorInput: LanguagesInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        LanguagesConfigurator.INSTANCE.configure(this)
        configureView()
        try {
        val locale: Locale = Resources.getSystem().getConfiguration().getLocales().get(0)
        if (Intrinsics.areEqual(locale, Locale("pt", "BR"))) {
        str = "pt-BR"
        } else {
        val language: String = locale.getLanguage()
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)")
        val substring: String = language.substring(0, 2)
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)")
        str = substring.toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)")
        } catch (Exception unused) {
        str = ""
        val arrayList: ArrayList = ArrayList()
        if (str.length() > 0) {
        arrayList.add(str)
        val systemService: Any = getSystemService("input_method")
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager")
        val enabledInputMethodSubtypeList: List<InputMethodSubtype> = ((InputMethodManager) systemService).getEnabledInputMethodSubtypeList(null, true)
        Intrinsics.checkNotNullExpressionValue(enabledInputMethodSubtypeList, "getEnabledInputMethodSubtypeList(...)")
        val it: Iterator<InputMethodSubtype> = enabledInputMethodSubtypeList.iterator()
        while (it.hasNext()) {
        val languageTag: String = it.next().getLanguageTag()
        Intrinsics.checkNotNullExpressionValue(languageTag, "getLanguageTag(...)")
        if (languageTag.length() >= 2) {
        val substring2: String = languageTag.substring(0, 2)
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)")
        val lowerCase: String = substring2.toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        if (!Intrinsics.areEqual(lowerCase, str)) {
        arrayList.add(lowerCase)
        val languagesInteractorInput2: LanguagesInteractorInput = interactor
        if (languagesInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        languagesInteractorInput = languagesInteractorInput2
        languagesInteractorInput.initialize(arrayList)
    }
    fun configureView(): Unit {
        val activityLanguagesBinding: ActivityLanguagesBinding = binding
        val activityLanguagesBinding2: ActivityLanguagesBinding = null
        if (activityLanguagesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding = null
        activityLanguagesBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguagesActivity.configureView$lambda$0(LanguagesActivity.this, view)
        })
        val activityLanguagesBinding3: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding3 = null
        activityLanguagesBinding3.skipTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguagesActivity.configureView$lambda$1(LanguagesActivity.this, view)
        })
        val activityLanguagesBinding4: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding4 = null
        val languagesActivity: LanguagesActivity = this
        activityLanguagesBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, languagesActivity, 0.0f, 0.0f, 6, null))
        val activityLanguagesBinding5: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding5 = null
        activityLanguagesBinding5.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LanguagesActivity.configureView$lambda$2(LanguagesActivity.this, view)
        })
        val activityLanguagesBinding6: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLanguagesBinding2 = activityLanguagesBinding6
        activityLanguagesBinding2.languageRecyclerView.setLayoutManager(LinearLayoutManager(languagesActivity))
    }
    private var languagesInteractorInput: LanguagesInteractorInput
    private var languagesInteractorInput: LanguagesInteractorInput
    private var languagesInteractorInput: LanguagesInteractorInput
    fun configure(interactor: LanguagesInteractorInput, router: LanguagesRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun displaySkipButtonState(visible: Boolean): Unit {
        val activityLanguagesBinding: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding = null
        val skipTextView: TextView = activityLanguagesBinding.skipTextView
        Intrinsics.checkNotNullExpressionValue(skipTextView, "skipTextView")
        skipTextView.setVisibility(visible ? 0 : 8)
    }
    fun displayHeadersAndList(screenType: LanguagesScreenType): Unit {
        val ScalingHeaderAdapter scalingHeaderAdapter
        int i
        ConcatAdapter concatAdapter
        val activityLanguagesBinding: ActivityLanguagesBinding = null
        if (screenType == LanguagesScreenType.FIRST_LAUNCH) {
        val activityLanguagesBinding2: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding2 = null
        activityLanguagesBinding2.closeButton.setVisibility(8)
        val activityLanguagesBinding3: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding3 = null
        val languagesAlphaGradientContainer: AlphaGradientConstraintLayout = activityLanguagesBinding3.languagesAlphaGradientContainer
        Intrinsics.checkNotNullExpressionValue(languagesAlphaGradientContainer, "languagesAlphaGradientContainer")
        val alphaGradientConstraintLayout: AlphaGradientConstraintLayout = languagesAlphaGradientContainer
        val layoutParams: LayoutParams = alphaGradientConstraintLayout.getLayoutParams()
        if (layoutParams != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.topMargin = 0
        alphaGradientConstraintLayout.setLayoutParams(marginLayoutParams)
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {                     override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        })
        scalingHeaderAdapter = ScalingHeaderAdapter(ScalingHeaderView.TextStyle.BIG)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        } else {
        val activityLanguagesBinding4: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding4 = null
        activityLanguagesBinding4.closeButton.setVisibility(0)
        val activityLanguagesBinding5: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding5 = null
        val languagesAlphaGradientContainer2: AlphaGradientConstraintLayout = activityLanguagesBinding5.languagesAlphaGradientContainer
        Intrinsics.checkNotNullExpressionValue(languagesAlphaGradientContainer2, "languagesAlphaGradientContainer")
        val alphaGradientConstraintLayout2: AlphaGradientConstraintLayout = languagesAlphaGradientContainer2
        val layoutParams2: LayoutParams = alphaGradientConstraintLayout2.getLayoutParams()
        if (layoutParams2 != null) {
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        marginLayoutParams2.topMargin = UIHelper.dip2px(this, 60.0f)
        alphaGradientConstraintLayout2.setLayoutParams(marginLayoutParams2)
        scalingHeaderAdapter = ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[screenType.ordinal()]
        if (i2 == 1) {
        i = R.string.screen_language_select_title
        } else if (i2 == 2) {
        i = R.string.screen_language_select_title
        } else if (i2 == 3) {
        i = R.string.screen_language_select_interface_language_title
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        i = R.string.screen_language_select_native_language_title
        val string: String = getString(i)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        scalingHeaderAdapter.setTitleText(string)
        val languagesDescriptionAdapter: LanguagesDescriptionAdapter = LanguagesDescriptionAdapter()
        val string2: String = getString(R.string.screen_language_native_language_description)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        languagesDescriptionAdapter.setDescription(string2)
        viewAdapter = FirstLaunchListItemAdapter(true, false, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayHeadersAndList$lambda$2
        displayHeadersAndList$lambda$2 = LanguagesActivity.displayHeadersAndList$lambda$2(LanguagesActivity.this, (FirstLaunchListItem) obj)
        return displayHeadersAndList$lambda$2
        })
        val activityLanguagesBinding6: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding6 = null
        val recyclerView: RecyclerView = activityLanguagesBinding6.languageRecyclerView
        if (screenType == LanguagesScreenType.NATIVE_LANGUAGE) {
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[3]
        adapterArr[0] = scalingHeaderAdapter
        adapterArr[1] = languagesDescriptionAdapter
        val firstLaunchListItemAdapter: FirstLaunchListItemAdapter = viewAdapter
        if (firstLaunchListItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("viewAdapter")
        firstLaunchListItemAdapter = null
        adapterArr[2] = firstLaunchListItemAdapter
        concatAdapter = ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr)
        } else {
        val adapterArr2: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr2[0] = scalingHeaderAdapter
        val firstLaunchListItemAdapter2: FirstLaunchListItemAdapter = viewAdapter
        if (firstLaunchListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("viewAdapter")
        firstLaunchListItemAdapter2 = null
        adapterArr2[1] = firstLaunchListItemAdapter2
        concatAdapter = ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr2)
        recyclerView.setAdapter(concatAdapter)
        val activityLanguagesBinding7: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLanguagesBinding = activityLanguagesBinding7
        activityLanguagesBinding.languageRecyclerView.addOnScrollListener(RecyclerView.OnScrollListener() {             private int currentOffset
        override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
        super.onScrolled(recyclerView2, dx, dy)
        val i3: Int = currentOffset + dy
        currentOffset = i3
        ScalingHeaderAdapter.onScrolled(i3)
        })
    }
    private var languagesInteractorInput: LanguagesInteractorInput
    fun displayLanguages(languageList: List<FirstLaunchListItem>): Unit {
        val activityLanguagesBinding: ActivityLanguagesBinding = binding
        val firstLaunchListItemAdapter: FirstLaunchListItemAdapter = null
        if (activityLanguagesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding = null
        activityLanguagesBinding.loader.setVisibility(8)
        val firstLaunchListItemAdapter2: FirstLaunchListItemAdapter = viewAdapter
        if (firstLaunchListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("viewAdapter")
        } else {
        firstLaunchListItemAdapter = firstLaunchListItemAdapter2
        firstLaunchListItemAdapter.submitList(languageList)
    }
    fun displayMainActivity(isFirstStart: Boolean): Unit {
        val languagesRouterInput: LanguagesRouterInput = router
        if (languagesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        languagesRouterInput = null
        languagesRouterInput.openMainActivity(isFirstStart)
    }
    fun displayContinueButtonEnabledState(enabled: Boolean): Unit {
        val activityLanguagesBinding: ActivityLanguagesBinding = binding
        if (activityLanguagesBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLanguagesBinding = null
        activityLanguagesBinding.continueButton.setEnabled(enabled)
    }
    fun displayActivityResult(): Unit {
        setResult(-1)
    }
    fun close(): Unit {
        val languagesRouterInput: LanguagesRouterInput = router
        if (languagesRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        languagesRouterInput = null
        languagesRouterInput.close()
    }
}
