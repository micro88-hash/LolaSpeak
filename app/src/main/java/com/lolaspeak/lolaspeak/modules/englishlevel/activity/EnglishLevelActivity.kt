package com.lolaspeak.lolaspeak.modules.englishlevel.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityEnglishLevelBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.englishlevel.EnglishLevelConfigurator
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelDetailsItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.interactor.EnglishLevelInteractorInput
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import com.lolaspeak.lolaspeak.modules.englishlevel.router.EnglishLevelRouterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class EnglishLevelActivity : LocalizedActivity implements EnglishLevelActivityInput {
    private var xi: ,
    private val CURRENT_ENGLISH_LEVEL_EXTRA: String
    private val SELECTED_ENGLISH_LEVEL_EXTRA: String
    private var binding: ActivityEnglishLevelBinding
    private var englishLevelDetailsItemAdapter: EnglishLevelDetailsItemAdapter
    private var englishLevelItemAdapter: EnglishLevelItemAdapter
    private var interactor: EnglishLevelInteractorInput
    private var router: EnglishLevelRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityEnglishLevelBinding = ActivityEnglishLevelBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val englishLevelInteractorInput: EnglishLevelInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        EnglishLevelConfigurator.INSTANCE.configure(this)
        configureView()
        val englishLevelInteractorInput2: EnglishLevelInteractorInput = interactor
        if (englishLevelInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        englishLevelInteractorInput = englishLevelInteractorInput2
        englishLevelInteractorInput.initialize()
    }
    fun configure(interactor: EnglishLevelInteractorInput, router: EnglishLevelRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityEnglishLevelBinding: ActivityEnglishLevelBinding = binding
        if (activityEnglishLevelBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEnglishLevelBinding = null
        activityEnglishLevelBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EnglishLevelActivity.configureView$lambda$0$0(EnglishLevelActivity.this, view)
        })
        val englishLevelActivity: EnglishLevelActivity = this
        activityEnglishLevelBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, englishLevelActivity, 0.0f, 0.0f, 6, null))
        activityEnglishLevelBinding.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EnglishLevelActivity.configureView$lambda$0$1(ActivityEnglishLevelBinding.this, this, view)
        })
        activityEnglishLevelBinding.finishButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, englishLevelActivity, 0.0f, 0.0f, 6, null))
        activityEnglishLevelBinding.finishButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        EnglishLevelActivity.configureView$lambda$0$2(ActivityEnglishLevelBinding.this, this, view)
        })
        englishLevelItemAdapter = EnglishLevelItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$3
        configureView$lambda$0$3 = EnglishLevelActivity.configureView$lambda$0$3(EnglishLevelActivity.this, (EnglishLevelItem) obj)
        return configureView$lambda$0$3
        })
        activityEnglishLevelBinding.englishLevelRecyclerView.setLayoutManager(LinearLayoutManager(englishLevelActivity))
        activityEnglishLevelBinding.englishLevelRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(UIHelper.dip2px(englishLevelActivity, 16.0f), 0, false, 6, null))
        activityEnglishLevelBinding.englishLevelRecyclerView.setAdapter(englishLevelItemAdapter)
        englishLevelDetailsItemAdapter = EnglishLevelDetailsItemAdapter()
        activityEnglishLevelBinding.detailsRecyclerView.setLayoutManager(LinearLayoutManager(englishLevelActivity))
        activityEnglishLevelBinding.detailsRecyclerView.setItemAnimator(null)
        activityEnglishLevelBinding.detailsRecyclerView.setAdapter(englishLevelDetailsItemAdapter)
    }
    private var englishLevelInteractorInput: EnglishLevelInteractorInput
    private var nextButton: Button
    private var englishLevelInteractorInput: EnglishLevelInteractorInput
    private var finishButton: Button
    private var englishLevelInteractorInput: EnglishLevelInteractorInput
    private var englishLevelInteractorInput: EnglishLevelInteractorInput
    fun close(): Unit {
        val englishLevelRouterInput: EnglishLevelRouterInput = router
        if (englishLevelRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        englishLevelRouterInput = null
        englishLevelRouterInput.close()
    }
    fun displayEnglishLevelItems(items: List<EnglishLevelItem>): Unit {
        val englishLevelItemAdapter: EnglishLevelItemAdapter = englishLevelItemAdapter
        if (englishLevelItemAdapter != null) {
        englishLevelItemAdapter.submitList(items)
    }
    fun displayDetailsScreen(englishLevelDetails: EnglishLevelDetails): Unit {
        val activityEnglishLevelBinding: ActivityEnglishLevelBinding = binding
        if (activityEnglishLevelBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityEnglishLevelBinding = null
        activityEnglishLevelBinding.nextButton.setVisibility(8)
        activityEnglishLevelBinding.mainPager.setCurrentItem(1)
        activityEnglishLevelBinding.detailsTitleView.setText(englishLevelDetails.getTitle(this))
        val englishLevelDetailsItemAdapter: EnglishLevelDetailsItemAdapter = englishLevelDetailsItemAdapter
        if (englishLevelDetailsItemAdapter != null) {
        englishLevelDetailsItemAdapter.submitList(englishLevelDetails.getItems())
        activityEnglishLevelBinding.finishButton.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        EnglishLevelActivity.displayDetailsScreen$lambda$0$0(ActivityEnglishLevelBinding.this)
        }, 6300L)
    }
    fun displayActivityResult(selectedEnglishLevel: EnglishLevel): Unit {
        val intent: Intent = Intent()
        intent.putExtra(SELECTED_ENGLISH_LEVEL_EXTRA, selectedEnglishLevel)
        setResult(-1, intent)
    }
    fun displayEnglishLevelChangedBroadcast(selectedEnglishLevel: EnglishLevel): Unit {
        val intent: Intent = Intent(ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)
        intent.putExtra(SELECTED_ENGLISH_LEVEL_EXTRA, selectedEnglishLevel)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }
}
