package es.educastur.adriancr37.chinookjdbc.conexion;

import es.educastur.adriancr37.chinookjdbc.PoolConexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {

    private ConexionBD() {
    }

    public static Connection getConnection() throws SQLException {
        return PoolConexiones.getConnection();
    }
}