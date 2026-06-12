/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.Cliente;

import java.sql.Connection;
import repositoryy.IClienteRepository;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement; 
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MySQLClienteRepository implements repositoryy.IClienteRepository {
    
    // Asumo que tienes una clase ConexionMySQL y la interfaz IClienteRepository
    
    private Cliente mapResultSetToCliente(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setIdCliente(rs.getString("idCliente"));
        c.setNombres(rs.getString("nombres"));
        c.setApellidos(rs.getString("apellidos"));
        c.setEmail(rs.getString("email"));
        return c;
    }

    // --- INSERTAR (3 parámetros) ---
    @Override
    public void insertar(Cliente cliente) throws Exception {
    Connection conn = null;
    // 4 parámetros: idCliente, nombres, apellidos, email
    String sql = "{CALL SP_CLIENTE_INSERTAR(?, ?, ?, ?)}"; 
    
    try {
        conn = ConexionMySQL.obtenerConexion();
        // 1. GENERAR ID ÚNICO (Ya que la BD no lo hace automáticamente)
        String nuevoId = UUID.randomUUID().toString().substring(0, 20); // Usar los primeros 20 caracteres del UUID
        cliente.setIdCliente(nuevoId); // Actualizamos el objeto con el nuevo ID

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, cliente.getIdCliente());  // 1. ID generado (String)
        ps.setString(2, cliente.getNombres());    // 2. Nombres
        ps.setString(3, cliente.getApellidos());  // 3. Apellidos
        ps.setString(4, cliente.getEmail());      // 4. Email
        
        ps.executeUpdate();
        
        System.out.println("   [INSERTAR]: Cliente '" + cliente.getNombres() + "' insertado vía SP. ID asignado: " + nuevoId);
    } catch (SQLException e) {
        throw new Exception("Error al insertar cliente.", e);
    } finally {
        ConexionMySQL.cerrarConexion(conn);
    }
}

    // --- CONSULTAR TODOS ---
    @Override
    public List<Cliente> consultarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        // ... (el código de consultarTodos con {CALL SP_CLIENTE_CONSULTAR()})
        Connection conn = null;
        ResultSet rs = null;
        String sql = "{CALL SP_CLIENTE_CONSULTAR()}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                clientes.add(mapResultSetToCliente(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] Error al consultar clientes: " + e.getMessage());
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return clientes;
    }
    
    // --- ACTUALIZAR (4 parámetros) ---
    @Override
    public void actualizar(Cliente cliente) throws Exception {
    Connection conn = null;
    String sql = "{CALL SP_CLIENTE_ACTUALIZAR(?, ?, ?, ?)}"; // 4 parámetros
    
    try {
        conn = ConexionMySQL.obtenerConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        
        // CORRECCIÓN: Usar setString porque idCliente es String
        ps.setString(1, cliente.getIdCliente());       // 1. ID (String)
        
        ps.setString(2, cliente.getNombres());      // 2. Nombres
        ps.setString(3, cliente.getApellidos());    // 3. Apellidos
        ps.setString(4, cliente.getEmail());        // 4. Email
        
        ps.executeUpdate();
        System.out.println("   [ACTUALIZAR]: Cliente ID " + cliente.getIdCliente() + " actualizado vía SP.");
    } catch (SQLException e) {
        throw new Exception("Error al actualizar cliente en DB.", e);
    } finally {
        ConexionMySQL.cerrarConexion(conn);
    }
}
    
    // --- ELIMINAR (1 parámetro - DELETE físico) ---
    @Override
    public void eliminar(int idCliente) throws Exception {
        Connection conn = null;
        String sql = "{CALL SP_CLIENTE_ELIMINAR(?)}"; // 1 parámetro
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idCliente);
            ps.executeUpdate();
            System.out.println("   [ELIMINAR]: Cliente ID " + idCliente + " eliminado FÍSICAMENTE vía SP.");
        } catch (SQLException e) {
            throw new Exception("Error al eliminar cliente en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
    }
    
    @Override
    public Cliente consultarPorId(int idCliente) {
        Connection conn = null;
        ResultSet rs = null;
        Cliente cliente = null;
        // NOTA: Como no creamos un SP para esto, usamos SQL directo.
        String sql = "SELECT idCliente, nombres, apellidos, email FROM CLIENTE WHERE idCliente = ?"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idCliente);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                cliente = mapResultSetToCliente(rs);
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] Error al consultar cliente por ID: " + e.getMessage());
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return cliente;
    }
}
