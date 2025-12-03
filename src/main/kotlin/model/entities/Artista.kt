package org.example.model.entities

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.Instant
import java.util.UUID

@Serializable
data class Artista(
    @Contextual val id: UUID,
    val name: String,
    val genre: String?,
    @Contextual val createdAt: Instant,
    @Contextual val updatedAt: Instant
)