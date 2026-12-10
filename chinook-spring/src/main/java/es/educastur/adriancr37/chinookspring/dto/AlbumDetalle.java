package es.educastur.adriancr37.chinookspring.dto;

import java.util.List;

/**
 * Ficha de un álbum con su artista y sus pistas, en el orden del disco
 */
public record AlbumDetalle(Integer id, String titulo, ArtistaResumen artista, List<PistaResumen> pistas) {
}
