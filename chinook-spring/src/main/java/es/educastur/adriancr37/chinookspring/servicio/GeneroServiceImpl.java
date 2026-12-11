package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.GeneroDetalle;
import es.educastur.adriancr37.chinookspring.dto.GeneroResumen;
import es.educastur.adriancr37.chinookspring.dto.PistaResumen;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Genero;
import es.educastur.adriancr37.chinookspring.modelo.Pista;
import es.educastur.adriancr37.chinookspring.repositorio.GeneroRepository;
import es.educastur.adriancr37.chinookspring.repositorio.PistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link GeneroService} apoyada en los repositorios JPA.
 */
@Service
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;
    private final PistaRepository pistaRepository;

    /**
     * Crea el servicio con los repositorios de géneros y pistas.
     *
     * @param generoRepository repositorio de géneros
     * @param pistaRepository  repositorio de pistas
     */
    public GeneroServiceImpl(GeneroRepository generoRepository, PistaRepository pistaRepository) {
        this.generoRepository = generoRepository;
        this.pistaRepository = pistaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<GeneroResumen> listar() {
        List<GeneroResumen> resultado = new ArrayList<>();
        for (Genero genero : generoRepository.findAllByOrderByNombre()) {
            long numero = pistaRepository.countByGeneroId(genero.getId());
            resultado.add(new GeneroResumen(genero.getId(), genero.getNombre(), numero));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public GeneroDetalle buscarPorId(Integer id) {
        Optional<Genero> encontrado = generoRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new NoEncontradoException("No existe el género " + id);
        }
        Genero genero = encontrado.get();
        List<PistaResumen> pistas = new ArrayList<>();
        for (Pista pista : pistaRepository.findTop20ByGeneroIdOrderByNombre(id)) {
            Album album = pista.getAlbum();
            Integer albumId = (album != null) ? album.getId() : null;
            String albumTitulo = (album != null) ? album.getTitulo() : null;
            pistas.add(new PistaResumen(
                    pista.getId(), pista.getNombre(), pista.getDuracion(), albumId, albumTitulo
            ));
        }
        return new GeneroDetalle(genero.getId(), genero.getNombre(), pistas);
    }
}