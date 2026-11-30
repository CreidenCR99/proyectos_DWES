package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Integer> {

    // Cada fila: {id, nombre, número de pistas}
    @Query("select p.id, p.nombre, count(t) from Playlist p left join p.pistas t "
            + "group by p.id, p.nombre order by p.id")
    List<Object[]> contarPistas();
}