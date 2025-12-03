package org.example.plugins

import io.ktor.server.application.*
import io.ktor.server.routing.*
import org.example.controller.albumRouting
import org.example.controller.artistaRouting
import org.example.controller.trackRouting
import org.example.repository.AlbumRepository
import org.example.repository.ArtistaRepository
import org.example.repository.TrackRepository
import org.example.service.AlbumService
import org.example.service.ArtistaService
import org.example.service.TrackService

fun Application.configureRouting() {
    // Inicialización manual de dependencias: Repository -> Service
    val artistaRepository = ArtistaRepository()
    val albumRepository = AlbumRepository()
    val trackRepository = TrackRepository()

    val artistaService = ArtistaService(artistaRepository, albumRepository)
    val albumService = AlbumService(albumRepository, trackRepository)
    val trackService = TrackService(trackRepository)

    routing {
        // Enrutamiento de entidades
        artistaRouting(artistaService)
        albumRouting(albumService)
        trackRouting(trackService)
    }
}