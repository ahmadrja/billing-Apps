package com.premiumbilling.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.premiumbilling.data.local.entity.BusinessEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BusinessDao {
    @Query("SELECT * FROM businesses ORDER BY id DESC")
    fun observeBusinesses(): Flow<List<BusinessEntity>>

    @Query("SELECT * FROM businesses WHERE isActive = 1 LIMIT 1")
    fun observeActiveBusiness(): Flow<BusinessEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: BusinessEntity): Long

    @Query("UPDATE businesses SET isActive = CASE WHEN id = :businessId THEN 1 ELSE 0 END")
    suspend fun setActive(businessId: Long)
}
