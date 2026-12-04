package com.internmatch.app.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.internmatch.app.domain.model.User
import com.internmatch.app.domain.model.UserRole
import kotlinx.coroutines.tasks.await

/**
 * Production implementation of [FirebaseUserAccountClient] backed by Cloud Firestore.
 *
 * The written field set must stay in sync with the /users create rule in firestore.rules.
 */
class DefaultFirebaseUserAccountClient(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : FirebaseUserAccountClient {

    override suspend fun createUserDocument(user: User) {
        val data = mapOf(
            "id" to user.id,
            "email" to user.email,
            "displayName" to user.displayName,
            "role" to user.role.name,
            "createdAt" to System.currentTimeMillis()
        )
        firestore.collection(USERS_COLLECTION).document(user.id).set(data).await()
    }

    override suspend fun getUserDocument(uid: String): User? {
        val snapshot = firestore.collection(USERS_COLLECTION).document(uid).get().await()
        if (!snapshot.exists()) return null

        val storedRole = snapshot.get("role") as? String
        val role = UserRole.entries.firstOrNull { it.name == storedRole } ?: return null

        return User(
            id = uid,
            email = snapshot.get("email") as? String ?: "",
            displayName = snapshot.get("displayName") as? String ?: "",
            role = role
        )
    }

    private companion object {
        const val USERS_COLLECTION = "users"
    }
}
