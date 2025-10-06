package com.example.skillswap

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class SkillsLearningActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Enable edge-to-edge display
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_skills_learning)

        // Back button to navigate to HomeActivity
        val btnBackToHome: ImageButton = findViewById(R.id.btn_back)
        btnBackToHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        // Explore button to navigate to ExploreFragment
        val btnNavigateExplore: Button = findViewById(R.id.btn_explore)
        btnNavigateExplore.setOnClickListener {
            // Replace the current fragment with ExploreFragment
            supportFragmentManager.beginTransaction()
                .replace(R.id.main, ExploreFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}