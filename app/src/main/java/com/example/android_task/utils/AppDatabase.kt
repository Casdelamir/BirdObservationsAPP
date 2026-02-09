package com.example.android_task.utils

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.android_task.data.dao.BirdObservationDAO
import com.example.android_task.data.entity.BirdObservation

@Database(entities = [BirdObservation::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun birdDao(): BirdObservationDAO
}