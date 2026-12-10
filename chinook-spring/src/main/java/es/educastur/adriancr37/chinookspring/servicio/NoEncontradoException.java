package es.educastur.adriancr37.chinookspring.servicio;
/**
 * Se lanza cuando se pide un recurso (un artista, un álbum, un género…) que no existe.
 * Es una RuntimeException: no obliga a escribir try/catch en cada llamada.
 */
public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}