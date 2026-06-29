package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.os.Bundle
import android.util.Size
import android.view.View
import androidx.core.graphics.Insets
import androidx.fragment.app.FragmentActivity
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
class AdaptivePeekHeightBottomSheetDialogFragment : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private var normalViewHeight: Int
    fun getAvailableScreenHeight(): Int {
        return availableScreenHeight
    }
    fun setAvailableScreenHeight(i: Int): Unit {
        availableScreenHeight = i
    }
    fun getNormalViewHeight(): Int {
        return normalViewHeight
    }
    fun setNormalViewHeight(i: Int): Unit {
        normalViewHeight = i
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        initializeHeightParams(view)
    }
    fun initializeHeightParams(rootView: View): Unit {
        Insets systemInsets
        Size fullScreenSize
        val activity: FragmentActivity = getActivity()
        val i: Int = 0
        val height: Int = (activity == null || (fullScreenSize = ContextExtKt.getFullScreenSize(activity)) == null) ? 0 : fullScreenSize.getHeight()
        val activity2: FragmentActivity = getActivity()
        if (activity2 != null && (systemInsets = ContextExtKt.getSystemInsets(activity2)) != null) {
        i = systemInsets.top
        availableScreenHeight = height - i
        if (rootView.isLaidOut() && !rootView.isLayoutRequested()) {
        setNormalViewHeight(rootView.getHeight())
        adjustPeekHeight(getNormalViewHeight())
        } else {
        rootView.addOnLayoutChangeListener(View.OnLayoutChangeListener() {                 override // android.view.View.OnLayoutChangeListener
        void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        view.removeOnLayoutChangeListener(this)
        AdaptivePeekHeightBottomSheetDialogFragment.setNormalViewHeight(rootView.getHeight())
        val adaptivePeekHeightBottomSheetDialogFragment: AdaptivePeekHeightBottomSheetDialogFragment = AdaptivePeekHeightBottomSheetDialogFragment.this
        adaptivePeekHeightBottomSheetDialogFragment.adjustPeekHeight(adaptivePeekHeightBottomSheetDialogFragment.getNormalViewHeight())
        })
    }
    fun adjustPeekHeight(peekHeight: Int): Unit {
        View findViewById
        val dialog: Dialog = getDialog()
        if (dialog == null || (findViewById = dialog.findViewById(R.id.design_bottom_sheet)) == null || peekHeight <= 0) {
        return
        val from: BottomSheetBehavior = BottomSheetBehavior.from(findViewById)
        Intrinsics.checkNotNullExpressionValue(from, "from(...)")
        from.setPeekHeight(peekHeight)
    }
}
