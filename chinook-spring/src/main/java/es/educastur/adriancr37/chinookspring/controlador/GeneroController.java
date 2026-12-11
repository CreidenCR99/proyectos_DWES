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

/**
 * Controlador web para listar y consultar géneros musicales.
 */
@Controller
@RequestMapping("/generos")
public class GeneroController {

    private final GeneroService generoService;

    /**
     * Crea el controlador con el servicio de géneros.
     *
     * @param generoService servicio de consulta de géneros
     */
    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    /**
     * Muestra el listado completo de géneros con el número de pistas de cada uno.
     *
     * @return página HTML con la lista de géneros
     */
    @GetMapping
    @ResponseBody
    public String listar() {
        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("<ul>");
        for (GeneroResumen genero : generoService.listar()) {
            cuerpo.append("<li>").append(Html.esc(genero.nombre()))
                    .append(" (").append(genero.numeroPistas()).append(" pistas)</li>");
        }
        cuerpo.append("</ul>");
        return Html.pagina("Géneros", cuerpo.toString());
    }

    /**
     * Muestra la ficha de un género con sus primeras 20 pistas por orden alfabético.
     *
     * @param id identificador del género
     * @return página HTML con el detalle del género
     */
    @GetMapping("/{id}")
    @ResponseBody
    public String ficha(@PathVariable Integer id) {
        GeneroDetalle genero = generoService.buscarPorId(id);
        StringBuilder cuerpo = new StringBuilder();
        cuerpo.append("<p>Primeras 20 pistas por orden alfabético:</p><ol>");
        for (PistaResumen pista : genero.pistas()) {
            cuerpo.append("<li>").append(Html.esc(pista.nombre()))
                    .append(" (").append(pista.duracion()).append(")");
            if (pista.albumId() != null) {
                cuerpo.append(" — <a href=\"/albumes/").append(pista.albumId()).append("\">")
                        .append(Html.esc(pista.album())).append("</a>");
            }
            cuerpo.append("</li>");
        }
        cuerpo.append("</ol>");
        return Html.pagina(genero.nombre(), cuerpo.toString());
    }
}