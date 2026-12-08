package com.innoji.evinsight2.data.model

data class SocketItem(
    val type: String = "",          // CCS Type 2, Type 2, CHAdeMO
    val power: String = "",         // 22 kW, 50 kW
    val chargingType: String = "",  // AC / DC
    val icon: String = ""
)
