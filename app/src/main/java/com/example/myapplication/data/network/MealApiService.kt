package com.example.myapplication.data.network

import com.example.myapplication.data.model.Meal
import com.example.myapplication.data.model.Category
import retrofit2.http.GET
import retrofit2.http.Header

interface MealApiService {
    @GET("meals")
    suspend fun getMeals(
        @Header("X-DB-NAME") dbName: String = "f46a4b7f-ae36-4c5e-86ed-b99b7fa1d6fd"
    ): List<Meal>

    @GET("categories")
    suspend fun getCategories(
        @Header("X-DB-NAME") dbName: String = "f46a4b7f-ae36-4c5e-86ed-b99b7fa1d6fd"
    ): List<Category>
}
