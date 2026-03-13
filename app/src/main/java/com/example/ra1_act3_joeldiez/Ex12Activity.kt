package com.example.ra1_act3_joeldiez

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Ex12Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex12)

        val goToTableButton = findViewById<Button>(R.id.GoToTableButton)

        goToTableButton.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex12Activity1::class.java)
            startActivity(changeActivityIntent)
        }

        val goToGridButton = findViewById<Button>(R.id.GoToGridButton)

        goToGridButton.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex12Activity2::class.java)
            startActivity(changeActivityIntent)
        }

        val goToLinearButton = findViewById<Button>(R.id.GoToLinearButton)

        goToLinearButton.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex12Activity3::class.java)
            startActivity(changeActivityIntent)
        }

        val goBackButton = findViewById<Button>(R.id.GoBackButton)

        goBackButton.setOnClickListener() {
            val changeActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(changeActivityIntent)
        }
    }
}