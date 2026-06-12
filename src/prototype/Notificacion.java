/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prototype;

/**
 *
 * @author DAVID
 */
// Clase persistente Notificacion [cite: 30] adaptada al patrón Prototype
public class Notificacion implements Cloneable {

    private String idReclamo;
    private String medio; // SMS o Correo [cite: 30]
    private String fechaEnvio;
    private String destino;
    private String contenido;

    // Constructor para crear el PROTOTIPO BASE
    public Notificacion(String idReclamo, String medio) {
        this.idReclamo = idReclamo;
        this.medio = medio;
        this.fechaEnvio = new java.util.Date().toString(); // Inicialización compleja
        // ... otras inicializaciones por defecto
    }

    // Setters solo para los campos que cambiarán en el clon
    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    // 1. Implementación del método clone()
    @Override
    public Notificacion clone() {
        try {
            // Realiza una copia superficial (Shallow Copy)
            return (Notificacion) super.clone();
        } catch (CloneNotSupportedException e) {
            // Nunca debería suceder si la clase implementa Cloneable
            throw new RuntimeException("Clonación no soportada", e);
        }
    }

    // Getter y toString para la demo
    @Override
    public String toString() {
        return "Notificacion [ID Reclamo=" + idReclamo + ", Medio=" + medio + ", Destino=" + destino + ", Contenido='" + contenido + "']";
    }
}