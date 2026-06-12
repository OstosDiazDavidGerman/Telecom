/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Decorate;

/**
 *
 * @author DAVID
 */
public abstract class NotificacionDecorator implements INotificacion {
    protected INotificacion notificacionDecorada;

    public NotificacionDecorator(INotificacion notificacionDecorada) {
        this.notificacionDecorada = notificacionDecorada;
    }

    // Por defecto, delega el comportamiento al objeto base
    @Override
    public String getContenido() {
        return notificacionDecorada.getContenido();
    }
    
    // Por defecto, delega el envío al objeto base
    @Override
    public void enviarNotificacion() {
        notificacionDecorada.enviarNotificacion();
    }
}
