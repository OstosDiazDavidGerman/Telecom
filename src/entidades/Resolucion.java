/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Date;

public class Resolucion {
    private int idResolucion;
    private int idReclamo;
    private Date fechaResolucion;
    private String descripcionResolucion;

    // Constructor para REGISTRAR una nueva resolución
    public Resolucion(int idReclamo, String descripcionResolucion) {
        this.idReclamo = idReclamo;
        this.descripcionResolucion = descripcionResolucion;
    }

    // --- Getters y Setters ---
    public int getIdResolucion() { return idResolucion; }
    public void setIdResolucion(int idResolucion) { this.idResolucion = idResolucion; }
    public int getIdReclamo() { return idReclamo; }
    public String getDescripcionResolucion() { return descripcionResolucion; }
    // (Añadir el resto de getters/setters)
    
    @Override
    public String toString() {
        return "Resolucion ID: " + idResolucion + ", Reclamo ID: " + idReclamo + ", Descripción: " + descripcionResolucion.substring(0, Math.min(descripcionResolucion.length(), 40)) + "...";
    }
}
