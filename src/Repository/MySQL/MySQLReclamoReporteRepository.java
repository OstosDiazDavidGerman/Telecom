/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.ReclamoReporteDTO;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySQLReclamoReporteRepository {
    
    /**
     * Consulta el detalle consolidado de un reclamo por su ID.
     */
    public ReclamoReporteDTO consultarDetalle(int idReclamo) throws Exception {
        Connection conn = null;
        ReclamoReporteDTO reporte = null;
        String sql = "{CALL SP_REPORTE_RECLAMO_DETALLE(?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            CallableStatement cs = conn.prepareCall(sql);
            
            cs.setInt(1, idReclamo);
            
            try (ResultSet rs = cs.executeQuery()) {
                if (rs.next()) {
                    reporte = mapResultSetToDTO(rs);
                }
            }
            
        } catch (SQLException e) {
            throw new Exception("Error al consultar el reporte de reclamo ID " + idReclamo, e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return reporte;
    }

    // Método auxiliar para mapear el ResultSet al DTO
    private ReclamoReporteDTO mapResultSetToDTO(ResultSet rs) throws SQLException {
        ReclamoReporteDTO r = new ReclamoReporteDTO();
        // Mapeo de la tabla RECLAMO
        r.setIdReclamo(rs.getInt("idReclamo"));
        r.setFechaRegistro(rs.getTimestamp("fechaRegistro"));
        r.setTipoReclamo(rs.getString("tipoReclamo"));
        r.setDescripcionReclamo(rs.getString("descripcionReclamo"));
        r.setEstado(rs.getString("estado"));
        r.setCanalIngreso(rs.getString("canalIngreso"));
        
        // Mapeo de la tabla CLIENTE
        r.setNombreCliente(rs.getString("nombreCliente"));
        r.setApellidoCliente(rs.getString("apellidoCliente"));
        r.setDNI(rs.getString("DNI"));

        // Mapeo de la tabla AREA
        r.setNombreArea(rs.getString("nombreArea"));

        // Mapeo de la tabla RESOLUCION
        r.setFechaResolucion(rs.getTimestamp("fechaResolucion"));
        r.setDescripcionResolucion(rs.getString("descripcionResolucion"));
        
        return r;
    }
}
