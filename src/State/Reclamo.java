/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
// Contexto: La clase Reclamo, cuyo comportamiento cambia según su estado interno.
public class Reclamo {
    private String idReclamo;
    private EstadoReclamo estadoActual;

    public Reclamo(String idReclamo) {
        this.idReclamo = idReclamo;
        // Estado inicial al registrar un reclamo
        this.estadoActual = new EstadoAbierto(); 
        System.out.println("Reclamo " + idReclamo + " creado en estado: " + estadoActual.getNombreEstado());
    }

    // Método para cambiar el estado (usado solo por los estados concretos)
    public void setEstado(EstadoReclamo nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println("-> [Transición]: Reclamo " + idReclamo + " ha cambiado a: " + nuevoEstado.getNombreEstado());
    }

    // Métodos de acción del contexto (delegación al estado)
    public void solicitarAsignacion() {
        estadoActual.asignar(this);
    }

    public void solicitarResolucion() {
        estadoActual.resolver(this);
    }

    public void solicitarCierre() {
        estadoActual.cerrar(this);
    }

    public String getEstadoActual() {
        return estadoActual.getNombreEstado();
    }

    String getIdReclamo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getDescripcion() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}