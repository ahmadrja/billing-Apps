package com.premiumbilling.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "businesses")
data class BusinessEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val gstin: String,
    val address: String,
    val bankAccount: String,
    val upiId: String,
    val invoicePrefix: String,
    val invoiceCounter: Int,
    val isActive: Boolean = false
)
