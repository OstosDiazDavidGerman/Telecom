/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DAVID
 */
// Estrategia Concreta A: Basada en Keywords (Implementación actual)
public class ClasificacionPorKeywords implements IClasificacionStrategy {
    @Override
    public String clasificar(String descripcionReclamo) {
        if (descripcionReclamo.toLowerCase().contains("señal") || descripcionReclamo.toLowerCase().contains("internet")) {
            return "TÉCNICA";
        } else if (descripcionReclamo.toLowerCase().contains("cobro") || descripcionReclamo.toLowerCase().contains("factura")) {
            return "FACTURACIÓN";
        }
        return "OTRAS";
    }
}