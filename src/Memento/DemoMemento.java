/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Memento;

/**
 *
 * @author DAVID
 */
public class DemoMemento {
    public static void main(String[] args) {
        
        System.out.println("--- Demostración del Patrón Memento ---");

        // 1. Crear el Originator (Reclamo) y el Caretaker (Historial)
        Reclamo reclamo = new Reclamo("R0090", "ABIERTO");
        HistorialReclamo historial = new HistorialReclamo();
        
        // --- Paso 1: Checkpoint Inicial ---
        reclamo.mostrarEstadoActual();
        historial.addMemento(reclamo.guardarEstadoEnMemento()); // Memento 0

        // --- Paso 2: El reclamo es asignado y clasificado ---
        reclamo.setEstadoYDetalles("CLASIFICADO", "Clasificación automática: Técnico.");
        historial.addMemento(reclamo.guardarEstadoEnMemento()); // Memento 1

        // --- Paso 3: El reclamo pasa a En Proceso ---
        reclamo.setEstadoYDetalles("EN PROCESO", "Técnico programó visita para mañana.");
        
        // --- Simulación de ERROR: Un agente novato actualiza mal el estado (¡Error!) ---
        reclamo.setEstadoYDetalles("RESUELTO", "ERROR: Este caso no estaba resuelto.");
        
        // Estado incorrecto antes de restaurar
        reclamo.mostrarEstadoActual();

        // --- Paso 4: Restaurar al último estado correcto guardado (Memento 1) ---
        System.out.println("\n[ACCION DE AGENTE]: Se detecta error. Se usa UNDO (Restaurar Memento 1).");
        MementoReclamo mementoAnterior = historial.getMemento(1); // Recuperar el estado "CLASIFICADO"
        
        if (mementoAnterior != null) {
            reclamo.restaurarEstadoDesdeMemento(mementoAnterior);
        }
        
        // --- Paso 5: Verificar el estado restaurado ---
        reclamo.mostrarEstadoActual();
        
        // Ahora se puede continuar correctamente desde el estado 'CLASIFICADO'
        reclamo.setEstadoYDetalles("EN PROCESO", "Técnico programó visita para mañana.");
        
        System.out.println("\n--- El estado final es correcto. ---");
    }
}
