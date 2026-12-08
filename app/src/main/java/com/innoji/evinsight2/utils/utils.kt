package com.innoji.evinsight2.utils

import com.innoji.evinsight2.R

fun mapSocketIcon(icon: String?): Int {
    return when (icon) {
        "ic_socket_ccs" -> R.drawable.ic_socket_ccs
        "ic_socket_type2" -> R.drawable.ic_socket_type2
        "ic_socket_chademo" -> R.drawable.ic_socket_chademo
            else -> R.drawable.ic_station
    }
}