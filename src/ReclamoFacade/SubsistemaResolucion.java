/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReclamoFacade;

/**
 *
 * @author DAVID
 */
public class SubsistemaResolucion {
     public boolean registrarSolucion(String idReclamo, String descripcion, String responsable) {
        System.out.println("SubsistemaResolucion: Solucion registrada por " + responsable + " para reclamo " + idReclamo + " (RF-08).");
        return true;
    }
}
