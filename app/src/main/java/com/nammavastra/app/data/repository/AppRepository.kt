package com.nammavastra.app.data.repository

import android.net.Uri
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import com.nammavastra.app.data.model.FakeData
import com.nammavastra.app.data.model.GalleryItem
import com.nammavastra.app.data.model.GalleryUploadRequest
import com.nammavastra.app.data.model.TrendItem
import com.nammavastra.app.data.remote.FirebaseManager
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepository @Inject constructor(
    private val firestore: FirebaseFirestore?,
    private val storage: FirebaseStorage?,
    private val firebaseManager: FirebaseManager
) {
    fun isDemoMode(): Boolean = !firebaseManager.isFirebaseConfigured()

    suspend fun getTrends(): Result<List<TrendItem>> = runCatching {
        if (isDemoMode()) return@runCatching FakeData.trends
        val db = firestore ?: return@runCatching FakeData.trends
        val snapshot = db.collection("trend_items").get().await()
        val items = snapshot.documents.mapNotNull { it.toObject(TrendItem::class.java)?.copy(id = it.id) }
        if (items.isNotEmpty()) items else FakeData.trends
    }

    suspend fun getGallery(): Result<List<GalleryItem>> = runCatching {
        if (isDemoMode()) return@runCatching FakeData.gallery
        val db = firestore ?: return@runCatching FakeData.gallery
        db.collection("gallery_items")
            .orderBy("timestamp")
            .get()
            .await()
            .documents
            .mapNotNull { it.toObject(GalleryItem::class.java)?.copy(id = it.id) }
            .reversed()
    }

    suspend fun uploadGallery(request: GalleryUploadRequest, imageUri: Uri): Result<Unit> = runCatching {
        if (isDemoMode()) {
            error("Demo mode enabled: upload requires Firebase configuration.")
        }
        val db = firestore ?: error("Firebase is not configured. Add google-services.json.")
        val st = storage ?: error("Firebase Storage is not configured. Add google-services.json.")
        val ref = st.reference.child("gallery_images/${UUID.randomUUID()}.jpg")
        ref.putFile(imageUri).await()
        val url = ref.downloadUrl.await().toString()
        val payload = hashMapOf(
            "name" to request.name,
            "material" to request.material,
            "price" to request.price,
            "description" to request.description,
            "imageUrl" to url,
            "weaverName" to request.weaverName,
            "whatsapp" to request.whatsapp,
            "timestamp" to Timestamp.now()
        )
        db.collection("gallery_items").add(payload).await()
    }

    val fallbackTrendItems: List<TrendItem> = FakeData.trends
}
