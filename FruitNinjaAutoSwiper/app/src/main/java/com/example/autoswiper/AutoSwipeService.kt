package com.example.autoswiper

import android.accessibilityservice.AccessibilityService
import android.graphics.Path
import android.os.Build
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.GestureDescription

class AutoSwipeService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Screen analysis is intentionally separated from gesture execution.
        // A detector can call swipe() with coordinates for each detected fruit.
    }

    override fun onInterrupt() {}

    fun swipe(points: List<Pair<Float, Float>>, durationMs: Long = 100L) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N || points.size < 2) return

        val path = Path()
        path.moveTo(points[0].first, points[0].second)
        for (i in 1 until points.size) {
            path.lineTo(points[i].first, points[i].second)
        }

        val gesture = GestureDescription.Builder()
            .addStroke(
                GestureDescription.StrokeDescription(
                    path, 0L, durationMs
                )
            )
            .build()

        dispatchGesture(gesture, null, null)
    }
}
