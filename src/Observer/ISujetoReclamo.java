/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Observer;

/**
 *
 * @author DAVID
 */


public interface ISujetoReclamo {
    void adjuntar(IObserverReclamo observador);
    void desvincular(IObserverReclamo observador);
    void notificar();
}