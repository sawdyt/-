package com.footbetpro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 19, 18)
    private val panel = Color.rgb(25, 36, 32)
    private val green = Color.rgb(35, 190, 112)
    private val gold = Color.rgb(224, 185, 91)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 20)
            setBackgroundColor(bg)
        }
        page.addView(label("FOOTBET PRO", 28f, Color.WHITE, true))
        page.addView(label("ФУТБОЛЬНАЯ АНАЛИТИКА", 12f, gold, true))
        page.addView(space(24))
        page.addView(label("Сегодняшние матчи", 21f, Color.WHITE, true))
        page.addView(match("Манчестер Сити", "Реал Мадрид", "20:00"))
        page.addView(match("Бавария", "Пари Сен-Жермен", "22:00"))
        page.addView(space(22))
        page.addView(label("AI-АНАЛИТИКА", 13f, green, true))
        page.addView(label("Умные прогнозы и статистика матчей появятся после подключения источника футбольных данных.", 15f, Color.LTGRAY, false))
        page.addView(space(22))
        page.addView(label("Матчи     LIVE     Статистика     AI     Профиль", 13f, gold, true))
        setContentView(page)
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean) = TextView(this).apply {
        this.text = text; textSize = size; setTextColor(color)
        if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
        setPadding(0, 7, 0, 7)
    }
    private fun space(h: Int) = TextView(this).apply { height = h }
    private fun match(home: String, away: String, time: String) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(18, 12, 18, 12)
        setBackgroundColor(panel)
        val a = label("$home  —  $away", 16f, Color.WHITE, true)
        addView(a)
        addView(label("Сегодня  •  $time  •  Матч", 12f, green, false))
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.setMargins(0, 10, 0, 0)
        layoutParams = lp
    }
}
