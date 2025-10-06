package com.example.skillswap

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddSkillsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_skills)

        // Reference to Spinner
        val skillCategorySpinner: Spinner = findViewById(R.id.spinner_skill_category)

        // Define categories (if not using strings.xml)
        val categories = listOf(
            "Programming", "Design", "Marketing", "Music",
            "Writing", "Photography", "Fitness"
        )

        // Create Adapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        skillCategorySpinner.adapter = adapter

        // Handle Selection
        skillCategorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedCategory = categories[position]
                Toast.makeText(this@AddSkillsActivity, "Selected: $selectedCategory", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Do nothing
            }
        }

        val btnNavigateExplore: Button = findViewById(R.id.submit_skill)
        btnNavigateExplore.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }
    }
}