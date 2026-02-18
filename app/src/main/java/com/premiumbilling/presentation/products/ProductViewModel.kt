package com.premiumbilling.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.premiumbilling.data.local.entity.ProductEntity
import com.premiumbilling.domain.repository.BillingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repository: BillingRepository
) : ViewModel() {

    private val activeBusiness = repository.observeActiveBusiness()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    val products: StateFlow<List<ProductEntity>> = activeBusiness
        .flatMapLatest { business ->
            business?.let { repository.observeProducts(it.id) } ?: flowOf(emptyList())
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addProduct(
        name: String,
        category: String,
        sellingPrice: Double,
        stock: Double,
        gst: Double,
        hsn: String
    ) {
        val businessId = activeBusiness.value?.id ?: return
        if (name.isBlank()) return
        viewModelScope.launch {
            repository.saveProduct(
                ProductEntity(
                    businessId = businessId,
                    name = name.trim(),
                    category = category.ifBlank { "General" },
                    sku = "SKU-${System.currentTimeMillis()}",
                    hsnSac = hsn.ifBlank { "0000" },
                    purchasePrice = sellingPrice * 0.7,
                    sellingPrice = sellingPrice,
                    gstPercent = gst,
                    stockQty = stock,
                    lowStockThreshold = 5.0
                )
            )
        }
    }

    fun deleteProduct(id: Long) {
        viewModelScope.launch { repository.deleteProduct(id) }
    }
}
