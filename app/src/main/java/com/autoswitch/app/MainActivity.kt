package com.autoswitch.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("autoswitch", MODE_PRIVATE)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 36)
        }
        layout.addView(TextView(this).apply {
            text = "AutoSwitch\n\nYouTube → ByeDPI\nTelegram → Happ\n\nВключи службу специальных возможностей для обнаружения приложений."
            textSize = 20f
        })
        layout.addView(Button(this).apply {
            text = "Настройки специальных возможностей"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        val toggle = Button(this)
        fun refresh() { toggle.text = if (prefs.getBoolean("enabled", true)) "Автоматизация: ВКЛ" else "Автоматизация: ВЫКЛ" }
        toggle.setOnClickListener {
            prefs.edit().putBoolean("enabled", !prefs.getBoolean("enabled", true)).apply()
            refresh()
        }
        refresh()
        layout.addView(toggle)
        layout.addView(TextView(this).apply {
            text = "\nПрототип. Android показывает системное подтверждение VPN; подключение сторонних приложений зависит от их интерфейса и ограничений ОС."
            textSize = 14f
        })
        setContentView(layout)
    }
}
