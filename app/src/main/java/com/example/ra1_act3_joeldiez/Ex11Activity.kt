package com.example.ra1_act3_joeldiez

import android.os.Bundle
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class Ex11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex11)

        val horizontalScroll = findViewById<HorizontalScrollView>(R.id.horizontalScroll)
        val toggle = findViewById<ToggleButton>(R.id.scrollbarToggle)

        toggle.setOnClickListener() {
            horizontalScroll.isHorizontalScrollBarEnabled = !horizontalScroll.isHorizontalScrollBarEnabled;
        }
    }
}