package com.demo.userdirectoryapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.demo.userdirectoryapp.data.model.UserData
import com.demo.userdirectoryapp.ui.components.UserListItem


@Composable
fun UserListScreen(
    viewModel: UserListViewModel = hiltViewModel(),
    onUserClick: (UserData) -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Column {
        // Search Bar
        TextField(
            value = state.searchQuery,
            onValueChange = {viewModel.onSearchQueryChanged(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            placeholder = { Text("Search by email") }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(state.filteredUsers) { user ->
                UserListItem(
                    user = user,
                    isFavorite = state.favorites.contains(user.email),
                    onClick = { onUserClick(user) },
                    onFavoriteClick = { viewModel.toggleFavorite(user) }
                )
            }

            // Pagination (Load more)
            item {
                if (state.isLoading) {

                    Column (
                        Modifier.fillMaxWidth()
                            .padding(12.dp)
                    ) {
                        CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                    }
                } else {
                    Button(
                        onClick = { viewModel.loadMoreUsers() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Load More")
                    }
                }
            }
        }
    }
}