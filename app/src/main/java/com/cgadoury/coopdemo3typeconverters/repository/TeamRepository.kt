package com.cgadoury.coopdemo3typeconverters.repository

import com.cgadoury.coopdemo3typeconverters.api.model.standing.Standing

interface TeamRepository {

    /**
     * Purpose - get all teams - gets all current nhl teams
     * using an api call or db retrieval.
     * @return A list of teams
     */
    suspend fun getAllTeams(): List<Standing>
}