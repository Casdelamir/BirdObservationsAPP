package com.example.android_task.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.android_task.data.entity.BirdObservation
import kotlinx.coroutines.flow.Flow

@Dao
interface BirdObservationDAO {
    @Query("SELECT * FROM birds")
    fun getAll(): Flow<List<BirdObservation>>

    @Insert
    fun insertAll(birdList: List<BirdObservation>)
}