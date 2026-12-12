package es.educastur.adriancr37.chinookspring.controlador;


import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.servicio.ArtistaService;
import es.educastur.adriancr37.chinookspring.servicio.NoEncontradoException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Pruebas de capa web para {@link ArtistaController} usando {@link MockMvc}.
 */
// Prueba del controlador: Spring arranca solo la capa web (sin servidor ni base de datos)
// y el servicio se sustituye por uno simulado
@WebMvcTest(ArtistaController.class)
class ArtistaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ArtistaService artistaService;

    /**
     * Comprueba que la ficha de un artista muestra su nombre y el enlace a sus álbumes.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void fichaMuestraElNombreYLosAlbumes() throws Exception {
        ArtistaDetalle acdc = new ArtistaDetalle(1, "AC/DC", List.of(new AlbumResumen(4, "Let There Be Rock", 8L)));
        when(artistaService.buscarPorId(1)).thenReturn(acdc);

        mockMvc.perform(get("/artistas/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("<h1>AC/DC</h1>")))
                .andExpect(content().string(containsString("href=\"/albumes/4\"")));
    }

    /**
     * Comprueba que pedir la ficha de un artista inexistente devuelve estado 404.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void fichaDeArtistaInexistenteDevuelve404() throws Exception {
        when(artistaService.buscarPorId(9999)).thenThrow(new NoEncontradoException("No existe el artista 9999"));

        mockMvc.perform(get("/artistas/9999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(containsString("No existe el artista 9999")));
    }

    /**
     * Comprueba que un identificador no numérico en la ruta devuelve estado 400.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void idQueNoEsUnNumeroDevuelve400() throws Exception {
        mockMvc.perform(get("/artistas/abc"))
                .andExpect(status().isBadRequest());
    }

    /**
     * Comprueba que el buscador escapa caracteres HTML introducidos por el usuario.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void elBuscadorEscapaLoQueEscribeElUsuario() throws Exception {
        when(artistaService.buscarPorNombre("<b>hola")).thenReturn(List.of());

        // Si no se escapara, la respuesta contendría <b>hola y el navegador lo pondría en negrita
        mockMvc.perform(get("/artistas/buscar").param("texto", "<b>hola"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("«&lt;b&gt;hola»")));
    }

    /**
     * Comprueba que los apóstrofos en el nombre del artista se escapan en HTML.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void unNombreConApostrofoSeEscapa() throws Exception {
        ArtistaDetalle guns = new ArtistaDetalle(88, "Guns N' Roses", List.of());
        when(artistaService.buscarPorId(88)).thenReturn(guns);

        mockMvc.perform(get("/artistas/88"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Guns N&#39; Roses")));
    }

    /**
     * Comprueba que una petición POST sobre una ruta solo GET devuelve estado 405.
     *
     * @throws Exception si falla la petición simulada
     */
    @Test
    void unaRutaPedidaConPostDevuelve405() throws Exception {
        mockMvc.perform(post("/artistas/1"))
                .andExpect(status().isMethodNotAllowed());
    }
}