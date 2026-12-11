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

@Controller
@RequestMapping("/albumes")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    // GET /albumes/buscar?texto=...
    @GetMapping("/buscar")
    @ResponseBody
    public String buscar(@RequestParam(defaultValue = "") String texto) {
        StringBuilder html = new StringBuilder();
        html.append("<h1>Buscar álbumes</h1>");
        html.append("<form action=\"/albumes/buscar\" method=\"get\">")
                .append("<input name=\"texto\" value=\"").append(Html.esc(texto)).append("\">")
                .append(" <button>Buscar</button></form>");
        if (!texto.isBlank()) {
            List<AlbumResumen> albumes = albumService.buscarPorTitulo(texto);
            html.append("<p>Álbumes que contienen «").append(Html.esc(texto)).append("»: ")
                    .append(albumes.size()).append("</p><ul>");
            for (AlbumResumen album : albumes) {
                html.append("<li><a href=\"/albumes/").append(album.id()).append("\">")
                        .append(Html.esc(album.titulo())).append("</a> (")
                        .append(album.numeroPistas()).append(" pistas)</li>");
            }
            html.append("</ul>");
        }
        return html.toString();
    }

    // GET /albumes/{id}   Versión provisional, con los repositorios
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        AlbumDetalle album = albumService.buscarPorId(id);
        StringBuilder html = new StringBuilder();
        html.append("<h1>").append(Html.esc(album.titulo())).append("</h1>");
        html.append("<p>De ").append("<a href=\"/artistas/").append(album.artista().id()).append("\">")
                        .append(Html.esc(album.artista().nombre())).append("</a></p>");
        html.append("<ol>");
        for (PistaResumen pista : album.pistas()) {
            html.append("<li>").append(Html.esc(pista.nombre()))
                    .append(" (").append(Html.esc(pista.duracion())).append(")</li>");
        }
        html.append("</ol>");
        return html.toString();
    }
}