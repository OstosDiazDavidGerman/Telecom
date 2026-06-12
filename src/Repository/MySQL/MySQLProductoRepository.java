/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository.MySQL;

import entidades.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import repositoryy.IProductoRepository;

public class MySQLProductoRepository implements IProductoRepository {
    
    // Método auxiliar para mapear el ResultSet a la Entidad Producto
    private Producto mapResultSetToProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getInt("idProducto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getDouble("precio"));
        p.setStock(rs.getInt("stock"));
        p.setActivo(rs.getBoolean("activo"));
        return p;
    }

    @Override
    public void insertar(Producto producto) throws Exception {
        Connection conn = null;
        String sql = "{CALL SP_PRODUCTO_INSERTAR(?, ?, ?, ?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            
            ps.executeUpdate();
            System.out.println("   [INSERTAR]: Producto '" + producto.getNombre() + "' insertado vía SP.");
            
        } catch (SQLException e) {
            throw new Exception("Error al insertar producto en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
    }

    @Override
    public List<Producto> consultarTodos() {
        List<Producto> productos = new ArrayList<>();
        Connection conn = null;
        ResultSet rs = null;
        String sql = "{CALL SP_PRODUCTO_CONSULTAR()}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            
            while (rs.next()) {
                productos.add(mapResultSetToProducto(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ERROR] Error al consultar productos: " + e.getMessage());
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
        return productos;
    }
    
    @Override
    public void actualizar(Producto producto) throws Exception {
        Connection conn = null;
        String sql = "{CALL SP_PRODUCTO_ACTUALIZAR(?, ?, ?, ?, ?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, producto.getIdProducto());
            ps.setString(2, producto.getNombre());
            ps.setString(3, producto.getDescripcion());
            ps.setDouble(4, producto.getPrecio());
            ps.setInt(5, producto.getStock());
            ps.executeUpdate();
            System.out.println("   [ACTUALIZAR]: Producto ID " + producto.getIdProducto() + " actualizado vía SP.");
        } catch (SQLException e) {
            throw new Exception("Error al actualizar producto en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
    }
    
    @Override
    public void eliminar(int idProducto) throws Exception {
        Connection conn = null;
        String sql = "{CALL SP_PRODUCTO_ELIMINAR(?)}"; 
        
        try {
            conn = ConexionMySQL.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idProducto);
            ps.executeUpdate();
            System.out.println("   [ELIMINAR]: Producto ID " + idProducto + " eliminado lógicamente vía SP.");
        } catch (SQLException e) {
            throw new Exception("Error al eliminar producto en DB.", e);
        } finally {
            ConexionMySQL.cerrarConexion(conn);
        }
    }
    
    // ConsultarPorId se omitió por brevedad.
    @Override
    public Producto consultarPorId(int idProducto) { return null; }
}