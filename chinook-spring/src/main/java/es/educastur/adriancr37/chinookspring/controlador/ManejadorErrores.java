package es.educastur.adriancr37.chinookspring.controlador;

import es.educastur.adriancr37.chinookspring.servicio.NoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;


/**
 * Traduce las excepciones que llegan a los controladores en páginas de error con su código HTTP.
 * Se aplica a todos los controladores de la aplicación.
 */
@ControllerAdvice
public class ManejadorErrores {

    /**
     * Responde con una página 404 cuando no se encuentra el recurso solicitado.
     *
     * @param ex excepción lanzada por el servicio
     * @return HTML de error 404
     */
    // El servicio no encontró lo que se pedía: 404 Not Found
    @ExceptionHandler(NoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public String noEncontrado(NoEncontradoException ex) {
        return Html.pagina("No encontrado", "<p>" + Html.esc(ex.getMessage()) + "</p>");
    }

    /**
     * Responde con una página 400 cuando un parámetro de la URL no tiene el tipo esperado.
     *
     * @param ex excepción de conversión de tipo de Spring MVC
     * @return HTML de error 400
     */
    // Un dato de la URL no tiene el tipo esperado (por ejemplo, /artistas/abc): 400 Bad Request
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ResponseBody
    public String datoIncorrecto(MethodArgumentTypeMismatchException ex) {
        return "<h1>Petición incorrecta</h1><p>El valor «" + Html.esc(String.valueOf(ex.getValue()))
                + "» no es válido para " + Html.esc(ex.getName()) + ".</p>";
    }
}
