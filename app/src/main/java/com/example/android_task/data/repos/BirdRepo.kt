package com.example.android_task.data.repos

import android.util.Log
import com.example.android_task.data.dao.BirdObservationDAO
import com.example.android_task.data.entity.BirdObservation
import com.example.android_task.data.services.ApiServices
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.IOException
import javax.inject.Inject

class BirdRepo @Inject constructor(
    private val birdDao: BirdObservationDAO,
    private val apiService: ApiServices
) {

    fun getBirdObservations(): Flow<List<BirdObservation>> {
        return birdDao.getAll()
    }

    suspend fun refreshBirds() {
        withContext(Dispatchers.IO) { // Perform network and DB operations on IO dispatcher
            try {
                val remoteTasksResponse = apiService.getAllBirdObservations() // Fetches from API
                Log.e("Repo",  "New tasks are fetched")
                if (remoteTasksResponse.isSuccessful) {
                    birdDao.insertAll(remoteTasksResponse.body()!!) // Inserts into DB, which updates the Flow
                } else Log.e("RepoGetTasks", "Request failed with code: ${remoteTasksResponse.code()}")
            } catch (e: IOException) {
                // Handle network errors or other exceptions
                e.printStackTrace()
            }
        }
    }
}