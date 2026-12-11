package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio JPA para consultar álbumes.
 */
public interface AlbumRepository extends JpaRepository<Album, Integer> {

    /**
     * Devuelve los álbumes de un artista ordenados por título.
     *
     * @param artistaId identificador del artista
     * @return lista de álbumes del artista
     */
    // "ArtistaId" = el atributo id del atributo artista: a.artista.id
    List<Album> findByArtistaIdOrderByTitulo(Integer artistaId);

    /**
     * Busca álbumes cuyo título contenga el texto indicado, sin distinguir mayúsculas.
     *
     * @param texto parte del título a buscar
     * @return lista de álbumes coincidentes ordenados por título
     */
    List<Album> findByTituloContainingIgnoreCaseOrderByTitulo(String texto);
}