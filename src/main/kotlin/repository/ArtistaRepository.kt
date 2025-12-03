package org.example.repository

import org.example.data.DatabaseFactory.dbQuery
import org.example.model.entities.Artista
import org.example.model.tables.Albumes
import org.example.model.tables.Artistas
import org.example.model.tables.Artistas.genre
import org.example.model.tables.Artistas.name
import org.example.model.tables.Artistas.updatedAt
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.time.Instant
import java.util.UUID

class ArtistaRepository {

    private fun resultRowToArtista(row: ResultRow) = Artista(
        id = row[Artistas.id],
        name = row[Artistas.name],
        genre = row[Artistas.genre],
        createdAt = row[Artistas.createdAt],
        updatedAt = row[Artistas.updatedAt]
    )

    suspend fun findAll(): List<Artista> = dbQuery {
        Artistas.selectAll().map(::resultRowToArtista)
    }

    suspend fun findById(id: UUID): Artista? = dbQuery {
        Artistas.select { Artistas.id eq id }
            .map(::resultRowToArtista)
            .singleOrNull()
    }

    suspend fun countAlbumsByArtist(artistId: UUID): Long = dbQuery {
        Albumes.select { Albumes.artistId eq artistId }.count()
    }

    suspend fun create(artista: Artista): Artista? = dbQuery {
        val insertStatement = Artistas.insert {
            it[name] = artista.name
            it[genre] = artista.genre
        }
        insertStatement.resultedValues?.singleOrNull()?.let(::resultRowToArtista)
    }

    suspend fun update(id: UUID, artista: Artista): Boolean = dbQuery {
        Artistas.update({ Artistas.id eq id }) {
            it[name] = artista.name
            it[genre] = artista.genre
            it[updatedAt] = Instant.now()
        } > 0
    }

    suspend fun delete(id: UUID): Boolean = dbQuery {
        Artistas.deleteWhere { Artistas.id eq id } > 0
    }
}