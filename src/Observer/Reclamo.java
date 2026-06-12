/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Observer;

import java.util.ArrayList;
import java.util.List;

public class Reclamo implements ISujetoReclamo {
    private List<IObserverReclamo> observadores = new ArrayList<>();
    private String idReclamo;
    String estado; // El estado que se monitorea

    public Reclamo(String idReclamo, String estadoInicial) {
        this.idReclamo = idReclamo;
        this.estado = estadoInicial;
    }

    public String getIdReclamo() {
        return idReclamo;
    }

    // Método para cambiar el estado (punto clave)
    public void cambiarEstado(String nuevoEstado) {
        System.out.println("\n[SUJETO - Reclamo " + idReclamo + "]: Estado cambiado de '" + this.estado + "' a '" + nuevoEstado + "'.");
        this.estado = nuevoEstado;
        notificar(); // Notifica a todos los observadores
    }

    @Override
    public void adjuntar(IObserverReclamo observador) {
        System.out.println("   [OBSERVER] " + observador.getClass().getSimpleName() + " vinculado al reclamo.");
        observadores.add(observador);
    }

    @Override
    public void desvincular(IObserverReclamo observador) {
        observadores.remove(observador);
        System.out.println("   [OBSERVER] " + observador.getClass().getSimpleName() + " desvinculado.");
    }

    @Override
    public void notificar() {
        System.out.println("   [SUJETO] Notificando a " + observadores.size() + " observadores...");
        for (IObserverReclamo observador : observadores) {
            observador.actualizar(this); // Llama al método de actualización en cada observador
        }
    }
}
