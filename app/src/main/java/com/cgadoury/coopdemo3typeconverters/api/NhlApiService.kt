package com.cgadoury.coopdemo3typeconverters.api

import com.cgadoury.coopdemo3typeconverters.api.model.standing.StandingData
import retrofit2.Response
import retrofit2.http.GET

/**
 * Purpose - Nhl Service - an interface to interact with the Nhl Api
 */
interface NhlApiService {

    /**
     * Purpose - get current standings - gets the current standings from the nhl api
     * @return Response<StandingData>: current nhl standings
     */
    @GET("v1/standings/now")
    suspend fun getCurrentStandings(): Response<StandingData>
}