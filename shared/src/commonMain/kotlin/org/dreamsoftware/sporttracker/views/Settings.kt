package org.dreamsoftware.sporttracker.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun settingsPage(){
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize() // Takes up the whole screen
                .padding(innerPadding), // Respects system bars and Scaffold UI
            contentAlignment = Alignment.Center // Centers the Text inside the Box
        ) {

            Text(
                text = "This is the Settings page!"
            )

        }
    }
}