/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repositoryy;

/**
 *
 * @author DAVID
 */

import entidades.Usuario;
import java.util.List;

// Interfaz que define las operaciones de persistencia para la entidad Usuario.
public interface IUsuarioRepository {
    
    // Método para el LOGIN (Consulta por nombre y contraseña)
    Usuario validarCredenciales(String username, String password);
    
    // Mantenimiento CRUD: INSERTAR (RF-01)
    int insertar(Usuario usuario) throws Exception;
    
    // Mantenimiento CRUD: ACTUALIZAR
    void actualizar(Usuario usuario) throws Exception;
    
    // Mantenimiento CRUD: ELIMINAR
    void eliminar(int idUsuario) throws Exception;
    
    // Mantenimiento CRUD: CONSULTAR (Por ID)
    Usuario consultarPorId(int idUsuario);
    
    // Mantenimiento CRUD: CONSULTAR (Todos)
    List<Usuario> consultarTodos();
}
