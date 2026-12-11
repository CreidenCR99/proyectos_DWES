package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumDetalle;
import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;

import java.util.List;

/**
 * Consultas sobre los álbumes de Chinook.
 */
public interface AlbumService {

    List<AlbumResumen> buscarPorTitulo(String texto);

    /**
     * Devuelve la ficha de un álbum con su artista y sus pistas.
     *
     * @param id identificador del álbum
     * @return la ficha del álbum
     * @throws NoEncontradoException si no existe ningún álbum con ese id
     */
    AlbumDetalle buscarPorId(Integer id);
}
