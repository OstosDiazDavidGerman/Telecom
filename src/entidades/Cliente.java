/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;


// Ajusta el paquete si es necesario

public class Cliente {
    
    // CORRECCIÓN: Debe ser String para coincidir con VARCHAR(20) en la BD
    private String idCliente; 
    
    private String nombres;
    private String apellidos;
    private String email;

    // Constructor para Insertar (3 parámetros)
    public Cliente(String nombres, String apellidos, String email) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
    }
    
    // Constructor para el método consultar
    public Cliente() {}

    // Constructor completo
    public Cliente(String idCliente, String nombres, String apellidos, String email) { // idCliente es String
        this.idCliente = idCliente;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
    }
    
    // Getters y Setters...
    // CORRECCIÓN: Los métodos usan String
    public String getIdCliente() { return idCliente; }
    public void setIdCliente(String idCliente) { this.idCliente = idCliente; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "ID: " + idCliente + ", Nombre: " + nombres + " " + apellidos + ", Email: " + email;
    }
}