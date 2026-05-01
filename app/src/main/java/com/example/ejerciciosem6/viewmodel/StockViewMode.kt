package com.example.ejerciciosem6.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class StockViewModel : ViewModel() {

    var cantidadProducto by mutableIntStateOf(12)
        private set

    fun venderUnidad(): Boolean {
        if (cantidadProducto > 0) {
            cantidadProducto -= 2
            return cantidadProducto <= 0
        }
        return false
    }

    fun reiniciarStock() {
        cantidadProducto = 12
    }
}