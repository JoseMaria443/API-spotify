package org.example.data

import kotlinx.coroutines.Dispatchers
import org.example.model.tables.Albumes
import org.example.model.tables.Artistas
import org.example.model.tables.Tracks
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    fun init() {
        val driverClassName = "org.postgresql.Driver"
        val jdbcURL = System.getenv("DB_URL") ?: "jdbc:postgresql://database-2.ctzt1juf2v47.us-east-1.rds.amazonaws.com:5432/postgres"
        val user = System.getenv("DB_USER") ?: "prueba"
        val password = System.getenv("DB_PASSWORD") ?: "chema3001"
        
        val database = Database.connect(jdbcURL, driverClassName, user, password)

        transaction(database) {
            // Crear las tablas si no existen
            SchemaUtils.create(Artistas, Albumes, Tracks)
        }
    }

    suspend fun <T> dbQuery(block: suspend () -> T): T =
        newSuspendedTransaction(Dispatchers.IO) { block() }
}