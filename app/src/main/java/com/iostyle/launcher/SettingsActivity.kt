package com.iostyle.launcher

import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.iostyle.launcher.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Прозорий статус-бар
        window.apply {
            decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            statusBarColor = Color.TRANSPARENT
        }

        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences("launcher_prefs", MODE_PRIVATE)

        setupToolbar()
        setupSettings()
    }

    private fun setupToolbar() {
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun setupSettings() {
        // Темна тема
        val isDarkMode = prefs.getBoolean("dark_mode", false)
        binding.darkModeSwitch.isChecked = isDarkMode
        
        binding.darkModeSwitch.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("dark_mode", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Прозора шторка
        val isTransparentPanel = prefs.getBoolean("transparent_panel", true)
        binding.transparentPanelSwitch.isChecked = isTransparentPanel
        
        binding.transparentPanelSwitch.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("transparent_panel", isChecked).apply()
        }

        // Показувати назви додатків
        val showAppLabels = prefs.getBoolean("show_app_labels", true)
        binding.showAppLabelsSwitch.isChecked = showAppLabels
        
        binding.showAppLabelsSwitch.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("show_app_labels", isChecked).apply()
        }

        // Розмір іконок (4 стовпці за замовчуванням)
        val iconSize = prefs.getInt("icon_columns", 4)
        binding.iconSizeSeekBar.progress = iconSize - 3 // 3-6 стовпців
        binding.iconSizeValue.text = "$iconSize стовпців"
        
        binding.iconSizeSeekBar.setOnSeekBarChangeListener(
            object : android.widget.SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: android.widget.SeekBar?, progress: Int, fromUser: Boolean) {
                    val columns = progress + 3
                    binding.iconSizeValue.text = "$columns стовпців"
                    prefs.edit().putInt("icon_columns", columns).apply()
                }
                override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
            }
        )

        // Встановити як лаунчер за замовчуванням
        binding.setDefaultLauncherButton.setOnClickListener {
            setAsDefaultLauncher()
        }

        // Дозволи для шторки
        binding.overlayPermissionButton.setOnClickListener {
            requestOverlayPermission()
        }

        // Скинути налаштування
        binding.resetSettingsButton.setOnClickListener {
            resetSettings()
        }
    }

    private fun setAsDefaultLauncher() {
        val intent = Intent(Intent.ACTION_MAIN)
        intent.addCategory(Intent.CATEGORY_HOME)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
    }

    private fun requestOverlayPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }
    }

    private fun resetSettings() {
        prefs.edit().clear().apply()
        recreate()
    }
}
