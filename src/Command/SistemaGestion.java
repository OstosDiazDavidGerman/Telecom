/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;

/**
 *
 * @author DAVID
 */
// Receiver (Receptor): La clase que realiza la acción cuando se le solicita
public class SistemaGestion {
    private String idReclamo;

    public SistemaGestion(String idReclamo) {
        this.idReclamo = idReclamo;
    }

    // Acción concreta 1: Asignar un reclamo (RF-05)
    public void asignar() {
        System.out.println("   [RECEIVER]: Reclamo " + idReclamo + " asignado al área Técnica/Facturación.");
    }

    // Acción concreta 2: Resolver un reclamo (RF-08)
    public void resolver(String detalle) {
        System.out.println("   [RECEIVER]: Reclamo " + idReclamo + " resuelto con el detalle: '" + detalle + "'.");
    }
}
