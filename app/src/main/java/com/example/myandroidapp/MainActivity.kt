package com.example.myandroidapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val handler = Handler(Looper.getMainLooper())
    private val dialog: AlertDialog?= null
    private val isActive = false
    private val popupRunnable = object : Runnable {
        override fun() {
            if (!isActivy || isFinishing || isDestroyed) return
            showNewYearDialog()
            handler.postDelayed(this, 5000L)
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Окно каждые 5 секунд"
            textSize = 20f
            gravity  = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        setContentView(tv)
    }
    override fun onResume() {
        super.onResume()
        isActivy = true
        handler.removeCallbacks(popupRunnable)
        handler.postDelayed(popupRunnable, 5000L)
    }
    override fun onPause() {
        isActivy = false
        handler.removeCallbacks(popupRunnable)
        dialog?dismiss()
        dialog = null
        super.onPause()
    }
    private fun showNewYearDialog() {
        dialog?.dismiss()
        dialog = AlertDialog.Builder(this)
        .setTitle("С новым годом")
        .setMessage("желаю того сего")
        .setPositiveButton("Спасибо", null)
        .show()
    }
    
}

    
