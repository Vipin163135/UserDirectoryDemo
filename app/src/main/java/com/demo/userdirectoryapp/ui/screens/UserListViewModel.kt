package com.demo.userdirectoryapp.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.userdirectoryapp.data.model.UserData
import com.demo.userdirectoryapp.data.repository.UserRepository
import com.demo.userdirectoryapp.database.UserDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserListViewModel @Inject constructor(
    private val repository: UserRepository,
    private val favoritesDao: UserDao
) : ViewModel() {

    data class UiState(
        val users: List<UserData> = emptyList(),
        val searchQuery: String = "",
        val isLoading: Boolean = false,
        val favorites: Set<String> = emptySet(),
        val error: String? = null
    ) {
        val filteredUsers: List<UserData>
            get() = if (searchQuery.isBlank()) users
            else users.filter { it.email?.contains(searchQuery, ignoreCase = true) == true }
    }

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var currentPage = 1

    init {
        loadUsers()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            favoritesDao.getFavorites().collect { favs ->
                _uiState.update {
                    it.copy(favorites = favs.map { f -> f.email!! }.toSet()) }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = repository.getUsers(page = currentPage)
            _uiState.update { it.copy(users = result.results, isLoading = false) }
            observeFavorites()
        }
    }

    fun loadMoreUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            currentPage++
            val moreUsers = repository.getUsers(page = currentPage).results
            _uiState.update { state ->
                state.copy(
                    users = state.users + moreUsers,
                    isLoading = false
                )
            }
        }
    }

    fun toggleFavorite(user: UserData) {
        viewModelScope.launch {
            val isFav = uiState.value.favorites.contains(user.email)
            if (isFav) {
                user.email?.let { favoritesDao.deleteFavorite(it) }
            } else {
                user.let { favoritesDao.upsertFavorite(it) }
            }
        }
    }
}