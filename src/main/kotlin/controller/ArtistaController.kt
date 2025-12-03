package org.example.controller

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.exception.ArtistHasAlbumsException
import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Artista
import org.example.service.ArtistaService
import java.util.UUID

fun Route.artistaRouting(service: ArtistaService) {
    route("/api/v1/artistas") {

        get {
            call.respond(service.findAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@get call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                call.respond(service.findById(id))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Artista no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        post {
            val artista = call.receive<Artista>()
            call.respond(HttpStatusCode.Created, service.create(artista))
        }

        put("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@put call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            val updatedArtista = call.receive<Artista>()
            try {
                call.respond(service.update(id, updatedArtista))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Artista no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@delete call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                service.deleteById(id)
                call.respond(HttpStatusCode.NoContent)
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Artista no encontrado", status = HttpStatusCode.NotFound)
            } catch (e: ArtistHasAlbumsException) {
                // RESPUESTA DE PROTECCIÓN DE BORRADO
                call.respondText(e.message ?: "Conflicto de borrado", status = HttpStatusCode.Conflict) // Código 409
            }
        }
    }
}