/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

/**
 *
 * @author DAVID
 */
// Memento: Almacena el estado interno del Originator.
public class MementoReclamo {
    private final String estado;
    private final String detalles;
    private final String fechaGuardado;

    public MementoReclamo(String estado, String detalles) {
        this.estado = estado;
        this.detalles = detalles;
        this.fechaGuardado = new java.util.Date().toString();
    }

    // Getters para que el Originator pueda recuperar los datos
    public String getEstado() {
        return estado;
    }

    public String getDetalles() {
        return detalles;
    }
    
    public String getFechaGuardado() {
        return fechaGuardado;
    }
}
