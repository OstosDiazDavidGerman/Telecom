/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repositoryy;

/**
 *
 * @author DAVID
 */
import entidades.Producto;
import java.util.List;

public interface IProductoRepository {
    void insertar(Producto producto) throws Exception;
    void actualizar(Producto producto) throws Exception;
    void eliminar(int idProducto) throws Exception;
    Producto consultarPorId(int idProducto);
    List<Producto> consultarTodos();
}
