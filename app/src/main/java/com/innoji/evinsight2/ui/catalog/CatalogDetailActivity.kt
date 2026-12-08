package com.innoji.evinsight2.ui.catalog

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.innoji.evinsight2.data.model.CatalogBattery
import com.innoji.evinsight2.data.model.CatalogCharging
import com.innoji.evinsight2.data.model.CatalogEvItem
import com.innoji.evinsight2.data.model.CatalogPerformance
import com.innoji.evinsight2.data.model.CatalogRange
import com.innoji.evinsight2.databinding.ActivityCatalogDetailBinding
import com.innoji.evinsight2.util.ThemePreference

class CatalogDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCatalogDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemePreference.applySavedTheme(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCatalogDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bindItem(readItemFromIntent())
    }

    private fun bindItem(item: CatalogEvItem) {
        binding.toolbar.title = item.displayName.ifBlank { "Detail Katalog" }
        binding.toolbar.setNavigationOnClickListener { finish() }

        Glide.with(this)
            .load(item.image.ifBlank { null })
            .centerCrop()
            .into(binding.ivCatalog)

        binding.tvName.text = item.displayName.ifBlank { item.id }
        binding.tvCategory.text = item.displayCategory
        binding.tvPrice.text = item.displayPrice
        binding.tvBattery.text = item.displayBattery
        binding.tvRange.text = item.displayRange
        binding.tvMotor.text = item.displayPower
        binding.tvCharging.text = item.displayCharging
        binding.tvTorque.text = item.displayTorque
        binding.tvDescription.text = item.description.ifBlank { "Deskripsi belum tersedia." }
    }

    private fun readItemFromIntent(): CatalogEvItem {
        return CatalogEvItem(
            id = intent.getStringExtra(EXTRA_ID).orEmpty(),
            brand = intent.getStringExtra(EXTRA_BRAND).orEmpty(),
            model = intent.getStringExtra(EXTRA_MODEL).orEmpty(),
            vehicle_category = intent.getStringExtra(EXTRA_CATEGORY).orEmpty(),
            powertrain = intent.getStringExtra(EXTRA_POWERTRAIN).orEmpty(),
            image = intent.getStringExtra(EXTRA_IMAGE).orEmpty(),
            description = intent.getStringExtra(EXTRA_DESCRIPTION).orEmpty(),
            price_min = intent.getLongExtra(EXTRA_PRICE_MIN, 0),
            price_max = intent.getLongExtra(EXTRA_PRICE_MAX, 0),
            battery = CatalogBattery(intent.getIntExtra(EXTRA_BATTERY_KWH, 0)),
            charging = CatalogCharging(intent.getIntExtra(EXTRA_DC_KW, 0)),
            range = CatalogRange(intent.getIntExtra(EXTRA_RANGE_KM, 0)),
            performance = CatalogPerformance(
                power_hp = intent.getIntExtra(EXTRA_POWER_HP, 0),
                torque_nm = intent.getIntExtra(EXTRA_TORQUE_NM, 0)
            )
        )
    }

    companion object {
        private const val EXTRA_ID = "extra_id"
        private const val EXTRA_BRAND = "extra_brand"
        private const val EXTRA_MODEL = "extra_model"
        private const val EXTRA_CATEGORY = "extra_category"
        private const val EXTRA_POWERTRAIN = "extra_powertrain"
        private const val EXTRA_IMAGE = "extra_image"
        private const val EXTRA_DESCRIPTION = "extra_description"
        private const val EXTRA_PRICE_MIN = "extra_price_min"
        private const val EXTRA_PRICE_MAX = "extra_price_max"
        private const val EXTRA_BATTERY_KWH = "extra_battery_kwh"
        private const val EXTRA_DC_KW = "extra_dc_kw"
        private const val EXTRA_RANGE_KM = "extra_range_km"
        private const val EXTRA_POWER_HP = "extra_power_hp"
        private const val EXTRA_TORQUE_NM = "extra_torque_nm"

        fun newIntent(context: Context, item: CatalogEvItem): Intent {
            return Intent(context, CatalogDetailActivity::class.java).apply {
                putExtra(EXTRA_ID, item.id)
                putExtra(EXTRA_BRAND, item.brand)
                putExtra(EXTRA_MODEL, item.model)
                putExtra(EXTRA_CATEGORY, item.vehicle_category)
                putExtra(EXTRA_POWERTRAIN, item.powertrain)
                putExtra(EXTRA_IMAGE, item.image)
                putExtra(EXTRA_DESCRIPTION, item.description)
                putExtra(EXTRA_PRICE_MIN, item.price_min)
                putExtra(EXTRA_PRICE_MAX, item.price_max)
                putExtra(EXTRA_BATTERY_KWH, item.battery.capacity_kwh)
                putExtra(EXTRA_DC_KW, item.charging.dc_kw)
                putExtra(EXTRA_RANGE_KM, item.range.claimed_km)
                putExtra(EXTRA_POWER_HP, item.performance.power_hp)
                putExtra(EXTRA_TORQUE_NM, item.performance.torque_nm)
            }
        }
    }
}
