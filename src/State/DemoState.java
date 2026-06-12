/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
public class DemoState {
    public static void main(String[] args) {
        
        System.out.println("--- Demostración del Patrón State (Flujo de Reclamo) ---");

        // 1. Un reclamo es registrado (comienza en estado ABIERTO)
        Reclamo reclamoCliente = new Reclamo("R0060"); 
        
        // 2. Intento de resolver inmediatamente (NO DEBE PERMITIRSE)
        System.out.println("\n[Acción A]: Agente intenta resolver el caso inmediatamente.");
        reclamoCliente.solicitarResolucion();
        
        // 3. Asignación del caso (Transición: ABIERTO -> EN PROCESO)
        System.out.println("\n[Acción B]: El sistema asigna el reclamo (RF-05).");
        reclamoCliente.solicitarAsignacion();
        
        // 4. Intento de cerrar el caso (NO DEBE PERMITIRSE en EN PROCESO)
        System.out.println("\n[Acción C]: Agente intenta cerrar antes de resolver.");
        reclamoCliente.solicitarCierre();

        // 5. Resolución del caso (Transición: EN PROCESO -> RESUELTO)
        System.out.println("\n[Acción D]: El Área Técnica registra la solución (RF-08).");
        reclamoCliente.solicitarResolucion();

        // 6. Cierre final del caso (Transición: RESUELTO -> CERRADO)
        System.out.println("\n[Acción E]: El cliente confirma la solución / El sistema espera 48h.");
        reclamoCliente.solicitarCierre();
        
        // 7. Intento de reasignar o resolver un caso cerrado (NO DEBE PERMITIRSE)
        System.out.println("\n[Acción F]: El cliente vuelve a llamar por el mismo caso.");
        reclamoCliente.solicitarAsignacion();
        
        System.out.println("\n--- Fin del ciclo. Estado final: " + reclamoCliente.getEstadoActual() + " ---");
        // El comportamiento ha cambiado dinámicamente según el estado.
    }
}
