package es.educastur.adriancr37.chinookjdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Paso2ListarGenerosPool {

    public static void main(String[] args) {

        String sql = "SELECT GenreId, Name FROM Genre ORDER BY Name";

        try (Connection conexion = PoolConexiones.getConnection();
             Statement sentencia = conexion.createStatement()) {

            boolean hayResultado = sentencia.execute(sql);
            System.out.println("¿execute() devuelve un ResultSet? " + hayResultado);

            if (hayResultado) {
                ResultSet resultado = sentencia.getResultSet();
                while (resultado.next()) {
                    int id = resultado.getInt("GenreId");
                    String nombre = resultado.getString("Name");
                    System.out.println(id + " - " + nombre);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al conectar: " + e.getMessage());
        }
    }
}
