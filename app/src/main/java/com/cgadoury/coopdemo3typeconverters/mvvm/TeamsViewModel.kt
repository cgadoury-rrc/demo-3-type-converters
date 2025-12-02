package com.cgadoury.coopdemo3typeconverters.mvvm

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cgadoury.coopdemo3typeconverters.api.model.standing.Standing
import com.cgadoury.coopdemo3typeconverters.repository.TeamRepository
import kotlinx.coroutines.launch

class TeamsViewModel(
    private val teamRepository: TeamRepository
): ViewModel() {
    private var _standingsResponse = mutableStateOf<List<Standing>>(emptyList())
    val standingsResponse: State<List<Standing>> = _standingsResponse

    init {
        loadTeams()
    }

    /**
     * Purpose - load teams - load teams using the teams repository
     * @return Unit
     */
    private fun loadTeams(): Unit {
        viewModelScope.launch {
            _standingsResponse.value = teamRepository.getAllTeams()
        }
    }
}