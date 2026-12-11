package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Integer> {

    // "ArtistaId" = el atributo id del atributo artista: a.artista.id
    List<Album> findByArtistaIdOrderByTitulo(Integer artistaId);

    List<Album> findByTituloContainingIgnoreCaseOrderByTitulo(String texto);
}