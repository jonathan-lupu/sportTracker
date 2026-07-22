package org.dreamsoftware.sporttracker


import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
//import org.jetbrains.compose.ui.tooling.preview.Preview
import org.dreamsoftware.sporttracker.components.NavigationScaffold
import org.dreamsoftware.sporttracker.ui.theme.AppTheme

@Composable
fun App() {
    AppTheme {
            NavigationScaffold()
    }
}

@Preview
@Composable
fun AppPreview() {
    AppTheme {
        NavigationScaffold()
    }
}
