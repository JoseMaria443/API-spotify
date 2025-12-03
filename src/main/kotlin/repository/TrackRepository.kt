package org.example.repository

import org.example.data.DatabaseFactory.dbQuery
import org.example.model.entities.Track
import org.example.model.tables.Tracks
import org.example.model.tables.Tracks.albumId
import org.example.model.tables.Tracks.duration
import org.example.model.tables.Tracks.title
import org.example.model.tables.Tracks.updatedAt
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.time.Instant
import java.util.UUID

class TrackRepository {

    private fun resultRowToTrack(row: ResultRow) = Track(
        id = row[Tracks.id],
        title = row[Tracks.title],
        duration = row[Tracks.duration],
        albumId = row[Tracks.albumId],
        createdAt = row[Tracks.createdAt],
        updatedAt = row[Tracks.updatedAt]
    )

    suspend fun findAll(): List<Track> = dbQuery {
        Tracks.selectAll().map(::resultRowToTrack)
    }

    suspend fun findById(id: UUID): Track? = dbQuery {
        Tracks.select { Tracks.id eq id }
            .map(::resultRowToTrack)
            .singleOrNull()
    }

    suspend fun countTracksByAlbum(albumId: UUID): Long = dbQuery {
        Tracks.select { Tracks.albumId eq albumId }.count()
    }

    suspend fun create(track: Track): Track? = dbQuery {
        val insertStatement = Tracks.insert {
            it[title] = track.title
            it[duration] = track.duration
            it[albumId] = track.albumId
        }
        insertStatement.resultedValues?.singleOrNull()?.let(::resultRowToTrack)
    }

    suspend fun update(id: UUID, track: Track): Boolean = dbQuery {
        Tracks.update({ Tracks.id eq id }) {
            it[title] = track.title
            it[duration] = track.duration
            it[albumId] = track.albumId
            it[updatedAt] = Instant.now()
        } > 0
    }

    suspend fun delete(id: UUID): Boolean = dbQuery {
        Tracks.deleteWhere { Tracks.id eq id } > 0
    }
}