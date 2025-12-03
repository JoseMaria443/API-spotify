package org.example.model.entities

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.Instant
import java.util.UUID

@Serializable
data class Album(
    @Contextual val id: UUID,
    val title: String,
    val releaseYear: Int,
    @Contextual val artistId: UUID,
    @Contextual val createdAt: Instant,
    @Contextual val updatedAt: Instant
)