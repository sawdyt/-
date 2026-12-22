
package com.footbetpro

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    private val bg = Color.rgb(13, 19, 18)
    private val panel = Color.rgb(25, 36, 32)
    private val green = Color.rgb(35, 190, 112)
    private val gold = Color.rgb(224, 185, 91)
    private val white = Color.WHITE
    private val gray = Color.LTGRAY

    private lateinit var root: LinearLayout
    private var currentPage = "Матчи"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        setContentView(root)
        showPage(currentPage)
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER_VERTICAL
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(dp(4), dp(7), dp(4), dp(7))
        }
    }

    private fun space(height: Int): View {
        return View(this).apply {
            layoutParams = LinearLayout.LayoutParams(1, dp(height))
        }
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(12), dp(15), dp(12))
            background = rounded(panel, 14)

            val params = LinearLayout.LayoutParams(-1, -2)
            params.setMargins(0, dp(6), 0, dp(6))
            layoutParams = params
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun showPage(page: String) {
        currentPage = page
        root.removeAllViews()

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(14), dp(18), dp(8))
        }

        header.addView(text("FOOTBET PRO", 25f, white, true))
        header.addView(
            text("ФУТБОЛЬНАЯ АНАЛИТИКА", 11f, gold, true)
        )

        root.addView(header)

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            clipToPadding = false
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(8), dp(18), dp(18))
        }

        when (page) {
            "Матчи" -> matchesPage(content)
            "LIVE" -> livePage(content)
            "Статистика" -> statsPage(content)
            "AI" -> aiPage(content)
            "Профиль" -> profilePage(content)
        }

        scroll.addView(content)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        createNavigation()
    }

    private fun createNavigation() {

        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setBackgroundColor(panel)
            setPadding(dp(3), dp(5), dp(3), dp(5))
            elevation = dp(8).toFloat()
        }

        val pages = listOf(
            "Матчи" to "⚽\nМатчи",
            "LIVE" to "●\nLIVE",
            "Статистика" to "▥\nСтат.",
            "AI" to "✦\nAI",
            "Профиль" to "●\nПрофиль"
        )

        pages.forEach { entry ->

            val page = entry.first
            val caption = entry.second
            val selected = page == currentPage

            val button = TextView(this).apply {
                text = caption
                textSize = 11f
                gravity = Gravity.CENTER
                includeFontPadding = false
                isClickable = true
                isFocusable = true

                setTextColor(
                    if (selected) white else Color.LTGRAY
                )

                if (selected) {
                    setTypeface(null, Typeface.BOLD)
                    background = rounded(
                        Color.rgb(30, 115, 76), 12
                    )
                } else {
                    background = rounded(panel, 12)
                }

                setPadding(dp(2), dp(8), dp(2), dp(8))
                minHeight = dp(60)

                setOnClickListener {
                    if (currentPage != page) {
                        showPage(page)
                    }
                }
            }

            navigation.addView(
                button,
                LinearLayout.LayoutParams(0, dp(64), 1f).apply {
                    setMargins(dp(2), 0, dp(2), 0)
                }
            )
        }

        root.addView(
            navigation,
            LinearLayout.LayoutParams(-1, dp(74))
        )
    }

    private fun matchesPage(content: LinearLayout) {
        content.addView(text("Сегодняшние матчи", 21f, white, true))
        content.addView(text("Футбольные события", 13f, gray))

        addMatch(content, "Манчестер Сити", "Реал Мадрид", "20:00")
        addMatch(content, "Бавария", "Пари Сен-Жермен", "22:00")
        addMatch(content, "Арсенал", "Ливерпуль", "21:45")

        content.addView(space(15))
        content.addView(text("ИНФОРМАЦИЯ", 13f, gold, true))
        content.addView(
            text(
                "Здесь будут отображаться реальные матчи после подключения API-Football.",
                14f, gray
            )
        )
    }

    private fun addMatch(
        content: LinearLayout,
        home: String,
        away: String,
        time: String
    ) {
        val item = card()
        item.addView(text("$home — $away", 16f, white, true))
        item.addView(
            text("Сегодня  •  $time  •  Матч", 12f, green)
        )
        content.addView(item)
    }

    private fun livePage(content: LinearLayout) {
        content.addView(text("LIVE", 23f, green, true))
        content.addView(text("Матчи в реальном времени", 14f, gray))

        val item = card()
        item.addView(text("LIVE-ЦЕНТР", 12f, gold, true))
        item.addView(
            text("Прямые трансляции матчей", 17f, white, true)
        )
        item.addView(
            text(
                "Здесь будут счёт, минуты матча и текущие события.",
                13f, gray
            )
        )
        content.addView(item)
    }

    private fun statsPage(content: LinearLayout) {
        content.addView(text("Статистика", 23f, white, true))
        content.addView(text("Футбольная аналитика", 14f, gray))

        val items = listOf(
            "Форма команд",
            "Последние результаты",
            "Забитые и пропущенные голы",
            "Личные встречи",
            "Турнирные таблицы"
        )

        items.forEach {
            val item = card()
            item.addView(text(it, 15f, white, true))
            item.addView(
                text("Данные появятся после подключения API.", 12f, gray)
            )
            content.addView(item)
        }
    }

    private fun aiPage(content: LinearLayout) {
        content.addView(text("AI-АНАЛИТИКА", 22f, green, true))
        content.addView(
            text(
                "Интеллектуальный анализ футбольных матчей",
                14f, gray
            )
        )

        val item = card()
        item.addView(text("AI-ПРОГНОЗЫ", 17f, gold, true))
        item.addView(
            text(
                "Анализ формы команд, статистики и результатов.",
                14f, white
            )
        )
        content.addView(item)

        content.addView(space(10))
        content.addView(text("В разработке:", 15f, white, true))
        content.addView(text("• Прогнозы исходов матчей", 14f, gray))
        content.addView(text("• Анализ голов и тоталов", 14f, gray))
        content.addView(text("• Сравнение команд", 14f, gray))
        content.addView(text("• Вероятности событий", 14f, gray))
    }

    private fun profilePage(content: LinearLayout) {
        content.addView(text("Профиль", 23f, white, true))

        val item = card()
        item.addView(text("FOOTBET PRO", 20f, gold, true))
        item.addView(text("Пользователь приложения", 14f, gray))
        content.addView(item)

        content.addView(space(12))
        content.addView(text("Настройки", 17f, white, true))
        content.addView(text("Уведомления", 14f, gray))
        content.addView(text("Язык приложения: Русский", 14f, gray))
        content.addView(text("Версия: 1.0", 14f, gray))
    }
}
import os
import requests
from datetime import date
from fastapi import FastAPI, HTTPException
from dotenv import load_dotenv

load_dotenv(os.path.join(os.path.dirname(__file__), ".env"))

API_KEY = os.getenv("API_FOOTBALL_KEY")
API_URL = "https://v3.football.api-sports.io"

app = FastAPI(title="FOOTBET PRO API")


@app.get("/health")
def health():
    return {"status": "ok", "service": "FOOTBET PRO"}


@app.get("/fixtures")
def fixtures(match_date: date):
    if not API_KEY:
        raise HTTPException(
            status_code=500,
            detail="API_FOOTBALL_KEY is not configured"
        )

    try:
        response = requests.get(
            f"{API_URL}/fixtures",
            headers={"x-apisports-key": API_KEY},
            params={"date": match_date.isoformat()},
            timeout=20
        )
        response.raise_for_status()
        data = response.json()

        return {
            "date": match_date.isoformat(),
            "results": data.get("results", 0),
            "matches": data.get("response", [])
        }

    except requests.RequestException as error:
        raise HTTPException(status_code=502, detail=str(error))