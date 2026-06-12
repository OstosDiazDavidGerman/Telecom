/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public interface ICanalIngreso {
    void registrarReclamo(String idReclamo, String tipo);
    void enviarConfirmacion(String idReclamo);
}
