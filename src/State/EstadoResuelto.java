/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
public class EstadoResuelto implements EstadoReclamo {
    @Override
    public void asignar(Reclamo reclamo) {
        System.err.println("[RESUELTO]: El caso ya está resuelto. Reasignar implicaría reabrir.");
    }
    @Override
    public void resolver(Reclamo reclamo) {
        System.err.println("[RESUELTO]: El caso ya tiene una solución registrada.");
    }
    @Override
    public void cerrar(Reclamo reclamo) {
        System.out.println("[RESUELTO]: Confirmación recibida del cliente o tiempo expirado (Flujo paso a paso).");
        // Transición: Resuelto -> Cerrado
        reclamo.setEstado(new EstadoCerrado());
    }
    @Override
    public String getNombreEstado() {
        return "RESUELTO (Pendiente de Cierre)";
    }
}