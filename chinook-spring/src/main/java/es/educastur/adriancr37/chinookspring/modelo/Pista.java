package es.educastur.adriancr37.chinookspring.modelo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * Entidad JPA que representa una pista de audio.
 */
@Entity
@Table(name = "Track")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Pista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TrackId")
    private Integer id;

    @Column(name = "Name")
    private String nombre;

    @Column(name = "Composer")
    private String compositor;

    @Column(name = "Milliseconds")
    private Integer milisegundos;

    @Column(name = "UnitPrice")
    private BigDecimal precioUnitario;

    @ManyToOne
    @JoinColumn(name = "GenreId")
    private Genero genero;

    @ManyToOne
    @JoinColumn(name = "AlbumId")
    private Album album;

    /**
     * Formatea la duración de la pista en minutos y segundos ({@code m:ss}).
     *
     * @return duración formateada
     */
    // Un método normal en una entidad: no es una columna, solo da la duración como m:ss
    public String getDuracion() {
        int segundos = milisegundos / 1000;
        return String.format("%d:%02d", segundos / 60, segundos % 60);
    }
}