package org.dreamsoftware.sporttracker.team

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

object DatabaseSeeder {

    suspend fun seedIfEmpty(dao: TeamDAO) {
        // Run this on the IO dispatcher so it doesn't block the UI
        withContext(Dispatchers.IO) {
            val count = dao.getTeamCount()

            if (count == 0) {
                val dummyTeams = listOf(
                    TeamEntity(
                        teamID = 42,
                        teamName = "Arsenal",
                        teamLogo = "https://media.api-sports.io/football/teams/42.png",
                        teamCountry = "England",
                        teamSport = "Football",
                        teamLeague = "Premier League",
                    ),
                    TeamEntity(
                        teamID = 50,
                        teamName = "Manchester United",
                        teamLogo = "https://media.api-sports.io/football/teams/42.png",
                        teamCountry = "England",
                        teamSport = "Football",
                        teamLeague = "Premier League",
                    ),
                    TeamEntity(
                        teamID = 55,
                        teamName = "Chelsea",
                        teamLogo = "https://media.api-sports.io/football/teams/42.png",
                        teamCountry = "England",
                        teamSport = "Football",
                        teamLeague = "Premier League",
                    ),
                )

                // Insert the fake data using your existing DAO function
                dao.saveTeamsFromApi(dummyTeams)
            }
        }
    }
}