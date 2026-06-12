/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Date;

public class Notificacion {
    private int idNotificacion;
    private int idReclamo;
    private Date fechaEnvio;
    private String medio; // SMS, Correo, etc.
    private String contenido;

    // Constructor para REGISTRAR una nueva notificación (sin ID ni fecha)
    public Notificacion(int idReclamo, String medio, String contenido) {
        this.idReclamo = idReclamo;
        this.medio = medio;
        this.contenido = contenido;
    }

    // --- Getters y Setters ---
   public int getIdReclamo() { 
        return idReclamo; 
    } 
    
    // Usado en cs.setString(2, notificacion.getMedio());
    public String getMedio() { 
        return medio; 
    }
    
    // Usado en cs.setString(3, notificacion.getContenido());
    public String getContenido() { 
        return contenido; 
    }
    
    // --- SETTERS Y OTROS GETTERS (Para uso interno y salida) ---

    // Usado al final del repositorio: notificacion.setIdNotificacion(nuevoId);
    public void setIdNotificacion(int idNotificacion) { 
        this.idNotificacion = idNotificacion; 
    }
    
    public int getIdNotificacion() { return idNotificacion; }
    
    
    @Override
    public String toString() {
        return String.format(
            "ID: %d | Reclamo: %d | Medio: %s | Contenido: %s",
            idNotificacion, 
            idReclamo, 
            medio, 
            contenido.substring(0, Math.min(contenido.length(), 50)) + "..."
        );
    }
}