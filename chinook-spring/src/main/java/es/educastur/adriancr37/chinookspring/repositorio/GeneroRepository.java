package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repositorio JPA para consultar géneros musicales.
 */
// Solo una interfaz: Spring crea la clase que la implementa al arrancar.
// JpaRepository<Genero, Integer> = "repositorio de Genero, cuyo id es un Integer"
public interface GeneroRepository extends JpaRepository<Genero, Integer> {

    /**
     * Devuelve todos los géneros ordenados alfabéticamente por nombre.
     *
     * @return lista de géneros
     */
    // Método derivado: Spring lee el nombre y escribe la consulta
    List<Genero> findAllByOrderByNombre();

    /**
     * Cuenta las pistas asociadas a cada género.
     *
     * @return filas {@code {nombre, número de pistas}} ordenadas por nombre
     */
    // @Query con JPQL: cada fila es un Object[] {nombre, número de pistas}
    @Query("select g.nombre, count(p) from Genero g left join Pista p on p.genero = g "
            + "group by g.id, g.nombre order by g.nombre")
    List<Object[]> contarPistas();
}