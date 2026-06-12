/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main_simulacion;

/**
 *
 * @author DAVID
 */
public class MainPrincipal {

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("  INICIO DEL SISTEMA DE GESTIÓN DE RECLAMOS (SIMULACIÓN) ");
        System.out.println("=========================================================");

        // 1. Inicialización de la capa de persistencia MOCK (DIP)
        IReclamoRepository repository = new ReclamoRepositoryMock();
        String idCaso = "R-999-2025";
        
        // El cliente llama y el agente registra (RF-03).
        repository.guardar(new ReclamoMock(idCaso, "ABIERTO"));

        // 2. Definición del Proceso Principal usando una Expresión Lambda
        // La lambda encapsula el 'Flujo paso a paso' de la RF-06.
        ProcesoSimulacion cicloReclamo = (reclamoId) -> {
            
            // CLASIFICACIÓN (Patrón Strategy, RF-04)
            System.out.println("\n[SISTEMA]: Clasificación automática (Strategy) activa...");
            String clasificacion = "TÉCNICA"; // Resultado del Strategy
            
            // ASIGNACIÓN (Patrón Command/Composite, RF-05)
            System.out.println("[AGENTE]: Ejecutando Comando Asignar al área " + clasificacion);
            repository.actualizarEstado(reclamoId, "EN PROCESO"); // Cambio de estado

            // RESOLUCIÓN (Trabajo del Área Técnica/Facturación)
            System.out.println("[ÁREA TÉCNICA]: Problema resuelto.");
            
            // CIERRE (Patrón Facade, RF-08, RF-09)
            FacadeCierreReclamoMock cierreFacade = new FacadeCierreReclamoMock(repository);
            cierreFacade.procesarCierreExitoso(reclamoId, "Conexión restaurada en la zona sur.");
        };

        // 3. Ejecución del Proceso (Llamada al Main)
        System.out.println("\n--- EJECUTANDO CICLO COMPLETO DEL RECLAMO (" + idCaso + ") ---");
        cicloReclamo.ejecutar(idCaso);
        
        // 4. Verificación final (RF-06)
        System.out.println("\n*** VERIFICACIÓN FINAL DEL ESTADO ***");
        ReclamoMock reclamoFinal = repository.buscarPorId(idCaso);
        System.out.println("Reclamo " + reclamoFinal.getId() + " estado final: " + reclamoFinal.getEstado());
        System.out.println("=========================================================");
    }
}