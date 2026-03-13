package com.example.ra1_act3_joeldiez

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val goToEx6Button = findViewById<Button>(R.id.ToEx11Button)

        goToEx6Button.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex11Activity::class.java)
            startActivity(changeActivityIntent)
        }

        val goToEx7Button = findViewById<Button>(R.id.ToEx12Button)

        goToEx7Button.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex12Activity::class.java)
            startActivity(changeActivityIntent)
        }

        val goToEx8Button = findViewById<Button>(R.id.ToEx13Button)

        goToEx8Button.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex13Activity::class.java)
            startActivity(changeActivityIntent)
        }

        val goToEx9Button = findViewById<Button>(R.id.ToEx14Button)

        goToEx9Button.setOnClickListener() {
            val changeActivityIntent = Intent(this, Ex14Activity::class.java)
            startActivity(changeActivityIntent)
        }
    }
}