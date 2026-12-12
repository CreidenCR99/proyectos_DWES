package es.educastur.adriancr37.chinookspring.servicio;

import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.modelo.Album;
import es.educastur.adriancr37.chinookspring.modelo.Artista;
import es.educastur.adriancr37.chinookspring.repositorio.AlbumRepository;
import es.educastur.adriancr37.chinookspring.repositorio.ArtistaRepository;
import es.educastur.adriancr37.chinookspring.repositorio.PistaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de {@link ArtistaServiceImpl} con repositorios simulados mediante Mockito.
 */
// Prueba unitaria del servicio: los repositorios son simulados (mocks), no hay base de datos
@ExtendWith(MockitoExtension.class)
class ArtistaServiceImplTest {

    @Mock
    private ArtistaRepository artistaRepository;

    @Mock
    private AlbumRepository albumRepository;

    @Mock
    private PistaRepository pistaRepository;

    // Mockito crea el servicio real y le pasa los dos repositorios simulados por el constructor
    @InjectMocks
    private ArtistaServiceImpl artistaService;

    /**
     * Comprueba que {@code buscarPorId} devuelve la ficha del artista con sus álbumes.
     */
    @Test
    void buscarPorIdDevuelveLaFichaConSusAlbumes() {
        // Preparar: lo que devolverán los repositorios simulados
        Artista acdc = new Artista();
        acdc.setId(1);
        acdc.setNombre("AC/DC");
        Album album = new Album(4, "Let There Be Rock", acdc);
        when(artistaRepository.findById(1)).thenReturn(Optional.of(acdc));
        when(albumRepository.findByArtistaIdOrderByTitulo(1)).thenReturn(List.of(album));

        // Ejecutar
        ArtistaDetalle ficha = artistaService.buscarPorId(1);

        // Comprobar
        assertEquals("AC/DC", ficha.nombre());
        assertEquals(1, ficha.albumes().size());
        assertEquals("Let There Be Rock", ficha.albumes().get(0).titulo());
    }

    /**
     * Comprueba que {@code buscarPorId} lanza {@link NoEncontradoException} si el artista no existe.
     */
    @Test
    void buscarPorIdLanzaNoEncontradoSiNoExiste() {
        when(artistaRepository.findById(9999)).thenReturn(Optional.empty());

        try {
            artistaService.buscarPorId(9999);
            fail("Tendría que haber lanzado NoEncontradoException");
        } catch (NoEncontradoException e) {
            assertEquals("No existe el artista 9999", e.getMessage());
        }
    }
}
