package es.educastur.adriancr37.chinookspring.dto;

import java.util.List;

/**
 * Ficha de un álbum con su artista y sus pistas, en el orden del disco.
 */
public record ArtistaDetalle(Integer id, String nombre, List<AlbumResumen> albumes) {
}
