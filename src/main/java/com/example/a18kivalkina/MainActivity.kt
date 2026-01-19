package com.example.a18kivalkina

import android.content.SharedPreferences
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var sharedPreferences: SharedPreferences
    private val PREFS_NAME = "SnackBarPrefs"
    private val COUNTER_KEY = "click_counter"
    private var clickCount = 0

    private lateinit var counterTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        val btn1 = findViewById<android.widget.Button>(R.id.btn1)
        val btn2 = findViewById<android.widget.Button>(R.id.btn2)
        val btn3 = findViewById<android.widget.Button>(R.id.btn3)
        counterTextView = findViewById(R.id.counterTextView)


        clickCount = sharedPreferences.getInt(COUNTER_KEY, 0)
        counterTextView.text = "Счетчик нажатий: $clickCount"

        btn1.setOnClickListener {
            Snackbar.make(
                findViewById(R.id.main),//показывает где
                "Это обычный SnackBar",//текст
                Snackbar.LENGTH_SHORT//сколько видно по времени
            ).show()
            updateCounter()//обновляю нажатия
        }
        btn2.setOnClickListener {
            Snackbar.make(
                findViewById(R.id.main),
                "SnackBar с кнопкой действия",
                Snackbar.LENGTH_LONG
            ).setAction("Next") {
                val toast = Toast.makeText(this, "вы нажали на кнопку", Toast.LENGTH_SHORT)

                toast.show()
            }.setActionTextColor(Color.RED).show()
            updateCounter()
        }

        btn3.setOnClickListener {
            val snackbar = Snackbar.make(
                findViewById(R.id.main), "",
                Snackbar.LENGTH_LONG
            )

            snackbar.setActionTextColor(Color.WHITE)
            snackbar.setText("Нестандартный SnackBar")
            snackbar.setAction("Закрыть") {
                snackbar.dismiss()
            }
            snackbar.setActionTextColor(Color.YELLOW)
            snackbar.show()

            updateCounter()
        }
    }


    private fun updateCounter() { // Метод для обновления счетчика
        clickCount++
        sharedPreferences.edit().putInt(COUNTER_KEY, clickCount).apply()

        counterTextView.text = "Счетчик нажатий: $clickCount"


    }
}