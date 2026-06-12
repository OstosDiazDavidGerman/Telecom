/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Observer;

/**
 *
 * @author DAVID
 */
public class DemoObserver {
    public static void main(String[] args) {
        
        System.out.println("--- Demostración del Patrón Observer ---");

        // 1. Crear el Sujeto (Reclamo)
        Reclamo reclamoT = new Reclamo("R0070", "ABIERTO");
        
        // 2. Crear los Observadores
        IObserverReclamo notificador = new NotificadorCliente("cliente@ejemplo.com");
        IObserverReclamo reportes = new ModuloReportes();
        
        // 3. Vincular los observadores al sujeto
        reclamoT.adjuntar(notificador);
        reclamoT.adjuntar(reportes);
        
        System.out.println("\n----------------------------------------");
        
        // 4. Cambiar el estado del reclamo (Transición 1: Abierto -> En Proceso)
        // El reclamo notifica automáticamente a los observadores.
        reclamoT.cambiarEstado("EN PROCESO"); 

        System.out.println("\n----------------------------------------");

        // 5. Cambiar el estado del reclamo (Transición 2: En Proceso -> Resuelto)
        // Los observadores responden de forma diferente al nuevo estado.
        reclamoT.cambiarEstado("RESUELTO");
        
        System.out.println("\n----------------------------------------");
        
        // 6. El cliente decide que no quiere más notificaciones de este caso (Desvincular)
        reclamoT.desvincular(notificador);
        
        // 7. Cambiar el estado del reclamo (Transición 3: Resuelto -> Cerrado)
        // Solo el Módulo de Reportes recibe la notificación.
        reclamoT.cambiarEstado("CERRADO");

        System.out.println("\nVentaja: El objeto Reclamo está desacoplado. No sabe si está hablando con un módulo de email, un módulo de SMS, o un módulo de reportes. Solo llama a 'notificar()'.");
    }
}
