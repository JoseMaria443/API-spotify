package org.example.model.entities

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.Instant
import java.util.UUID

@Serializable
data class Track(
    @Contextual val id: UUID,
    val title: String,
    val duration: Int,
    @Contextual val albumId: UUID,
    @Contextual val createdAt: Instant,
    @Contextual val updatedAt: Instant
)