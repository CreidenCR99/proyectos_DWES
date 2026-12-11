package es.educastur.adriancr37.chinookspring.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

/**
 * Entidad JPA que representa una lista de reproducción.
 */
@Entity
@Table(name = "Playlist")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Playlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PlaylistId")
    private Integer id;

    @Column(name = "Name")
    private String nombre;

    // Relación muchos a muchos: una playlist tiene muchas pistas y una pista está en muchas playlists.
    // La tabla intermedia PlaylistTrack no necesita clase propia. Es un Set porque no se repiten pistas.
    // LAZY por defecto.
    @ManyToMany
    @ToString.Exclude
    @JoinTable(name = "PlaylistTrack",
            joinColumns = @JoinColumn(name = "PlaylistId"),
            inverseJoinColumns = @JoinColumn(name = "TrackId"))
    private Set<Pista> pistas = new HashSet<>();
}