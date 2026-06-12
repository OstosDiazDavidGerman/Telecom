/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.Reclamo;


import java.sql.Connection;

import java.sql.CallableStatement;
import java.sql.SQLException;
import java.sql.Types;

// Implementación concreta que llama a los SPs de MySQL.
public class MySQLReclamoRepository { // Podrías implementar una IReclamoRepository aquí
    
    /**
     * Registra el reclamo en la base de datos y recupera el ID generado.
     * @param reclamo El objeto Reclamo a registrar.
     * @return El ID generado para el nuevo reclamo.
     * @throws Exception Si ocurre un error de SQL.
     */
    public int registrarReclamo(Reclamo reclamo) throws Exception {
        Connection conn = null;
        int nuevoId = -1;
        // {CALL SP_RECLAMO_REGISTRAR(6 IN + 1 OUT) = 7 parámetros en total}
        String sql = "{CALL SP_RECLAMO_REGISTRAR(?, ?, ?, ?, ?, ?, ?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            CallableStatement cs = conn.prepareCall(sql);
            
            // 1. Parámetros de ENTRADA (IN)
            cs.setString(1, reclamo.getIdCliente());
            cs.setInt(2, reclamo.getIdAreaAsignada());
            cs.setInt(3, reclamo.getIdUsuarioAsignado());
            cs.setString(4, reclamo.getTipo());
            cs.setString(5, reclamo.getDescripcion());
            cs.setString(6, reclamo.getCanalIngreso());
            
            // 2. Parámetro de SALIDA (OUT) - El ID que regresa la BD
            cs.registerOutParameter(7, Types.INTEGER); 
            
            cs.execute();
            
            // 3. Obtener el ID generado del parámetro OUT
            nuevoId = cs.getInt(7); 
            reclamo.setIdReclamo(nuevoId); // Actualiza el objeto reclamo con el ID
            
            System.out.println("   [DAO]: Reclamo ID " + nuevoId + " registrado con éxito.");
            
        } catch (SQLException e) {
            throw new Exception("Error al registrar reclamo en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return nuevoId;
    }
}