package com.example.themini_breedsapp.data

import retrofit2.http.GET

interface DogApiService {

    @GET("breeds/list/all")
    suspend fun getAllBreeds(): DogBreedsResponse
}