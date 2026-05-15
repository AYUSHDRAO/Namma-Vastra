package com.nammavastra.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.nammavastra.app.data.model.GalleryUploadRequest
import com.nammavastra.app.viewmodel.GalleryViewModel
import com.nammavastra.app.viewmodel.UiState

@Composable
fun LoomGalleryScreen(innerPadding: PaddingValues, vm: GalleryViewModel) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val snackbarHostState = remember { SnackbarHostState() }
    val imageUri = remember { mutableStateOf<Uri?>(null) }
    val name = remember { mutableStateOf("") }
    val material = remember { mutableStateOf("") }
    val price = remember { mutableStateOf("") }
    val description = remember { mutableStateOf("") }
    val weaver = remember { mutableStateOf("") }
    val whatsapp = remember { mutableStateOf("") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { picked ->
        imageUri.value = picked
    }

    LaunchedEffect(state.message) {
        state.message?.let {
            snackbarHostState.showSnackbar(it)
            vm.clearMessage()
        }
    }

    val galleryItems = (state.gallery as? UiState.Success)?.data.orEmpty()
    val filteredItems = galleryItems.filter {
        val query = state.search.trim().lowercase()
        val queryMatch = query.isBlank() ||
            it.name.lowercase().contains(query) ||
            it.material.lowercase().contains(query) ||
            it.weaverName.lowercase().contains(query)
        val materialMatch = state.materialFilter == "All" || it.material.equals(state.materialFilter, true)
        queryMatch && materialMatch
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Loom Gallery", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            if (state.isDemoMode) {
                Text("Demo mode: browse sample sarees. Upload is disabled.", style = MaterialTheme.typography.bodySmall)
            }
        }
        item { SnackbarHost(snackbarHostState) }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { picker.launch("image/*") }, enabled = !state.isDemoMode) {
                        Text(if (imageUri.value == null) "Pick Saree Image" else "Image Selected")
                    }
                    OutlinedTextField(name.value, { name.value = it }, label = { Text("Saree name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(material.value, { material.value = it }, label = { Text("Material") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(price.value, { price.value = it }, label = { Text("Price") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(description.value, { description.value = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(weaver.value, { weaver.value = it }, label = { Text("Weaver name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(whatsapp.value, { whatsapp.value = it }, label = { Text("WhatsApp number") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        enabled = !state.isUploading && !state.isDemoMode,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            val request = GalleryUploadRequest(
                                name = name.value.trim(),
                                material = material.value.trim(),
                                price = price.value.trim(),
                                description = description.value.trim(),
                                weaverName = weaver.value.trim(),
                                whatsapp = whatsapp.value.trim()
                            )
                            if (request.name.isBlank() || request.material.isBlank() || request.price.isBlank() ||
                                request.description.isBlank() || request.weaverName.isBlank() || request.whatsapp.isBlank()
                            ) {
                                vm.setMessage("Please fill all fields before upload.")
                                return@Button
                            }
                            if (imageUri.value == null) {
                                vm.setMessage("Please select an image before upload.")
                                return@Button
                            }
                            vm.upload(request, imageUri.value)
                        }
                    ) {
                        if (state.isUploading) CircularProgressIndicator(modifier = Modifier.height(18.dp))
                        Text(if (state.isUploading) " Uploading..." else "Upload to Gallery")
                    }
                }
            }
        }

        item {
            OutlinedTextField(
                value = state.search,
                onValueChange = vm::setSearch,
                label = { Text("Search in gallery") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Silk", "Cotton", "Blended").forEach { option ->
                    FilterChip(selected = state.materialFilter == option, onClick = { vm.setMaterial(option) }, label = { Text(option) })
                }
            }
        }

        when (val ui = state.gallery) {
            UiState.Loading -> item { CircularProgressIndicator() }
            is UiState.Error -> item {
                Column {
                    Text(ui.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = vm::fetch) { Text("Retry") }
                }
            }
            is UiState.Success -> {
                if (filteredItems.isEmpty()) item { Text("No gallery items found.") }
                items(filteredItems, key = { it.id.ifBlank { it.name } }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            AsyncImage(
                                model = item.imageUrl.takeIf { it.isNotBlank() },
                                contentDescription = item.name.ifBlank { "Saree image" },
                                modifier = Modifier.fillMaxWidth().height(220.dp),
                                contentScale = ContentScale.Crop
                            )
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text(item.name.ifBlank { "Unnamed Saree" }, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                    Text("${item.material.ifBlank { "Unknown" }} | Rs. ${item.price.ifBlank { "--" }}")
                                    Text("By ${item.weaverName.ifBlank { "Unknown Weaver" }}")
                                }
                                IconButton(onClick = { vm.toggleFavorite(item.id) }) {
                                    Icon(
                                        imageVector = if (state.favorites.contains(item.id)) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                        contentDescription = null
                                    )
                                }
                            }
                            Text(item.description.ifBlank { "No description available." })
                            AssistChip(
                                onClick = {
                                    val phone = item.whatsapp.filter { it.isDigit() }
                                    if (phone.isBlank()) {
                                        vm.setMessage("WhatsApp number unavailable for this item.")
                                        return@AssistChip
                                    }
                                    val msg = Uri.encode("Hello, I am interested in your saree.")
                                    val link = "https://wa.me/$phone?text=$msg"
                                    runCatching { uriHandler.openUri(link) }
                                        .onFailure { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link))) } }
                                },
                                label = { Text("WhatsApp Inquiry") }
                            )
                        }
                    }
                }
            }
        }
    }
}
