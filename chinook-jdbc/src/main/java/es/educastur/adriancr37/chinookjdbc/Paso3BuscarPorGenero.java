package es.educastur.adriancr37.chinookjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class Paso3BuscarPorGenero {

    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/chinook_autoincrement?sslMode=disable";
        String usuario = "root";
        String contrasena = "";
        int generoId = 1; // Rock, en el Chinook estándar

        String sql = "SELECT Name FROM Track WHERE GenreId = ? ORDER BY Name LIMIT 15";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, generoId);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    System.out.println(resultado.getString("Name"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
