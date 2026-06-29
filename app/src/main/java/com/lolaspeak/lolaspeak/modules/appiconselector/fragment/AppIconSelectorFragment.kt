package com.lolaspeak.lolaspeak.modules.appiconselector.fragment

import android.app.Dialog
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentKt
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.FragmentAppIconSelectorBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.AppIconSelectorConfigurator
import com.lolaspeak.lolaspeak.modules.appiconselector.adapters.AppIconItemAdapter
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIcon
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouterInput
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
class AppIconSelectorFragment : EdgeToEdgeBottomSheetDialogFragment implements AppIconSelectorFragmentInput {
    private var k: ,
    private val INSTANCE: Companion
    private val LAST_AVAILABLE_ICON_NUMBER_PARAM: String
    private val TAG: String
    private var _binding: FragmentAppIconSelectorBinding
    private var appIconsAdapter: AppIconItemAdapter
    private var interactor: AppIconSelectorInteractorInput
    private var router: AppIconSelectorRouterInput
    fun getBinding(): FragmentAppIconSelectorBinding {
        val fragmentAppIconSelectorBinding: FragmentAppIconSelectorBinding = _binding
        Intrinsics.checkNotNull(fragmentAppIconSelectorBinding)
        return fragmentAppIconSelectorBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = FragmentAppIconSelectorBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        AppIconSelectorConfigurator.INSTANCE.configure(this)
        configureView()
        val appIconSelectorInteractorInput: AppIconSelectorInteractorInput = interactor
        if (appIconSelectorInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        appIconSelectorInteractorInput = null
        appIconSelectorInteractorInput.initialize()
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    fun configure(interactor: AppIconSelectorInteractorInput, router: AppIconSelectorRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        if (getContext() != null) {
        val button: Button = getBinding().applyIconButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        getBinding().applyIconButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AppIconSelectorFragment.configureView$lambda$0(AppIconSelectorFragment.this, view)
        })
        appIconsAdapter = AppIconItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$1
        configureView$lambda$1 = AppIconSelectorFragment.configureView$lambda$1(AppIconSelectorFragment.this, ((Integer) obj).intValue())
        return configureView$lambda$1
        })
        val recyclerView: RecyclerView = getBinding().iconsRecyclerView
        val appIconItemAdapter: AppIconItemAdapter = appIconsAdapter
        if (appIconItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("appIconsAdapter")
        appIconItemAdapter = null
        recyclerView.setAdapter(appIconItemAdapter)
    }
    private var appIconSelectorInteractorInput: AppIconSelectorInteractorInput
    private var appIconSelectorInteractorInput: AppIconSelectorInteractorInput
    fun close(): Unit {
        val appIconSelectorRouterInput: AppIconSelectorRouterInput = router
        if (appIconSelectorRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        appIconSelectorRouterInput = null
        appIconSelectorRouterInput.close()
    }
    fun displayIconChange(selectedIconId: Int): Unit {
        val activity: FragmentActivity = getActivity()
        if (activity == null) {
        return
        val packageManager: PackageManager = activity.getPackageManager()
        val component: String = AppIconSelectorHelper.INSTANCE.getIconData(selectedIconId).getComponent()
        val fragmentActivity: FragmentActivity = activity
        packageManager.setComponentEnabledSetting(ComponentName(fragmentActivity, component), 1, 1)
        val appIcons: List<AppIcon> = AppIconSelectorHelper.INSTANCE.getAppIcons()
        val arrayList: ArrayList = ArrayList()
        for (Object obj : appIcons) {
        if (!Intrinsics.areEqual(((AppIcon) obj).getComponent(), component)) {
        arrayList.add(obj)
        val it: Iterator = arrayList.iterator()
        while (it.hasNext()) {
        packageManager.setComponentEnabledSetting(ComponentName(fragmentActivity, ((AppIcon) it.next()).getComponent()), 2, 1)
        FragmentKt.setFragmentResult(this, APP_ICON_SELECTOR_REQUEST_KEY, BundleKt.bundleOf())
        val appIconSelectorInteractorInput: AppIconSelectorInteractorInput = interactor
        if (appIconSelectorInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        appIconSelectorInteractorInput = null
        appIconSelectorInteractorInput.close()
    }
    fun displayIcons(models: List<AppIconItem>): Unit {
        val context: Context = getContext()
        if (context == null) {
        return
        if (getBinding().iconsRecyclerView.getLayoutManager() == null) {
        if (models.size() == 2) {
        getBinding().iconsRecyclerView.setLayoutManager(GridLayoutManager(context, 2, 1, false))
        } else {
        getBinding().iconsRecyclerView.setLayoutManager(LinearLayoutManager(context, 0, false))
        getBinding().iconsRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 32.0f), false, 5, null))
        val appIconItemAdapter: AppIconItemAdapter = appIconsAdapter
        if (appIconItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("appIconsAdapter")
        appIconItemAdapter = null
        appIconItemAdapter.submitList(models)
        getBinding().iconsRecyclerView.post(Runnable() {             override // java.lang.Runnable
        void run() {
        AppIconSelectorFragment.displayIcons$lambda$0(models, this)
        })
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(lastAvailableIconNumber: Int): AppIconSelectorFragment {
        val appIconSelectorFragment: AppIconSelectorFragment = AppIconSelectorFragment()
        val bundle: Bundle = Bundle()
        bundle.putInt(AppIconSelectorFragment.LAST_AVAILABLE_ICON_NUMBER_PARAM, lastAvailableIconNumber)
        appIconSelectorFragment.setArguments(bundle)
        return appIconSelectorFragment
    }
    private var it: Iterator
    private var i: Int
}
