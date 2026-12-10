package es.educastur.adriancr37.chinookspring.dto;

/**
 * Datos de una pista para mostrarla en una lista.
 */
public record PistaResumen(Integer id, String nombre, String duracion, Integer albumId, String album) {
}
