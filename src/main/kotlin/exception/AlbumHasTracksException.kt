package org.example.exception

import java.util.UUID

class AlbumHasTracksException(albumId: UUID) :
    RuntimeException("No se puede eliminar el Álbum con ID $albumId porque contiene tracks asociados.")