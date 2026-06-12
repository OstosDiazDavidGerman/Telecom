/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

/**
 *
 * @author DAVID
 */
public class ModuloReportes implements IObserverReclamo {
    @Override
    public void actualizar(Reclamo sujeto) {
        // Lógica para actualizar las métricas de reporte
        if ("RESUELTO".equals(sujeto.estado) || "CERRADO".equals(sujeto.estado)) {
             System.out.println("      [REPORTES]: Registrando tiempo de resolución para el reclamo " + sujeto.getIdReclamo() + ".");
        } else {
             System.out.println("      [REPORTES]: Monitoreando progreso del reclamo " + sujeto.getIdReclamo() + ".");
        }
    }
}
