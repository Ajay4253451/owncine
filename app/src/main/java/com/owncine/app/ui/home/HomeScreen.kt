package com.owncine.app.ui.home

import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.tooling.preview.Preview
@Composable
fun HomeScreen(modifier: Modifier = Modifier){
    var query by rememberSaveable() {
        mutableStateOf("")
    }
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFF080D1C))
        .padding(horizontal = 16.dp, vertical = 10.dp)) {


        Spacer(modifier = Modifier.height(15.dp))

        Row(modifier = Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
            ) {

            Text(
                text = "OWNCINE",
                color = Color(0xFFB69AFF),
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
            Text(
                text = "YOUR CINEMA",
                color = Color.LightGray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )
        }

        OutlinedTextField(
            value = query,
            onValueChange = { query = it},
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            placeholder = {
                Text("Search Movies ,Series...")
            },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color(0xFFB69AFF)
                )
            },

            singleLine = true,
            shape = RoundedCornerShape(16.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF151E35),
                unfocusedContainerColor = Color(0xFF151E35),
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF8055E8),
                unfocusedBorderColor = Color(0xFF303B56),
                cursorColor = Color(0xFFB69AFF)
            )

        )

        Spacer(modifier = Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(270.dp)
                .background(
                    color = Color(0xFF151E35),
                    shape = RoundedCornerShape(14.dp)
                )
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "FEATURED TONIGHT",
                        color = Color(0xFFB69AFF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "INTERSTELLAR",
                        color = Color.White,
                        fontSize = 18.sp,
                        maxLines = 1,
                        softWrap = false,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Sci-Fi • 2014 • 2h 49m",
                        color = Color.LightGray,
                        fontSize = 15
                            .sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "A journey beyond the boundaries of space and time.",
                        color = Color.LightGray,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF8055E8)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("WATCH NOW", color = Color.White)
                    }

                }

                Spacer(modifier = Modifier.width(12.dp))

                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
                    contentDescription = "Interstellar movie poster",
                    modifier = Modifier
                        .width(125.dp)
                        .height(220.dp)
                        .clip(RoundedCornerShape(15.dp)),
                    contentScale = ContentScale.Fit
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "TRENDING NOW",
            modifier = Modifier.padding(start = 8.dp),
            color = Color(0xFFB69AFF),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = trendingMovies,
                key = { movie -> movie.title }
            ) { movie ->

                Column(
                    modifier = Modifier.width(120.dp)
                ) {
                    AsyncImage(
                        model = movie.poster,
                        contentDescription = "${movie.title} poster",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(170.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = movie.title,
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )

                    Text(
                        text = "⭐ ${movie.rating}",
                        color = Color(0xFFB69AFF),
                        fontSize = 12.sp
                    )
                }
            }
        }

    }

}

data class Movie(val title: String,val rating: String,val poster:String)


val trendingMovies = listOf(
    Movie(
        "Interstellar",
        "8.7",
        "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg"
    ),
    Movie(
        "Inception",
        "8.8",
        "https://image.tmdb.org/t/p/w500/oYuLEt3zVCKq57qu2F8dT7NIa6f.jpg"
    ),
    Movie(
        "The Batman",
        "7.8",
        "https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg"
    ),
    Movie(
        "Dune: Part Two",
        "8.5",
        "https://image.tmdb.org/t/p/w500/1pdfLvkbY9ohJlCjQH2CZjjYVvJ.jpg"
    )
)


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}