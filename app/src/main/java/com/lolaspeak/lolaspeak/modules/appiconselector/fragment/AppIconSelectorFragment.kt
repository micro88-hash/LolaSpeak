package com.lolaspeak.lolaspeak.modules.appiconselector.fragment

import android.app.Dialog
import android.content.ComponentName
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.FragmentAppIconSelectorBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.AppIconSelectorConfigurator
import com.lolaspeak.lolaspeak.modules.appiconselector.adapters.AppIconItemAdapter
import com.lolaspeak.lolaspeak.modules.appiconselector.interactor.AppIconSelectorInteractorInput
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.router.AppIconSelectorRouterInput

class AppIconSelectorFragment : EdgeToEdgeBottomSheetDialogFragment(), AppIconSelectorFragmentInput {

    private lateinit var interactor: AppIconSelectorInteractorInput
    private lateinit var router: AppIconSelectorRouterInput
    private lateinit var appIconsAdapter: AppIconItemAdapter
    private var _binding: FragmentAppIconSelectorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.context.setTheme(R.style.BottomSheetDialogTheme)
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAppIconSelectorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        AppIconSelectorConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun configure(
        interactor: AppIconSelectorInteractorInput,
        router: AppIconSelectorRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        if (context != null) {
            binding.applyIconButton.background =
                BackgroundFactory.primaryButton(requireContext(), 16f, 1f)
        }
        binding.applyIconButton.setOnClickListener {
            interactor.applySelectedIcon()
        }
        appIconsAdapter = AppIconItemAdapter { iconId ->
            interactor.setSelectedIconId(iconId)
        }
        binding.iconsRecyclerView.adapter = appIconsAdapter
    }

    override fun close() {
        router.close()
    }

    override fun displayIconChange(selectedIconId: Int) {
        val activity = activity ?: return
        val packageManager = activity.packageManager
        val component = AppIconSelectorHelper.getIconData(selectedIconId).component
        packageManager.setComponentEnabledSetting(
            ComponentName(activity, component),
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP
        )
        AppIconSelectorHelper.appIcons
            .filter { it.component != component }
            .forEach { icon ->
                packageManager.setComponentEnabledSetting(
                    ComponentName(activity, icon.component),
                    PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP
                )
            }
        setFragmentResult(APP_ICON_SELECTOR_REQUEST_KEY, bundleOf())
        interactor.close()
    }

    override fun displayIcons(models: List<AppIconItem>) {
        val context = context ?: return
        if (binding.iconsRecyclerView.layoutManager == null) {
            if (models.size == 2) {
                binding.iconsRecyclerView.layoutManager =
                    GridLayoutManager(context, 2, GridLayoutManager.VERTICAL, false)
            } else {
                binding.iconsRecyclerView.layoutManager =
                    LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
                binding.iconsRecyclerView.addItemDecoration(
                    RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 32f), false)
                )
            }
        }
        appIconsAdapter.submitList(models)
        binding.iconsRecyclerView.post {
            val selectedIndex = models.indexOfFirst { it.isSelected }
            binding.iconsRecyclerView.smoothScrollToPosition(selectedIndex)
        }
    }

    companion object {
        const val TAG = "AppIconSelectorFragment"
        const val LAST_AVAILABLE_ICON_NUMBER_PARAM = "LAST_AVAILABLE_ICON_NUMBER_PARAM"
        const val APP_ICON_SELECTOR_REQUEST_KEY = "APP_ICON_SELECTOR_REQUEST_KEY"

        fun newInstance(lastAvailableIconNumber: Int): AppIconSelectorFragment {
            val fragment = AppIconSelectorFragment()
            val args = Bundle()
            args.putInt(LAST_AVAILABLE_ICON_NUMBER_PARAM, lastAvailableIconNumber)
            fragment.arguments = args
            return fragment
        }
    }
}
