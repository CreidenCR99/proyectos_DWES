package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumDetalle;

/**
 * Consultas sobre los álbumes de Chinook.
 */
public interface AlbumService {

    /**
     * Devuelve la ficha de un álbum con su artista y sus pistas.
     *
     * @param id identificador del álbum
     * @return la ficha del álbum
     * @throws NoEncontradoException si no existe ningún álbum con ese id
     */
    AlbumDetalle buscarPorId(Integer id);
}
