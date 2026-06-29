package com.lolaspeak.lolaspeak.modules.journeysettings.activity

import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityJourneySettingsBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.journeysettings.JourneySettingsConfigurator
import com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysettings.interactor.JourneySettingsInteractorInput
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import com.lolaspeak.lolaspeak.modules.journeysettings.router.JourneySettingsRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function2
class JourneySettingsActivity : LocalizedActivity implements JourneySettingsActivityInput {
    private var xi: ,
    private var binding: ActivityJourneySettingsBinding
    private var interactor: JourneySettingsInteractorInput
    private var journeySettingsItemAdapter: JourneySettingsItemAdapter
    private var router: JourneySettingsRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityJourneySettingsBinding = ActivityJourneySettingsBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val journeySettingsInteractorInput: JourneySettingsInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        JourneySettingsConfigurator.INSTANCE.configure(this)
        configureView()
        val journeySettingsInteractorInput2: JourneySettingsInteractorInput = interactor
        if (journeySettingsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        journeySettingsInteractorInput = journeySettingsInteractorInput2
        journeySettingsInteractorInput.initialize()
    }
    fun configure(interactor: JourneySettingsInteractorInput, router: JourneySettingsRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityJourneySettingsBinding: ActivityJourneySettingsBinding = binding
        val journeySettingsItemAdapter: JourneySettingsItemAdapter = null
        if (activityJourneySettingsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySettingsBinding = null
        activityJourneySettingsBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneySettingsActivity.configureView$lambda$0$0(JourneySettingsActivity.this, view)
        })
        val journeySettingsActivity: JourneySettingsActivity = this
        activityJourneySettingsBinding.saveButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, journeySettingsActivity, 0.0f, 0.0f, 6, null))
        activityJourneySettingsBinding.saveButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneySettingsActivity.configureView$lambda$0$1(JourneySettingsActivity.this, view)
        })
        journeySettingsItemAdapter = JourneySettingsItemAdapter(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$2
        configureView$lambda$0$2 = JourneySettingsActivity.configureView$lambda$0$2(ActivityJourneySettingsBinding.this, this, (JourneySettingsItem) obj, ((Boolean) obj2).booleanValue())
        return configureView$lambda$0$2
        })
        activityJourneySettingsBinding.journeySettingsRecyclerView.setLayoutManager(LinearLayoutManager(journeySettingsActivity))
        activityJourneySettingsBinding.journeySettingsRecyclerView.setItemAnimator(null)
        val recyclerView: RecyclerView = activityJourneySettingsBinding.journeySettingsRecyclerView
        val journeySettingsItemAdapter2: JourneySettingsItemAdapter = journeySettingsItemAdapter
        if (journeySettingsItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("journeySettingsItemAdapter")
        } else {
        journeySettingsItemAdapter = journeySettingsItemAdapter2
        recyclerView.setAdapter(journeySettingsItemAdapter)
    }
    private var journeySettingsInteractorInput: JourneySettingsInteractorInput
    private var journeySettingsInteractorInput: JourneySettingsInteractorInput
    private var journeySettingsRecyclerView: RecyclerView
    private var journeySettingsInteractorInput: JourneySettingsInteractorInput
    fun close(): Unit {
        val journeySettingsRouterInput: JourneySettingsRouterInput = router
        if (journeySettingsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeySettingsRouterInput = null
        journeySettingsRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityJourneySettingsBinding: ActivityJourneySettingsBinding = binding
        if (activityJourneySettingsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySettingsBinding = null
        activityJourneySettingsBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayJourneySettingsItemList(items: List<JourneySettingsItem>): Unit {
        val journeySettingsItemAdapter: JourneySettingsItemAdapter = journeySettingsItemAdapter
        if (journeySettingsItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("journeySettingsItemAdapter")
        journeySettingsItemAdapter = null
        journeySettingsItemAdapter.submitList(items)
    }
    fun displayMinTypeCountHint(minAvailableItemTypes: Int): Unit {
        val activityJourneySettingsBinding: ActivityJourneySettingsBinding = binding
        if (activityJourneySettingsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityJourneySettingsBinding = null
        activityJourneySettingsBinding.hintTextView.setText(getString(R.string.screen_journey_settings_hint, Object[]{Integer.valueOf(minAvailableItemTypes)}))
    }
    fun displayMinAvailableItemTypesAlert(minAvailableItemTypes: Int): Unit {
        val string: String = getString(R.string.screen_journey_settings_alert_text, Object[]{Integer.valueOf(minAvailableItemTypes)})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        AlertDialog.Builder(this, R.style.Dialog).setMessage(string).setCancelable(false).setPositiveButton(R.string.common_ok, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        JourneySettingsActivity.displayMinAvailableItemTypesAlert$lambda$0(JourneySettingsActivity.this, dialogInterface, i)
        }).create().show()
    }
    private var journeySettingsInteractorInput: JourneySettingsInteractorInput
    fun displayActivityResult(): Unit {
        setResult(-1)
    }
}
