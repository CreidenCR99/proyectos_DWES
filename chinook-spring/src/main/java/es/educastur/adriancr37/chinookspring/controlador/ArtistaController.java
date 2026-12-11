package es.educastur.adriancr37.chinookspring.controlador;

import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.ArtistaDetalle;
import es.educastur.adriancr37.chinookspring.dto.ArtistaResumen;
import es.educastur.adriancr37.chinookspring.servicio.ArtistaService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * Controlador web para buscar y consultar artistas.
 */
@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    /**
     * Crea el controlador con el servicio de artistas.
     *
     * @param artistaService servicio de consulta de artistas
     */
    // Inyección por constructor: Spring pasa aquí el servicio (paso 4)
    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    /**
     * Redirige la ruta base de artistas al buscador.
     *
     * @return redirección a {@code /artistas/buscar}
     */
    // GET /artistas   Sin @ResponseBody: "redirect:" hace que el navegador pida otra ruta (302)
    @GetMapping
    public String inicio() {
        return "redirect:/artistas/buscar";
    }

    /**
     * Muestra el formulario de búsqueda de artistas y los resultados si se indica texto.
     *
     * @param texto parte del nombre a buscar (opcional)
     * @return página HTML con el buscador y la lista de artistas encontrados
     */
    // GET /artistas/buscar?texto=...
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam(defaultValue = "") String texto) {
        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("<form action=\"/artistas/buscar\" method=\"get\">")
                .append("<input name=\"texto\" value=\"").append(Html.esc(texto)).append("\">")
                .append(" <button>Buscar</button></form>");
        if (!texto.isBlank()) {
            List<ArtistaResumen> artistas = artistaService.buscarPorNombre(texto);
            cuerpo.append("<p>Artistas que contienen «").append(Html.esc(texto)).append("»: ")
                    .append(artistas.size()).append("</p><ul>");
            for (ArtistaResumen artista : artistas) {
                cuerpo.append("<li><a href=\"/artistas/").append(artista.id()).append("\">")
                        .append(Html.esc(artista.nombre())).append("</a></li>");
            }
            cuerpo.append("</ul>");
        }
        return Html.pagina("Buscar artistas", cuerpo.toString());
    }

    /**
     * Muestra la ficha de un artista con sus álbumes ordenados por título.
     *
     * @param id identificador del artista
     * @return página HTML con los álbumes del artista
     */
    // GET /artistas/{id}   Versión provisional: el controlador habla directamente con los repositorios
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        ArtistaDetalle artista = artistaService.buscarPorId(id);
        StringBuilder cuerpo = new StringBuilder();
        if (artista.albumes().isEmpty()) {
            cuerpo.append("<p>Este artista no tiene álbumes en la tienda.</p>");
        } else {
            cuerpo.append("<p>").append(artista.albumes().size()).append(" álbumes:</p><ul>");
            for (AlbumResumen album : artista.albumes()) {
                cuerpo.append("<li><a href=\"/albumes/").append(album.id()).append("\">")
                        .append(Html.esc(album.titulo())).append("</a> (")
                        .append(album.numeroPistas()).append(" pistas)</li>");
            }
            cuerpo.append("</ul>");
        }
        return Html.pagina(artista.nombre(), cuerpo.toString());
    }
}