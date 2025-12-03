package org.example.exception

import java.util.UUID

class ResourceNotFoundException(resourceName: String, id: UUID) :
    RuntimeException("$resourceName con ID $id no fue encontrado.")