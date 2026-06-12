/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repositoryy;



import entidades.Cliente;
import java.util.List;

public interface IClienteRepository {
    void insertar(Cliente cliente) throws Exception;
    void actualizar(Cliente cliente) throws Exception;
    void eliminar(int idCliente) throws Exception;
    Cliente consultarPorId(int idCliente);
    List<Cliente> consultarTodos();
}
