package org.example.service

import org.example.exception.AlbumHasTracksException
import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Album
import org.example.repository.AlbumRepository
import org.example.repository.TrackRepository
import java.util.UUID

class AlbumService(
    private val albumRepository: AlbumRepository,
    private val trackRepository: TrackRepository
) {

    suspend fun findAll(): List<Album> {
        return albumRepository.findAll()
    }

    suspend fun findById(id: UUID): Album {
        return albumRepository.findById(id) ?: throw ResourceNotFoundException("Álbum", id)
    }

    suspend fun create(album: Album): Album {
        return albumRepository.create(album) ?: throw Exception("Error al crear Álbum")
    }

    suspend fun update(id: UUID, updatedAlbum: Album): Album {
        val existingAlbum = findById(id)

        val success = albumRepository.update(id, updatedAlbum)
        if (!success) throw Exception("Error al actualizar Álbum")

        return findById(id)
    }

    suspend fun deleteById(id: UUID) {
        val trackCount = trackRepository.countTracksByAlbum(id)

        if (trackCount > 0) {
            throw AlbumHasTracksException(id)
        }

        val deleted = albumRepository.delete(id)
        if (!deleted) throw ResourceNotFoundException("Álbum", id)
    }
}