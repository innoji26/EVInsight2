package com.innoji.evinsight2.data.model

data class NewsCategory(
    val id: String?,
    val label: String,
    val keywords: List<String> = emptyList()
) {
    companion object {
        val ALL = NewsCategory(null, "All")

        val CATEGORIES = listOf(
            NewsCategory(
                id = "vehicle",
                label = "Vehicle",
                keywords = listOf("vehicle", "car", "cars", "ev", "electric vehicle", "mobil", "kendaraan")
            ),
            NewsCategory(
                id = "battery",
                label = "Battery",
                keywords = listOf("battery", "batteries", "baterai", "lithium", "cell", "pack")
            ),
            NewsCategory(
                id = "charging",
                label = "Charging",
                keywords = listOf("charging", "charger", "charge", "spklu", "station", "fast charging")
            ),
            NewsCategory(
                id = "regulation",
                label = "Regulation",
                keywords = listOf("regulation", "policy", "rule", "incentive", "subsidy", "pemerintah", "aturan", "regulasi")
            ),
            NewsCategory(
                id = "investment",
                label = "Investment",
                keywords = listOf("investment", "funding", "invest", "factory", "plant", "pabrik", "investasi")
            ),
            NewsCategory(
                id = "market",
                label = "Market",
                keywords = listOf("market", "sales", "demand", "price", "share", "pasar", "penjualan", "harga")
            ),
            NewsCategory(
                id = "technology",
                label = "Technology",
                keywords = listOf("technology", "tech", "software", "autonomous", "platform", "teknologi")
            )
        )

        val FILTERS = listOf(ALL) + CATEGORIES

        fun find(id: String?): NewsCategory {
            return FILTERS.firstOrNull { it.id == id } ?: ALL
        }

        fun inferFor(item: NewsItem): NewsCategory {
            val normalizedCategory = item.category.trim().lowercase()
                .replace(" ", "_")
                .replace("-", "_")

            CATEGORIES.firstOrNull { it.id == normalizedCategory }?.let { return it }

            val searchableText = listOf(item.title, item.source, item.category)
                .joinToString(" ")
                .lowercase()
            return CATEGORIES.firstOrNull { category ->
                category.keywords.any { keyword ->
                    searchableText.contains(keyword.lowercase())
                }
            } ?: ALL
        }
    }
}
