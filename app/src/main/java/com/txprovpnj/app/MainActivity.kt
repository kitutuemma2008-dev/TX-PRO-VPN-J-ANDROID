package com.txprovpnj.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val blue = Color.rgb(0, 153, 255)
    private val background = Color.rgb(5, 9, 20)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 35)
            setBackgroundColor(background)
        }

        val logo = TextView(this).apply {
            text = "TX"
            textSize = 68f
            setTextColor(blue)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "TX PRO VPN J"
            textSize = 27f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SECURE  •  CONNECT  •  PROTECT"
            textSize = 12f
            setTextColor(blue)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "●  SERVER NOT CONFIGURED"
            textSize = 15f
            setTextColor(Color.rgb(255, 190, 60))
            gravity = Gravity.CENTER
            setPadding(0, 45, 0, 25)
        }

        val connect = Button(this).apply {
            text = "CONNECT"
            isEnabled = false
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)
        }

        val disconnect = Button(this).apply {
            text = "DISCONNECT"
            isEnabled = false
        }

        val subscription = TextView(this).apply {
            text = "SUBSCRIPTION\nCheck your account status"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 20)
        }

        val footer = TextView(this).apply {
            text = "TX PRO VPN J  |  VERSION 1.0"
            textSize = 11f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 0)
        }

        root.addView(logo)
        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(connect)
        root.addView(disconnect)
        root.addView(subscription)
        root.addView(footer)

        setContentView(root)
    }
}
