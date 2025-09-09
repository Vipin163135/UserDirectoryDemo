package com.demo.userdirectoryapp.data.model

data class UserApiResponse(

    var results : ArrayList<UserData> = arrayListOf(),
    var info    : ApiInfo? = ApiInfo()
)
