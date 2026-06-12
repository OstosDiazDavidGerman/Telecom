/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Proxy;

/**
 *
 * @author DAVID
 */
public class DemoProxy {
    public static void main(String[] args) {
        
        System.out.println("--- Demostración del Patrón Proxy (Protección) ---");
        
        // Caso 1: Usuario con rol autorizado (Gerencia)
        System.out.println("\n--- Intento de acceso de Gerencia ---");
        // El cliente interactúa con la interfaz
        IReportesGestion proxyGerencia = new ProxyReportes("Gerencia");
        
        // El servicio real se inicializa solo en este momento (Lazy Loading)
        proxyGerencia.generarReporte("KPI Tiempo de Resolución");
        proxyGerencia.exportarReporte("PDF"); 

        // Caso 2: Usuario con rol no autorizado (Agente)
        System.out.println("\n--- Intento de acceso de Agente de Call Center ---");
        IReportesGestion proxyAgente = new ProxyReportes("Agente");
        
        // El servicio real NO se inicializa, ya que el acceso es denegado por el Proxy
        proxyAgente.generarReporte("KPI Tiempo de Resolución");
        proxyAgente.exportarReporte("Excel");

        // Ventaja: Se protege el recurso sensible y costoso de inicializar (ServicioReportesPesado) 
        // del acceso no autorizado y de inicializaciones innecesarias.
    }
}