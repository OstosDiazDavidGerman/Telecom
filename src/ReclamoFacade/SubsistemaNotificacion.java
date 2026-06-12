/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ReclamoFacade;

import NotiAdapter.Notificador;

/**
 *
 * @author DAVID
 */
public class SubsistemaNotificacion {
     private Notificador notificador;

    public SubsistemaNotificacion(Notificador notificador) {
        this.notificador = notificador;
    }

    // Usa el Notificador genérico (que puede ser un Adapter)
    public void notificarCierre(String idReclamo, String mensaje) {
        notificador.enviarNotificacion(idReclamo, mensaje);
    }
}
