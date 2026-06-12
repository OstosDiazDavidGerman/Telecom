/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package State;

/**
 *
 * @author DAVID
 */
// Estado (Interfaz): Define las acciones permitidas en cada estado.
public interface EstadoReclamo {
    void asignar(Reclamo reclamo);
    void resolver(Reclamo reclamo);
    void cerrar(Reclamo reclamo);
    String getNombreEstado();
}
