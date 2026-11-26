package es.educastur.adriancr37.chinookjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Paso5ActualizarGenero {

    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/chinook_autoincrement?sslMode=disable";
        String usuario = "root";
        String contrasena = "";

        String sql = "UPDATE Genre SET Name = ? WHERE Name = ?";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, "Synthwave retro");
            sentencia.setString(2, "Synthwave");
            int filas = sentencia.executeUpdate();
            System.out.println(filas + " fila(s) insertada(s)");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}