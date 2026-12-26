package com.owncine.app.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.owncine.app.ui.theme.OwncineTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.NavigationBarItemDefaults
@Composable
fun BottomNavigationBar(selectedTab: Int,onTabSelected:(Int)-> Unit){
    val items = listOf("Home","Search","Watchlist","Profile")
    val icons = listOf(
        Icons.Default.Home,
        Icons.Default.Search,
        Icons.Default.Bookmark,
        Icons.Default.Person
        )

    NavigationBar(containerColor = Color(0xFF080D1C),
        contentColor = Color.White
    ){
        items.forEachIndexed { index, title ->

            NavigationBarItem(
                selected = selectedTab == index,
                onClick = {onTabSelected(index)},
                icon = {
                    Icon(imageVector = icons[index],
                        contentDescription = title)
                },
                label = {
                    Text(text = title)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    selectedTextColor = Color.White,
                    indicatorColor = Color(0xFF8055E8),
                    unselectedIconColor = Color(0xFFB69AFF),
                    unselectedTextColor = Color(0xFFB69AFF)
                )
            )
        }
    }
}



@Preview(showBackground = true, backgroundColor = 0xFF080D1C)
@Composable
fun BottomNavigationBarPreview() {
    OwncineTheme {
        BottomNavigationBar(
            selectedTab = 0,
            onTabSelected = {}
        )
    }
}
