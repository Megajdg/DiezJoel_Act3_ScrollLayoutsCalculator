package com.example.ra1_act3_joeldiez

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Ex14Activity : AppCompatActivity() {
    private lateinit var display: TextView
    private lateinit var operationDisplay: TextView
    private var operator: String? = null
    private var operationText = ""
    private var lastNumber: Double = 0.0
    private var newNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex14)

        display = findViewById(R.id.display)
        operationDisplay = findViewById(R.id.display_oldoperation)

        val numberList = listOf(
            R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3,
            R.id.button_4, R.id.button_5, R.id.button_6, R.id.button_7,
            R.id.button_8, R.id.button_9
        )

        numberList.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                writeNumber((it as Button).text.toString())
            }
        }

        findViewById<Button>(R.id.button_sum).setOnClickListener { selectOperator("+") }
        findViewById<Button>(R.id.button_minus).setOnClickListener { selectOperator("-") }
        findViewById<Button>(R.id.button_multiply).setOnClickListener { selectOperator("x") }
        findViewById<Button>(R.id.button_divide).setOnClickListener { selectOperator("/") }

        findViewById<Button>(R.id.button_equal).setOnClickListener { calculate() }

        findViewById<Button>(R.id.button_c).setOnClickListener {
            display.text = "0"
            operator = null
            lastNumber = 0.0
            newNumber = true
            operationDisplay.text = ""
        }
    }

    private fun writeNumber(num: String) {
        val text = display.text.toString()

        // Para escribir el segundo número después del operador
        if (newNumber && (text.contains("+") || text.contains("-") || text.contains("x") || text.contains("/"))) {
            display.text = text + num
            newNumber = false
            return
        }

        // Para escribir el primer número en pantalla
        if (newNumber || text == "0") {
            display.text = num
            newNumber = false
        } else {
            display.text = text + num
        }

        operationDisplay.text = ""
    }

    private fun selectOperator(op: String) {
        val text = display.text.toString()

        // Para sustituir el operador si ya se ha escrito uno
        if (text.endsWith(" + ") || text.endsWith(" - ") || text.endsWith(" x ") || text.endsWith(" / ")) {
            val newText = text.dropLast(3) + " $op "
            display.text = newText
            operator = op
            return
        }

        // Para evitar crashes si se pulsa otro operador con una operación en pantalla
        if (text.contains(" + ") || text.contains(" - ") || text.contains(" x ") || text.contains(" / ")) {
            val parts = text.split(" ")
            if (parts.size >= 3 && parts[2].isNotEmpty()) {
                return
            }
        }

        lastNumber = text.toDouble()
        operator = op

        operationText = "$text $op "
        display.text = operationText
        newNumber = true
    }

    private fun calculate() {
        val text = display.text.toString()

        // Para evitar crash si no hay dígito después del operador
        val lastPart = text.substringAfterLast(" ")
        if (lastPart.isBlank()) {
            return
        }

        val actualNumber = text.substringAfterLast(" ").toDouble()

        val result = when (operator) {
            "+" -> lastNumber + actualNumber
            "-" -> lastNumber - actualNumber
            "x" -> lastNumber * actualNumber
            "/" -> if (actualNumber != 0.0) lastNumber / actualNumber else {
                display.text = "Error"
                operationText = ""
                newNumber = true
                return
            }
            else -> return
        }

        operationDisplay.text = "${formatNumber(lastNumber)} $operator ${formatNumber(actualNumber)}"

        display.text = formatNumber((result))
        operationText = ""
        operator = null
        newNumber = true
    }

    // Para enteros y decimales
    private fun formatNumber(num: Double): String {
        return if (num % 1 == 0.0) {
            num.toInt().toString()
        } else {
            String.format("%.3f", num).trimEnd('0').trimEnd('.')
        }
    }
}