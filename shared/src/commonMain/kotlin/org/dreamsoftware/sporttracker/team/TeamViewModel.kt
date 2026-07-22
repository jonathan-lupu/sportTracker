package org.dreamsoftware.sporttracker.team

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.dreamsoftware.sporttracker.AppDatabase

class TeamViewModel(
    private val dao: TeamDAO
) : ViewModel() {

    // 1. UI State: Holds the list of favorite teams
    private val _teams = MutableStateFlow<List<TeamEntity>>(emptyList())
    val teams = _teams.asStateFlow()

    // 2. UI State: Holds the current count of teams
    private val _teamCount = MutableStateFlow(0)
    val teamCount = _teamCount.asStateFlow()

    init {
        // Automatically start listening to the database when the ViewModel is created
        loadTeams()
    }

    /**
     * Because Room's getFavoriteTeams() returns a Flow, this collect block stays open.
     * Anytime the database changes, this block automatically fires and updates the UI!
     */
    private fun loadTeams() {
        viewModelScope.launch {
            dao.getAllAsFlow().collect { list ->
                _teams.value = list
                _teamCount.value = list.size
            }
        }
    }

    /**
     * Saves a list of teams fetched from the API into the database.
     * No need to call loadTeams() afterward; Room triggers it automatically.
     */
    fun addTeamsFromApi(teamsList: List<TeamEntity>) {
        viewModelScope.launch {
            dao.saveTeamsFromApi(teamsList)
        }
    }

    /**
     * The exact equivalent of your createTestProperty() function.
     * Perfect for testing the Compose UI before wiring up the real Ktor API.
     */
//    fun createTestTeams() {
//        viewModelScope.launch {
//            try {
//                // Check if empty first to avoid inserting every time you rotate the screen
//                if (dao.getTeamCount() == 0) {
//                    val dummyTeams = listOf(
//                        TeamEntity(
//                            teamId = 42,
//                            name = "Arsenal",
//                            logoUrl = "https://media.api-sports.io/football/teams/42.png",
//                            country = "England",
//                            foundedYear = 1886,
//                            lastUpdatedTimestamp = System.currentTimeMillis()
//                        ),
//                        TeamEntity(
//                            teamId = 33,
//                            name = "Manchester United",
//                            logoUrl = "https://media.api-sports.io/football/teams/33.png",
//                            country = "England",
//                            foundedYear = 1878,
//                            lastUpdatedTimestamp = System.currentTimeMillis()
//                        )
//                    )
//                    dao.saveTeamsFromApi(dummyTeams)
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//            }
//        }
//    }
}