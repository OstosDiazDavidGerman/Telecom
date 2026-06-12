/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.ConexionMySQL;
import java.sql.Connection;
import java.sql.SQLException;

public class TestConexion {
    
    public static void main(String[] args) {
        Connection conn = null;
        try {
            System.out.println("Intentando establecer conexion...");
            
            // Llama a tu método estático de conexión
            conn = ConexionMySQL.obtenerConexion(); 
            
            if (conn != null) {
                System.out.println("✅ EXITO: Conexion establecida correctamente.");
                System.out.println("   Base de Datos: " + conn.getMetaData().getDatabaseProductName());
                System.out.println("   URL: " + conn.getMetaData().getURL());
            } else {
                System.err.println("❌ ERROR: La conexión es nula. Revise credenciales y driver.");
            }
            
        } catch (SQLException e) {
            System.err.println("❌ ERROR: No se pudo conectar a la base de datos.");
            e.printStackTrace();
        } finally {
            // Asegurarse de cerrar la conexión
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("Conexion cerrada.");
                } catch (SQLException e) {
                    System.err.println("Error al cerrar la conexion.");
                }
            }
        }
    }
}