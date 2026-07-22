package org.dreamsoftware.sporttracker.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.dreamsoftware.sporttracker.AppDatabase
import org.dreamsoftware.sporttracker.team.TeamDAO
import org.dreamsoftware.sporttracker.team.TeamEntity
import org.dreamsoftware.sporttracker.team.TeamViewModel

@Composable
fun TeamsPage() {
    val dao = AppDatabase.getDB().teamDAO()
    val viewModel = TeamViewModel(dao)
    TeamsContent(viewModel)
}

@Composable
@Preview
fun TeamsPagePreview() {
    val fakeDao = object : TeamDAO {
        override suspend fun insert(item: TeamEntity) {}
        override suspend fun count(): Int = 2
        override fun getAllAsFlow(): Flow<List<TeamEntity>> = flowOf(
            listOf(
                TeamEntity(
                    id = 1,
                    teamID = 42,
                    teamName = "Arsenal",
                    teamLogo = "",
                    teamCountry = "England",
                    teamSport = "Football",
                    teamLeague = "Premier League"
                ),
                TeamEntity(
                    id = 2,
                    teamID = 33,
                    teamName = "Manchester United",
                    teamLogo = "",
                    teamCountry = "England",
                    teamSport = "Football",
                    teamLeague = "Premier League"
                )
            )
        )

        override suspend fun getTeamCount(): Int = 2
        override suspend fun saveTeamsFromApi(teams: List<TeamEntity>) {}
    }
    val viewModel = TeamViewModel(fakeDao)
    TeamsContent(viewModel)
}

@Composable
fun TeamsContent(viewModel: TeamViewModel) {
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize() // Takes up the whole screen
                .padding(innerPadding), // Respects system bars and Scaffold UI
            contentAlignment = Alignment.Center // Centers the Text inside the Box
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "This is the Teams Page!",
                )
                TeamsScreen(viewModel)
            }
        }
    }
}

@Composable
fun TeamsScreen(viewModel: TeamViewModel) {
    // Collect the state you set up in the ViewModel
    val teams by viewModel.teams.collectAsState()
    val count by viewModel.teamCount.collectAsState()

    Column {
        Text(text = "Favorite Teams ($count)")

//        Button(onClick = { viewModel.createTestTeams() }) {
//            Text("Inject Test Data")
//        }

        LazyColumn {
            items(teams) { team ->
                Text(text = "${team.teamID} - ${team.teamName}")
            }
        }
    }
}