
package com.owncine.app.ui.auth

import com.owncine.app.data.repository.AuthRepository
import kotlinx.coroutines.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
private val Navy = Color(0xFF080D1C)
private val Purple = Color(0xFF8055E8)
private val LightPurple = Color(0xFFB69AFF)
private val OwncineSelectionColors = TextSelectionColors(
    handleColor = Purple,
    backgroundColor = LightPurple.copy(alpha = 0.4f)
)
@Composable
fun AuthScreen(onAuthSuccess: ()-> Unit = {}) {

    var isLogin by remember { mutableStateOf(true) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val authRepository = remember { AuthRepository() }
    val scope = rememberCoroutineScope()

    var isLoading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(top = 20.dp, start = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "OWNCINE",
            color = LightPurple,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "YOUR CINEMA, YOUR WORLD",
            color = Color.LightGray,
            fontSize = 12.sp,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = if (isLogin) "Welcome Back!" else "Create Account",
            color = Color.White,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        CompositionLocalProvider(
            LocalTextSelectionColors provides OwncineSelectionColors
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                singleLine = true,
                textStyle = TextStyle(color = Color.White),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Purple,
                    selectionColors = OwncineSelectionColors,
                    focusedBorderColor = Purple,
                    unfocusedBorderColor = Color.Gray,
                    focusedLabelColor = LightPurple
                )
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        CompositionLocalProvider(
            LocalTextSelectionColors provides OwncineSelectionColors
        ) {
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                singleLine = true,
                textStyle = TextStyle(color = Color.White),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Purple,
                    selectionColors = OwncineSelectionColors
                )
            )
        }
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    message = "Please enter email and password"
                } else {
                    scope.launch {
                        isLoading = true
                        message = ""

                        try {
                            if (isLogin) {
                                authRepository.login(email.trim(), password)
                                message = "Login Successful!"
                            } else {
                                authRepository.signUp(email.trim(), password)
                                message = "Account Created Successfully!"
                            }
                            onAuthSuccess()
                        } catch (e: Exception) {
                            message = e.localizedMessage ?: "Something went wrong"
                        } finally {
                            isLoading = false
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = if (isLoading) {
                    "PLEASE WAIT..."
                } else if (isLogin) {
                    "LOGIN"
                } else {
                    "CREATE ACCOUNT"
                },
                fontWeight = FontWeight.Bold
            )
        }
        if (message.isNotEmpty()) {
            Text(
                text = message,
                color = LightPurple
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(
            onClick = { isLogin = !isLogin }
        ) {
            Text(
                text = if (isLogin)
                    "New here? Create an account"
                else
                    "Already have an account? Login",
                color = LightPurple
            )
        }
    }
}

