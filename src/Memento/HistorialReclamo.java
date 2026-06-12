/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Memento;

/**
 *
 * @author DAVID
 */
import java.util.ArrayList;
import java.util.List;

// Caretaker: Gestiona el historial de Mementos.
public class HistorialReclamo {
    // Lista para almacenar los Mementos (Historial)
    private List<MementoReclamo> historial = new ArrayList<>();

    // Método para añadir un Memento al historial
    public void addMemento(MementoReclamo memento) {
        System.out.println("[CARETAKER]: Guardando Memento de fecha: " + memento.getFechaGuardado());
        historial.add(memento);
    }

    // Método para obtener un Memento en un índice específico (útil para el undo)
    public MementoReclamo getMemento(int index) {
        if (index >= 0 && index < historial.size()) {
            return historial.get(index);
        }
        return null;
    }
}