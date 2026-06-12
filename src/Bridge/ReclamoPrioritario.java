/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public class ReclamoPrioritario extends ReclamoAbstracto {
    public ReclamoPrioritario(ICanalIngreso canal) {
        super(canal);
    }

    @Override
    public void procesarIngreso(String idReclamo, String descripcion) {
        System.out.println("\n--- Procesando Reclamo Prioritario (Objetivo 48h) ---");
        // 1. Lógica específica de esta Abstracción (Prioritario)
        System.out.println("   [ALERTA] Activando modo de gestión rápida para 48h.");
        // 2. Usar el implementor para registrar
        canal.registrarReclamo(idReclamo, "PRIORITARIO");
        // 3. Usar el implementor para confirmar
        canal.enviarConfirmacion(idReclamo);
    }
}
