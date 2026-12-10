package es.educastur.adriancr37.chinookspring.dto;

/**
 * Datos de un género para el listado de géneros: su id, su nombre y cuántas pistas tiene.
 */
public record GeneroResumen(Integer id, String nombre, long numeroPistas) {
}