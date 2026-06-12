/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Flyweight;

/**
 *
 * @author DAVID
 */
public class DemoFlyweight {
    public static void main(String[] args) {
        System.out.println("--- Demostración del Patrón Flyweight (Optimización de Memoria) ---");

        // Solicitamos los objetos Flyweight a la Fábrica
        System.out.println("\n--- Primera Serie de Creación ---");
        TipoReclamoFlyweight tipoA = TipoReclamoFactory.getTipoReclamo("FACTURACIÓN");
        TipoReclamoFlyweight tipoB = TipoReclamoFactory.getTipoReclamo("TÉCNICA");
        tipoA.mostrarDetalles("R1001");
        tipoB.mostrarDetalles("R1002");

        // Solicitamos los mismos tipos de nuevo (simulando 1000 reclamos más)
        System.out.println("\n--- Segunda Serie de Solicitud (Reutilización) ---");
        // No se debe ver el mensaje "Creando NUEVO objeto..."
        TipoReclamoFlyweight tipoC = TipoReclamoFactory.getTipoReclamo("FACTURACIÓN");
        TipoReclamoFlyweight tipoD = TipoReclamoFactory.getTipoReclamo("FACTURACIÓN");
        TipoReclamoFlyweight tipoE = TipoReclamoFactory.getTipoReclamo("TÉCNICA");

        tipoC.mostrarDetalles("R2003");
        tipoD.mostrarDetalles("R2004");
        tipoE.mostrarDetalles("R2005");

        // Confirmación de la Reutilización:
        // Las referencias son la misma instancia en memoria
        System.out.println("\n¿Son A y C la misma instancia? " + (tipoA == tipoC)); 
        System.out.println("¿Es B y E la misma instancia? " + (tipoB == tipoE));

        System.out.println("\nVentaja: A pesar de haber 5 reclamos, solo se crearon 2 objetos TipoReclamoConcreto. Gran ahorro de memoria.");
    }
}