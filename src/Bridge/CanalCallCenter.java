/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public class CanalCallCenter implements ICanalIngreso {
    @Override
    public void registrarReclamo(String idReclamo, String tipo) {
        System.out.println("-> [CALL CENTER]: Agente URGENTE registra reclamo " + idReclamo + " (" + tipo + ")");
    }
    @Override
    public void enviarConfirmacion(String idReclamo) {
        System.out.println("-> [CALL CENTER]: Confirmación verbal entregada al cliente.");
    }
}
