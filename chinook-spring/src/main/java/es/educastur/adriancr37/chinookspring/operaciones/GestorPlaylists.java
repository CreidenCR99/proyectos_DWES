package es.educastur.adriancr37.chinookspring.operaciones;


import es.educastur.adriancr37.chinookspring.modelo.Pista;
import es.educastur.adriancr37.chinookspring.modelo.Playlist;
import es.educastur.adriancr37.chinookspring.repositorio.PistaRepository;
import es.educastur.adriancr37.chinookspring.repositorio.PlaylistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Operaciones transaccionales de gestión de listas de reproducción.
 */
// Clase aparte para las operaciones transaccionales: @Transactional solo actúa cuando
// el método se llama desde OTRO bean (el menú), no desde la propia clase.
@Component
@RequiredArgsConstructor
public class GestorPlaylists {

    private final PlaylistRepository playlistRepository;
    private final PistaRepository pistaRepository;

    /**
     * Crea una nueva playlist y le añade las pistas indicadas.
     *
     * @param nombre    nombre de la playlist
     * @param idsPistas identificadores de las pistas a incluir
     * @return la playlist guardada
     * @throws IllegalArgumentException si alguna pista no existe
     */
    // Crea la playlist y le añade las pistas. Si una pista no existe, lanza una excepción.
    // @Transactional                     <-- de momento, comentada
    public Playlist crearConPistas(String nombre, List<Integer> idsPistas) {
        Playlist playlist = new Playlist();
        playlist.setNombre(nombre);
        playlist = playlistRepository.save(playlist);              // INSERT en Playlist

        for (Integer id : idsPistas) {
            Optional<Pista> pista = pistaRepository.findById(id);
            if (pista.isEmpty()) {
                throw new IllegalArgumentException("No existe la pista " + id);
            }
            playlist.getPistas().add(pista.get());
        }
        return playlistRepository.save(playlist);                  // INSERT en PlaylistTrack
    }

    /**
     * Añade una pista existente a una playlist.
     *
     * @param playlistId identificador de la playlist
     * @param pistaId    identificador de la pista
     * @return {@code true} si se añadió la pista, {@code false} si ya estaba en la playlist
     * @throws IllegalArgumentException si no existe la playlist o la pista
     */
    // Añade una pista a una playlist que ya existe. Devuelve false si la pista ya estaba.
    // Necesita @Transactional porque getPistas() es una colección LAZY: la sesión debe seguir abierta.
    @Transactional
    public boolean anadirPista(Integer playlistId, Integer pistaId) {
        Optional<Playlist> playlist = playlistRepository.findById(playlistId);
        if (playlist.isEmpty()) {
            throw new IllegalArgumentException("No existe la playlist " + playlistId);
        }
        Optional<Pista> pista = pistaRepository.findById(pistaId);
        if (pista.isEmpty()) {
            throw new IllegalArgumentException("No existe la pista " + pistaId);
        }
        // Al ser un Set, add() devuelve false si la pista ya estaba.
        // Hibernate inserta la fila en PlaylistTrack al confirmar la transacción.
        return playlist.get().getPistas().add(pista.get());
    }
}