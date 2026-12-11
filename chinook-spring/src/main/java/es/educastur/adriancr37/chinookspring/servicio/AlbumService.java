package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumDetalle;
import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;

import java.util.List;

/**
 * Consultas sobre los álbumes de Chinook.
 */
public interface AlbumService {

    /**
     * Busca los álbumes cuyo título contiene un texto, sin distinguir mayúsculas.
     *
     * @param texto parte del título que se busca
     * @return los álbumes encontrados, ordenados por título; lista vacía si no hay ninguno
     */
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
