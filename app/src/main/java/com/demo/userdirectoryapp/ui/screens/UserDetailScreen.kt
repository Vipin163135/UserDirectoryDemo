package com.demo.userdirectoryapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.demo.userdirectoryapp.data.model.UserData


@Composable
fun UserDetailScreen(user: UserData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = user.picture?.large,
            contentDescription = null,
            modifier = Modifier.size(120.dp).clip(CircleShape)
        )
        Spacer(Modifier.height(16.dp))
        Text("${user.name?.title} ${user.name?.first} ${user.name?.last}", style = MaterialTheme.typography.titleLarge)
        Column(
            modifier = Modifier.fillMaxWidth().align(Alignment.Start)
        ) {

            Text("Gender: ${user.gender}")
            Text("Location: ${user.location?.city}, ${user.location?.state}, ${user.location?.country}")
            Text("Phone: ${user.phone}")
            Text("DOB: ${user.dob?.date}")
        }
    }
}