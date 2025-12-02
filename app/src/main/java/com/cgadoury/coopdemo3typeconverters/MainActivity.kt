package com.cgadoury.coopdemo3typeconverters

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cgadoury.coopdemo3typeconverters.api.NhlApi
import com.cgadoury.coopdemo3typeconverters.db.AppDatabase
import com.cgadoury.coopdemo3typeconverters.mvvm.TeamsViewModel
import com.cgadoury.coopdemo3typeconverters.repository.TeamRepository
import com.cgadoury.coopdemo3typeconverters.repository.TeamRepositoryImpl
import com.cgadoury.coopdemo3typeconverters.screens.TeamsScreen
import com.cgadoury.coopdemo3typeconverters.ui.theme.CoOpDemo3TypeConvertersTheme

/**
 * Purpose - main activity - the main activity of the application
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoOpDemo3TypeConvertersTheme {
                val db = AppDatabase.getInstance(applicationContext)
                val api = NhlApi.retrofitService
                val teamRepository: TeamRepository = TeamRepositoryImpl(
                    nhlApiService = api,
                    teamDao = db.teamDao()
                )
                val teamsViewModel by lazy {
                    TeamsViewModel(teamRepository = teamRepository)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->
                    paddingValues.calculateBottomPadding()
                    Spacer(modifier = Modifier.padding(10.dp))

                    TeamsScreen(
                        modifier = Modifier.padding(paddingValues),
                        teamsViewModel = teamsViewModel
                    )
                }
            }
        }
    }
}