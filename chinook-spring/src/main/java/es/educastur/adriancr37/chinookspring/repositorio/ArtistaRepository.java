package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repositorio JPA para consultar artistas.
 */
public interface ArtistaRepository extends JpaRepository<Artista, Integer> {

    /**
     * Busca artistas cuyo nombre contenga el texto indicado, sin distinguir mayúsculas.
     *
     * @param texto parte del nombre a buscar
     * @return lista de artistas ordenados por nombre
     */
    // Containing = LIKE '%texto%'   IgnoreCase = sin distinguir mayúsculas
    List<Artista> findByNombreContainingIgnoreCaseOrderByNombre(String texto);

    /**
     * Busca artistas por nombre usando una consulta JPQL equivalente.
     *
     * @param texto parte del nombre a buscar
     * @return lista de artistas ordenados por nombre
     */
    // Lo mismo con @Query y JPQL: en JPQL se habla de clases y atributos (Artista, nombre), no de tablas y columnas
    @Query("select a from Artista a where lower(a.nombre) like lower(concat('%', :texto, '%')) order by a.nombre")
    List<Artista> buscarConJpql(@Param("texto") String texto);

    /**
     * Devuelve los artistas con más unidades vendidas mediante SQL nativo.
     *
     * @param n número máximo de artistas a devolver
     * @return filas {@code {nombre, unidades}} ordenadas de mayor a menor venta
     */
    // SQL nativo: la misma consulta de la PG2 (no tenemos entidad InvoiceLine)
    @Query(value = "SELECT ar.Name, SUM(il.Quantity) AS Unidades "
            + "FROM InvoiceLine il "
            + "JOIN Track t ON t.TrackId = il.TrackId "
            + "JOIN Album al ON al.AlbumId = t.AlbumId "
            + "JOIN Artist ar ON ar.ArtistId = al.ArtistId "
            + "GROUP BY ar.ArtistId, ar.Name "
            + "ORDER BY Unidades DESC, ar.Name "
            + "LIMIT :n", nativeQuery = true)
    List<Object[]> masVendidos(@Param("n") int n);
}