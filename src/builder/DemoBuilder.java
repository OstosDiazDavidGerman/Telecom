/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package builder;

/**
 *
 * @author DAVID
 */
public class DemoBuilder {
    public static void main(String[] args) {
        
        System.out.println("--- Creación de Objetos Reclamo con Builder ---");
        
        // Caso 1: Reclamo simple ingresado por Call Center (usa valores por defecto para canal y cliente)
        Reclamo reclamoSimple = new Reclamo.ReclamoBuilder("R0030", "Facturacion", "Cobro de servicio no contratado")
                                           .build(); // Solo campos obligatorios
        
        System.out.println("\nCaso Simple: \n" + reclamoSimple);
        
        // Caso 2: Reclamo complejo con todos los detalles (App, Cliente específico)
        Reclamo reclamoCompleto = new Reclamo.ReclamoBuilder("R0031", "Tecnico", "Interrupcion total del servicio")
                                             .conCanalIngreso("App Autogestion") // Mejora futura (RF-23)
                                             .paraCliente("C9987")
                                             .build();

        System.out.println("\nCaso Completo: \n" + reclamoCompleto);
        
        // Ventaja: Si el cliente no fue encontrado inicialmente, podemos crear el objeto con "N/A" y actualizar el estado luego,
        // sin tener constructores sobrecargados.
        Reclamo reclamoAnonimo = new Reclamo.ReclamoBuilder("R0032", "Tecnico", "Problema de velocidad lenta")
                                            .conCanalIngreso("Chatbot") 
                                            .build();
                                            
        System.out.println("\nCaso Anónimo (Canal Chatbot): \n" + reclamoAnonimo);
    }
}
