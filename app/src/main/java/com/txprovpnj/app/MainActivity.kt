package com.txprovpnj.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val blue = Color.rgb(0, 153, 255)
    private val gold = Color.rgb(255, 190, 30)
    private val white = Color.WHITE
    private val dark = Color.rgb(3, 5, 15)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(22, 20, 22, 25)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(0, 15, 45), dark, Color.BLACK)
            )
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
        }

        val title = TextView(this).apply {
            text = "TX PRO VPN J"
            textSize = 29f
            setTextColor(white)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "FAST  •  SECURE  •  PROTECTED"
            textSize = 12f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }

        val crown = TextView(this).apply {
            text = "♛"
            textSize = 55f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setShadowLayer(20f, 0f, 0f, gold)
        }

        val logo = TextView(this).apply {
            text = "TX"
            textSize = 86f
            setTextColor(white)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
            setShadowLayer(28f, 0f, 0f, blue)
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.rgb(2, 12, 35))
                setStroke(5, blue)
            }
            setPadding(35, 20, 35, 20)
        }

        val brand = TextView(this).apply {
            text = "PRO VPN J"
            textSize = 23f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "●  SERVER NOT CONFIGURED"
            textSize = 15f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setPadding(12, 22, 12, 22)
            background = panel(blue)
        }

        val connect = Button(this).apply {
            text = "CONNECT"
            isEnabled = false
            textSize = 19f
            setTextColor(white)
            setBackgroundColor(Color.rgb(0, 75, 180))
        }

        val disconnect = Button(this).apply {
            text = "DISCONNECT"
            isEnabled = false
            textSize = 17f
        }

        val subscription = TextView(this).apply {
            text = "♛  CUSTOMER SUBSCRIPTION\n\n" +
                "Status: SERVER NOT CONFIGURED\n" +
                "Expiry: Awaiting account connection"
            textSize = 15f
            setTextColor(white)
            gravity = Gravity.CENTER
            setPadding(15, 22, 15, 22)
            background = panel(gold)
        }

        val features = TextView(this).apply {
            text = "⚡  FAST CONNECTION\n\n" +
                "♙  SECURE VPN SERVICE\n\n" +
                "◉  AIRTEL CUSTOMER ACCESS"
            textSize = 15f
            setTextColor(blue)
            gravity = Gravity.CENTER
            setPadding(10, 20, 10, 20)
        }

        val footer = TextView(this).apply {
            text = "★  POWERED BY KITUTU EMI  ★"
            textSize = 14f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 10)
        }

        content.addView(title)
        content.addView(subtitle)
        content.addView(crown)

        content.addView(logo, LinearLayout.LayoutParams(
            260, 260
        ).apply {
            gravity = Gravity.CENTER
            topMargin = 5
            bottomMargin = 5
        })

        content.addView(brand)
        content.addView(status)
        content.addView(connect)
        content.addView(disconnect)
        content.addView(subscription)
        content.addView(features)
        content.addView(footer)

        root.addView(content)
        scroll.addView(root)
        setContentView(scroll)
    }

    private fun panel(color: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(Color.rgb(5, 10, 25))
            cornerRadius = 25f
            setStroke(3, color)
        }
    }
}
