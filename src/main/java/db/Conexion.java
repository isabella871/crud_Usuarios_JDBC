package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    /* Ruta de conexión y credenciales */
    private static final String URL = "jdbc:mysql://localhost:3306/CLARA";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /* Retornar la conexión para usarla */
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
