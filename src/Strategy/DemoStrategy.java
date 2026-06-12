/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Strategy;

/**
 *
 * @author DAVID
 */
public class DemoStrategy {
    public static void main(String[] args) {
        System.out.println("--- Demostración del Patrón Strategy (Clasificación) ---");
        
        GestorClasificacion gestor = new GestorClasificacion();
        String reclamo1 = "Tengo un problema de señal intermitente desde ayer.";
        String reclamo2 = "Me llegó un cobro duplicado en la última factura.";

        // Caso 1: Usando la Estrategia de Keywords (Actual)
        gestor.setEstrategia(new ClasificacionPorKeywords());
        System.out.println("\n[Estrategia Keywords]: Reclamo 1: " + reclamo1);
        System.out.println("   Clasificado como: " + gestor.ejecutarClasificacion(reclamo1)); // TÉCNICA
        System.out.println("\n[Estrategia Keywords]: Reclamo 2: " + reclamo2);
        System.out.println("   Clasificado como: " + gestor.ejecutarClasificacion(reclamo2)); // FACTURACIÓN

        // Caso 2: Cambiando a la Estrategia de AI (Mejora futura, OCP)
        gestor.setEstrategia(new ClasificacionPorAI());
        System.out.println("\n--- CAMBIO DE ESTRATEGIA (Activando el módulo de IA) ---");
        System.out.println("[Estrategia AI]: Reclamo 1: " + reclamo1);
        System.out.println("   Clasificado como: " + gestor.ejecutarClasificacion(reclamo1)); // Al azar (simulado)
        System.out.println("\n[Estrategia AI]: Reclamo 2: " + reclamo2);
        System.out.println("   Clasificado como: " + gestor.ejecutarClasificacion(reclamo2)); // Al azar (simulado)

        System.out.println("\nVentaja: El GestorClasificacion es 'cerrado a la modificación' pero 'abierto a la extensión'.");
    }
}
