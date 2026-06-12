/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DAVID
 */
// Estrategia Concreta B: Simulación de IA/Chatbot (Preparación para la mejora)
public class ClasificacionPorAI implements IClasificacionStrategy {
    @Override
    public String clasificar(String descripcionReclamo) {
        System.out.println("   [IA]: Usando modelo de Machine Learning para clasificar...");
        // Lógica simulada:
        return (Math.random() > 0.5) ? "TÉCNICA" : "FACTURACIÓN";
    }
}