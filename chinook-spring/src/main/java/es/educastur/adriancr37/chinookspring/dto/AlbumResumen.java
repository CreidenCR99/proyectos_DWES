package es.educastur.adriancr37.chinookspring.dto;

/**
 * Datos mínimos de un álbum: para listas y enlaces.
 */
public record AlbumResumen(Integer id, String titulo, long numeroPistas) {
}