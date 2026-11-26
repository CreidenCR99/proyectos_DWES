package es.educastur.adriancr37.chinookjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class Paso4InsertarGenero {

    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/chinook_autoincrement?sslMode=disable";
        String usuario = "root";
        String contrasena = "";

        String sql = "INSERT INTO Genre (Name) VALUES (?)";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "Synthwave");
            int filas = sentencia.executeUpdate();
            System.out.println(filas + " fila(s) insertada(s)");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}