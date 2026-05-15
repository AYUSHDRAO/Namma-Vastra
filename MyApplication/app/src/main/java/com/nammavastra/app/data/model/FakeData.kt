package com.nammavastra.app.data.model

object FakeData {
    val trends = listOf(
        TrendItem(
            id = "demo-trend-1",
            title = "Pastel Shades",
            description = "Soft blush, mint and lilac palettes for urban festive edits.",
            imageUrl = "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab",
            palette = listOf("#EBC8D0", "#CFEDE3", "#D9D0F6", "#F8EDE2")
        ),
        TrendItem(
            id = "demo-trend-2",
            title = "Grey-Silver Fusion",
            description = "Clean silver zari accents paired with cool greys.",
            imageUrl = "https://images.unsplash.com/photo-1492707892479-7bc8d5a4ee93",
            palette = listOf("#9EA3B0", "#D5D7DE", "#6E707A", "#C0C0C0")
        ),
        TrendItem(
            id = "demo-trend-3",
            title = "Modern Temple Borders",
            description = "Contemporary spacing with classic temple motifs.",
            imageUrl = "https://images.unsplash.com/photo-1581044777550-4cfa60707c03",
            palette = listOf("#862B2B", "#C89B3C", "#2E3B67")
        )
    )

    val gallery = listOf(
        GalleryItem(
            id = "demo-gallery-1",
            name = "Ilkal Heritage Drape",
            material = "Silk",
            price = "4200",
            description = "A festive Ilkal saree with contrast pallu and rich border.",
            imageUrl = "https://images.unsplash.com/photo-1618244972963-dbad68f8b727",
            weaverName = "Lakshmi Handlooms",
            whatsapp = "919900001111"
        ),
        GalleryItem(
            id = "demo-gallery-2",
            name = "Molakalmuru Loomline",
            material = "Cotton",
            price = "2800",
            description = "Daily wear elegance with lightweight weave and temple patterns.",
            imageUrl = "https://images.unsplash.com/photo-1524504388940-b1c1722653e1",
            weaverName = "Ravi Weaves",
            whatsapp = "919900002222"
        )
    )
}
