package com.innoji.evinsight2.data.model

import java.text.NumberFormat
import java.util.Locale

data class CatalogEvItem(
    var id: String = "",
    var battery: CatalogBattery = CatalogBattery(),
    var brand: String = "",
    var charging: CatalogCharging = CatalogCharging(),
    var cons: List<String> = emptyList(),
    var description: String = "",
    var features: List<String> = emptyList(),
    var image: String = "",
    var model: String = "",
    var performance: CatalogPerformance = CatalogPerformance(),
    var powertrain: String = "",
    var price_max: Long = 0,
    var price_min: Long = 0,
    var pros: List<String> = emptyList(),
    var range: CatalogRange = CatalogRange(),
    var vehicle_category: String = "",
    var isFavorite: Boolean = false
) {
    val displayName: String
        get() = listOf(brand, model).filter { it.isNotBlank() }.joinToString(" ")

    val displayCategory: String
        get() = when (vehicle_category.lowercase()) {
            "car" -> "Mobil"
            "motorcycle", "motorbike" -> "Motor"
            else -> vehicle_category.ifBlank { "-" }
        }

    val displayPrice: String
        get() {
            if (price_min <= 0 && price_max <= 0) return "-"
            if (price_max <= 0 || price_min == price_max) return formatRupiah(price_min)
            return "${formatRupiah(price_min)} - ${formatRupiah(price_max)}"
        }

    val displayBattery: String
        get() = if (battery.capacity_kwh > 0) "${battery.capacity_kwh} kWh" else "-"

    val displayRange: String
        get() = if (range.claimed_km > 0) "${range.claimed_km} km" else "-"

    val displayPower: String
        get() = if (performance.power_hp > 0) "${performance.power_hp} hp" else "-"

    val displayTorque: String
        get() = if (performance.torque_nm > 0) "${performance.torque_nm} Nm" else "-"

    val displayCharging: String
        get() = if (charging.dc_kw > 0) "DC ${charging.dc_kw} kW" else "-"

    private fun formatRupiah(value: Long): String {
        return NumberFormat.getCurrencyInstance(Locale("in", "ID"))
            .format(value)
            .replace(",00", "")
    }
}

data class CatalogBattery(
    var capacity_kwh: Int = 0
)

data class CatalogCharging(
    var dc_kw: Int = 0
)

data class CatalogPerformance(
    var power_hp: Int = 0,
    var torque_nm: Int = 0
)

data class CatalogRange(
    var claimed_km: Int = 0
)
