package com.innoji.evinsight2.data.repository

import com.innoji.evinsight2.data.model.CostItem
import kotlin.math.roundToInt

class CostRepository {
    fun getBiayaListrik(jarakKm: Int): List<CostItem> {
        return listOf(
            CostItem("Hyundai Ioniq 5 Std", (jarakKm * 372.99).roundToInt()),
            CostItem("Hyundai Ioniq 5 Long", (jarakKm * 372.31).roundToInt()),
            CostItem("Nissan Leaf", (jarakKm * 317.17).roundToInt()),
            CostItem("Wuling Air ev Std", (jarakKm * 213.31).roundToInt()),
            CostItem("Wuling Air ev Long", (jarakKm * 219.47).roundToInt())
        )
    }

    fun getBiayaBensin(jarakKm: Int): List<CostItem> {
        return listOf(
            CostItem("LCGC - Pertalite", jarakKm * 500),
            CostItem("LCGC - Pertamax", jarakKm * 725)
        )
    }
}