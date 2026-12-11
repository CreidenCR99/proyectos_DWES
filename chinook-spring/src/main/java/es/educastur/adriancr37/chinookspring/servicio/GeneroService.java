package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.GeneroDetalle;
import es.educastur.adriancr37.chinookspring.dto.GeneroResumen;

import java.util.List;

public interface GeneroService {

    List<GeneroResumen> listar();

    GeneroDetalle buscarPorId(Integer id);
}
