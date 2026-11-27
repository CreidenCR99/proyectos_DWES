package es.educastur.adriancr37.chinookjdbc.app;

import es.educastur.adriancr37.chinookjdbc.dao.AlbumDAO;
import es.educastur.adriancr37.chinookjdbc.dao.AlbumDAOJdbc;
import es.educastur.adriancr37.chinookjdbc.dao.ArtistaDAO;
import es.educastur.adriancr37.chinookjdbc.dao.ArtistaDAOJdbc;
import es.educastur.adriancr37.chinookjdbc.dao.GeneroDAO;
import es.educastur.adriancr37.chinookjdbc.dao.GeneroDAOJdbc;
import es.educastur.adriancr37.chinookjdbc.dao.PistaDAO;
import es.educastur.adriancr37.chinookjdbc.dao.PistaDAOJdbc;
import es.educastur.adriancr37.chinookjdbc.modelo.Album;
import es.educastur.adriancr37.chinookjdbc.modelo.Artista;
import es.educastur.adriancr37.chinookjdbc.modelo.Genero;
import es.educastur.adriancr37.chinookjdbc.modelo.Pista;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final GeneroDAO generoDAO = new GeneroDAOJdbc();
    private static final ArtistaDAO artistaDAO = new ArtistaDAOJdbc();
    private static final AlbumDAO albumDAO = new AlbumDAOJdbc();
    private static final PistaDAO pistaDAO = new PistaDAOJdbc();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            try {
                switch (opcion) {
                    case 1 -> listarGeneros();
                    case 2 -> contarPistasPorGenero();
                    case 3 -> buscarArtistas();
                    case 4 -> artistasMasVendidos();
                    case 5 -> albumesDeArtista();
                    case 6 -> pistasDeGenero();
                    case 7 -> pistasDeAlbum();
                    case 8 -> insertarAlbum();
                    case 9 -> cambiarTituloAlbum();
                    case 10 -> borrarAlbum();
                    case 0 -> System.out.println("Hasta pronto.");
                    default -> System.out.println("Esa opción no existe.");
                }
            } catch (SQLException e) {
                System.err.println("No se ha podido completar la operación: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("========= CHINOOK =========");
        System.out.println(" 1. Listar géneros");
        System.out.println(" 2. Géneros con su número de pistas");
        System.out.println(" 3. Buscar artistas");
        System.out.println(" 4. Artistas más vendidos");
        System.out.println(" 5. Álbumes de un artista");
        System.out.println(" 6. Pistas de un género");
        System.out.println(" 7. Pistas de un álbum");
        System.out.println(" 8. Añadir un álbum");
        System.out.println(" 9. Cambiar el título de un álbum");
        System.out.println("10. Borrar un álbum");
        System.out.println(" 0. Salir");
        System.out.println("===========================");
    }

    private static void listarGeneros() throws SQLException {
        for (Genero genero : generoDAO.findAll()) {
            System.out.println(genero);
        }
    }

    private static void buscarArtistas() throws SQLException {
        String texto = leerTexto("Texto a buscar: ");
        List<Artista> artistas = artistaDAO.buscarPorNombre(texto);
        if (artistas.isEmpty()) {
            System.out.println("Ningún artista contiene \"" + texto + "\".");
        }
        for (Artista artista : artistas) {
            System.out.println(artista);
        }
    }

    private static void insertarAlbum() throws SQLException {
        String titulo = leerTexto("Título del álbum: ");
        int artistaId = leerEntero("Id del artista: ");
        Album album = new Album(null, titulo, new Artista(artistaId, null));
        if (albumDAO.insert(album)) {
            System.out.println("Álbum guardado con el id " + album.getId() + ".");
        }
    }

    private static void contarPistasPorGenero() throws SQLException {
        Map<String, Integer> recuento = generoDAO.contarPistas();
        for (Map.Entry<String, Integer> fila : recuento.entrySet()) {
            System.out.println(fila.getKey() + ": " + fila.getValue());
        }
    }

    private static void artistasMasVendidos() throws SQLException {
        int cantidad = leerEntero("Introduce la cantidad de artistas: ");
        Map<String, Integer> ventas = artistaDAO.masVendidos(cantidad);
        for (Map.Entry<String, Integer> fila : ventas.entrySet()) {
            System.out.println(fila.getKey() + ": " + fila.getValue() + " unidades");
        }
    }

    private static void albumesDeArtista() throws SQLException {
        int id = leerEntero("Introduce el id del artista: ");
        List<Album> albumes = albumDAO.findByArtista(id);
        if (albumes.isEmpty()) {
            System.out.println("No se han encontrado álbumes para ese artista");
        }
        for (Album album : albumes) {
            System.out.println(album);
        }
    }

    private static void pistasDeGenero() throws SQLException {
        int generoId = leerEntero("Id del género: ");
        List<Pista> pistas = pistaDAO.findByGenero(generoId);
        if (pistas.isEmpty()) {
            System.out.println("No hay pistas para ese género.");
            return;
        }
        System.out.println("Total: " + pistas.size() + " pistas. Primeras 20:");
        for (Pista pista : pistas.subList(0, Math.min(20, pistas.size()))) {
            System.out.println(pista);
        }
    }

    private static void pistasDeAlbum() throws SQLException {
        int albumId = leerEntero("Id del álbum: ");
        List<Pista> pistas = pistaDAO.findByAlbum(albumId);
        if (pistas.isEmpty()) {
            System.out.println("No hay pistas para ese álbum.");
        }
        for (Pista pista : pistas) {
            System.out.println(pista);
        }
    }

    private static void cambiarTituloAlbum() throws SQLException {
        int albumId = leerEntero("Id del álbum: ");
        int artistaId = leerEntero("Id del artista: ");
        String nuevoTitulo = leerTexto("Nuevo título: ");
        Album album = new Album(albumId, nuevoTitulo, new Artista(artistaId, null));
        if (albumDAO.update(album)) {
            System.out.println("Álbum actualizado correctamente.");
        } else {
            System.out.println("No existe ningún álbum con el id " + albumId + ".");
        }
    }

    private static void borrarAlbum() throws SQLException {
        int albumId = leerEntero("Id del álbum que quieres borrar: ");
        if (albumDAO.delete(albumId)) {
            System.out.println("Álbum borrado correctamente.");
        } else {
            System.out.println("No existe ningún álbum con el id " + albumId + ".");
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero.");
            }
        }
    }
}