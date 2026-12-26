package com.owncine.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.google.firebase.auth.FirebaseAuth
import com.owncine.app.ui.auth.AuthScreen
import com.owncine.app.ui.home.HomeScreen
import com.owncine.app.ui.theme.OwncineTheme
import com.owncine.app.components.BottomNavigationBar
import com.owncine.app.ui.profile.ProfileScreen
import com.owncine.app.ui.search.SearchScreen
import com.owncine.app.ui.watchlist.WatchlistScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OwncineTheme {
                var isLoggedIn by remember {
                    mutableStateOf(
                        FirebaseAuth.getInstance().currentUser != null
                    )
                }
                var selectedTab by remember {
                    mutableIntStateOf(0)
                }

                if (isLoggedIn) {
                    Scaffold(
                        bottomBar = {
                            BottomNavigationBar(
                                selectedTab = selectedTab,
                                onTabSelected = { index ->
                                    selectedTab = index
                                }
                            )
                        }
                    ){innerPadding ->
                        Box(modifier = Modifier.padding(innerPadding)){
                            when(selectedTab){
                                0 -> HomeScreen()
                                1 -> SearchScreen()
                                2 -> WatchlistScreen()
                                3 -> ProfileScreen()
                            }
                        }
                    }
                } else {
                    AuthScreen(
                        onAuthSuccess = {
                            isLoggedIn = true
                        }
                    )
                }
            }
        }
    }
}