package com.innoji.evinsight2.ui.home

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.innoji.evinsight2.R
import com.innoji.evinsight2.databinding.ActivityHomeBinding
import com.innoji.evinsight2.ui.catalog.CatalogFragment
import com.innoji.evinsight2.ui.cost.CostFragment
import com.innoji.evinsight2.ui.profile.ProfileFragment
import com.innoji.evinsight2.ui.chargingStation.ChargingStationFragment
import com.innoji.evinsight2.util.ThemePreference

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_cost -> loadFragment(CostFragment())
                R.id.nav_station -> loadFragment(ChargingStationFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
                R.id.nav_catalog -> loadFragment(CatalogFragment())
            }
            true
        }

        if (savedInstanceState == null) {
            binding.bottomNav.selectedItemId = R.id.nav_home
        }
    }

    fun showBottomNav(show: Boolean) {
        binding.bottomNav.visibility = if (show) View.VISIBLE else View.GONE
    }
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.homeFragmentContainer, fragment)
            .commit()
    }
}
