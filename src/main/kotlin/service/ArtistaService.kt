package org.example.service

import org.example.exception.ArtistHasAlbumsException
import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Artista
import org.example.repository.AlbumRepository
import org.example.repository.ArtistaRepository
import java.util.UUID

class ArtistaService(
    private val artistaRepository: ArtistaRepository,
    private val albumRepository: AlbumRepository
) {

    suspend fun findAll(): List<Artista> {
        return artistaRepository.findAll()
    }

    suspend fun findById(id: UUID): Artista {
        return artistaRepository.findById(id) ?: throw ResourceNotFoundException("Artista", id)
    }

    suspend fun create(artista: Artista): Artista {
        return artistaRepository.create(artista) ?: throw Exception("Error al crear Artista")
    }

    suspend fun update(id: UUID, updatedArtista: Artista): Artista {
        val existingArtista = findById(id)

        val success = artistaRepository.update(id, updatedArtista)
        if (!success) throw Exception("Error al actualizar Artista")

        return findById(id)
    }

    suspend fun deleteById(id: UUID) {
        val albumCount = albumRepository.countAlbumsByArtist(id)

        if (albumCount > 0) {
            throw ArtistHasAlbumsException(id)
        }

        val deleted = artistaRepository.delete(id)
        if (!deleted) throw ResourceNotFoundException("Artista", id)
    }
}