package com.example.androidui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonSelf: Button = findViewById(R.id.button_self)
        val buttonFan: Button = findViewById(R.id.button_fan)

        buttonSelf.setOnClickListener {
            // สร้าง Explicit Intent เพื่อเปิด SelfActivity
            val intent = Intent(this, SelfActivity::class.java)
            startActivity(intent)
        }

        buttonFan.setOnClickListener {
            // สร้าง Explicit Intent เพื่อเปิด FanActivity
            val intent = Intent(this, FanActivity::class.java)
            startActivity(intent)
        }
    }
}