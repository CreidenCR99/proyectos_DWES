package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.modelo.Genero;
import es.educastur.adriancr37.chinookspring.repositorio.GeneroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;

    public GeneroServiceImpl(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    @Override
    public List<Genero> listar() {
        return generoRepository.findAllByOrderByNombre();
    }
}