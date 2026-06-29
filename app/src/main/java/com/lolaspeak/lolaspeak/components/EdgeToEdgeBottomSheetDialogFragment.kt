package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Window
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lolaspeak.lolaspeak.R
class EdgeToEdgeBottomSheetDialogFragment : BottomSheetDialogFragment {
    private var xi: ,
    private val i: Int
    fun BottomSheetDialog(): new {
        override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
        void onAttachedToWindow() {
        super.onAttachedToWindow()
        val window: Window = getWindow()
        if (window != null) {
        WindowCompat.enableEdgeToEdge(window)
        val insetsController: WindowInsetsControllerCompat = WindowCompat.getInsetsController(window, window.getDecorView())
        insetsController.setAppearanceLightStatusBars(false)
        insetsController.setAppearanceLightNavigationBars(false)
    }
}
