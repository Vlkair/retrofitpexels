package com.example.retrofitpexels.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitpexels.model.Photo
import com.example.retrofitpexels.network.RetrofitClient
import kotlinx.coroutines.launch

class PexelsViewModel: ViewModel() {
    var isRefreshing by mutableStateOf(false)
        private set

    var photos by mutableStateOf<List<Photo>>(emptyList())
    var isLoading by mutableStateOf(false)

    fun refreshPhotos(apiKey: String) {
        viewModelScope.launch {
            isRefreshing = true
            try {
                // Truco del random: pedimos una página al azar del 1 al 50
                val randomPage = (1..50).random()
                val response = RetrofitClient.pexelsApiService.getCuratedPhotos(
                    apikey = apiKey,
                    page = randomPage
                )
                photos = response.photos
                println("Refresco exitoso: Mostrando página aleatoria $randomPage")
            } catch (e: Exception) {
                println("Error en refreshPhotos: ${e.message}")
                e.printStackTrace()
            } finally {
                isRefreshing = false
            }
        }
    }

    fun fetchPhotos(apiKey: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.pexelsApiService.getCuratedPhotos(apiKey)
                if (response.photos.isNotEmpty()) {
                    val primeraFoto = response.photos[0]
                    println("DEBUG: Primera foto ID: ${primeraFoto.id} de ${primeraFoto.photographer}")
                }
                photos = response.photos
            } catch (e: Exception) {
                println("Error en fetchPhotos: ${e.message}")
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
}