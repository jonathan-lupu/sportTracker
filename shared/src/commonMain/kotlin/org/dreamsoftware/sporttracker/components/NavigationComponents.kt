package org.dreamsoftware.sporttracker.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import org.dreamsoftware.sporttracker.views.homePage
import org.dreamsoftware.sporttracker.views.leaguesPage
import org.dreamsoftware.sporttracker.views.settingsPage
import org.dreamsoftware.sporttracker.views.teamsPage
import kotlin.collections.emptyList


@Composable
@Preview
fun NavigationScaffold(){
    var selectedItem by remember { mutableStateOf(PageID.HOME) }

    Scaffold(
        bottomBar = {
            NavigationComponents(
                selectedScreen = selectedItem,
                updateSelected = { newID ->
                    selectedItem = newID
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ){ paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            when (selectedItem) {
                PageID.HOME -> homePage()
                PageID.LEAGUES -> leaguesPage()
                PageID.TEAMS -> teamsPage()
                PageID.SETTINGS -> settingsPage()
            }
        }
    }

}



@Composable
fun NavigationComponents(selectedScreen : PageID, updateSelected : (screen: PageID) -> Unit) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.primaryContainer,
    ) {
        navigationList.forEach { navigation ->
            NavigationBarItem(
                label = { Text(navigation.title) },
                icon = { navigation.IconStyle(selectedScreen) },
                selected = selectedScreen == navigation.screen,
                onClick = { updateSelected(navigation.screen)},
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                ),
            )

        }
    }
}

var navigationList = listOf(NavigationComponent("Home",
    Icons.Filled.Home, Icons.Outlined.Home, PageID.HOME),
    NavigationComponent("Leagues", Icons.Filled.Shield, Icons.Outlined.Shield, PageID.LEAGUES),
    NavigationComponent("Teams", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents, PageID.TEAMS),
    NavigationComponent("Settings", Icons.Filled.Settings, Icons.Outlined.Settings, PageID.SETTINGS))

enum class PageID {
    HOME,
    LEAGUES,
    TEAMS,
    SETTINGS,

}

data class NavigationComponent(
    val title : String,
    val filledIcon : ImageVector,
    val outlinedIcon : ImageVector,
    val screen : PageID
){
    @Composable
    fun IconStyle(selectedScreen : PageID){
        if(selectedScreen == screen)
            Icon(filledIcon, contentDescription = title)
        else
            Icon(outlinedIcon, contentDescription = title)

    }
}
