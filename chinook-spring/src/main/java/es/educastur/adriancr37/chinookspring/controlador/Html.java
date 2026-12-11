package es.educastur.adriancr37.chinookspring.controlador;

import org.springframework.web.util.HtmlUtils;

/**
 * Utilidades para escribir las páginas HTML de los controladores.
 * En la UT4 las sustituirán las plantillas de Thymeleaf.
 */
public final class Html {

    private Html() {
        // Solo métodos estáticos: no se crean objetos de esta clase
    }

    /**
     * Construye una página HTML completa con un título y un cuerpo.
     *
     * @param titulo texto del título (se escapa)
     * @param cuerpo HTML del cuerpo, ya construido
     * @return la página completa
     */
    public static String pagina(String titulo, String cuerpo) {
        return "<!DOCTYPE html>"
                + "<html lang=\"es\"><head><meta charset=\"UTF-8\">"
                + "<title>" + esc(titulo) + " · Chinook</title></head>"
                + "<body>"
                + "<p><a href=\"/\">Inicio</a> · <a href=\"/generos\">Géneros</a> · "
                + "<a href=\"/artistas/buscar\">Buscar artistas</a></p>"
                + "<h1>" + esc(titulo) + "</h1>"
                + cuerpo
                + "</body></html>";
    }

    /**
     * Escapa los caracteres especiales de HTML (&lt;, &gt;, &amp;, comillas).
     *
     * @param texto texto que viene de la base de datos o del usuario
     * @return el texto listo para incluirlo en la página
     */
    public static String esc(String texto) {
        if (texto == null) {
            return "";
        }
        // Con "UTF-8" solo cambia los caracteres peligrosos; las tildes y la ñ se quedan como están
        return HtmlUtils.htmlEscape(texto, "UTF-8");
    }
}