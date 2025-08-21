package com.springcourse.spring_course.database.model

import org.bson.types.ObjectId
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document("refresh_tokens")
data class RefreshToken(
    val userId: ObjectId,
    @Indexed(expireAfter = "0s")
    val expiresAt: Instant,
    val hashedToken: String,
    val createdAt: Instant = Instant.now(),
)

/*This is a secure, time-limited refresh token stored in MongoDB that:

Belongs to a specific user.

Has an automatic expiration date (thanks to TTL indexing).

Stores only the hashed version of the token (good practice).

Can be used to issue new access tokens without re-authenticating the user.*/