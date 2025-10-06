package com.example.skillswap

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.skillswap.databinding.ActivityOnboardingBinding
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var viewPager: ViewPager2
    private lateinit var dotsIndicator: DotsIndicator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewPager = binding.viewPager
        dotsIndicator = binding.dotsIndicator

        // Set up ViewPager2 with fragments
        val fragments = listOf(
            OnboardingFragment.newInstance(
                "Welcome to SkillSwap",
                "Exchange skills, grow together. Learn from \n" +
                        "others while sharing your expertise.",
                R.drawable.ic_onboarding_1
            ),
            OnboardingFragment.newInstance(
                "Find  Your Perfect Match",
                "Connect with people who want to learn what you know, \n" +
                        "and teach what you want to learn.",
                R.drawable.ic_onboarding_2
            ),
            OnboardingFragment.newInstance(
                "Schedule Sessions",
                "Easily coordinate and schedule skill exchange \n" +
                        "sessions that work for both parties.",
                R.drawable.ic_onboarding_3
            )
        )

        val adapter = OnboardingPagerAdapter(this, fragments)
        viewPager.adapter = adapter
        dotsIndicator.setViewPager2(viewPager)

        // Handle "Next" button click
        binding.btnNext.setOnClickListener {
            if (viewPager.currentItem < fragments.size - 1) {
                viewPager.currentItem = viewPager.currentItem + 1
            } else {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
        }

        // Handle "Skip" button click
        binding.btnSkip.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }
    }
}