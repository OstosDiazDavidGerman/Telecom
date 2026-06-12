/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

// Clase que ejecuta la clasificación

import repositoryy.*;
import State.EstadoEnProceso;
import State.Reclamo;
import Strategy.IClasificacionStrategy;

public class GestorClasificacion {
    
    public void clasificarYAsignar(Reclamo reclamo, IClasificacionStrategy estrategia, IReclamoRepository repository) throws Exception {
        String tipo = estrategia.clasificar(reclamo.getDescripcion());
        int idArea = (tipo.equals("TÉCNICA")) ? 1 : 2; // Simulación de ID de área
        int idUsuario = 101; // Simulación de ID de agente
        
        // 1. Persistir el tipo y la asignación (RF-04, RF-05)
        repository.actualizarAsignacion(reclamo.getIdReclamo(), idArea, idUsuario);
        
        // 2. Cambiar el estado del objeto (Patrón State)
        // Esto automáticamente persistirá el estado 'EN PROCESO' gracias al método setEstado anterior.
        reclamo.setEstado(new EstadoEnProceso()); 
    }
}
