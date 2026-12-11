package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.dto.ArtistaResumen;

import java.util.List;

/**
 * Consultas sobre los artistas de Chinook.
 */
public interface ArtistaService {

    /**
     * Busca los artistas cuyo nombre contiene un texto, sin distinguir mayúsculas.
     *
     * @param texto parte del nombre que se busca
     * @return los artistas encontrados, ordenados por nombre; lista vacía si no hay ninguno
     */
    List<ArtistaResumen> buscarPorNombre(String texto);

    /**
     * Devuelve la ficha de un artista con sus álbumes ordenados por título.
     *
     * @param id identificador del artista
     * @return la ficha del artista
     * @throws NoEncontradoException si no existe ningún artista con ese id
     */
    ArtistaDetalle buscarPorId(Integer id);
}
