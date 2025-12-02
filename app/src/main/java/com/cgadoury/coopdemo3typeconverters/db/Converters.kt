package com.cgadoury.coopdemo3typeconverters.db

import androidx.room.TypeConverter
import com.cgadoury.coopdemo3typeconverters.api.model.standing.PlaceName
import com.cgadoury.coopdemo3typeconverters.api.model.standing.TeamAbbrev
import com.cgadoury.coopdemo3typeconverters.api.model.standing.TeamName

/**
 * Purpose - converters - a custom type converter class used by Room to convert
 * complex types to and from types that can be stored in SQLite,
 * in this case, for data from the NHL API
 */
class Converters {

    /**
     * Purpose - from team name - converts a value from team name to
     * it's default value as a string
     * @param value: The team name to convert
     * @return String: The team name's default value as a string
     */
    @TypeConverter
    fun fromTeamName(value: TeamName?): String? = value?.default

    /**
     * Purpose - to team name - converts a value from a string to
     * a team name
     * @param value: The string value string to convert
     * @return TeamName: The team name
     */
    @TypeConverter
    fun toTeamName(value: String?): TeamName? =
        value?.let { TeamName(default = it, fr = "") }

    /**
     * Purpose - from team abbrev - converts a value from team abbrev to
     * it's default value as a string
     * @param value: The team abbrev to convert
     * @return String: The team abbrev's default value as a string
     */
    @TypeConverter
    fun fromTeamAbbrev(value: TeamAbbrev?): String? = value?.default

    /**
     * Purpose - to team abbrev - converts a value from a string to
     * a team abbrev
     * @param value: The string value to convert
     * @return TeamAbbrev: The team abbrev
     */
    @TypeConverter
    fun toTeamAbbrev(value: String?): TeamAbbrev? =
        value?.let { TeamAbbrev(default = it) }

    /**
     * Purpose - from place name - converts a value from a place name to
     * it's default value as a string
     * @param value: The place name to convert
     * @return String: The place name's default value as a string
     */
    @TypeConverter
    fun fromPlaceName(value: PlaceName?): String? = value?.default

    /**
     * Purpose - to place name - converts a value from a string to
     * a place name
     * @param value: The string value to convert
     * @return PlaceName: The place name
     */
    @TypeConverter
    fun toPlaceName(value: String?): PlaceName? =
        value?.let { PlaceName(default = it, fr = null) }

}