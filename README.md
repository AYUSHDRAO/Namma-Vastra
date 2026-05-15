# Namma-Vastra (Android)

Premium weaver-to-market trend guide for Ilkal and Molakalmuru saree communities.

## Stack

- Kotlin + Jetpack Compose + Material 3
- MVVM + StateFlow + Repository
- Hilt DI
- Navigation Compose
- Firebase Firestore + Firebase Storage
- Coil image loading

## Firebase Setup

1. Create a Firebase project.
2. Add Android app with package `com.nammavastra.app`.
3. Download `google-services.json` and place it in `app/google-services.json`.
4. Enable:
   - **Cloud Firestore** (Native mode)
   - **Cloud Storage**
5. Add collections:
   - `trend_items`
   - `gallery_items`
6. If needed, enable plugin in `app/build.gradle.kts`:
   - add `alias(libs.plugins.google.services)` inside `plugins { }`

## Firestore Schemas

### `gallery_items`

```json
{
  "name": "",
  "material": "",
  "price": "",
  "description": "",
  "imageUrl": "",
  "weaverName": "",
  "whatsapp": "",
  "timestamp": ""
}
```

### `trend_items`

```json
{
  "title": "",
  "description": "",
  "imageUrl": "",
  "palette": []
}
```

