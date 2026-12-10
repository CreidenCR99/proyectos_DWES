package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.dto.ArtistaResumen;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Artista;
import es.educastur.adriancr37.chinookspring.repositorio.AlbumRepository;
import es.educastur.adriancr37.chinookspring.repositorio.ArtistaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistaServiceImpl implements ArtistaService {

    private final ArtistaRepository artistaRepository;
    private final AlbumRepository albumRepository;

    // Inyeccion por constructor: Spring llama a este constructor y le pasa el repositorio
    public ArtistaServiceImpl(ArtistaRepository artistaRepository, AlbumRepository albumRepository) {
        this.artistaRepository = artistaRepository;
        this.albumRepository = albumRepository;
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
            albumes.add(new AlbumResumen(album.getId(), album.getTitulo()));
        }
        return new ArtistaDetalle(artista.get().getId(), artista.get().getNombre(), albumes);
    }
}

