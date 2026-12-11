package com.iostyle.launcher

import android.app.WallpaperManager
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.iostyle.launcher.adapters.AppGridAdapter
import com.iostyle.launcher.databinding.ActivityMainBinding
import com.iostyle.launcher.models.AppInfo
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var appAdapter: AppGridAdapter
    private val installedApps = mutableListOf<AppInfo>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Прозорий статус-бар у стилі iOS
        window.apply {
            decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            statusBarColor = Color.TRANSPARENT
        }
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        loadInstalledApps()
        setupRecyclerView()
        startTimeUpdate()
        setupNotificationPanel()
    }
    
    private fun setupUI() {
        // Встановлення часу та дати
        updateDateTime()
        
        // Кнопка налаштувань
        binding.settingsButton.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
        
        // Свайп вниз для шторки
        binding.notificationPanelToggle.setOnClickListener {
            toggleNotificationPanel()
        }
    }
    
    private fun setupRecyclerView() {
        appAdapter = AppGridAdapter(installedApps) { appInfo ->
            launchApp(appInfo)
        }
        
        binding.appsRecyclerView.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 4)
            adapter = appAdapter
            setHasFixedSize(true)
        }
    }
    
    private fun loadInstalledApps() {
        val pm = packageManager
        val mainIntent = Intent(Intent.ACTION_MAIN, null).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }
        
        val apps = pm.queryIntentActivities(mainIntent, 0)
        installedApps.clear()
        
        for (app in apps) {
            val appInfo = AppInfo(
                label = app.loadLabel(pm).toString(),
                packageName = app.activityInfo.packageName,
                icon = app.loadIcon(pm)
            )
            
            // Не показувати сам лаунчер
            if (appInfo.packageName != packageName) {
                installedApps.add(appInfo)
            }
        }
        
        installedApps.sortBy { it.label.lowercase() }
    }
    
    private fun launchApp(appInfo: AppInfo) {
        try {
            val launchIntent = packageManager.getLaunchIntentForPackage(appInfo.packageName)
            launchIntent?.let {
                startActivity(it)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    private fun updateDateTime() {
        val calendar = Calendar.getInstance()
        
        // Час у форматі iOS (HH:mm)
        val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        binding.timeText.text = timeFormat.format(calendar.time)
        
        // Дата у форматі iOS
        val dateFormat = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault())
        binding.dateText.text = dateFormat.format(calendar.time)
    }
    
    private fun startTimeUpdate() {
        binding.timeText.postDelayed(object : Runnable {
            override fun run() {
                updateDateTime()
                binding.timeText.postDelayed(this, 1000)
            }
        }, 1000)
    }
    
    private fun setupNotificationPanel() {
        // Запуск сервісу для шторки
        val serviceIntent = Intent(this, NotificationPanelService::class.java)
        startService(serviceIntent)
    }
    
    private fun toggleNotificationPanel() {
        // Відкриття/закриття кастомної шторки
        val intent = Intent(this, NotificationPanelService::class.java)
        intent.action = "TOGGLE_PANEL"
        startService(intent)
    }
    
    override fun onResume() {
        super.onResume()
        updateDateTime()
    }
}
