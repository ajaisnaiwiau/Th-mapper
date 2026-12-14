
package com.tgmapper.lite

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import android.os.Handler
import android.os.Looper

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            criarInterface()
        } catch (e: Exception) {
            mostrarErro()
        }
    }

    private fun criarInterface() {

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
                    "TG Mapper Lite iniciado!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val settingsButton = Button(this).apply {
            text = "CONFIGURAÇÕES"

            setOnClickListener {
                abrirConfiguracoes()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(startButton)
        layout.addView(settingsButton)

        setContentView(layout)
    }

    private fun abrirConfiguracoes() {
        Toast.makeText(
            this,
            "Configurações do TG Mapper Lite",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun mostrarErro() {
        val message = TextView(this).apply {
            text = "Não foi possível iniciar o TG Mapper Lite."
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        setContentView(message)
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
