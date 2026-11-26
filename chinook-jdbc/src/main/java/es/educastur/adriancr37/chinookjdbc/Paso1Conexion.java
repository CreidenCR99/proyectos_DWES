package es.educastur.adriancr37.chinookjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Paso1Conexion {

    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/chinook_autoincrement?sslMode=disable";
        String usuario = "root";
        String contrasena = "";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena)) {
            System.out.println("Conectado correctamente a: " + conexion.getCatalog());
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
    }
}
