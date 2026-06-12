/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy;

/**
 *
 * @author DAVID
 */
// Sujeto Real: La clase que implementa la funcionalidad real (costosa o sensible)
public class ServicioReportesPesado implements IReportesGestion {
    
    public ServicioReportesPesado() {
        // Simula una inicialización pesada que toma tiempo o recursos
        System.out.println("Cargando ServicioReportesPesado... ¡Inicialización completa!");
    }

    @Override
    public void generarReporte(String tipoReporte) {
        System.out.println("✅ Reporte generado: " + tipoReporte + " - Datos calculados.");
    }

    @Override
    public void exportarReporte(String formato) {
        System.out.println("💾 Exportando reporte a formato " + formato + ".");
    }
}
