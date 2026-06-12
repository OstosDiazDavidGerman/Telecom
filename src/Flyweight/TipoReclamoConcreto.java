/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Flyweight;

/**
 *
 * @author DAVID
 */
// Flyweight Concreto: Implementación del Tipo de Reclamo (Intrínseco)
public class TipoReclamoConcreto implements TipoReclamoFlyweight {
    // Estado Intrínseco (compartido e inmutable)
    private final String nombre;
    private final String slaHoras; // 48 horas (Objetivo del proceso)

    public TipoReclamoConcreto(String nombre, String slaHoras) {
        this.nombre = nombre;
        this.slaHoras = slaHoras;
        System.out.println("-> Creando NUEVO objeto TipoReclamoConcreto: " + nombre);
    }

    @Override
    public void mostrarDetalles(String idReclamo) {
        // idReclamo es el estado Extrínseco (variable)
        System.out.println("   [Reclamo " + idReclamo + "]: Tipo: " + nombre + " | SLA: " + slaHoras);
    }
}
