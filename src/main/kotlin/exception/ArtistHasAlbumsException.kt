package org.example.exception

import java.util.UUID

class ArtistHasAlbumsException(artistId: UUID) :
    RuntimeException("No se puede eliminar el Artista con ID $artistId porque tiene álbumes asociados.")