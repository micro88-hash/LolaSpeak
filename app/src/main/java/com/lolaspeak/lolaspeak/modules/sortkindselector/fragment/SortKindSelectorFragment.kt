package com.lolaspeak.lolaspeak.modules.sortkindselector.fragment

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.FragmentSortKindSelectorBinding
import com.lolaspeak.lolaspeak.modules.sortkindselector.SortKindSelectorConfigurator
import com.lolaspeak.lolaspeak.modules.sortkindselector.adapters.SortKindItemAdapter
import com.lolaspeak.lolaspeak.modules.sortkindselector.interactor.SortKindSelectorInteractorInput
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.sortkindselector.router.SortKindSelectorRouterInput
import java.util.ArrayList
import java.util.List
import kotlin.TuplesKt
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SortKindSelectorFragment : EdgeToEdgeBottomSheetDialogFragment implements SortKindSelectorFragmentInput {
    private var k: ,
    private val SELECTED_SORT_KIND_PARAM: String
    private val SORT_KINDS_PARAM: String
    private val SORT_RESULT_KEY: String
    private val TAG: String
    private var _binding: FragmentSortKindSelectorBinding
    private var interactor: SortKindSelectorInteractorInput
    private var router: SortKindSelectorRouterInput
    private var sortKindItemAdapter: SortKindItemAdapter
    fun getBinding(): FragmentSortKindSelectorBinding {
        val fragmentSortKindSelectorBinding: FragmentSortKindSelectorBinding = _binding
        Intrinsics.checkNotNull(fragmentSortKindSelectorBinding)
        return fragmentSortKindSelectorBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = FragmentSortKindSelectorBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        SortKindSelectorConfigurator.INSTANCE.configure(this)
        configureView()
        val sortKindSelectorInteractorInput: SortKindSelectorInteractorInput = interactor
        if (sortKindSelectorInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        sortKindSelectorInteractorInput = null
        sortKindSelectorInteractorInput.initialize()
    }
    fun configure(interactor: SortKindSelectorInteractorInput, router: SortKindSelectorRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        getBinding().sortKindRecyclerView.setLayoutManager(LinearLayoutManager(getContext()))
        val sortKindItemAdapter: SortKindItemAdapter = null
        getBinding().sortKindRecyclerView.setItemAnimator(null)
        sortKindItemAdapter = SortKindItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0
        configureView$lambda$0 = SortKindSelectorFragment.configureView$lambda$0(SortKindSelectorFragment.this, (SortKind) obj)
        return configureView$lambda$0
        })
        val recyclerView: RecyclerView = getBinding().sortKindRecyclerView
        val sortKindItemAdapter2: SortKindItemAdapter = sortKindItemAdapter
        if (sortKindItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("sortKindItemAdapter")
        } else {
        sortKindItemAdapter = sortKindItemAdapter2
        recyclerView.setAdapter(sortKindItemAdapter)
    }
    private var sortKindSelectorInteractorInput: SortKindSelectorInteractorInput
    fun close(): Unit {
        val sortKindSelectorRouterInput: SortKindSelectorRouterInput = router
        if (sortKindSelectorRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        sortKindSelectorRouterInput = null
        sortKindSelectorRouterInput.close()
    }
    fun displaySortKinds(items: List<SortKindItem>): Unit {
        val sortKindItemAdapter: SortKindItemAdapter = sortKindItemAdapter
        if (sortKindItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("sortKindItemAdapter")
        sortKindItemAdapter = null
        sortKindItemAdapter.submitList(items)
    }
    fun displaySortKindResult(kind: SortKind): Unit {
        FragmentKt.setFragmentResult(this, SORT_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(SELECTED_SORT_KIND_PARAM, kind)))
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(sortKinds: List<SortKindItem>): SortKindSelectorFragment {
        val sortKindSelectorFragment: SortKindSelectorFragment = SortKindSelectorFragment()
        val bundle: Bundle = Bundle()
        bundle.putParcelableArrayList(SortKindSelectorFragment.SORT_KINDS_PARAM, ArrayList<>(sortKinds))
        sortKindSelectorFragment.setArguments(bundle)
        return sortKindSelectorFragment
    }
}
