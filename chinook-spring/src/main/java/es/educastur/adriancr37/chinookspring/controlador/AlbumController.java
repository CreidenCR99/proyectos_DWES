package es.educastur.adriancr37.chinookspring.controlador;

import es.educastur.adriancr37.chinookspring.dto.AlbumDetalle;
import es.educastur.adriancr37.chinookspring.dto.AlbumResumen;
import es.educastur.adriancr37.chinookspring.dto.PistaResumen;
import es.educastur.adriancr37.chinookspring.servicio.AlbumService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * Controlador web para buscar y consultar álbumes.
 */
@Controller
@RequestMapping("/albumes")
public class AlbumController {

    private final AlbumService albumService;

    /**
     * Crea el controlador con el servicio de álbumes.
     *
     * @param albumService servicio de consulta de álbumes
     */
    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    /**
     * Muestra el formulario de búsqueda de álbumes y los resultados si se indica texto.
     *
     * @param texto parte del título a buscar (opcional)
     * @return página HTML con el buscador y la lista de álbumes encontrados
     */
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam(defaultValue = "") String texto) {
        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("<form action=\"/albumes/buscar\" method=\"get\">")
                .append("<input name=\"texto\" value=\"").append(Html.esc(texto)).append("\">")
                .append(" <button>Buscar</button></form>");
        if (!texto.isBlank()) {
            List<AlbumResumen> albumes = albumService.buscarPorTitulo(texto);
            cuerpo.append("<p>Álbumes que contienen «").append(Html.esc(texto)).append("»: ")
                    .append(albumes.size()).append("</p><ul>");
            for (AlbumResumen album : albumes) {
                cuerpo.append("<li><a href=\"/albumes/").append(album.id()).append("\">")
                        .append(Html.esc(album.titulo())).append("</a> (")
                        .append(album.numeroPistas()).append(" pistas)</li>");
            }
            cuerpo.append("</ul>");
        }
        return Html.pagina("Buscar álbumes", cuerpo.toString());
    }

    /**
     * Muestra la ficha de un álbum con su artista y la lista numerada de pistas.
     *
     * @param id identificador del álbum
     * @return página HTML con los detalles del álbum
     */
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        AlbumDetalle album = albumService.buscarPorId(id);
        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("<p>De ").append("<a href=\"/artistas/").append(album.artista().id()).append("\">")
                .append(Html.esc(album.artista().nombre())).append("</a></p>");
        cuerpo.append("<ol>");
        for (PistaResumen pista : album.pistas()) {
            cuerpo.append("<li>").append(Html.esc(pista.nombre()))
                    .append(" (").append(Html.esc(pista.duracion())).append(")</li>");
        }
        cuerpo.append("</ol>");
        return Html.pagina(album.titulo(), cuerpo.toString());
    }
}