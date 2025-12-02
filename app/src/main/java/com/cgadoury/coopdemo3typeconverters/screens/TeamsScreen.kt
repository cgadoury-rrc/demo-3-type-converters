package com.cgadoury.coopdemo3typeconverters.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.cgadoury.coopdemo3typeconverters.mvvm.TeamsViewModel

/**
 * Purpose - teams screen - display a list of nhl teams
 * @param modifier: The application modifier
 * @param teamsViewModel: The teams view model
 * @return Unit
 */
@Composable
fun TeamsScreen(
    modifier: Modifier,
    teamsViewModel: TeamsViewModel
){
    val teams by teamsViewModel.standingsResponse

    LazyColumn(
        modifier = modifier.fillMaxSize()
    ) {
        items(teams) { team ->
            Text(
                text = team.teamName.default
            )
        }
    }
}