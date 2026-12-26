package com.owncine.app.ui.search


import androidx.compose.foundation.background
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.owncine.app.ui.theme.OwncineTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState

@Composable
fun SearchScreen() {
    var searchQuery by remember {
        mutableStateOf("")
    }
    val genres = listOf(
        "All",
        "Action",
        "Sci-Fi",
        "Drama",
        "Thriller"
    )
    var selectedGenre by remember {
        mutableStateOf("All")
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF080D1c))
        .padding(16.dp))
    {
        Text(
            text = "DISCOVER MOVIES",
            color = Color(0xFFB69AFF),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {newValue ->
                searchQuery = newValue
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Search movies, Series...")
            },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF8055E8),
                unfocusedBorderColor = Color(0xFFB69AFF),
                cursorColor = Color(0xFF8055E8)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Browse Genres",
            color = Color.White,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            genres.forEach { genre ->

                FilterChip(
                    selected = selectedGenre == genre,
                    onClick = {
                        selectedGenre = genre
                    },
                    label = {
                        Text(
                            text = genre,
                            maxLines = 1
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF8055E8),
                        selectedLabelColor = Color.White,
                        containerColor = Color(0xFF151E35),
                        labelColor = Color(0xFFB69AFF)
                    )
                )
            }
        }

    }
}








@Preview(
    showBackground = true,
    backgroundColor = 0xFF080D1C,
    showSystemUi = true
)
@Composable
fun SearchScreenPreview() {
    OwncineTheme {
        SearchScreen()
    }
}