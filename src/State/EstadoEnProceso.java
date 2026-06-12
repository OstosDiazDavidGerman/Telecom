/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
public class EstadoEnProceso implements EstadoReclamo {
    @Override
    public void asignar(Reclamo reclamo) {
        System.out.println("[EN PROCESO]: Reasignando caso...");
    }
    @Override
    public void resolver(Reclamo reclamo) {
        System.out.println("[EN PROCESO]: La solución ha sido registrada (RF-08).");
        // Transición: En Proceso -> Resuelto
        reclamo.setEstado(new EstadoResuelto());
    }
    @Override
    public void cerrar(Reclamo reclamo) {
        System.err.println("[EN PROCESO]: No se puede cerrar un caso antes de resolverlo.");
    }
    @Override
    public String getNombreEstado() {
        return "EN PROCESO";
    }
}
