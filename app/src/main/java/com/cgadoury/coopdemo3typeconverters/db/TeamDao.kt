package com.cgadoury.coopdemo3typeconverters.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.cgadoury.coopdemo3typeconverters.api.model.standing.Standing

@Dao
interface TeamDao {

    /**
     * Purpose - insert all teams - insert all teams into the database
     * @param teams: A list of teams to insert
     * @return Unit
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllTeams(teams: List<Standing>): Unit

    /**
     * Purpose - get all teams - get all teams from the database
     * @return List<Standing>: All teams
     */
    @Query("SELECT * FROM teams")
    suspend fun getAllTeams() : List<Standing>
}