/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Decorate;

/**
 *
 * @author DAVID
 */
public class DecoradorSLA extends NotificacionDecorator {

    public DecoradorSLA(INotificacion notificacionDecorada) {
        super(notificacionDecorada);
    }

    @Override
    public String getContenido() {
        // Añade el plazo de resolución de 48 horas al mensaje
        return super.getContenido() + " (Respuesta garantizada en 48h)";
    }
}