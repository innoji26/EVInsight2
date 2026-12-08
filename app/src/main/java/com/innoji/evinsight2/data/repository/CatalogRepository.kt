package com.innoji.evinsight2.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.innoji.evinsight2.data.model.CatalogEvItem

class CatalogRepository {
    private val database = FirebaseDatabase.getInstance()
    private val catalogRef = database.getReference("ev_catalog")
    private val auth = FirebaseAuth.getInstance()

    fun fetchCatalog(
        onSuccess: (List<CatalogEvItem>) -> Unit,
        onError: (String) -> Unit
    ) {
        catalogRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(catalogSnapshot: DataSnapshot) {
                val userId = auth.currentUser?.uid
                if (userId.isNullOrBlank()) {
                    onSuccess(parseCatalog(catalogSnapshot, emptySet()))
                    return
                }

                database.getReference("favorites")
                    .child(userId)
                    .addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(favoriteSnapshot: DataSnapshot) {
                            val favoriteIds = favoriteSnapshot.children
                                .filter { it.getValue(Boolean::class.java) == true }
                                .mapNotNull { it.key }
                                .toSet()
                            onSuccess(parseCatalog(catalogSnapshot, favoriteIds))
                        }

                        override fun onCancelled(error: DatabaseError) {
                            onError("Gagal mengambil data favorit: ${error.message}")
                        }
                    })
            }

            override fun onCancelled(error: DatabaseError) {
                onError("Gagal mengambil data katalog: ${error.message}")
            }
        })
    }

    fun toggleFavorite(
        item: CatalogEvItem,
        onError: (String) -> Unit
    ) {
        val userId = auth.currentUser?.uid
        if (userId.isNullOrBlank()) {
            onError("User belum login")
            return
        }

        val favoriteRef = database.getReference("favorites").child(userId).child(item.id)
        val task = if (item.isFavorite) {
            favoriteRef.removeValue()
        } else {
            favoriteRef.setValue(true)
        }

        task.addOnFailureListener {
            onError("Gagal memperbarui favorit")
        }
    }

    private fun parseCatalog(
        snapshot: DataSnapshot,
        favoriteIds: Set<String>
    ): List<CatalogEvItem> {
        return snapshot.children.mapNotNull { data ->
            data.getValue(CatalogEvItem::class.java)?.apply {
                id = id.ifBlank { data.key.orEmpty() }
                isFavorite = favoriteIds.contains(id)
            }
        }.sortedBy { it.displayName }
    }
}
