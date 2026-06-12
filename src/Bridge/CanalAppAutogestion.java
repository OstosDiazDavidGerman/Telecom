/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public class CanalAppAutogestion implements ICanalIngreso {
    @Override
    public void registrarReclamo(String idReclamo, String tipo) {
        System.out.println("-> [APP AUTOGESTION]: Sistema registra reclamo " + idReclamo + " (" + tipo + ") via App.");
    }
    @Override
    public void enviarConfirmacion(String idReclamo) {
        System.out.println("-> [APP AUTOGESTION]: Notificación push de confirmación enviada.");
    }
}
