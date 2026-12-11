package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Pista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para consultar pistas de audio.
 */
public interface PistaRepository extends JpaRepository<Pista, Integer> {

    /**
     * Cuenta cuántas pistas pertenecen a un género.
     *
     * @param generoId identificador del género
     * @return número de pistas del género
     */
    long countByGeneroId(Integer generoId);

    /**
     * Cuenta cuántas pistas pertenecen a un álbum.
     *
     * @param albumId identificador del álbum
     * @return número de pistas del álbum
     */
    long countByAlbumId(Integer albumId);

    /**
     * Devuelve las 20 primeras pistas de un género ordenadas por nombre.
     *
     * @param generoId identificador del género
     * @return lista de hasta 20 pistas
     */
    // Top20 = solo las 20 primeras
    List<Pista> findTop20ByGeneroIdOrderByNombre(Integer generoId);

    /**
     * Devuelve todas las pistas de un álbum ordenadas por su identificador.
     *
     * @param albumId identificador del álbum
     * @return lista de pistas del álbum
     */
    List<Pista> findByAlbumIdOrderById(Integer albumId);

    /**
     * Calcula la suma de los precios unitarios de las pistas de un género.
     *
     * @param generoId identificador del género
     * @return suma de precios, o vacío si el género no tiene pistas
     */
    // sum() devuelve NULL si el género no tiene pistas: por eso el resultado es un Optional
    @Query("select sum(p.precioUnitario) from Pista p where p.genero.id = :generoId")
    Optional<BigDecimal> sumarPrecios(@Param("generoId") Integer generoId);
}