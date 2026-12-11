package es.educastur.adriancr37.chinookspring.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Controlador de la portada de la tienda Chinook.
 */
@Controller
public class InicioController {

    // Atributo del controlador: hay UN solo objeto InicioController para toda la aplicación,
    // así que este contador lo comparten todas las personas que visitan la portada.
    private final AtomicInteger visitas = new AtomicInteger(0);

    /**
     * Muestra la portada con enlaces principales y el contador de visitas.
     *
     * @return HTML de la portada
     */
    @GetMapping({"/", "/inicio"})
    @ResponseBody
    public String portada() {
        int total = visitas.incrementAndGet();
        String titulo = "Inicio";
        String cuerpo = "<p>Bienvenida a la tienda de música Chinook.</p>"
                + "<ul>"
                + "<li><a href=\"/generos\">Ver los géneros</a></li>"
                + "<li><a href=\"/artistas/buscar?texto=metal\">Artistas que contienen «metal»</a></li>"
                + "<li><a href=\"/artistas/1\">Ficha de AC/DC</a></li>"
                + "</ul>"
                + "<p><small>Visitas a la portada desde que arrancó el servidor: " + total + "</small></p>";
        return Html.pagina(titulo, cuerpo);
    }
}
