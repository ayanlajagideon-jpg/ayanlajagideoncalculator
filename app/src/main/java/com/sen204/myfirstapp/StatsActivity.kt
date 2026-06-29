package com.sen204.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StatsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats)

        val input = findViewById<EditText>(R.id.etStatsInput)
        val btn = findViewById<Button>(R.id.btnCalcStats)
        val result = findViewById<TextView>(R.id.tvStatsResult)

        btn.setOnClickListener {
            val text = input.text.toString()
            val numbers = text.split(",").mapNotNull { it.trim().toDoubleOrNull() }
            if (numbers.isNotEmpty()) {
                val mean = numbers.average()
                result.text = "Mean: $mean"
            } else {
                result.text = "Please enter valid numbers"
            }
        }
    }
}
