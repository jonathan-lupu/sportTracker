package org.dreamsoftware.sporttracker.team

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(TeamEntity.TABLE_NAME)

data class TeamEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val teamID: Long,
    val teamName: String,
    val teamLogo: String,
    val teamCountry: String,
    val teamSport: String,
    val teamLeague: String,
) {

    companion object {
        const val TABLE_NAME = "teams"
    }
}