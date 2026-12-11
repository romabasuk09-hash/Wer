package com.iostyle.launcher

import android.annotation.SuppressLint
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.*
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import com.iostyle.launcher.databinding.NotificationPanelBinding

class NotificationPanelService : Service() {

    private lateinit var windowManager: WindowManager
    private var notificationPanel: View? = null
    private lateinit var binding: NotificationPanelBinding
    private var isPanelVisible = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == "TOGGLE_PANEL") {
            if (isPanelVisible) {
                hidePanel()
            } else {
                showPanel()
            }
        }
        return START_STICKY
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun showPanel() {
        if (isPanelVisible) return

        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        binding = NotificationPanelBinding.inflate(LayoutInflater.from(this))
        notificationPanel = binding.root

        val layoutFlag = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            layoutFlag,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP
        params.x = 0
        params.y = 0

        setupPanelContent()

        // Закриття при кліку поза панеллю
        binding.root.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_OUTSIDE) {
                hidePanel()
                true
            } else {
                false
            }
        }

        windowManager.addView(notificationPanel, params)
        isPanelVisible = true
    }

    private fun setupPanelContent() {
        // Встановлення градієнту iOS-стилю
        binding.panelBackground.setBackgroundColor(
            ContextCompat.getColor(this, R.color.ios_panel_bg)
        )

        // Яскравість
        binding.brightnessSeekBar.progress = 50
        
        // Wi-Fi кнопка
        binding.wifiButton.setOnClickListener {
            // Тут можна додати функціонал перемикання Wi-Fi
        }
        
        // Bluetooth кнопка
        binding.bluetoothButton.setOnClickListener {
            // Тут можна додати функціонал перемикання Bluetooth
        }
        
        // Режим літака
        binding.airplaneModeButton.setOnClickListener {
            // Тут можна додати функціонал режиму літака
        }
        
        // Мобільні дані
        binding.mobileDataButton.setOnClickListener {
            // Тут можна додати функціонал мобільних даних
        }

        // Ліхтарик
        binding.flashlightButton.setOnClickListener {
            // Тут можна додати функціонал ліхтарика
        }

        // Кнопка закриття
        binding.closeButton.setOnClickListener {
            hidePanel()
        }
    }

    private fun hidePanel() {
        if (!isPanelVisible) return
        
        notificationPanel?.let {
            windowManager.removeView(it)
            notificationPanel = null
        }
        isPanelVisible = false
    }

    override fun onDestroy() {
        super.onDestroy()
        hidePanel()
    }
}
