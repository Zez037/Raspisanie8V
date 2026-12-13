package com.autoswitch.app

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.accessibility.AccessibilityEvent

class SwitchAccessibilityService : AccessibilityService() {
    private val handler = Handler(Looper.getMainLooper())
    private var lastPackage = ""
    private var busy = false

    companion object {
        private const val YOUTUBE = "com.google.android.youtube"
        private const val TELEGRAM = "org.telegram.messenger"
        // Common application IDs. Actual IDs can vary by distribution.
        private const val BYEDPI = "io.github.dovecoteescapee.byedpi"
        private val HAPP_IDS = listOf("com.happproxy", "su.happ.proxyutility")
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        if (!getSharedPreferences("autoswitch", MODE_PRIVATE).getBoolean("enabled", true)) return
        val pkg = event.packageName?.toString() ?: return
        val vpn = when (pkg) {
            YOUTUBE -> BYEDPI
            TELEGRAM -> HAPP_IDS.firstOrNull { installed(it) } ?: return
            else -> return
        }
        if (pkg == lastPackage || busy) return
        lastPackage = pkg
        busy = true
        handler.postDelayed({
            val launch = packageManager.getLaunchIntentForPackage(vpn)
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(launch)
                // Deliberately do not simulate a tap: app UI and system VPN consent
                // must be explicitly verified by the user for safety and reliability.
            }
            handler.postDelayed({
                val target = packageManager.getLaunchIntentForPackage(pkg)
                target?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                if (target != null) startActivity(target)
                busy = false
            }, 900)
        }, 350)
    }

    private fun installed(id: String): Boolean = try {
        packageManager.getPackageInfo(id, 0); true
    } catch (_: Exception) { false }

    override fun onInterrupt() { busy = false }
}
