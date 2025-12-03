package org.example.controller

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.exception.AlbumHasTracksException
import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Album
import org.example.service.AlbumService
import java.util.UUID

fun Route.albumRouting(service: AlbumService) {
    route("/api/v1/albumes") {

        get {
            call.respond(service.findAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@get call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                call.respond(service.findById(id))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Álbum no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        post {
            val album = call.receive<Album>()
            call.respond(HttpStatusCode.Created, service.create(album))
        }

        put("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@put call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            val updatedAlbum = call.receive<Album>()
            try {
                call.respond(service.update(id, updatedAlbum))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Álbum no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@delete call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                service.deleteById(id)
                call.respond(HttpStatusCode.NoContent)
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Álbum no encontrado", status = HttpStatusCode.NotFound)
            } catch (e: AlbumHasTracksException) {
                // RESPUESTA DE PROTECCIÓN DE BORRADO
                call.respondText(e.message ?: "Conflicto de borrado", status = HttpStatusCode.Conflict) // Código 409
            }
        }
    }
}