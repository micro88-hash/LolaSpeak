package com.lolaspeak.lolaspeak.modules.journeysectionslist.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySectionsListBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.journeysectionslist.JourneySectionsListConfigurator
import com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractorInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class JourneySectionsListActivity : LocalizedActivity implements JourneySectionsListActivityInput {
    private var xi: ,
    private var binding: ActivityJourneySectionsListBinding
    private var interactor: JourneySectionsListInteractorInput
    private var journeySectionsListItemAdapter: JourneySectionsListItemAdapter
    private var router: JourneySectionsListRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityJourneySectionsListBinding = ActivityJourneySectionsListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val journeySectionsListInteractorInput: JourneySectionsListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        JourneySectionsListConfigurator.INSTANCE.configure(this)
        configureView()
        val journeySectionsListInteractorInput2: JourneySectionsListInteractorInput = interactor
        if (journeySectionsListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        journeySectionsListInteractorInput = journeySectionsListInteractorInput2
        journeySectionsListInteractorInput.initialize()
    }
    fun configure(interactor: JourneySectionsListInteractorInput, router: JourneySectionsListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityJourneySectionsListBinding: ActivityJourneySectionsListBinding = binding
        val activityJourneySectionsListBinding2: ActivityJourneySectionsListBinding = null
        if (activityJourneySectionsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityJourneySectionsListBinding.sectionsRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = JourneySectionsListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityJourneySectionsListBinding3: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding3 = null
        activityJourneySectionsListBinding3.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneySectionsListActivity.configureView$lambda$1(JourneySectionsListActivity.this, view)
        })
        journeySectionsListItemAdapter = JourneySectionsListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$2
        configureView$lambda$2 = JourneySectionsListActivity.configureView$lambda$2(JourneySectionsListActivity.this, (JourneySectionsListItem) obj)
        return configureView$lambda$2
        })
        val activityJourneySectionsListBinding4: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding4 = null
        activityJourneySectionsListBinding4.sectionsRecyclerView.setLayoutManager(LinearLayoutManager(this))
        val activityJourneySectionsListBinding5: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityJourneySectionsListBinding2 = activityJourneySectionsListBinding5
        activityJourneySectionsListBinding2.sectionsRecyclerView.setAdapter(journeySectionsListItemAdapter)
    }
    private var insets2: Insets
    private var insets: return
    private var journeySectionsListInteractorInput: JourneySectionsListInteractorInput
    private var activityJourneySectionsListBinding: ActivityJourneySectionsListBinding
    private var journeySectionsListInteractorInput: JourneySectionsListInteractorInput
    private var sectionsRecyclerView: RecyclerView
    private var journeySectionsListInteractorInput2: JourneySectionsListInteractorInput
    fun close(): Unit {
        val journeySectionsListRouterInput: JourneySectionsListRouterInput = router
        if (journeySectionsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeySectionsListRouterInput = null
        journeySectionsListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityJourneySectionsListBinding: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding = null
        activityJourneySectionsListBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayEnglishLevel(currentEnglishLevel: EnglishLevel): Unit {
        val activityJourneySectionsListBinding: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding = null
        activityJourneySectionsListBinding.titleTextView.setText(currentEnglishLevel.getTitleResource())
    }
    fun displayJourneySections(journeySections: List<JourneySectionsListItem>): Unit {
        val journeySectionsListItemAdapter: JourneySectionsListItemAdapter = journeySectionsListItemAdapter
        if (journeySectionsListItemAdapter != null) {
        journeySectionsListItemAdapter.submitList(journeySections)
    }
    fun displaySelectedSectionResult(selectedSectionId: Int): Unit {
        val intent: Intent = Intent()
        intent.putExtra(SELECTED_SECTION_ID_EXTRA, selectedSectionId)
        setResult(-1, intent)
    }
    fun displayFutureContentHint(): Unit {
        val journeySectionsListRouterInput: JourneySectionsListRouterInput = router
        if (journeySectionsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeySectionsListRouterInput = null
        journeySectionsListRouterInput.openFutureContentHint()
    }
    fun displayCurrentSection(currentSectionIndex: Int): Unit {
        val activityJourneySectionsListBinding: ActivityJourneySectionsListBinding = binding
        if (activityJourneySectionsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySectionsListBinding = null
        activityJourneySectionsListBinding.sectionsRecyclerView.scrollToPosition(currentSectionIndex)
    }
}
