/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proxy;

/**
 *
 * @author DAVID
 */
// Proxy de Protección
public class ProxyReportes implements IReportesGestion {
    private ServicioReportesPesado servicioReal; // Referencia al objeto real
    private String rolUsuario; // Rol del usuario que intenta acceder (e.g., "Agente", "Gerencia")

    public ProxyReportes(String rolUsuario) {
        this.rolUsuario = rolUsuario;
        System.out.println("ProxyReportes creado para usuario con rol: " + rolUsuario);
    }

    // Inicializa el objeto real solo cuando es necesario (Lazy Loading)
    private void verificarInicializacion() {
        if (servicioReal == null) {
            // La inicialización costosa solo ocurre aquí
            servicioReal = new ServicioReportesPesado();
        }
    }

    @Override
    public void generarReporte(String tipoReporte) {
        if (puedeAcceder()) {
            verificarInicializacion();
            System.out.println("PROXY: Acceso autorizado. Delegando generación...");
            servicioReal.generarReporte(tipoReporte);
        } else {
            System.err.println("❌ ERROR: Acceso denegado. El usuario con rol '" + rolUsuario + "' no tiene permisos para generar reportes.");
        }
    }

    @Override
    public void exportarReporte(String formato) {
        if (puedeAcceder()) {
            verificarInicializacion();
            System.out.println("PROXY: Acceso autorizado. Delegando exportación...");
            servicioReal.exportarReporte(formato);
        } else {
            System.err.println("❌ ERROR: Acceso denegado. El usuario con rol '" + rolUsuario + "' no tiene permisos para exportar reportes.");
        }
    }
    
    // Lógica de control de acceso (solo Gerencia)
    private boolean puedeAcceder() {
        return "Gerencia".equalsIgnoreCase(rolUsuario);
    }
}