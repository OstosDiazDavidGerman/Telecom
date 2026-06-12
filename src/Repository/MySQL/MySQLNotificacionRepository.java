/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.Notificacion;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class MySQLNotificacionRepository {
    
    /**
     * Registra una notificación en la DB.
     * @param notificacion El objeto Notificacion a registrar.
     * @return El ID generado para la nueva notificación.
     * @throws Exception Si ocurre un error de SQL.
     */
    public int registrarNotificacion(Notificacion notificacion) throws Exception {
        Connection conn = null;
        int nuevoId = -1;
        // {CALL SP_NOTIFICACION_REGISTRAR(3 IN + 1 OUT) = 4 parámetros en total}
        String sql = "{CALL SP_NOTIFICACION_REGISTRAR(?, ?, ?, ?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            CallableStatement cs = conn.prepareCall(sql);
            
            // 1. Parámetros de ENTRADA (IN)
            cs.setInt(1, notificacion.getIdReclamo());
            cs.setString(2, notificacion.getMedio());
            cs.setString(3, notificacion.getContenido());
            
            // 2. Parámetro de SALIDA (OUT) - El ID de la notificación
            cs.registerOutParameter(4, Types.INTEGER); 
            
            cs.execute();
            
            // 3. Obtener el ID generado
            nuevoId = cs.getInt(4); 
            notificacion.setIdNotificacion(nuevoId); 
            
            System.out.println("   [DAO]: Notificación ID " + nuevoId + " registrada con éxito.");
            
        } catch (SQLException e) {
            throw new Exception("Error al registrar notificación en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return nuevoId;
    }
}
