package com.example.skillswap

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SkillsSharingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_skills_sharing)

        val btnBackToHome: ImageButton = findViewById(R.id.btn_back)
        btnBackToHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        val btnNavigateExplore: Button = findViewById(R.id.btn_add)
        btnNavigateExplore.setOnClickListener {
            val intent = Intent(this, AddSkillsActivity::class.java)
            startActivity(intent)
        }
    }
}