/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Decorate;

/**
 *
 * @author DAVID
 */
public class NotificacionBase implements INotificacion {
    private String idReclamo;
    private String mensajeBase;

    public NotificacionBase(String idReclamo, String mensajeBase) {
        this.idReclamo = idReclamo;
        this.mensajeBase = mensajeBase;
    }

    @Override
    public String getContenido() {
        return "Reclamo #" + idReclamo + ": " + mensajeBase;
    }

    @Override
    public void enviarNotificacion() {
        System.out.println("-> Enviando Notificación BASE: " + getContenido());
    }
}
