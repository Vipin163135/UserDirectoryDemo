package com.demo.userdirectoryapp.data



import com.demo.userdirectoryapp.data.model.UserApiResponse
import retrofit2.http.GET
import retrofit2.http.Query


interface UserApiService {
    @GET("api/")
    suspend fun getUsers(
        @Query("results") results: Int,
        @Query("page") page: Int
    ): UserApiResponse
}