/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;


import entidades.Usuario;
import java.util.logging.Logger; // <<<-- ¡DEBES AGREGAR ESTA LÍNEA!
import java.util.logging.Level;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import repositoryy.IUsuarioRepository;

// Implementación concreta del Patrón Repository para Usuario
// Es la única clase que usa JDBC y llama a los SPs.
public class MySQLUsuarioRepository implements IUsuarioRepository {
    
    private static final Logger LOGGER = Logger.getLogger(MySQLUsuarioRepository.class.getName());

    // Método auxiliar para mapear el ResultSet a la Entidad Usuario
  private Usuario mapResultSetToUsuario(ResultSet rs) throws SQLException {
    Usuario u = new Usuario();
    u.setIdUsuario(rs.getInt("idUsuario"));
    u.setNombreUsuario(rs.getString("nombreUsuario"));
    u.setContraseña(rs.getString("contraseña"));
    u.setRol(rs.getString("rol"));
    u.setActivo(rs.getBoolean("activo")); // <<== ESTE MAPEO ES CRÍTICO
    return u;
}

    // ==========================================================
    // 1. FUNCIONALIDAD ORIGINAL DE LOGIN (Autenticación)
    // ==========================================================
    
    // Este método verifica credenciales. Asumimos que usa una consulta para el hash.
    @Override
    public Usuario validarCredenciales(String username, String password) {
    // ESTE MÉTODO FUE EL QUE EL COMPILADOR NO ENCONTRÓ
    
    // Lógica para buscar el usuario y verificar el hash del password
    // ... Tu lógica de Login (que originalmente pusimos como placeholder)
    
    System.out.println("[REPOSITORY]: Verificando credenciales para: " + username);
    
    // DEBES retornar un objeto Usuario o null.
    return null; // O el resultado real de la consulta de Login
}

    // ==========================================================
    // 2. MANTENIMIENTO (CRUD) - Requerido para la evidencia
    // ==========================================================
    
    // --- INSERTAR (SP_USUARIO_INSERTAR) ---
    @Override
   public int insertar(Usuario usuario) throws Exception {
    Connection conn = null;
    int nuevoId = -1; // Valor predeterminado para garantizar el retorno
    // La sentencia SQL debe incluir 4 IN (?) y 1 OUT (?)
    String sql = "{CALL SP_USUARIO_INSERTAR(?, ?, ?, ?)}"; 
    
    try {
        conn = ConexionMySQL.obtenerConexion();
        // Usar CallableStatement para Stored Procedures con parámetros OUT
        CallableStatement cs = conn.prepareCall(sql); 
        
        // 1. Parámetros de ENTRADA (IN)
        cs.setString(1, usuario.getNombreUsuario());
        cs.setString(2, usuario.getContraseña()); // O getPasswordHash() si lo renombraste
        cs.setString(3, usuario.getRol());
        
        // 2. Parámetro de SALIDA (OUT) - El ID del nuevo usuario
        cs.registerOutParameter(4, Types.INTEGER); 
        
        cs.execute();
        
        // 3. Obtener el ID generado
        nuevoId = cs.getInt(4); 
        usuario.setIdUsuario(nuevoId); 
        
        System.out.println("[DAO]: Usuario ID " + nuevoId + " insertado con éxito via SP.");
        
    } catch (SQLException e) {
        throw new Exception("Error al insertar usuario en DB.", e);
    } finally {
        ConexionMySQL.cerrarConexion(conn);
    }
    // Garantiza que un valor se devuelve en todas las rutas de código
    return nuevoId; 
}

    // --- CONSULTAR TODOS (SP_USUARIO_CONSULTAR) ---
    @Override
    public List<Usuario> consultarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        Connection conn = null;
        ResultSet rs = null;
        String sql = "{CALL SP_USUARIO_CONSULTAR()}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                usuarios.add(mapResultSetToUsuario(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] Error al consultar usuarios: " + e.getMessage());
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return usuarios;
    }

    // --- ACTUALIZAR (SP_USUARIO_ACTUALIZAR) ---
    @Override
   public void actualizar(Usuario usuario) throws Exception {
    Connection conn = null;
    String sql = "{CALL SP_USUARIO_ACTUALIZAR(?, ?, ?, ?, ?)}"; // <<== 5 PARÁMETROS
    
    try {
        conn = ConexionMySQL.obtenerConexion();
        CallableStatement cs = conn.prepareCall(sql);
        
        cs.setInt(1, usuario.getIdUsuario());
        cs.setString(2, usuario.getNombreUsuario());
        cs.setString(3, usuario.getContraseña());
        cs.setString(4, usuario.getRol());
        cs.setBoolean(5, usuario.isActivo()); // <<== ENVIAR ACTIVO
        
        cs.executeUpdate();
        
    } catch (SQLException e) {
        throw new Exception("Error al actualizar usuario en DB.", e);
    } finally {
        ConexionMySQL.cerrarConexion(conn);
    }
   }
    
    // --- ELIMINAR (SP_USUARIO_ELIMINAR - Baja Lógica) ---
    @Override
    public void eliminar(int idUsuario) throws Exception {
        Connection conn = null;
        String sql = "{CALL SP_USUARIO_ELIMINAR(?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ps.executeUpdate();
            System.out.println("   [ELIMINAR]: Usuario ID " + idUsuario + " eliminado lógicamente vía SP.");
        } catch (SQLException e) {
            throw new Exception("Error al eliminar usuario en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
    }
    
    // NOTA: Se omite la implementación de consultarPorId por brevedad.
    @Override
    public Usuario consultarPorId(int idUsuario) { return null; }
}