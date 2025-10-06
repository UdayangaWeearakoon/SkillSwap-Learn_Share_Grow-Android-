package com.example.skillswap

import ProfileFragment
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        // Initialize BottomNavigationView
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Set up fragment manager
        val fragmentManager = supportFragmentManager

        // Handle item clicks
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Load Home Fragment
                    val homeFragment = HomeFragment()
                    fragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, homeFragment)
                        .commit()
                    true
                }
                R.id.nav_explore -> {
                    // Load Profile Fragment
                    val exploreFragment = ExploreFragment()
                    fragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, exploreFragment)
                        .commit()
                    true
                }
                R.id.nav_message -> {
                    // Load Settings Fragment
                    val messageFragment = MessageFragment()
                    fragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, messageFragment)
                        .commit()
                    true
                }
                R.id.nav_profile -> {
                    // Load Settings Fragment
                    val profileFragment = ProfileFragment()
                    fragmentManager.beginTransaction()
                        .replace(R.id.fragment_container, profileFragment)
                        .commit()
                    true
                }
                else -> false
            }
        }

        // Set default fragment (e.g., HomeFragment)
        bottomNavigationView.selectedItemId = R.id.nav_home
    }
}