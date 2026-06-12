/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repositoryy;

import Repository.MySQL.MySQLReclamoReporteRepository;
import entidades.ReclamoReporteDTO;

public class MainEvidenciaReporteReclamo {
    
    public static void main(String[] args) {
        
        MySQLReclamoReporteRepository reporteRepo = new MySQLReclamoReporteRepository(); 
        
        System.out.println("=========================================================");
        System.out.println(" EVIDENCIA: REPORTE CONSOLIDADO DE RECLAMOS RESUELTOS (RF-10)");
        System.out.println("=========================================================");

        try {
            // Usamos el ID de reclamo que registraste y resolviste (ID 1)
            int idReclamoAConsultar = 1; 
            
            System.out.println("--- 1. Intentando Consultar Reporte Detalle para Reclamo ID: " + idReclamoAConsultar + " ---");
            
            // 2. CONSULTAR EL REPORTE
            ReclamoReporteDTO reporte = reporteRepo.consultarDetalle(idReclamoAConsultar);
            
            // 3. EVIDENCIA DE ÉXITO
            if (reporte != null) {
                System.out.println("\n✅ REPORTE GENERADO CON ÉXITO.");
                System.out.println(reporte.toString());
            } else {
                System.err.println("\n❌ FALLO EN LA CONSULTA. No se encontró el reclamo ID " + idReclamoAConsultar + ".");
            }
            
        } catch (Exception e) {
            System.err.println("\n[ERROR CRÍTICO]: Fallo en la ejecución del Reporte.");
            e.printStackTrace();
        }
        System.out.println("=========================================================");
    }
}
