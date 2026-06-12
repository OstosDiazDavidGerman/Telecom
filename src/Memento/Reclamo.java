/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

/**
 *
 * @author DAVID
 */
// Originator: La clase Reclamo, que puede crear y restaurar sus propios Mementos.
public class Reclamo {
    private String idReclamo;
    private String estado;
    private String detalles; // Detalles de la última acción

    public Reclamo(String idReclamo, String estadoInicial) {
        this.idReclamo = idReclamo;
        this.estado = estadoInicial;
        this.detalles = "Reclamo inicial registrado.";
    }

    // Método para modificar el estado
    public void setEstadoYDetalles(String nuevoEstado, String nuevosDetalles) {
        System.out.println("\n[ORIGINATOR]: Actualizando estado...");
        this.estado = nuevoEstado;
        this.detalles = nuevosDetalles;
        System.out.println("  -> Nuevo Estado: " + this.estado + ". Detalles: " + this.detalles);
    }

    // Método para guardar el estado actual en un Memento (Checkpoint)
    public MementoReclamo guardarEstadoEnMemento() {
        System.out.println("  [ORIGINATOR]: Creando Memento (Checkpoint).");
        return new MementoReclamo(estado, detalles);
    }

    // Método para restaurar el estado desde un Memento
    public void restaurarEstadoDesdeMemento(MementoReclamo memento) {
        this.estado = memento.getEstado();
        this.detalles = memento.getDetalles();
        System.out.println("\n[ORIGINATOR]: Restaurando estado...");
        System.out.println("  -> Estado restaurado: " + this.estado + ". Detalles: " + this.detalles);
    }
    
    public void mostrarEstadoActual() {
        System.out.println("[ESTADO ACTUAL]: ID=" + idReclamo + ", Estado='" + estado + "', Detalles='" + detalles + "'");
    }
}