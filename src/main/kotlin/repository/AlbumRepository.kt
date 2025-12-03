package org.example.repository

import org.example.data.DatabaseFactory.dbQuery
import org.example.model.entities.Album
import org.example.model.tables.Albumes
import org.example.model.tables.Albumes.artistId
import org.example.model.tables.Albumes.releaseYear
import org.example.model.tables.Albumes.title
import org.example.model.tables.Tracks
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.time.Instant
import java.util.UUID


class AlbumRepository {

    private fun resultRowToAlbum(row: ResultRow) = Album(
        id = row[Albumes.id],
        title = row[Albumes.title],
        releaseYear = row[Albumes.releaseYear],
        artistId = row[Albumes.artistId],
        createdAt = row[Albumes.createdAt],
        updatedAt = row[Albumes.updatedAt]
    )

    suspend fun findAll(): List<Album> = dbQuery {
        Albumes.selectAll().map(::resultRowToAlbum)
    }

    suspend fun findById(id: UUID): Album? = dbQuery {
        Albumes.select { Albumes.id eq id }
            .map(::resultRowToAlbum)
            .singleOrNull()
    }

    suspend fun countTracksByAlbum(id: UUID): Long = dbQuery {
        Tracks.select { Tracks.albumId eq id }.count()
    }

    suspend fun countAlbumsByArtist(artistId: UUID): Long = dbQuery {
        Albumes.select { Albumes.artistId eq artistId }.count()
    }

    suspend fun create(album: Album): Album? = dbQuery {
        val insertStatement = Albumes.insert {
            it[title] = album.title
            it[releaseYear] = album.releaseYear
            it[artistId] = album.artistId
        }
        insertStatement.resultedValues?.singleOrNull()?.let(::resultRowToAlbum)
    }

    suspend fun update(id: UUID, album: Album): Boolean = dbQuery {
        Albumes.update({ Albumes.id eq id }) {
            it[title] = album.title
            it[releaseYear] = album.releaseYear
            it[artistId] = album.artistId
            it[updatedAt] = Instant.now()
        } > 0
    }

    suspend fun delete(id: UUID): Boolean = dbQuery {
        Albumes.deleteWhere { Albumes.id eq id } > 0
    }
}