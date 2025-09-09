package com.demo.userdirectoryapp.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.demo.userdirectoryapp.data.model.UserData
import com.demo.userdirectoryapp.ui.screens.UserDetailScreen
import com.demo.userdirectoryapp.ui.screens.UserListScreen
import com.google.gson.Gson


@Composable
fun UserAppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "userList"
    ) {
        composable("userList") {
            UserListScreen(onUserClick = { user ->
                val gson = Gson()
                navController.currentBackStackEntry?.savedStateHandle?.set("user", gson.toJson(user))
                navController.navigate("userDetail")
            })
        }

        composable("userDetail") {


            val user = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<String>("user")

            user?.let {
                val userData: UserData =  Gson().fromJson(it, UserData::class.java)
                UserDetailScreen(user = userData)
            }
        }
    }
}