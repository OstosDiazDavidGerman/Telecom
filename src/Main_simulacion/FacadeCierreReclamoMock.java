/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main_simulacion;

/**
 *
 * @author DAVID
 */
class FacadeCierreReclamoMock {
    private IReclamoRepository repository;

    public FacadeCierreReclamoMock(IReclamoRepository repo) {
        this.repository = repo;
    }

    public void procesarCierreExitoso(String idReclamo, String detalles) {
        System.out.println("\n--- [FACADE] Iniciando PROCESO DE CIERRE de " + idReclamo + " ---");
        
        // 1. Registro de Resolución (RF-08)
        System.out.println("   [SUBSISTEMA RESOLUCION]: Solución registrada: " + detalles);
        
        // 2. Actualización de Estado a Resuelto (Patrón State, RF-06)
        repository.actualizarEstado(idReclamo, "RESUELTO");
        
        // 3. Notificación al Cliente (Patrón Observer/Adapter, RF-07)
        System.out.println("   [SUBSISTEMA NOTIFICACION]: Usando Adapter para enviar email/SMS.");
        
        // 4. Encuesta de Satisfacción (RF-09)
        System.out.println("   [SUBSISTEMA ENCUESTA]: Enlace enviado al cliente.");
        
        // 5. Cierre definitivo
        repository.actualizarEstado(idReclamo, "CERRADO");
        System.out.println("--- [FACADE] PROCESO DE CIERRE FINALIZADO ---");
    }
}
