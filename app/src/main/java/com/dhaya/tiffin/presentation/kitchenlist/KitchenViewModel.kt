package com.dhaya.tiffin.presentation.kitchenlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dhaya.tiffin.data.local.KitchenJsonParser
import com.dhaya.tiffin.data.model.Kitchen
import com.dhaya.tiffin.data.repository.KitchenRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class KitchenUiState(
    val isLoading: Boolean = true,
    val kitchens: List<Kitchen> = emptyList(),
    val error: String? = null
)

class KitchenViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = KitchenRepository(KitchenJsonParser())

    private val _uiState = MutableStateFlow(KitchenUiState())
    val uiState: StateFlow<KitchenUiState> = _uiState

    init {
        loadKitchens()
    }

    private fun loadKitchens() {
        viewModelScope.launch {
            _uiState.value = KitchenUiState(isLoading = true)

            try {
                val kitchens = withContext(Dispatchers.IO) {
                    repository.getKitchens(getApplication())
                }

                _uiState.value = KitchenUiState(
                    isLoading = false,
                    kitchens = kitchens
                )
            } catch (exception: Exception) {
                _uiState.value = KitchenUiState(
                    isLoading = false,
                    error = "Unable to load kitchens. Please try again."
                )
            }
        }
    }
}