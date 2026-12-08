package com.innoji.evinsight2.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.innoji.evinsight2.R
import com.innoji.evinsight2.databinding.ActivityOnBoardingBinding
import com.innoji.evinsight2.ui.login.LoginActivity
import com.innoji.evinsight2.util.ThemePreference

class OnBoardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnBoardingBinding
    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout
    private lateinit var viewModel: OnBoardingViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityOnBoardingBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewPager = binding.viewPager
        tabLayout = binding.tabDots

        // Setup ViewModel dengan factory (tanpa Hilt)
        val factory = OnBoardingViewModelFactory(applicationContext)
        viewModel = ViewModelProvider(this, factory)[OnBoardingViewModel::class.java]

        viewModel.onboardingItems.observe(this) { items ->
            val adapter = OnBoardingAdapter(items)
            viewPager.adapter = adapter
            TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()
            updateButtons(0)
        }

        viewModel.isOnboardingCompleted.observe(this) { isCompleted ->
            if (isCompleted) {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        binding.btnPrev.setOnClickListener {
            viewPager.currentItem -= 1
        }

        binding.btnNext.setOnClickListener {
            val adapter = viewPager.adapter ?: return@setOnClickListener
            if (viewPager.currentItem < adapter.itemCount - 1) {
                viewPager.currentItem += 1
            } else {
                viewModel.completeOnboarding()
            }
        }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateButtons(position)
            }
        })
    }

    private fun updateButtons(position: Int) {
        val lastIndex = (viewPager.adapter?.itemCount ?: 0) - 1
        binding.btnPrev.visibility = if (position == 0) View.GONE else View.VISIBLE
        binding.btnNext.text = getString(if (position == lastIndex) R.string.finish else R.string.next)
    }
}
