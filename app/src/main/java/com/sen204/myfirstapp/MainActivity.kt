package com.sen204.myfirstapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var currentInput = ""
    private var operator: String? = null
    private var firstOperand: Double? = null
    private var clearDisplay = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.displayTextView)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        buttons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                val btn = it as Button
                if (clearDisplay) {
                    currentInput = ""
                    clearDisplay = false
                }
                currentInput += btn.text
                display.text = currentInput
            }
        }

        val operators = mapOf(
            R.id.btnAdd to "+",
            R.id.btnSub to "-",
            R.id.btnMul to "*",
            R.id.btnDiv to "/",
            R.id.btnMod to "%",
            R.id.btnPow to "^"
        )

        operators.forEach { (id, op) ->
            findViewById<Button>(id).setOnClickListener {
                if (currentInput.isNotEmpty()) {
                    firstOperand = currentInput.toDoubleOrNull()
                    operator = op
                    clearDisplay = true
                }
            }
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            calculateResult()
        }

        findViewById<Button>(R.id.btnAC).setOnClickListener {
            currentInput = ""
            firstOperand = null
            operator = null
            display.text = "0"
        }

        findViewById<Button>(R.id.btnDel).setOnClickListener {
            if (currentInput.isNotEmpty()) {
                currentInput = currentInput.dropLast(1)
                display.text = if (currentInput.isEmpty()) "0" else currentInput
            }
        }

        // Scientific functions
        setupScientificButtons()
    }

    private fun setupScientificButtons() {
        val scientificOps = mapOf(
            R.id.btnSin to "sin",
            R.id.btnCos to "cos",
            R.id.btnTan to "tan",
            R.id.btnSinh to "sinh",
            R.id.btnCosh to "cosh",
            R.id.btnTanh to "tanh",
            R.id.btnLog to "log",
            R.id.btnLn to "ln",
            R.id.btnSqrt to "sqrt",
            R.id.btnFact to "fact"
        )

        scientificOps.forEach { (id, op) ->
            findViewById<Button>(id).setOnClickListener {
                if (currentInput.isNotEmpty()) {
                    val value = currentInput.toDoubleOrNull() ?: return@setOnClickListener
                    val result = when (op) {
                        "sin" -> sin(Math.toRadians(value))
                        "cos" -> cos(Math.toRadians(value))
                        "tan" -> tan(Math.toRadians(value))
                        "sinh" -> sinh(value)
                        "cosh" -> cosh(value)
                        "tanh" -> tanh(value)
                        "log" -> log10(value)
                        "ln" -> ln(value)
                        "sqrt" -> sqrt(value)
                        "fact" -> factorial(value.toInt()).toDouble()
                        else -> 0.0
                    }
                    display.text = result.toString()
                    currentInput = result.toString()
                }
            }
        }

        findViewById<Button>(R.id.btnPi).setOnClickListener {
            currentInput = PI.toString()
            display.text = currentInput
        }

        findViewById<Button>(R.id.btnNpr).setOnClickListener { handleNprNcr("nPr") }
        findViewById<Button>(R.id.btnNcr).setOnClickListener { handleNprNcr("nCr") }
        
        findViewById<Button>(R.id.btnMatrix).setOnClickListener {
            val intent = Intent(this, MatrixActivity::class.java)
            startActivity(intent)
        }
        
        findViewById<Button>(R.id.btnStats).setOnClickListener {
            val intent = Intent(this, StatsActivity::class.java)
            startActivity(intent)
        }
    }

    private fun calculateResult() {
        val secondOperand = currentInput.toDoubleOrNull()
        if (firstOperand != null && secondOperand != null && operator != null) {
            val result = when (operator) {
                "+" -> firstOperand!! + secondOperand
                "-" -> firstOperand!! - secondOperand
                "*" -> firstOperand!! * secondOperand
                "/" -> if (secondOperand != 0.0) firstOperand!! / secondOperand else Double.NaN
                "%" -> firstOperand!! % secondOperand
                "^" -> firstOperand!!.pow(secondOperand)
                "nPr" -> nPr(firstOperand!!.toInt(), secondOperand.toInt()).toDouble()
                "nCr" -> nCr(firstOperand!!.toInt(), secondOperand.toInt()).toDouble()
                else -> 0.0
            }
            display.text = result.toString()
            currentInput = result.toString()
            firstOperand = null
            operator = null
        }
    }

    private fun handleNprNcr(op: String) {
        if (currentInput.isNotEmpty()) {
            firstOperand = currentInput.toDoubleOrNull()
            operator = op
            clearDisplay = true
        }
    }

    private fun factorial(n: Int): Long {
        if (n < 0) return 0
        var res = 1L
        for (i in 2..n) res *= i
        return res
    }

    private fun nPr(n: Int, r: Int): Long {
        if (n < r) return 0
        return factorial(n) / factorial(n - r)
    }

    private fun nCr(n: Int, r: Int): Long {
        if (n < r) return 0
        return factorial(n) / (factorial(r) * factorial(n - r))
    }
}
