package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private static Connection connection;

    public static Connection getConnection () throws SQLException {
        if (connection == null || connection.isClosed()) {
            createConnection();
        }

        return connection;
    }

    /*
    GENERACIÓN DE PATRON SINGLETON PARA SOLO TENER UNA CONEXIÓN ACTIVA
     */

    public static void createConnection () {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        try {
            connection = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
    }
}
