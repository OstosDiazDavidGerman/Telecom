/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Command;

/**
 *
 * @author DAVID
 */
// Comando Concreto B: Resolver Reclamo
public class ComandoResolverReclamo implements IComandoReclamo {
    private SistemaGestion sistema; // Receiver
    private String detalleResolucion; // Parámetro del comando

    public ComandoResolverReclamo(SistemaGestion sistema, String detalleResolucion) {
        this.sistema = sistema;
        this.detalleResolucion = detalleResolucion;
    }

    @Override
    public void ejecutar() {
        System.out.println("  -> Ejecutando Comando RESOLVER.");
        sistema.resolver(detalleResolucion); // Pasa el parámetro al Receiver
    }
}
