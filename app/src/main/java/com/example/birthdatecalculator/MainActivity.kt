package com.example.birthdatecalculator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Store the day of your birthdate
        var birthday = 9

        Log.d("Activity231", "Original birthday: $birthday")

        // a. Add 10
        birthday = birthday + 10
        Log.d("Activity231", "After adding 10: $birthday")

        // b. Multiply by 3
        birthday = birthday * 3
        Log.d("Activity231", "After multiplying by 3: $birthday")

        // c. Subtract 5
        birthday = birthday - 5
        Log.d("Activity231", "After subtracting 5: $birthday")

        // d. Divide by 2
        birthday = birthday / 2
        Log.d("Activity231", "Final answer after dividing by 2: $birthday")
    }
    }
