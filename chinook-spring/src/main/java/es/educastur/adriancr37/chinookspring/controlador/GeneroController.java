package es.educastur.adriancr37.chinookspring.controlador;

import es.educastur.adriancr37.chinookspring.dto.PistaResumen;
import es.educastur.adriancr37.chinookspring.dto.GeneroDetalle;
import es.educastur.adriancr37.chinookspring.dto.GeneroResumen;
import es.educastur.adriancr37.chinookspring.servicio.GeneroService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/generos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    // GET /generos
    @GetMapping
    @ResponseBody
    public String listar() {
        StringBuilder html = new StringBuilder();
        html.append("<h1>Géneros</h1><ul>");
        for (GeneroResumen genero : generoService.listar()) {
            html.append("<li>").append(Html.esc(genero.nombre()))
                    .append(" (").append(genero.numeroPistas()).append(" pistas)</li>");
        }
        html.append("</ul>");
        return html.toString();
    }

    // GET /generos/{id}
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        GeneroDetalle genero = generoService.buscarPorId(id);
        StringBuilder html = new StringBuilder();
        html.append("<h1>").append(Html.esc(genero.nombre())).append("</h1>");
        html.append("<p>Primeras 20 pistas por orden alfabético:</p><ol>");
        for (PistaResumen pista : genero.pistas()) {
            html.append("<li>").append(Html.esc(pista.nombre()))
                    .append(" (").append(pista.duracion()).append(")");
            if (pista.albumId() != null) {
                html.append(" — <a href=\"/albumes/").append(pista.albumId()).append("\">")
                        .append(Html.esc(pista.album())).append("</a>");
            }
            html.append("</li>");
        }
        html.append("</ol>");
        return html.toString();
    }
}