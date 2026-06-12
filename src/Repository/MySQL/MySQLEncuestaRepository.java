/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.EncuestaSatisfaccion;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

public class MySQLEncuestaRepository {
    
    /**
     * Registra la encuesta de satisfacción en la DB.
     * @param encuesta El objeto EncuestaSatisfaccion a registrar.
     * @return El ID generado para la nueva encuesta.
     * @throws Exception Si ocurre un error de SQL.
     */
    public int registrarEncuesta(EncuestaSatisfaccion encuesta) throws Exception {
        Connection conn = null;
        int nuevoId = -1;
        // {CALL SP_ENCUESTA_REGISTRAR(3 IN + 1 OUT) = 4 parámetros en total}
        String sql = "{CALL SP_ENCUESTA_REGISTRAR(?, ?, ?, ?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            CallableStatement cs = conn.prepareCall(sql);
            
            // 1. Parámetros de ENTRADA (IN)
            cs.setString(1, encuesta.getIdCliente());
            cs.setInt(2, encuesta.getPuntaje());
            cs.setString(3, encuesta.getComentarios());
            
            // 2. Parámetro de SALIDA (OUT) - El ID de la encuesta
            cs.registerOutParameter(4, Types.INTEGER); 
            
            cs.execute();
            
            // 3. Obtener el ID generado
            nuevoId = cs.getInt(4); 
            encuesta.setIdEncuesta(nuevoId); 
            
            System.out.println("   [DAO]: Encuesta ID " + nuevoId + " registrada con éxito.");
            
        } catch (SQLException e) {
            throw new Exception("Error al registrar encuesta en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return nuevoId;
    }
}