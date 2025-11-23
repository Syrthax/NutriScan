package com.sarthak.nutriscan.presentation.scan

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ScanViewModel : ViewModel() {
    
    private val _scannedBarcode = MutableStateFlow<String?>(null)
    val scannedBarcode: StateFlow<String?> = _scannedBarcode.asStateFlow()
    
    private val _isScanning = MutableStateFlow(true)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()
    
    fun onBarcodeScanned(barcode: String) {
        _scannedBarcode.value = barcode
        _isScanning.value = false
    }
    
    fun resetScan() {
        _scannedBarcode.value = null
        _isScanning.value = true
    }
    
    fun setManualBarcode(barcode: String) {
        _scannedBarcode.value = barcode
        _isScanning.value = false
    }
}
