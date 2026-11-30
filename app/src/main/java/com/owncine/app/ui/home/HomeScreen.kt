package com.owncine.app.ui.home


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



@Composable
fun HomeScreen(modifier: Modifier = Modifier){
    var query by rememberSaveable() {
        mutableStateOf("")
    }
    Column(modifier = Modifier
        .fillMaxSize()
        .background(color = Color(0xFF080D1C))
        .padding(horizontal = 20.dp, vertical = 16.dp)) {


        Spacer(modifier = Modifier.height(35.dp))

        Row(modifier = Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
            ) {

            Text(
                text = "OWNCINE",
                color = Color(0xFFB69AFF),
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 3.sp
            )
            Text(
                text = "YOUR CINEMA",
                color = Color.LightGray,
                fontSize = 11.sp,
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
                Text("Search movies ,Series...")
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
    }
}