/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;

/**
 *
 * @author DAVID
 */
// Comando Concreto A: Asignar Reclamo
public class ComandoAsignarReclamo implements IComandoReclamo {
    private SistemaGestion sistema; // Receiver

    public ComandoAsignarReclamo(SistemaGestion sistema) {
        this.sistema = sistema;
    }

    @Override
    public void ejecutar() {
        System.out.println("  -> Ejecutando Comando ASIGNAR.");
        sistema.asignar(); // Delega la ejecución al Receiver
    }
}
