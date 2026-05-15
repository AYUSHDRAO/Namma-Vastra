package com.nammavastra.app.data.model

import com.google.firebase.Timestamp

data class TrendItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val palette: List<String> = emptyList()
)

data class GalleryItem(
    val id: String = "",
    val name: String = "",
    val material: String = "",
    val price: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val weaverName: String = "",
    val whatsapp: String = "",
    val timestamp: Timestamp = Timestamp.now()
)

data class GalleryUploadRequest(
    val name: String,
    val material: String,
    val price: String,
    val description: String,
    val weaverName: String,
    val whatsapp: String
)

enum class ComplexityLevel(val charge: Double) {
    Simple(200.0), Medium(500.0), Premium(1000.0)
}

data class CostingResult(
    val fairRetailPrice: Double,
    val suggestedBoutiquePrice: Double,
    val estimatedProfitMargin: Double
)
