/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
public class EstadoAbierto implements EstadoReclamo {
    @Override
    public void asignar(Reclamo reclamo) {
        System.out.println("[ABIERTO]: Asignando caso al área correspondiente (RF-05)...");
        // Transición: Abierto -> En Proceso
        reclamo.setEstado(new EstadoEnProceso()); 
    }
    @Override
    public void resolver(Reclamo reclamo) {
        System.err.println("[ABIERTO]: No se puede resolver un caso que no ha sido asignado.");
    }
    @Override
    public void cerrar(Reclamo reclamo) {
        System.err.println("[ABIERTO]: No se puede cerrar un caso sin resolución.");
    }
    @Override
    public String getNombreEstado() {
        return "ABIERTO";
    }
}
