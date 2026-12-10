package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.modelo.Artista;

import java.util.List;

public interface ArtistaService {

    List<Artista> buscarPorNombre(String texto);
    Artista buscarPorId(Integer id);
}
