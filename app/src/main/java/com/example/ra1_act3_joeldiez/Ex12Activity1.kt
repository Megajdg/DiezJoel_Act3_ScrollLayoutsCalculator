package com.example.ra1_act3_joeldiez

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Ex12Activity1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex12_1)

        val goBackButton = findViewById<Button>(R.id.GoBackFromTableButton)

        goBackButton.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex12Activity::class.java)
            startActivity(changeActivityIntent)
        }
    }
}