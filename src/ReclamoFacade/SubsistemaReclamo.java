/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReclamoFacade;

/**
 *
 * @author DAVID
 */
public class SubsistemaReclamo {
     public boolean actualizarEstado(String idReclamo, String nuevoEstado) {
        System.out.println("SubsistemaReclamo: Actualizado reclamo " + idReclamo + " a estado '" + nuevoEstado + "'.");
        if (nuevoEstado.equals("Cerrado")) {
            System.out.println("SubsistemaReclamo: Caso " + idReclamo + " oficialmente CERRADO.");
        }
        return true;
    }
}
