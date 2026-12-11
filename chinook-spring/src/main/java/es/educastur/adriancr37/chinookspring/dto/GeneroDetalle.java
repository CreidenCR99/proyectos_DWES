package es.educastur.adriancr37.chinookspring.dto;

import java.util.List;

/**
 *
 */
public record GeneroDetalle(Integer id, String nombre, List<PistaResumen> pistas) {
}