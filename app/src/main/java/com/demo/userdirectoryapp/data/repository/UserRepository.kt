package com.demo.userdirectoryapp.data.repository

import com.demo.userdirectoryapp.data.UserApiService
import com.demo.userdirectoryapp.data.model.ApiInfo
import com.demo.userdirectoryapp.data.model.UserApiResponse
import com.demo.userdirectoryapp.data.model.UserData
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val apiService: UserApiService
) {
    suspend fun getUsers(page: Int): UserApiResponse {
        return try {
            apiService.getUsers(results = 20, page = page)
        } catch (e: Exception) {
            UserApiResponse(
                results = arrayListOf(),
                info = ApiInfo(
                    seed = e.message
                )
            )
        }
    }
}