/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Composite;

/**
 *
 * @author DAVID
 */
// Hoja: Representa a un empleado individual (Agente, Técnico)
public class Usuario implements ComponenteOrganizacion {
    private String idUsuario;
    private String nombre;
    private String rol; // Agente de Call Center, Técnico

    public Usuario(String idUsuario, String nombre, String rol) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.rol = rol;
    }

    @Override
    public String getId() {
        return idUsuario;
    }
    
    @Override
    public void mostrarEstructura() {
        System.out.println("  - Usuario: " + nombre + " (" + rol + ")");
    }
}