/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Bridge;

/**
 *
 * @author DAVID
 */
public class DemoBridge {
    public static void main(String[] args) {

        System.out.println("--- Demostración del Patrón Bridge ---");

        // 1. Creamos las implementaciones (los canales)
        ICanalIngreso canalCallCenter = new CanalCallCenter();
        ICanalIngreso canalApp = new CanalAppAutogestion();

        // 2. Creamos las abstracciones (los tipos de reclamo), inyectando la implementación

        // Caso A: Reclamo Estándar que ingresó por Call Center
        ReclamoAbstracto reclamoA = new ReclamoEstandar(canalCallCenter);
        reclamoA.procesarIngreso("R0050", "Problema de facturación.");

        // Caso B: Reclamo Prioritario que ingresó por la App (Mejora futura)
        ReclamoAbstracto reclamoB = new ReclamoPrioritario(canalApp);
        reclamoB.procesarIngreso("R0051", "Interrupción total del servicio.");
        
        // Caso C: Reclamo Prioritario que ingresó por Call Center
        ReclamoAbstracto reclamoC = new ReclamoPrioritario(canalCallCenter);
        reclamoC.procesarIngreso("R0052", "Falla crítica de señal.");

        // Ventaja: Si agregamos un nuevo canal (ej. CanalChatbot), no necesitamos tocar las clases ReclamoEstandar/Prioritario.
        // Si agregamos un nuevo tipo de reclamo (ej. ReclamoCorporativo), no necesitamos tocar las clases de Canal.
    }
}
