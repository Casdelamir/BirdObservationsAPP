package com.example.android_task.data.services

import com.example.android_task.data.entity.BirdObservation
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Headers

interface ApiServices {

//TODO set different regions
    @GET("obs/BG/recent")
    @Headers("x-ebirdapitoken: 6lbk4ff62kqn")
    suspend fun getAllBirdObservations() : Response<List<BirdObservation>>
}