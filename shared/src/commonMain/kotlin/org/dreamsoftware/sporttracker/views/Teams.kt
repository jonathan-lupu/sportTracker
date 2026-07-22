package org.dreamsoftware.sporttracker.views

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
import org.dreamsoftware.sporttracker.AppDatabase
import org.dreamsoftware.sporttracker.team.TeamDAO
import org.dreamsoftware.sporttracker.team.TeamViewModel

@Composable
@Preview
fun TeamsPage(){
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize() // Takes up the whole screen
                .padding(innerPadding), // Respects system bars and Scaffold UI
            contentAlignment = Alignment.Center // Centers the Text inside the Box
        ) {

//            Text(
//                text = "This is the Teams Page!"
//            )
            val dao = AppDatabase.initialize().teamDAO()
            val viewModel = TeamViewModel(dao)
            TeamsScreen(viewModel)
            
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