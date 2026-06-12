/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repositoryy;

/**
 *
 * @author DAVID
 */

import entidades.Reclamo;
import java.util.List;

// Contrato para las operaciones de persistencia del Reclamo.
public interface IReclamoRepository {

    // Método principal para el registro inicial (RF-03)
    void registrar(Reclamo reclamo) throws Exception;

    // Método para actualizar el estado (necesario para el Patrón State, RF-06)
    void actualizarEstado(String idReclamo, String nuevoEstado) throws Exception;
    
    // Método para actualizar la asignación (necesario para el Patrón Command/Strategy, RF-05)
    void actualizarAsignacion(String idReclamo, int idArea, int idUsuario) throws Exception;

    // Consultar (RF-02)
    Reclamo consultarPorId(String idReclamo);
    
    // Listar todos los reclamos
    List<Reclamo> consultarTodos();
}
