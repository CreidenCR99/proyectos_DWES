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

@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    // Inyección por constructor: Spring pasa aquí el servicio (paso 4)
    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    // GET /artistas   Sin @ResponseBody: "redirect:" hace que el navegador pida otra ruta (302)
    @GetMapping
    public String inicio() {
        return "redirect:/artistas/buscar";
    }

    // GET /artistas/buscar?texto=...
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam(defaultValue = "") String texto) {
        StringBuilder html = new StringBuilder();
        html.append("<h1>Buscar artistas</h1>");
        html.append("<form action=\"/artistas/buscar\" method=\"get\">")
                .append("<input name=\"texto\" value=\"").append(Html.esc(texto)).append("\">")
                .append(" <button>Buscar</button></form>");
        if (!texto.isBlank()) {
            List<ArtistaResumen> artistas = artistaService.buscarPorNombre(texto);
            html.append("<p>Artistas que contienen «").append(Html.esc(texto)).append("»: ")
                    .append(artistas.size()).append("</p><ul>");
            for (ArtistaResumen artista : artistas) {
                html.append("<li><a href=\"/artistas/").append(artista.id()).append("\">")
                        .append(Html.esc(artista.nombre())).append("</a></li>");
            }
            html.append("</ul>");
        }
        return html.toString();
    }

    // GET /artistas/{id}   Versión provisional: el controlador habla directamente con los repositorios
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        ArtistaDetalle artista = artistaService.buscarPorId(id);
        StringBuilder html = new StringBuilder();
        html.append("<h1>").append(Html.esc(artista.nombre())).append("</h1>");
        if (artista.albumes().isEmpty()) {
            html.append("<p>Este artista no tiene álbumes en la tienda.</p>");
        } else {
            html.append("<p>").append(artista.albumes().size()).append(" álbumes:</p><ul>");
            for (AlbumResumen album : artista.albumes()) {
                html.append("<li><a href=\"/albumes/").append(album.id()).append("\">")
                        .append(Html.esc(album.titulo())).append("</a> (")
                        .append(album.numeroPistas()).append(" pistas)</li>");
            }
            html.append("</ul>");
        }
        return html.toString();
    }
}