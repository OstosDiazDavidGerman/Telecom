/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;
import java.sql.Connection;
import java.util.Date;

public class EncuestaSatisfaccion {
    private int idEncuesta;
    private String idCliente;
    private Date fechaEnvio;
    private int puntaje; // Ej. 1 al 5
    private String comentarios;

    // Constructor para REGISTRAR una nueva encuesta (sin idEncuesta ni fecha)
    public EncuestaSatisfaccion(String idCliente, int puntaje, String comentarios) {
        this.idCliente = idCliente;
        this.puntaje = puntaje;
        this.comentarios = comentarios;
    }

    // --- Getters y Setters ---
    public int getIdEncuesta() { return idEncuesta; }
    public void setIdEncuesta(int idEncuesta) { this.idEncuesta = idEncuesta; }
    public String getIdCliente() { return idCliente; }
    public int getPuntaje() { return puntaje; }
    public String getComentarios() { return comentarios; }
    // (Añadir el resto de getters/setters si son necesarios para consultas)
    
    @Override
    public String toString() {
        return "Encuesta ID: " + idEncuesta + ", Cliente ID: " + idCliente.substring(0, 10) + "..., Puntaje: " + puntaje + "/5, Comentarios: " + comentarios.substring(0, Math.min(comentarios.length(), 40)) + "...";
    }
}