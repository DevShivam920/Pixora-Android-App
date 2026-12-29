package com.example.pixora.ui

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.pixora.R

class PreviewActivity : AppCompatActivity() {

    private lateinit var previewImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preview)

        previewImage = findViewById(R.id.previewImageView)

        val uriString = intent.getStringExtra("imageUri")
        if (uriString != null) {
            val imageUri = Uri.parse(uriString)
            previewImage.setImageURI(imageUri) // 🔥 Show selected image
        }
    }
}