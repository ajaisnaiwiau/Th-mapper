package com.tgmapper.lite

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 25, 25, 25)
            setBackgroundColor(Color.rgb(15, 15, 25))
        }

        val title = TextView(this).apply {
            text = "TG MAPPER LITE"
            textSize = 30f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Mapeador de Mouse e Teclado"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val startButton = Button(this).apply {
            text = "INICIAR MAPEAMENTO"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Configuração iniciada",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val settingsButton = Button(this).apply {
            text = "CONFIGURAÇÕES"
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(startButton)
        layout.addView(settingsButton)

        setContentView(layout)
    }
}
