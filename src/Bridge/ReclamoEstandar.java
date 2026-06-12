/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public class ReclamoEstandar extends ReclamoAbstracto {
    public ReclamoEstandar(ICanalIngreso canal) {
        super(canal);
    }

    @Override
    public void procesarIngreso(String idReclamo, String descripcion) {
        System.out.println("\n--- Procesando Reclamo Estándar (RF-03) ---");
        // 1. Usar el implementor para registrar
        canal.registrarReclamo(idReclamo, "ESTANDAR");
        // 2. Lógica específica de esta Abstracción (Estándar)
        System.out.println("   [LOG] Esperando clasificación automática (RF-04)...");
        // 3. Usar el implementor para confirmar
        canal.enviarConfirmacion(idReclamo);
    }
}