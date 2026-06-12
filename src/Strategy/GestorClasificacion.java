/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Strategy;

/**
 *
 * @author DAVID
 */
// Contexto: Clase que utiliza la estrategia
public class GestorClasificacion {
    private IClasificacionStrategy estrategia;

    public void setEstrategia(IClasificacionStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public String ejecutarClasificacion(String descripcionReclamo) {
        return estrategia.clasificar(descripcionReclamo);
    }
}