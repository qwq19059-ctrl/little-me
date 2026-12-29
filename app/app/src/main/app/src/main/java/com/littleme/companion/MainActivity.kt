package com.littleme.companion

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(245, 240, 255))
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "你好呀！我是小小的我 ♡"
            textSize = 25f
            setTextColor(Color.rgb(100, 70, 150))
            gravity = Gravity.CENTER
        }

        val message = TextView(this).apply {
            text = "我們終於開始見面了！"
            textSize = 18f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        }

        layout.addView(title)
        layout.addView(message)

        setContentView(layout)
    }
}
