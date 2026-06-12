/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Command;

/**
 *
 * @author DAVID
 */
public class DemoCommand {
    public static void main(String[] args) {

        System.out.println("--- Demostración del Patrón Command ---");

        // 1. Crear el Receptor (el objeto que realmente hace el trabajo)
        SistemaGestion sistemaR0080 = new SistemaGestion("R0080");

        // 2. Crear los Comandos y configurarlos con el Receptor y parámetros
        IComandoReclamo comandoAsignar = new ComandoAsignarReclamo(sistemaR0080);
        IComandoReclamo comandoResolver = new ComandoResolverReclamo(sistemaR0080, "Se reinició el servicio en el router del cliente.");

        // 3. Crear el Invocador (el Agente)
        AgenteCallCenter agente = new AgenteCallCenter();

        // 4. El Invocador recibe los comandos (no sabe qué hacen, solo que deben ser ejecutados)
        agente.recibirComando(comandoAsignar);
        agente.recibirComando(comandoResolver);

        // 5. El Invocador ejecuta los comandos en orden
        agente.procesarCola();
        
        System.out.println("\nVentaja: El Agente (Invoker) está desacoplado del SistemaGestion (Receiver). El comando puede ser guardado, encolado, registrado en un log o enviado a través de la red sin ejecutarse de inmediato.");
    }
}
