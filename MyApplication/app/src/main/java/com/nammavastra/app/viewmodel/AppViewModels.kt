package com.nammavastra.app.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammavastra.app.data.model.ComplexityLevel
import com.nammavastra.app.data.model.CostingResult
import com.nammavastra.app.data.model.GalleryItem
import com.nammavastra.app.data.model.GalleryUploadRequest
import com.nammavastra.app.data.model.TrendItem
import com.nammavastra.app.data.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@HiltViewModel
class TrendBoardViewModel @Inject constructor(private val repo: AppRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<TrendItem>>>(UiState.Loading)
    val state: StateFlow<UiState<List<TrendItem>>> = _state.asStateFlow()
    val isDemoMode: Boolean = repo.isDemoMode()

    init {
        fetch()
    }

    fun fetch() = viewModelScope.launch {
        _state.value = UiState.Loading
        _state.value = repo.getTrends().fold(
            onSuccess = { UiState.Success(it) },
            onFailure = { UiState.Error(it.message ?: "Failed to load trends") }
        )
    }
}

data class GalleryScreenState(
    val gallery: UiState<List<GalleryItem>> = UiState.Loading,
    val isUploading: Boolean = false,
    val message: String? = null,
    val search: String = "",
    val materialFilter: String = "All",
    val favorites: Set<String> = emptySet(),
    val isDemoMode: Boolean = false
)

@HiltViewModel
class GalleryViewModel @Inject constructor(private val repo: AppRepository) : ViewModel() {
    private val _state = MutableStateFlow(GalleryScreenState(isDemoMode = repo.isDemoMode()))
    val state: StateFlow<GalleryScreenState> = _state.asStateFlow()

    init {
        fetch()
    }

    fun fetch() = viewModelScope.launch {
        _state.update { it.copy(gallery = UiState.Loading) }
        _state.update {
            it.copy(
                gallery = repo.getGallery().fold(
                    onSuccess = { data -> UiState.Success(data) },
                    onFailure = { UiState.Error(it.message ?: "Failed to load gallery") }
                )
            )
        }
    }

    fun upload(request: GalleryUploadRequest, imageUri: Uri?) {
        if (_state.value.isDemoMode) {
            _state.update { it.copy(message = "Demo mode: upload is disabled without Firebase.") }
            return
        }
        if (imageUri == null) {
            _state.update { it.copy(message = "Please select an image first.") }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isUploading = true, message = null) }
            val result = repo.uploadGallery(request, imageUri)
            _state.update {
                it.copy(
                    isUploading = false,
                    message = result.fold(
                        onSuccess = { "Upload successful" },
                        onFailure = { e -> e.message ?: "Upload failed" }
                    )
                )
            }
            if (result.isSuccess) fetch()
        }
    }

    fun clearMessage() = _state.update { it.copy(message = null) }
    fun setMessage(value: String) = _state.update { it.copy(message = value) }
    fun setSearch(value: String) = _state.update { it.copy(search = value) }
    fun setMaterial(value: String) = _state.update { it.copy(materialFilter = value) }
    fun toggleFavorite(id: String) = _state.update {
        val next = it.favorites.toMutableSet()
        if (!next.add(id)) next.remove(id)
        it.copy(favorites = next)
    }
}

data class CostingState(
    val materialCost: String = "",
    val dyeCost: String = "",
    val laborHours: String = "",
    val complexity: ComplexityLevel = ComplexityLevel.Medium,
    val result: CostingResult? = null
)

class MaterialCostingViewModel : ViewModel() {
    private val _state = MutableStateFlow(CostingState())
    val state: StateFlow<CostingState> = _state.asStateFlow()

    fun setMaterial(value: String) = _state.update { it.copy(materialCost = value) }
    fun setDye(value: String) = _state.update { it.copy(dyeCost = value) }
    fun setLabor(value: String) = _state.update { it.copy(laborHours = value) }
    fun setComplexity(value: ComplexityLevel) = _state.update { it.copy(complexity = value) }

    fun calculate() {
        val material = _state.value.materialCost.toDoubleOrNull() ?: 0.0
        val dye = _state.value.dyeCost.toDoubleOrNull() ?: 0.0
        val hours = _state.value.laborHours.toDoubleOrNull() ?: 0.0
        val laborCharge = hours * 120.0
        val complexityCharge = _state.value.complexity.charge
        val fairPrice = (material + dye + laborCharge + complexityCharge) * 1.4
        val boutique = fairPrice * 1.2
        val profit = boutique - (material + dye + laborCharge + complexityCharge)
        _state.update {
            it.copy(
                result = CostingResult(
                    fairRetailPrice = fairPrice,
                    suggestedBoutiquePrice = boutique,
                    estimatedProfitMargin = profit
                )
            )
        }
    }
}
