package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Clase conexion
// Se crea la conexion a MySQL
public class Conexion_DB {

    // Url : direccion donde se encuentra la DB
    private static String Url = "jdbc:mysql://localhost:3306/prueba";
    // Nombre del usuario en la base de datos
    private static String User = "root";
    // Contrasena utilizada
    private static String Password = "admin";

    public Connection getConnection() {
        Connection conx = null;
        try {
            
            conx = (Connection) DriverManager.getConnection(Url, User, Password);
            System.out.println("Conexion Establecida");
        } catch (SQLException e) {
            System.out.println("Error en la Conexion" + e.getMessage());
        }
        return conx;
    }
}
