package com.dating.utils.extensions

import android.content.Context
import android.graphics.Insets
import android.graphics.Point
import android.view.LayoutInflater
import android.view.WindowInsets
import android.view.WindowManager

val Context.layoutInflater: LayoutInflater
    get() = getSystemServiceAs(Context.LAYOUT_INFLATER_SERVICE)

val Context.windowManager: WindowManager
    get() = getSystemServiceAs(Context.WINDOW_SERVICE)

fun WindowManager.currentWindowMetricsPointCompat(): Point {
    return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
        val windowInsets = currentWindowMetrics.windowInsets
        var insets: Insets = windowInsets.getInsets(WindowInsets.Type.navigationBars())
        windowInsets.displayCutout?.run {
            insets = Insets.max(insets, Insets.of(safeInsetLeft, safeInsetTop, safeInsetRight, safeInsetBottom))
        }
        val insetsWidth = insets.right + insets.left
        val insetsHeight = insets.top + insets.bottom
        Point(currentWindowMetrics.bounds.width() - insetsWidth, currentWindowMetrics.bounds.height() - insetsHeight)
    }else{
        Point().apply {
            defaultDisplay.getSize(this)
        }
    }
}

@Suppress("UNCHECKED_CAST")
fun <T> Context.getSystemServiceAs(serviceName: String) = getSystemService(serviceName) as T