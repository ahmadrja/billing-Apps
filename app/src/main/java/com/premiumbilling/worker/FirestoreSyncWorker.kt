package com.premiumbilling.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.firebase.firestore.FirebaseFirestore
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.tasks.await

@HiltWorker
class FirestoreSyncWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val firestore: FirebaseFirestore
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        return try {
            firestore.collection("health").document("ping").set(mapOf("ts" to System.currentTimeMillis())).await()
            Result.success()
        } catch (_: Exception) {
            Result.retry()
        }
    }
}
