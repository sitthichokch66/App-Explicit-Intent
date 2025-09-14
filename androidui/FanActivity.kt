package com.example.androidui

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Picasso

class FanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fan)

        // กำหนด URL ของรูปภาพ
        val imageUrl = "https://f.ptcdn.info/222/088/000/mbhx19woiLrXdBxMN30-o.png"
        val imageViewFan: ImageView = findViewById(R.id.image_fan)

        // โค้ด Picasso จะอยู่ตรงนี้
        // มันจะโหลดรูปภาพจาก URL และแสดงใน ImageView ที่เราเตรียมไว้
        Picasso.get().load(imageUrl).into(imageViewFan)
    }
}