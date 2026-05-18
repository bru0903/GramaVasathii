package com.gramavasathi.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.gramavasathi.data.model.Booking
import com.gramavasathi.data.model.FarmStay
import com.gramavasathi.data.model.sampleFarmStays
import kotlinx.coroutines.tasks.await

class FarmRepository {

    private val db = FirebaseFirestore.getInstance()
    private val farmsCollection = db.collection("farmstays")
    private val bookingsCollection = db.collection("bookings")

    // ── Fetch all farm stays from Firestore; fallback to sample data ─────────
    suspend fun getFarmStays(): Result<List<FarmStay>> = runCatching {
        val snapshot = farmsCollection.get().await()
        if (snapshot.isEmpty) {
            // Return sample data when Firestore is empty (offline / demo mode)
            sampleFarmStays()
        } else {
            snapshot.documents.mapNotNull { it.toObject(FarmStay::class.java) }
        }
    }.recoverCatching {
        // Network unavailable — return sample data so app still works
        sampleFarmStays()
    }

    // ── Fetch farm stays filtered by activity ────────────────────────────────
    suspend fun getFarmStaysByActivity(activity: String): Result<List<FarmStay>> = runCatching {
        val snapshot = farmsCollection
            .whereArrayContains("activities", activity)
            .get()
            .await()
        snapshot.documents.mapNotNull { it.toObject(FarmStay::class.java) }
    }.recoverCatching {
        sampleFarmStays().filter { it.activities.contains(activity) }
    }

    // ── Save a new booking ───────────────────────────────────────────────────
    suspend fun saveBooking(booking: Booking): Result<String> = runCatching {
        val docRef = bookingsCollection.add(booking).await()
        docRef.id
    }

    // ── Seed sample data into Firestore (call once from dev) ─────────────────
    suspend fun seedSampleData() {
        sampleFarmStays().forEach { farm ->
            farmsCollection.document(farm.id).set(farm).await()
        }
    }
}
