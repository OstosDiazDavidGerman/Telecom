/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.Resolucion;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class MySQLResolucionRepository {
    
    /**
     * Registra la resolución y actualiza el estado del reclamo en DB.
     * @param resolucion El objeto Resolucion a registrar.
     * @return El ID generado para la nueva resolución.
     * @throws Exception Si ocurre un error de SQL.
     */
    public int registrarResolucion(Resolucion resolucion) throws Exception {
        Connection conn = null;
        int nuevoId = -1;
        // {CALL SP_RESOLUCION_REGISTRAR(3 IN + 1 OUT) = 4 parámetros en total}
       String sql = "{CALL SP_RESOLUCION_REGISTRAR(?, ?, ?)}"; // ¡Cambiado a 3 '?' !
    
    try {
        conn = ConexionMySQL.obtenerConexion();
        CallableStatement cs = conn.prepareCall(sql);
        
        // 1. Parámetros de ENTRADA (IN) - Ahora solo 2
        cs.setInt(1, resolucion.getIdReclamo());
        cs.setString(2, resolucion.getDescripcionResolucion());
        
        // 2. Parámetro de SALIDA (OUT) - El ID de resolución
        cs.registerOutParameter(3, Types.INTEGER); // ¡Cambiado a índice 3!
        
        cs.execute();
        
        // 3. Obtener el ID generado
        nuevoId = cs.getInt(3); // ¡Cambiado a índice 3!
        // ...
        
    } catch (SQLException e){
            throw new Exception("Error al registrar resolución en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return nuevoId;
    }
}