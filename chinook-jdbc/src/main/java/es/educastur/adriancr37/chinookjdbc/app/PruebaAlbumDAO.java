package es.educastur.adriancr37.chinookjdbc.app;

import es.educastur.adriancr37.chinookjdbc.dao.AlbumDAO;
import es.educastur.adriancr37.chinookjdbc.dao.AlbumDAOJdbc;
import es.educastur.adriancr37.chinookjdbc.modelo.Album;
import es.educastur.adriancr37.chinookjdbc.modelo.Artista;

import java.sql.SQLException;
import java.util.Scanner;

public class PruebaAlbumDAO {

    public static void main(String[] args) {
        AlbumDAO albumDAO = new AlbumDAOJdbc();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== C4 · Álbumes de AC/DC (artista 1) ===");
            for (Album album : albumDAO.findByArtista(1)) {
                System.out.println(album);
            }

            System.out.println();
            System.out.println("=== I1 · Insertar un álbum de Iron Maidenn (artista 90) ===");
            Artista ironMaiden = new Artista(90, "Iron Maiden");
            Album nuevo = new Album(null, "Directo en La Laobral", ironMaiden);
            boolean insertado = albumDAO.insert(nuevo);
            System.out.println("¿Insertado? " + insertado + " · id generado: " + nuevo.getId());
            pausa(sc, "Refresca Album en el panel Database y busca el id " + nuevo.getId());

            System.out.println("=== U1 · Cambiar el título ===");
            nuevo.setTitulo("Directo en La Laboral (Remaster)");
            boolean actualizado = albumDAO.update(nuevo);
            System.out.println("¿Actualizado? " + actualizado);
            pausa(sc, "Refresca Album: el título ha cambiado");

            System.out.println("=== D1 · Borrar el álbum ===");
            boolean borrado = albumDAO.delete(nuevo.getId());
            System.out.println("¿Borrado? " + borrado);
            System.out.println("Refresca Album: el álbum " + nuevo.getId() + " ya no está.");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void pausa(Scanner sc, String mensaje) {
        System.out.println(mensaje + ". Pulsa Intro para continuar...");
        sc.nextLine();
    }
}
