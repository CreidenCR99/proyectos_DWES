package es.educastur.adriancr37.chinookspring.repositorio;

import es.educastur.adriancr37.chinookspring.modelo.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistaRepository extends JpaRepository<Artista, Integer> {
}
