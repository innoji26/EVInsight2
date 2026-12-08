package com.innoji.evinsight2.data.repository

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.innoji.evinsight2.data.model.ChargingStationItem

class ChargingStationRepository {
    private val database = FirebaseDatabase.getInstance()
    private val ref = database.getReference("charging_station")

    fun getAllStations(onSuccess: (List<ChargingStationItem>) -> Unit,
                       onError: (String) -> Unit) {
        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val stations = mutableListOf<ChargingStationItem>()

                for (child in snapshot.children) {
                    val station = child.getValue(ChargingStationItem::class.java)
                    if (station != null) {
                        stations.add(station)
                    }
                }

                onSuccess(stations)
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }
        })
    }
}