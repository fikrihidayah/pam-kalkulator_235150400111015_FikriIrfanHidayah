package com.example.kalkulatorr

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var txtHasil: TextView
    private var input = ""
    private var operator = ""
    private var angka1 = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtHasil = findViewById(R.id.txtHasil)

        val angkaButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        for (id in angkaButtons) {
            findViewById<Button>(id).setOnClickListener {
                val value = (it as Button).text.toString()
                input += value
                txtHasil.text = input
            }
        }

        // Tombol operator
        val operatorButtons = listOf(
            R.id.btnTambah to "+",
            R.id.btnKurang to "-",
            R.id.btnKali to "*",
            R.id.btnBagi to "/"
        )

        for ((id, op) in operatorButtons) {
            findViewById<Button>(id).setOnClickListener {
                val angka2 = input.toDoubleOrNull()

                if (angka2 != null) {
                    if (operator.isNotEmpty()) {
                        angka1 = when (operator) {
                            "+" -> angka1 + angka2
                            "-" -> angka1 - angka2
                            "*" -> angka1 * angka2
                            "/" -> if (angka2 != 0.0) angka1 / angka2 else Double.NaN
                            else -> angka1
                        }
                    } else {
                        angka1 = angka2
                    }
                }

                txtHasil.text = angka1.toString()
                operator = op
                input = ""
            }
        }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            val angka2 = input.toDoubleOrNull() ?: 0.0
            val hasil = when (operator) {
                "+" -> angka1 + angka2
                "-" -> angka1 - angka2
                "*" -> angka1 * angka2
                "/" -> if (angka2 != 0.0) angka1 / angka2 else Double.NaN
                else -> angka2
            }
            txtHasil.text = hasil.toString()
            input = hasil.toString()
            angka1 = hasil
            operator = ""
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            input = ""
            operator = ""
            angka1 = 0.0
            txtHasil.text = "0"
        }
    }
}