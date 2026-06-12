/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author DAVID
 */
public class NotificadorCliente implements IObserverReclamo {
    private String emailCliente;

    public NotificadorCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    @Override
    public void actualizar(Reclamo sujeto) {
        // Lógica para enviar la notificación por el cambio de estado
        System.out.println("      [NOTIFICADOR]: Enviando email a " + emailCliente + ". Estado actualizado del reclamo " + sujeto.getIdReclamo() + " a " + sujeto.estado + ".");
    }
}
