package com.internmatch.app.data.repository

import com.internmatch.app.domain.model.User

/**
 * In-memory [FirebaseUserAccountClient] for unit tests.
 */
class FakeFirebaseUserAccountClient : FirebaseUserAccountClient {
    val documents = mutableMapOf<String, User>()
    var createFailure: Throwable? = null
    var getFailure: Throwable? = null

    override suspend fun createUserDocument(user: User) {
        createFailure?.let { throw it }
        documents[user.id] = user
    }

    override suspend fun getUserDocument(uid: String): User? {
        getFailure?.let { throw it }
        return documents[uid]
    }
}
