/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Decorate;

/**
 *
 * @author DAVID
 */
public class DemoDecorator {
    public static void main(String[] args) {
        
        System.out.println("--- Notificaciones de Reclamos con Decorator ---");
        
        // 1. Notificación Básica (para un reclamo RF-09 de Baja Prioridad)
        INotificacion notiBase = new NotificacionBase("R0040_B", "Su solicitud ha sido recibida.");
        System.out.println("\nCaso 1: Notificación Normal");
        notiBase.enviarNotificacion();
        // Resultado: Solo el mensaje base.

        // 2. Notificación Decorada con SLA (para un reclamo de Facturación)
        INotificacion notiConSLA = new DecoradorSLA(notiBase);
        System.out.println("\nCaso 2: Notificación con Garantía de SLA (48h)");
        notiConSLA.enviarNotificacion();
        // Resultado: Mensaje base + (Respuesta garantizada en 48h).

        // 3. Notificación con DOBLE Decoración (Alta Prioridad y SLA)
        // Se crea el objeto base, se envuelve en DecoradorSLA, y luego en DecoradorAltaPrioridad.
        INotificacion notiCritica = new DecoradorAltaPrioridad(
                                            new DecoradorSLA(
                                                new NotificacionBase("R0041_T", "Se ha detectado una interrupción grave en su servicio.")
                                            )
                                        );
        System.out.println("\nCaso 3: Notificación CRÍTICA (Doble Decoración)");
        notiCritica.enviarNotificacion();
        // Resultado: [PRIORIDAD ALTA] Mensaje base + (Respuesta garantizada en 48h), con mensaje de Alerta.
        
        System.out.println("\nVentaja: El código de 'enviarNotificacion' en el sistema CRM no necesita cambiar, solo se le pasa el objeto decorado.");
    }
}
