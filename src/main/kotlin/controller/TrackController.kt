package org.example.controller

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import jdk.internal.vm.ScopedValueContainer.call
import org.example.exception.ResourceNotFoundException
import org.example.model.entities.Track
import org.example.service.TrackService
import java.util.UUID

fun Route.trackRouting(service: TrackService) {
    route("/api/v1/tracks") {

        get {
            call.respond(service.findAll())
        }

        get("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@get call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                call.respond(service.findById(id))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Track no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        post {
            val track = call.receive<Track>()
            call.respond(HttpStatusCode.Created, service.create(track))
        }

        put("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@put call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            val updatedTrack = call.receive<Track>()
            try {
                call.respond(service.update(id, updatedTrack))
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Track no encontrado", status = HttpStatusCode.NotFound)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.let { UUID.fromString(it) } ?: return@delete call.respondText("ID inválido", status = HttpStatusCode.BadRequest)
            try {
                service.deleteById(id)
                call.respond(HttpStatusCode.NoContent)
            } catch (e: ResourceNotFoundException) {
                call.respondText(e.message ?: "Track no encontrado", status = HttpStatusCode.NotFound)
            }
            // Los tracks no tienen protección de borrado ya que son la entidad hija final
        }
    }
}