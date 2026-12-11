package es.educastur.adriancr37.chinookspring.operaciones;

import lombok.RequiredArgsConstructor;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Artista;
import es.educastur.adriancr37.chinookspring.repositorio.ArtistaRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Operaciones de consulta sobre artistas que requieren transacción abierta.
 */
@Component
@RequiredArgsConstructor
public class ConsultasArtistas {

    private final ArtistaRepository artistaRepository;

    /**
     * Devuelve los títulos de los álbumes de un artista ordenados alfabéticamente.
     *
     * @param artistaId identificador del artista
     * @return lista ordenada de títulos de álbumes
     * @throws IllegalArgumentException si no existe ningún artista con ese id
     */
    // Caso 2: recorrer una colección LAZY. Con la transacción abierta, getAlbumes() puede cargar los álbumes.
    // Devolvemos Strings ya calculados: no dependen de que la sesión siga abierta.
    @Transactional(readOnly = true)
    public List<String> titulosDeAlbumes(Integer artistaId) {
        Optional<Artista> artista = artistaRepository.findById(artistaId);
        if (artista.isEmpty()) {
            throw new IllegalArgumentException("No existe el artista " + artistaId);
        }
        List<String> titulos = new ArrayList<>();
        for (Album album : artista.get().getAlbumes()) {      // aquí se cargan los álbumes (LAZY)
            titulos.add(album.getTitulo());
        }
        Collections.sort(titulos);                             // un Set no tiene orden: ordenamos
        return titulos;
    }
}