package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.dto.ArtistaResumen;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Artista;
import es.educastur.adriancr37.chinookspring.repositorio.AlbumRepository;
import es.educastur.adriancr37.chinookspring.repositorio.ArtistaRepository;
import es.educastur.adriancr37.chinookspring.repositorio.PistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link ArtistaService} apoyada en los repositorios JPA.
 */
@Service
public class ArtistaServiceImpl implements ArtistaService {

    private final ArtistaRepository artistaRepository;
    private final AlbumRepository albumRepository;
    private final PistaRepository pistaRepository;

    /**
     * Crea el servicio con los repositorios de artistas, álbumes y pistas.
     *
     * @param artistaRepository repositorio de artistas
     * @param albumRepository   repositorio de álbumes
     * @param pistaRepository   repositorio de pistas
     */
    public ArtistaServiceImpl(ArtistaRepository artistaRepository, AlbumRepository albumRepository, PistaRepository pistaRepository) {
        this.artistaRepository = artistaRepository;
        this.albumRepository = albumRepository;
        this.pistaRepository = pistaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ArtistaResumen> buscarPorNombre(String texto) {
        List<ArtistaResumen> resultado = new ArrayList<>();
        for (Artista artista : artistaRepository.findByNombreContainingIgnoreCaseOrderByNombre(texto)) {
            resultado.add(new ArtistaResumen(artista.getId(), artista.getNombre()));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public ArtistaDetalle buscarPorId(Integer id) {
        Optional<Artista> artista = artistaRepository.findById(id);
        if (artista.isEmpty()) {
            throw new NoEncontradoException("No existe el artista " + id);
        }
        List<AlbumResumen> albumes = new ArrayList<>();
        for (Album album : albumRepository.findByArtistaIdOrderByTitulo(id)) {
            long numeroPistas = pistaRepository.countByAlbumId(album.getId());
            albumes.add(new AlbumResumen(album.getId(), album.getTitulo(), numeroPistas));
        }
        return new ArtistaDetalle(artista.get().getId(), artista.get().getNombre(), albumes);
    }
}

