/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Esta clase es la única que conoce los detalles de la base de datos (URL, Usuario, Contraseña).
public class ConexionMySQL {
    // Detalles de la conexión
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/telecom_crm";
    private static final String USUARIO = "root"; // Reemplazar con tus credenciales
    private static final String CONTRASENA = "4066Aly@"; // Reemplazar con tu contraseña

    /**
     * Establece y retorna una nueva conexión a la base de datos.
     * @return Objeto Connection.
     */
    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // 1. Cargar el driver JDBC
            Class.forName(DRIVER);
            
            // 2. Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            // System.out.println("Conexión exitosa a la base de datos."); // Línea de prueba
            
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver JDBC no encontrado. Asegúrate de incluir el MySQL Connector/J.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos. Verifica la URL, usuario y contraseña.");
            e.printStackTrace();
        }
        return conexion;
    }
 
    /**
     * Cierra el objeto Connection para liberar recursos.
     * @param conexion La conexión a cerrar.
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión.");
                e.printStackTrace();
            }
        }
    }
}