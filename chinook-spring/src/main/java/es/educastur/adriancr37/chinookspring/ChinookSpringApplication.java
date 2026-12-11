package es.educastur.adriancr37.chinookspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación Spring Boot Chinook.
 */
@SpringBootApplication
public class ChinookSpringApplication {

    /**
     * Arranca el contexto de Spring Boot.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(ChinookSpringApplication.class, args);
    }

}
