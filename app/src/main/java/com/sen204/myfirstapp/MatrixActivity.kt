package com.sen204.myfirstapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MatrixActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_matrix)

        val m00 = findViewById<EditText>(R.id.m00)
        val m01 = findViewById<EditText>(R.id.m01)
        val m10 = findViewById<EditText>(R.id.m10)
        val m11 = findViewById<EditText>(R.id.m11)
        val btn = findViewById<Button>(R.id.btnCalcDet)
        val result = findViewById<TextView>(R.id.tvMatrixResult)

        btn.setOnClickListener {
            val a = m00.text.toString().toDoubleOrNull() ?: 0.0
            val b = m01.text.toString().toDoubleOrNull() ?: 0.0
            val c = m10.text.toString().toDoubleOrNull() ?: 0.0
            val d = m11.text.toString().toDoubleOrNull() ?: 0.0

            val det = a * d - b * c
            result.text = "Result: $det"
        }
    }
}
