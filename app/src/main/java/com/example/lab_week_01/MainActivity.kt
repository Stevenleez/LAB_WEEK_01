package com.example.lab_week_01

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameSubmit = findViewById<Button>(R.id.name_submit)

        nameSubmit.setOnClickListener {
            val nameInput = findViewById<TextInputEditText>(R.id.name_input)
                ?.text.toString().trim()
            val studentNumberInput = findViewById<TextInputEditText>(R.id.student_number_input)
                ?.text.toString().trim()

            when {
                nameInput.isEmpty() -> {
                    Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_LONG)
                        .apply {
                            setGravity(Gravity.CENTER, 0, 0)
                            show()
                        }
                }
                studentNumberInput.length != 11 || !studentNumberInput.all { it.isDigit() } -> {
                    Toast.makeText(
                        this,
                        "Student number has to be 11 digits long",
                        Toast.LENGTH_LONG
                    ).apply {
                        setGravity(Gravity.CENTER, 0, 0)
                        show()
                    }
                }
                else -> {
                    // Success: show both name + student number
                    nameDisplay?.text = getString(R.string.name_greet) +
                            " $nameInput\nStudent No: $studentNumberInput"
                }
            }
        }
    }
}