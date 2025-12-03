package org.example.service

import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Track
import org.example.repository.TrackRepository
import java.util.UUID

class TrackService(
    private val trackRepository: TrackRepository
) {

    suspend fun findAll(): List<Track> {
        return trackRepository.findAll()
    }

    suspend fun findById(id: UUID): Track {
        return trackRepository.findById(id) ?: throw ResourceNotFoundException("Track", id)
    }

    suspend fun create(track: Track): Track {
        return trackRepository.create(track) ?: throw Exception("Error al crear Track")
    }

    suspend fun update(id: UUID, updatedTrack: Track): Track {
        val existingTrack = findById(id)

        val success = trackRepository.update(id, updatedTrack)
        if (!success) throw Exception("Error al actualizar Track")

        return findById(id)
    }

    suspend fun deleteById(id: UUID) {
        val deleted = trackRepository.delete(id)
        if (!deleted) throw ResourceNotFoundException("Track", id)
    }
}