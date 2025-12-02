package com.cgadoury.coopdemo3typeconverters.repository

import android.util.Log
import com.cgadoury.coopdemo3typeconverters.api.NhlApiService
import com.cgadoury.coopdemo3typeconverters.api.model.standing.Standing
import com.cgadoury.coopdemo3typeconverters.db.TeamDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TeamRepositoryImpl(
    private val nhlApiService: NhlApiService,
    private val teamDao: TeamDao,
): TeamRepository {

    private var teams: List<Standing> = emptyList()

    /**
     * Purpose - get all teams - gets all current nhl teams
     * using an api call or db retrieval
     * @return A list of teams
     */
    override suspend fun getAllTeams(): List<Standing> {
        val cachedTeams = withContext(Dispatchers.IO){ teamDao.getAllTeams() }

        if (cachedTeams.isEmpty()) {
            teams = nhlApiService.getCurrentStandings().body()?.standings?.filterNotNull() ?: emptyList()
            withContext(Dispatchers.IO) {
                teamDao.insertAllTeams(teams = teams)
            }

            Log.i("Data", "Using api")
        } else {
            teams = cachedTeams

            Log.i("Data", "Using db")
        }

        return teams
    }
}