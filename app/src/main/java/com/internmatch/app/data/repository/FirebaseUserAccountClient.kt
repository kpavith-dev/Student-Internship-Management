package com.internmatch.app.data.repository

import com.internmatch.app.domain.model.User

/**
 * Thin abstraction over the Firestore user account documents (/users/{userId}),
 * keeping Firebase SDK types inside the data layer.
 */
interface FirebaseUserAccountClient {
    /** Writes the account document to /users/{user.id}. */
    suspend fun createUserDocument(user: User)

    /** Returns the account stored at /users/{uid}, or null if it doesn't exist or has no valid role. */
    suspend fun getUserDocument(uid: String): User?
}
