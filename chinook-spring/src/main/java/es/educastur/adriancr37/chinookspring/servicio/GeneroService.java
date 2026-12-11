package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.GeneroDetalle;
import es.educastur.adriancr37.chinookspring.dto.GeneroResumen;

import java.util.List;

/**
 * Consultas sobre los géneros musicales de Chinook.
 */
public interface GeneroService {

    /**
     * Devuelve todos los géneros ordenados por nombre con su número de pistas.
     *
     * @return lista de géneros
     */
    List<GeneroResumen> listar();

    /**
     * Devuelve la ficha de un género con sus primeras 20 pistas ordenadas alfabéticamente.
     *
     * @param id identificador del género
     * @return la ficha del género
     * @throws NoEncontradoException si no existe ningún género con ese id
     */
    GeneroDetalle buscarPorId(Integer id);
}
