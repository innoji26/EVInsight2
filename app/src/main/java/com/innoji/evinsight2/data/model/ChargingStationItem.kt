package com.innoji.evinsight2.data.model

data class ChargingStationItem(
    val name: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val locationDetail: String = "",
    val sockets: List<SocketItem> = emptyList(),
    val usageCost: String = "Rp 2666/kWh",
    val additionalInformation: String =
        "Data Maps Charging Station diambil dari Open Charge Map Contributor http://openchargermap.org " +
                "Licensed Under Creative Commons Attribution 4.0 International (CC BY 4.0)",
)
