
package com.owncine.app.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

) {

    val currentUser: FirebaseUser?
        get() = auth.currentUser

    suspend fun signUp(
        email: String,
        password: String
    ): FirebaseUser {
        return auth.createUserWithEmailAndPassword(email, password)
            .await()
            .user ?: throw Exception("Signup failed")
    }

    suspend fun login(
        email: String,
        password: String
    ): FirebaseUser {
        return auth.signInWithEmailAndPassword(email, password)
            .await()
            .user ?: throw Exception("Login failed")
    }

    suspend fun resetPassword(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }

    fun logout() {
        auth.signOut()
    }
}
