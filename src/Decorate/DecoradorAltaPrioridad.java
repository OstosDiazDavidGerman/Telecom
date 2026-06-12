/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Decorate;

/**
 *
 * @author DAVID
 */
public class DecoradorAltaPrioridad extends NotificacionDecorator {

    public DecoradorAltaPrioridad(INotificacion notificacionDecorada) {
        super(notificacionDecorada);
    }
    
    @Override
    public String getContenido() {
        // Llama al getContenido base y le añade un prefijo
        return "[PRIORIDAD ALTA] " + super.getContenido();
    }

    @Override
    public void enviarNotificacion() {
        System.out.println("¡Alerta! Notificación urgente.");
        super.enviarNotificacion(); // Envía la notificación decorada
    }
}
