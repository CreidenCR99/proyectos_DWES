package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumDetalle;
import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.ArtistaResumen;
import es.educastur.adriancr37.chinookspring.dto.PistaResumen;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Pista;
import es.educastur.adriancr37.chinookspring.repositorio.AlbumRepository;
import es.educastur.adriancr37.chinookspring.repositorio.PistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación de {@link AlbumService} apoyada en los repositorios JPA.
 */
@Service
public class AlbumServiceImpl implements AlbumService {

    private final AlbumRepository albumRepository;
    private final PistaRepository pistaRepository;

    /**
     * Crea el servicio con los repositorios de álbumes y pistas.
     *
     * @param albumRepository repositorio de álbumes
     * @param pistaRepository repositorio de pistas
     */
    public AlbumServiceImpl(AlbumRepository albumRepository, PistaRepository pistaRepository) {
        this.albumRepository = albumRepository;
        this.pistaRepository = pistaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlbumResumen> buscarPorTitulo(String texto) {
        List<AlbumResumen> resultado = new ArrayList<>();
        for (Album album : albumRepository.findByTituloContainingIgnoreCaseOrderByTitulo(texto)) {
            long numeroPistas = pistaRepository.countByAlbumId(album.getId());
            resultado.add(new AlbumResumen(album.getId(), album.getTitulo(), numeroPistas));
        }
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public AlbumDetalle buscarPorId(Integer id) {
        Optional<Album> encontrado = albumRepository.findById(id);
        if (encontrado.isEmpty()) {
            throw new NoEncontradoException("No existe el álbum " + id);
        }
        Album album = encontrado.get();
        ArtistaResumen artista = new ArtistaResumen(album.getArtista().getId(), album.getArtista().getNombre());
        List<PistaResumen> pistas = new ArrayList<>();
        for (Pista pista : pistaRepository.findByAlbumIdOrderById(id)) {
            pistas.add(new PistaResumen(pista.getId(), pista.getNombre(), pista.getDuracion(),
                    album.getId(), album.getTitulo()));
        }
        return new AlbumDetalle(album.getId(), album.getTitulo(), artista, pistas);
    }
}
